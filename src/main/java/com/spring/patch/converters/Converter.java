package com.spring.patch.converters;

public interface Converter<I, O> {

    O convert(I input);
}
