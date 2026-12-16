/* Day 1 – Question 1: Print Array Elements
Step 1. Array kya hai?
int arr[] = {10, 20, 30, 40, 50};


Array ek variable mein multiple values store karta hai.

Array ke elements ki position (index) 0 se start hoti hai.
Index	Value
0	10
1	20
2	30
3	40
4	50





public class Main {
    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50};

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}




Step 2. Java code samjho */

// Method 1

public class Main {
    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50}
            System.out.println(arr[10]);
            System.out.println(arr[20]);
            System.out.println(arr[30]);
            System.out.println(arr[40]);
           System.out.println(arr[50]);
        }
    }

// Method 2

public class Main {
    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50};

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}



/* Step 3. Har line ka meaning
1. int arr[] – Integer array banaya.
2. {10,20,30,40,50} – Array mein 5 values store ki.
3. int i = 0 – Loop index 0 se start hoga.
4. i < arr.length – Jab tak index array ki length se chhota hai, loop chalega.
5. i++ – Har round ke baad index 1 se increase hoga.
6. arr[i] – Current index ki value print hogi.
Step 4. Dry Run
Round	i	arr[i]	Output
1	0	10	10
2	1	20	20
3	2	30	30
4	3	40	40
5	4	50	50
Jab i = 5 hoga, condition 5 < 5 false ho jayegi. Loop stop.  */
