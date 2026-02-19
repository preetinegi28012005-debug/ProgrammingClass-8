class KthFibonacciNumber{
    public static void main(String[] args) {
        int n1=0;
        int n2=1;
        
        int k=6;

        for(int i=1; i<k; i++){
            int n3=n1+n2;
            n1=n2;
            n2=n3;
        }
        System.out.println(n1);
    }
}