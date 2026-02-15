import utils.PyUtils;
import utils.StringUtils;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String s= PyUtils.input("Text: ");
        System.out.println("\n"+ StringUtils.randomCase(s));
    }
}
