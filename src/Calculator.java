public class Calculator {
    public float Numerical_Evaluation(byte tatami) {
        if(tatami<1){
            System.out.println("畳数は1以上を入力してください");
            return -1;
        }else{
            float area = (float) (tatami * 1.65);
            return area;
        }
    }
}
