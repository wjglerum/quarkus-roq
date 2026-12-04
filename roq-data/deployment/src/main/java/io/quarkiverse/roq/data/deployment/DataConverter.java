package io.quarkiverse.roq.data.deployment;

import java.util.List;
import java.util.Map;

public interface DataConverter {

    Object convert(byte[] content);

    <T> T convertToType(byte[] content, Class<T> clazz);

    <T> List<T> convertToTypedList(byte[] content, Class<T> clazz);

    <T> Map<String, T> convertToTypedMap(byte[] content, Class<T> clazz);
}
