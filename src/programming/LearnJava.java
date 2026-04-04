package programming;

public class LearnJava {

	public static void main(String[] args) {
		String str = "Java is a Object Oriented Program";
		
		int result = str.length()-str.replaceAll("a", "").length();
		System.out.println(result);

	}

}
