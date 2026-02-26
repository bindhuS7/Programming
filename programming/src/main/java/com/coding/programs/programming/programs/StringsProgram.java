package com.coding.programs.programming.programs;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
@RequestMapping("/strings")
public class StringsProgram {

    @RequestMapping("/reverse")
    public String reverseString(String str){
        StringBuilder sb = new StringBuilder(str);
        return sb.reverse().toString();
    }

    @RequestMapping("/palindrome")
    public boolean isPalindrome(String str){
        StringBuilder sb = new StringBuilder(str);
        return sb.reverse().toString().equals(str);
    }

    //    madam===rev(madam)
    @RequestMapping("/reverseManual")
    public String reverseStringManual(String str){

        String rev="";
        for(int i=str.length()-1;i>=0;i--){
            rev=rev+str.charAt(i);
//            rev.append(str.charAt(i));
        }
        if(rev.equals(str)){
            return "Palindrome";
        }
        else{
            return rev+ " is not a palindrome";
        }

    }

    //count vowels and consonants
    @RequestMapping("/countVowelsConsonants")
    public String countVowelsConsonants(String str){
        int vowels=0;
        int consonants=0;
        str=str.toLowerCase();
    for(char ch:str.toCharArray()){
        if("aeiou".indexOf(ch)!=-1){
            vowels++;
        }else {
            consonants++;
        }
    }
    return "Vowels: "+vowels+" Consonants: "+consonants;
    }

    @RequestMapping("/removeDuplicatesFromStr")
    public String RemoveDuplicatesFromStr(String str){
        String noDuplicates="";
       for(char ch:str.toCharArray()){
           if(noDuplicates.indexOf(ch)==-1){
               noDuplicates=noDuplicates+ch;
           }
       }
        return noDuplicates+" duplicates are removed";
    }

//   abc abc abc dfr dfr aabc aabc== (abc)3(dfr)2(a2bc)2 ||aabc===a2bc
    @RequestMapping("/countFrequencyOfChar")
    public String countFrequencyOfChar(String str){
        String noDuplicates="";
        int count=1;
        for(int i=0; i<str.length();i++){
            if(i==str.length()-1){
                if(count>1) {
                    noDuplicates = noDuplicates + str.charAt(i) + count;
                }else if(count==1){
                    noDuplicates=noDuplicates+str.charAt(i);
                }
            }
           if(i<str.length()-1 && str.charAt(i)==str.charAt(i+1)){
               count++;
           }else {
               if( i<str.length()-1 && str.charAt(i)!=str.charAt(i+1)){
                  if(count>1) {
                      noDuplicates = noDuplicates + str.charAt(i) + count;
                  }else if(count==1){
                      noDuplicates=noDuplicates+str.charAt(i);
                  }

               }
               count=1;
           }
        }
        if(noDuplicates.contains(" ")){
            return wrapSamePattern(noDuplicates);
        }
        return noDuplicates+" countFrequencyOfChar";
    }
public String wrapSamePattern(String str) {
    String[] arr = str.split(" ");
    String result = "";
    int count = 1;

    for (int i = 0; i < arr.length - 1; i++) {

        if (Objects.equals(arr[i], arr[i + 1])) {
            count++;
        } else {
            if (count > 1) {
                result = result + " (" + arr[i] + ")" + count;
                count=1;
            } else {
                result = result + " " + arr[i];
            }
        }
    }

        if (Objects.equals(arr[arr.length - 1], arr[arr.length - 2])) {
            result = result + "(" + arr[arr.length - 1] + ")" + count;
        } else {
            result = result + " " + arr[arr.length - 1];
        }
        return result;

    }

    @RequestMapping("/revCountFrequencyOfChar")
    public String revCountFrequencyOfChar(String str) {
        String result = "";
        String[] arr = str.split(" ");

        for (int i = 0; i < arr.length; i++) {
            if (arr[i].contains("(")) {
                String pattern = arr[i].substring(arr[i].indexOf("(") + 1, arr[i].indexOf(")"));
                System.out.println(arr[i].indexOf(")"));
                String brr = arr[i];
                int count = Integer.parseInt(String.valueOf(brr.charAt(brr.length() - 1)));
                for (int j = 0; j < count; j++) {
                    result = result + " " + pattern;
                }
            } else {
                result = result + " " + arr[i];
            }

        }
        if (result.matches(".*\\d.*")) {
            System.out.print("entered if");
            return RepeatStringIfDigit(result);
        } else {
System.out.print("entered else");
            return result + " countFrequencyOfChar";
        }
    }

    private String RepeatStringIfDigit(String result) {
        System.out.print("entered RepeatStringIfDigit");

        String res="";
        char[] arr=result.toCharArray();

        for(int i=0; i<arr.length;i++){
           if( Character.isDigit(arr[i]))
           {
           int n=Integer.parseInt(String.valueOf(arr[i]));
               for(int j=1; j<n;j++) {
                   res=res+""+arr[i-1];
               }
               }
           else{

               res=res+arr[i];
           }
        }
        System.out.print("entered "+res);
return res;
    }

//    @GetMapping("/countCharacters")
//    private String countCharacters(String str){
//
//        Map<Character,Integer>map=new HashMap<>();
//        for(Character ch:str.toCharArray()){
//            map.put(ch, map.getOrDefault(ch,0)+1);
//        }
//       for(Map.Entry<Character,Integer>map1:map.entrySet()){
//System.out.println(map1.getKey()+"-->"+map1.getValue());
//       }
//       return "values are logged";
//    }

}
