package tipos;

import java.time.LocalDate;

public class test {

	public static void main(String[] args) {

		EntidadLibro libro = new EntidadLibro(1, "lmao", 23, LocalDate.of(2012, 2, 3));
		System.out.println(libro);
		System.out.println(libro.getAntiguedad());
		System.out.println();
	}

}
