package br.com.MichaelAlcantara.rest_with_spring_boot_and_java_michael.mapper;

import java.util.ArrayList;
import java.util.List;

import com.github.dozermapper.core.DozerBeanMapperBuilder;
import com.github.dozermapper.core.Mapper;

public class ObjectMapper {

	private static Mapper mapper = DozerBeanMapperBuilder.buildDefault();

	public static <O, D> D parseObject(O origin, Class<D> destination) {
		return mapper.map(origin, destination);
	}

	public static <O, D> List<D> parseListObjects(List<O> origin, Class<D> destination) {

		List<D> destinationObject = new ArrayList<D>();

		for (Object o : origin) {
			destinationObject.add(mapper.map(origin, destination));
		}

		return destinationObject;
	}

}
