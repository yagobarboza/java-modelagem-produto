package pjAula10;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public class Teste {
	public static void main(String[] args) {
		Produto produto = new Produto();
		
		Field[] campos = produto.getClass().getDeclaredFields();
		for (Field f : campos) {
			if (f.isAnnotationPresent(Propriedades.class)) {
				Map<Integer, Annotation> colunas = new HashMap<Integer, Annotation>();
				for(Annotation a : f.getAnnotations()) {
					Propriedades prop = (Propriedades) a;
					colunas.put(prop.ordem(), a);
				}
				
				colunas.keySet().stream().forEach(c -> {
					System.out.println(c + colunas.get(c).toString());
				});
			}
		}
	}
}
