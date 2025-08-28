public class oddevenofdigit {
    public static void main(String[] args) {
        int n = 100000;
        int even=0,odd =0,zero=0;
        while (n!=0) {
            int temp = n%10;
            if(temp==0){
                zero++;
            }
            else if (temp%2 ==0) {
                even++;
            }
            else{
                odd++;
            }
            n/=10;
        }
        System.out.println("No of ODD: "+odd);
        System.out.println("No of EVEN: "+even);
        System.out.println("No of ZERO: "+zero);
    }
}
