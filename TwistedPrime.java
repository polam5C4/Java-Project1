package com.bussinessLayer;

public class TwistedPrime {
	 public boolean checkPrime(int num) {
		   int count=0;
		   for(int i=1;i<=num;i++) {
			   if(num%i==0) {
				   count++;
			   }
		   }
		   return (count==2) ;
	 }
	 public int reverse(int num) {
		 int reverse=0;
		 while(num>0) {
			 int ld=num%10;
			 reverse=reverse*10+ld;
			 num=num/10;
		 }
		 return reverse;
	 }
	 public boolean checkTwistedPrime(int num) {
		 if(checkPrime(num)) {
			 int reverse=reverse(num);
			 if(checkPrime(reverse)) {
				 return true;
			 }
			 else {
				 return false; 
			 }
		 }
		 else {
			 return false;
		 }
	 }
	 public void NthTwistedPrime(int n) {
		   int count=0;
		   for(int i=1; ;i++) {
			   int num=i;
			   if(checkTwistedPrime(num)) {
				   count++;
			   }
			   if(count==n) {
				   System.out.println("the"+n+"th twisted prime of number is"+num);
				   break;
			   }
		   }
	 }
	 public void nextTwistedPrime(int num) {
		   for(int i=num+1; ;i++) {
			   int next=i;
			   if(checkTwistedPrime(next)) {
				   System.out.println("the next twisted prime for"+num+"value is:"+next);
				   break;
			   }
		   }
	 }
}
