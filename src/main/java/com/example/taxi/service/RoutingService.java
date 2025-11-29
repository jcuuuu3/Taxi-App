package com.example.taxi.service;

import com.example.taxi.model.Location;
import com.example.taxi.model.Route;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
public class RoutingService {

    private final ObjectMapper mapper = new ObjectMapper();

    public Route getRoute(Location l1, Location l2) throws JsonProcessingException {
        RestClient restClient = RestClient.create();

        JsonNode json = restClient.get()
                .uri("https://api.mapbox.com/directions/v5/mapbox/driving/{l1lon},{l2lat};{l2lon},{l2lat}?access_token=pk.eyJ1IjoiamN1dXV1MyIsImEiOiJjbWg1eDBhNWIwYmE4MmlzNDJ3NjRjNzVjIn0.VV9N7zetZTuwV5aGL9sE6g"
                , l1.getLongitude(), l1.getLatitude(), l2.getLongitude(), l2.getLatitude())
                .retrieve()
                .body(JsonNode.class);
        assert json != null;
        JsonNode routes = json.path("routes").get(0);
        return mapper.treeToValue(routes, Route.class);
    }
}
