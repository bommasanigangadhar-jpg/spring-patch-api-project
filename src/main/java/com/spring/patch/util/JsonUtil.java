package com.spring.patch.util;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.fge.jsonpatch.JsonPatch;
import com.github.fge.jsonpatch.JsonPatchException;
import com.github.fge.jsonpatch.JsonPatchOperation;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;
import java.util.stream.Collectors;

public final class JsonUtil {

    private static final TypeReference<HashMap<String,Object>> MAP_TYPE_REFERENCE = new TypeReference<>() {};
    private static final List<String> PATH_FIELD_NAMES = Arrays.asList("path", "from", "to");

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    public static List<String> extractPathsFromPatchOperations(List<JsonPatchOperation> patchOperations, ObjectMapper deserializer) {
        return patchOperations.stream().flatMap(pathOperation -> {
            try {
                Map<String, Object> map = deserializer.readValue(deserializer.writeValueAsString(pathOperation), MAP_TYPE_REFERENCE);
                return PATH_FIELD_NAMES.stream().map(field -> {
                    if (map.containsKey(field)) {
                        return (String) map.get(field);
                    }
                    return null;
                }).filter(Objects::nonNull);
            } catch (JsonProcessingException e) {
                throw new IllegalArgumentException("Invalid set of patch operations!");
            }
        }).collect(Collectors.toList());
    }

   public static <T> T patchEntity(T entity, Class<T> clz, List<JsonPatchOperation> patchOperations) {
        JsonNode userJsonNode = OBJECT_MAPPER.convertValue(entity, JsonNode.class);
        try {
            JsonPatch patchRef = new JsonPatch(patchOperations);
            JsonNode patchedNode = patchRef.apply(userJsonNode);
            return OBJECT_MAPPER.treeToValue(patchedNode, clz);

        } catch (JsonPatchException | JsonProcessingException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
    }

    public static boolean isAnyMatch(List<String> targetList, List<String> checkList) {
        if (checkList == null || checkList.isEmpty()) {
            return false;
        }

        for (String chk : checkList) {
            if (targetList.stream().anyMatch(ts -> StringUtils.startsWithIgnoreCase(ts, chk))) {
                return true;
            }
        }
        return false;
    }

}
