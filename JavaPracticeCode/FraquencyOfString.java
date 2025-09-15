// Find the frequecy of each characher of the given string

package JavaPracticeCode;

public class FraquencyOfString {
    public static void main(String[] args) {
       /* String str = "viivvveeeekkkk";
        int arr[]= new int[127];
        for(int i=0;i<=str.length()-1;i++){
            char ch= str.charAt(i);
            arr[ch]++;
        }
        for(int i=0;i<=arr.length-1;i++){
            if(arr[i]>0){
                System.out.println((char)i+" "+arr[i]);
            }
        }
    }
}
    */


    // Find the frequency of lower case alphabate 

    /*String str ="vvviivVvekkkkAA";
    int arr[]= new int[127];
    for(int i=0;i<=str.length()-1;i++){
        char ch= str.charAt(i);
        if(ch>='a'&&ch<='z'){
            arr[ch]++;
        }
    }
    for(int i=0;i<=arr.length-1;i++){
        if(arr[i]>0){
            System.out.println((char)i+" "+ arr[i]);
        }
    }
    }}*/

    //  Find the frequency of Upper case alphabate 
   /* String str ="VViIVEeEKk";
    int arr[]= new int[127];
    for(int i=0;i<=str.length()-1;i++){
        char ch= str.charAt(i);
        if(ch>='A'&&ch<='Z'){
           arr[ch]++;
        }
    }
    for(int i=0;i<=arr.length-1;i++){
        if(arr[i]>0){
            System.out.println((char)i+" "+arr[i]);
        }
    }
}
    }*/


    // Find the frequency of characher if frequency count is greater than 2


    String str= "vvviveeekkkkaa";
    int arr[]= new int[127];
    for(int i=0;i<=str.length()-1;i++){
        char ch= str.charAt(i);
        arr[ch]++;
    }
    for(int i=0;i<=arr.length-1;i++){
        if(arr[i]>2){
            System.out.println((char)i+" "+arr[i]);
        }
    }
}
}
