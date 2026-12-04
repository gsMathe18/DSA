package RECURSION;

public class Recursion {

    public static void PrintNoDec(int n){
        if(n == 1){
            System.out.print(n);
            return;
        }
        System.out.print(n + " ");
        PrintNoDec(n-1);
    }

    public static void PrintNoINC(int n){
        if(n == 1){
            System.out.print(n + " ");
            return;
        }
        PrintNoINC(n-1);
        System.out.print(n + " ");
    }

    public static int fact(int n){
        if(n == 0 || n == 1){
            return 1;
        }

        int fnm1 = fact(n-1);
        int fn = n * fnm1;

        return fn;
    }

    public static int sumN(int n){
        if(n == 1){
            return 1;
        } 
        int SumNm1 = sumN(n-1);
        int sum = n + SumNm1;
        return sum;
    }

    public static int fibo(int n){
        if(n == 0 || n == 1){
            return n;
        }

        int Fn = fibo(n-1) + fibo(n-2);

        return Fn;
    }

    public static boolean sorted(int arr[], int i){
        if(i == arr.length-1){
            return true;
        }

        if(arr[i] > arr[i+1]){
            return false;
        }

        return sorted(arr, i+1);

    }

    public static int fristO(int arr[], int key, int i){
        if(i == arr.length-1){
            return -1;
        }

        if(key == arr[i]){
            return i;
        }

        return fristO(arr, key, i+1);

    }

    public static int lastO(int arr[], int key, int i){
        if(i == arr.length){
            return -1;
        }

        int isFound = lastO(arr, key, i+1);

        if(isFound != -1){
            return isFound;
        }

        if(key == arr[i]){
            return i;
        }

        return isFound;

    }

    public static int pow(int x, int n){
        if(n == 0){
            return 1;
        }

        return x * pow(x, n-1);
    }

    public static int pow2(int x, int n){
        if(n == 0){
            return 1;
        }
        int halfpow = pow2(x, n/2);

        int halfpowsq = halfpow * halfpow;

        if(n % 2 != 0){
            halfpowsq = x * halfpowsq; 
        }

        return halfpowsq;

    }

    public static int tailing(int n){
        if(n == 0 || n == 1){
            return 1;
        }

        int totalways = tailing(n-1) + tailing(n-2);
        return totalways;
    }

    public static void removeDuplicate(String str, int idx, StringBuilder newsb, boolean map[]){
        if(idx == str.length()){
            System.out.println(newsb);
            return;
        }

        char curr = str.charAt(idx);
        if(map[curr - 'a'] == true){
            removeDuplicate(str, idx+1, newsb, map);
        }else{
            map[curr - 'a'] = true;
            removeDuplicate(str, idx+1, newsb.append(curr), map);
        }
    }

    public static int friendsPair(int n){
        if(n == 1 || n == 2){
            return n;
        }

        // int fnm1 = friendsPair(n-1);
        // int fnm2 = friendsPair(n-2);
        // int pairways = (n-1) * fnm2;

        // int totalways = fnm1 * pairways;

        // return totalways;

        return friendsPair(n-1) + (n-1) * friendsPair(n-2);
    }

    public static void binaryone(int n, int last, String str){
        if(n == 0){
            System.out.println(str);
            return;
        }

        binaryone(n-1, 0, str + "0");
        if(last == 0){
            binaryone(n-1, 1, str + "1");
        }

    }
    public static void main (String args[]){
        int arr[] = {1,2,3,4,1,5,6,5,8,8,8};
        // System.out.println();
        // PrintNoDec(10);
        // PrintNoINC(10);
        // System.out.println(fact(5));
        // System.out.println(sumN(5));
        // System.out.println(fibo(6));
        // System.out.println(sorted(arr, 0));
        // System.out.println(fristO(arr, 5, 0));
        // System.out.println(lastO(arr, 8, 0));
        // System.out.println(pow(2, 10));
        // System.out.println(tailing(4));

        // String str = "appnacollege";
        // removeDuplicate(str, 0, new StringBuilder(" "), new boolean[26]);

        // System.out.println(friendsPair(3));
        binaryone(3, 0, "");


    }
    
}
