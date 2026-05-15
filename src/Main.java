import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("畳の枚数を入力→");
        byte tatami = sc.nextByte();
        Calculator calculator = new Calculator();
        float area=calculator.Numerical_Evaluation(tatami);
        if(area!=-1){
            System.out.println("面積は"+area+"㎡です。");
        }
    }
}
