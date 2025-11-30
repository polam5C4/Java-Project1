package com.bussinessLayer;

public class Factors {
   public void printFactors(int num) {
	   for(int i=1;i<=num;i++) {
		   if(num%i==0) {
			   System.out.print(i+" ");
		   }
	   }
	   System.out.println();
   }
   public int sumOfFactors(int num) {
	   int sum=0;
	   for(int i=1;i<=num;i++) {
		   if(num%i==0) {
			   sum=sum+i;
			   System.out.print(sum+" ");
			  
		   }
	   }
	   return sum;
   }
   public int productOfFactors(int num) {
	   int product=1;
	   for(int i=1;i<=num;i++) {
		   if(num%i==0) {
			   product=product*i;
			   System.out.print(product+" ");
			  
		   }
	   }
	   return product;
   }
   public void factorsOfEachDigit(int num) {
	   while(num>0) {
		   int ld=num%10;
		   System.out.println(ld);
		   printFactors(ld);
		   num=num/10;
	   }
   }
}
