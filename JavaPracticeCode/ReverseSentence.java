package JavaPracticeCode;

public class ReverseSentence {
    public static void main(String[] args) {
        /*String str = "vivek is a good boy";
        String s1[]= str.split(" ");
        for(int i =s1.length-1;i>=0;i--){
            System.out.print(s1[i] + " ");
        }
    }
}*/


// count the character of each words from a sentence 


/*String str = "vivek is a good boy";
String s1[] = str.split(" ");
for(int i = 0; i<=s1.length-1;i++){
    System.out.println(s1[i]+" "+ s1[i].length());
}
    }
}*/

// count the words in the given sentence

String str = "vivek is a good boy";
String s1[]=str.split(" ");
System.out.println(s1.length);
    }
}