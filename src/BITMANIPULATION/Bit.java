package BITMANIPULATION;

public class Bit {

    public static void oddeven(int n){
        int bitmask = 1;

        if((n & bitmask) == 0){
            System.out.println("Even Number");
        }else{
            System.out.println("Odd Number");
        }
    }

    public static int getIth(int n, int i){
        int bitmask = 1<<i;

        if((n & bitmask) == 0){
            return 0;
        }else{
            return 1;
        }
    }

    public static int setIth(int n, int i){
        int bitmask = 1<<i;

        return n | bitmask;
    }

    public static int clearIth(int n, int i){
        int bitmask = ~(1<<i);

        return n & bitmask;
    }

    public static int update(int n, int i, int newbit){
        // if(newbit == 0){
        //     return clearIth(n, i);
        // }else{
        //     return setIth(n, i);
        // }


        n = clearIth(n, i);
        int bitmask = newbit<<i;
        return n | bitmask;
    }

    public static int clearlast(int n, int i){
        // int bitmask = ((-1)<<i);
        int bitmask = ((~0)<<i);

        return n & bitmask;
    }

    public static int clearInRange(int n, int s, int d){
        int a = ((~0) << d+1);
        int b = (1 << s-1);

        int bitmask = a|b;
        return n & bitmask;
    }

    public static boolean poweroftwo(int n){
        return (n & (n-1)) == 0;
    
    }

    public static  int countbit(int n){
        int count = 0;

        while(n>0){
            if((n&1) != 0){
                count++;
            }
            n = n>>1;
        }

        return count;
    }

    public static int fastexpo(int n, int a){
        int ans = 1;

        while(n>0){
            if((n&1) != 0){
                ans = ans * a;
            }
            a = a * a;
            n = n>>1;
        }

        return ans;
    }
    public static void main(String[] args){

        System.out.println( 5 & 3);
        System.out.println( 5 | 3);
        System.out.println( 5 ^ 3);
        System.out.println( ~5 );

        // oddeven(9);
        // System.out.println(getIth(10, 2));
        // System.out.println(setIth(10, 2));
        // System.out.println(clearIth(10, 1));
        // System.out.println(update(10, 1, 0));
        // System.out.println(clearlast(15, 2));
        // System.out.println(clearInRange(10, 2, 7));
        // System.out.println(countbit(15));
        System.out.println(fastexpo(2, 8));










    }
}
