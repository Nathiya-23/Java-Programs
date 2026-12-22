package regular_expression;
import java.util.regex.*;

public class searching_pattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="hello123";
		Pattern p=Pattern.compile("[a-z]+");//storing
		Matcher m=p.matcher(s);//searching
		if(m.find()) {
			System.out.println("found:"+m.group());//m.group  match agura ellathyum group panni print agurathuku
		}

	}

}
// compile() – Regex pattern-ah compile pannum.
// ( + ) One or more characters match aaganum.
// Matcher – Given String-la pattern match aagudha nu search pannum.
// p.matcher(s) – s variable-la irukkura String-ah check pannum.
// find() String-la matching characters irukka nu search pannum.
// Match kidaicha true return pannum. Illana false.
// group() match aana exact characters-ah return pannum.