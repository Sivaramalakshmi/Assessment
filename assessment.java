public class assessment {
    public static void main(String[] args) {

        //  Find the Missing Number
        int a[] = {1,2,3,5};
        int n = a.length + 1;
        int sum = n*(n+1)/2;
        int arrSum = 0;
        for(int i=0;i<a.length;i++)
            arrSum += a[i];
        System.out.println("Missing number = " + (sum-arrSum));
        System.out.println("--------------------------------------------------");


        //  Find Largest and Smallest Element
        int b[] = {5,2,9,1,7};
        int largest = b[0], smallest = b[0];
        for(int i=1;i<b.length;i++){
            if(b[i] > largest) largest = b[i];
            if(b[i] < smallest) smallest = b[i];
        }
        System.out.println("Largest = " + largest);
        System.out.println("Smallest = " + smallest);
        System.out.println("--------------------------------------------------");



        //  Reverse an Array
        int c[] = {1,2,3,4,5};
        System.out.print("Reverse array = ");
        for(int i=c.length-1;i>=0;i--)
            System.out.print(c[i]+" ");
        System.out.println();
        System.out.println("--------------------------------------------------");



        //  Find a Duplicate Element
        int d[] = {1,2,3,2,4};
        System.out.print("Duplicate element = ");
        for(int i=0;i<d.length;i++){
            for(int j=i+1;j<d.length;j++){
                if(d[i]==d[j])
                    System.out.print(d[i]+" ");
            }
        }
        System.out.println();
        System.out.println("--------------------------------------------------");



        //  Check if Array is Palindrome
        String str = "dad";
        boolean palindrome = true;

        for(int i = 0; i < str.length()/2; i++){
            if(str.charAt(i) != str.charAt(str.length()-1-i))
                palindrome = false;
        }
        System.out.println("Palindrome string = " + palindrome);
        System.out.println("--------------------------------------------------");



        //  Move All Zeros to End
        int f[] = {1,0,2,0,3,4};
        int index = 0;
        for(int i=0;i<f.length;i++){
            if(f[i] != 0){
                f[index] = f[i];
                index++;
            }
        }
        while(index < f.length){
            f[index] = 0;
            index++;
        }
        System.out.print("Zeros moved = ");
        for(int i=0;i<f.length;i++)
            System.out.print(f[i]+" ");
        System.out.println();
        System.out.println("--------------------------------------------------");



        //   Find Kth Largest Element
        int g[] = {7,2,9,4,1};
        int k = 2; 

        for(int i=0;i<g.length;i++){
            for(int j=i+1;j<g.length;j++){
                if(g[i] > g[j]){
                    int temp = g[i];
                    g[i] = g[j];
                    g[j] = temp;
                }
            }
        }
        System.out.println("Kth largest = " + g[g.length-k]);
        System.out.println("--------------------------------------------------");


    }
}