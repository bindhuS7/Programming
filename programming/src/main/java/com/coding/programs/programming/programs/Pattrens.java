package com.coding.programs.programming.programs;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("patterns")
public class Pattrens {
//***
//***
//***

    @GetMapping("/square-lines")
    public static void squareLines(@RequestParam int n){
        int i=1;
         int j=1;
        for( i=1;i<=n; i++){
            for(j=1; j<=n;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
//    * * * * *
//    *       *
//    *       *
//    *       *
//    * * * * *
//
    @GetMapping("/out-lines-square")
    public static void outlineSquare(@RequestParam int n){

        for(int i=1;i<=n; i++){
            for(int j=1; j<=n;j++){
                if(i==1||j==1||j==n||i==n){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }

            }
            System.out.println();
        }
    }

//*
//**
//***
    @GetMapping("/triangle-lines")
    public static void triangleLines(@RequestParam int n){
        int i=1;
        int j=1;
        for( i=1;i<=n; i++){
            for(j=1; j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
//***
//**
//*
    @GetMapping("/reverse-triangle-lines")
    public static void ReverseTriangleLines(@RequestParam int n){
        int i=n;
        int j;
        for( i=n;i>=1; i--){
            for(j=i; j>=1;j--){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

//***
// **
//  *

    @GetMapping("/Triangle-lines")
    public static void TriangleLines(@RequestParam int n){

        for(int i=1;i<=n; i++){

                for( int j=1; j<=n;j++){
                    if(j<i){
                    System.out.print("  ");
                    }
                     else{
                    System.out.print("* ");
                     }

                }
              System.out.println();
        }
        }
//  *
// **
//***
    @GetMapping("/up-Triangle-lines")
    public static void UPTriangleLines(@RequestParam int n){

        for(int i=1;i<=n; i++){

            for(int j=1; j<=n;j++){
                if(j+i>=n+1){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
    //  *
    //* * *
    //  *


@GetMapping("/diamond")//not working
public static void diamond(@RequestParam int n) {
int sp=n/2+2;
System.out.println(sp+" ");
int pt=1;
    for (int i = 1; i <=n; i++) {

        for (int j = 1; j <=sp; j++) {

                System.out.print("- ");

        }
        for (int j = 1; j <=pt; j++) {

            System.out.print("* ");

        }
        if(i<=n/2){
            pt=pt+2;
            sp--;
        }else{
            pt=pt-2;
            sp++;
        }
        System.out.println();
    }
}

    //  *
    //*   *
    //  *


    @GetMapping("/outlineDiamond")//not working
    public static void outlineDiamond(@RequestParam int n) {

        for (int i = 1; i <=n; i++) {

            for (int j = 1; j <=n; j++) {

               if(i+j==n/2+2 || i+j==(n/2)+(n+1)||j-i==n/2||i-j==n/2){
                   System.out.print("* ");
               }
               else{
                   System.out.print("  ");
               }

            }
            System.out.println();
        }
    }
//    *  *  *  *  *
//       *  *  *
//          *
    @GetMapping("/pyramid")//not working
    public static void pyramid(@RequestParam int n) {
        int sp=0;//spaces
        int pt=n;//points

        for (int i = n; i>=(n+1)/2; i--) {
            for( int j=1; j<=n-i; j++){
                System.out.print("  ");
            }
            for (int k=1;k<=pt;k++){
                System.out.print("* ");

            }

            System.out.println();
            pt=pt-2;
            sp=sp+1;
        }
    }

//          *
//       *  *  *
//    *  *  *  *  *
    @GetMapping("/standup-pyramid")//not working
    public static void standUPyramid(@RequestParam int n) {
        int sp=(n-1)/2;//spaces
        int pt=1;//points
        for (int i =1; i<=(n+1)/2; i++) {
            for( int j=1; j<=sp; j++){
                System.out.print("  ");
            }
            for (int k=1;k<=pt;k++){
                System.out.print("* ");
            }
            System.out.println();
            pt=pt+2;
            sp=sp-1;
        }
    }

// * * * * *
//   * * *
//     *
//   * * *
// * * * * *

    @GetMapping("/standup-butterfly")//not working
    public static void standupButterfly(@RequestParam int n) {
        int sp=0;//spaces
        int pt=n;//points
        for (int i =1; i<=n; i++) {
            for (int k=1;k<=sp;k++){
                System.out.print("  ");
            }
            for( int j=1; j<=pt; j++){
                System.out.print("* ");
            }

            System.out.println();
           if(i<=n/2){
               pt=pt-2;
               sp++;
           }else{
               pt=pt+2;
               sp--;
           }
        }
    }
//*       *
//* *   * *
//* * * * *
//* *   * *
//*       *
    @GetMapping("/butterfly")//not working
    public static void butterfly(@RequestParam int n) {
        int sp=n-2;//spaces
        int pt=2;//points
        for (int i =1; i<=n; i++) {

            for( int j=1; j<=pt/2; j++){
                System.out.print("* ");
            } for (int k=1;k<=sp;k++){
                System.out.print("  ");
            }

            for( int j=1; j<=
                    pt/2; j++){
                System.out.print("* ");
            }
            System.out.println();
            if(i<=n/2){
                pt=pt+2;
                sp=sp-2;
            }else if(i>=n/2){
                pt=pt-2;
                sp=sp+2;
            }
        }
    }
//*
//* *
//* * *
//* *
//*
    @GetMapping("/standingTri")//not working
    public static void standingTri(@RequestParam int n) {

        int pt=2;//points
        for (int i =1; i<=n; i++) {

            for( int j=1; j<=pt/2; j++){
                System.out.print("* ");
            }


            System.out.println();
            if(i<=n/2){
                pt=pt+2;
            }else{
                pt=pt-2;
            }
        }
    }


//
//            * * * * * * * * *
//            * * * * * * * *
//            * * * * * * *
//            * * * * * *
//            * * * * *
//            * * * * * *
//            * * * * * * *
//            * * * * * * * *
//            * * * * * * * * *
    @GetMapping("/revStandingTri")//not working
    public static void revStandingTri(@RequestParam int n) {

        int pt=2;//points
        for (int i =1; i<=n; i++) {

            for( int j=n; j>=pt/2; j--){
                System.out.print("* ");
            }


            System.out.println();
            if(i<=n/2){
                pt=pt+2;
            }else{
                pt=pt-2;
            }
        }
    }
//     *
//   * *
// * * *
//   * *
//     *

    @GetMapping("/revStandingTriangle")//not working
    public static void revStandingTriangle(@RequestParam int n) {

        int pt=1;//points
        int sp=n-1;
        for (int i =1; i<=n; i++) {
            for( int j=1; j<=sp; j++){
                System.out.print("  ");
            }
            for( int j=1; j<=pt; j++){
                System.out.print("* ");
            }


            System.out.println();
            if(i<=n/2){
                pt++;
                sp--;
            }else{
                pt--;
                sp++;
            }
        }
    }
}
