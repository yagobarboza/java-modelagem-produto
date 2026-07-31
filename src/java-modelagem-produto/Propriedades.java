package pjAula10;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface Propriedades {
	String label(); //Texto que aparecerá no JLabel
	String labelUSA() default "";
	String labelESP() default "";
	int colunas() default 20; //Tamanho do JTextField
	String regex() default ""; //Regra de validação
	String mensagemErro() default "Campo inválido"; //Mensagem de erro
	int ordem() default 999;
}
