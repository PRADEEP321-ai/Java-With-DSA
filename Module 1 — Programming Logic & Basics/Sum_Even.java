public class Sum_Even {
    public static void main(String[] args) {
        
        int sum = 0; 
        int n = 9;

        for(int i = 0; i <= n; i++){
            if(i % 2 == 0){
                sum += i;
            }
        }

        System.out.println(sum);
    }
}