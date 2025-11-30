package com.bussinessLayer;

public class PrimeTwistedMega {
   public boolean checkPrime(int num) {
	   int count=0;
	   for(int i=1;i<=num;i++) {
		   if(num%i==0) {
			   count++;
		   }
	   }
	   return (count==2) ;
   }
   public void NthPrime(int n) {
	   int count=0;
	   for(int i=1; ;i++) {
		   int num=i;
		   if(checkPrime(num)) {
			   count++;
		   }
		   if(count==n) {
			   System.out.println("the"+n+"th prime of number is"+num);
			   break;
		   }
	   }
   }
   public void nextPrime(int num1) {
	   for(int i=num1+1; ;i++) {
		   int next=i;
		   if(checkPrime(next)) {
			   System.out.println("the next prime for"+num1+"value is:"+next);
			   break;
		   }
	   }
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
	 public boolean checkMegaPrime(int num) {
		 if(checkPrime(num)) {
			 while(num>0) {
				 int ld=num%10;
				 if(!checkPrime(ld)) {
					 return false;
				 }
				 num=num/10;
			 }
			 return true;
		 }
		 else {
			 return false;
		 }
	 }
	 public void NthMegaPrime(int n) {
		   int count=0;
		   for(int i=1; ;i++) {
			   int num=i;
			   if(checkMegaPrime(num)) {
				   count++;
			   }
			   if(count==n) {
				   System.out.println("the"+n+"th mega prime of number is"+num);
				   break;
			   }
		   }
	 }
	 public void nextMegaPrime(int num) {
		   for(int i=num+1; ;i++) {
			   int next=i;
			   if(checkMegaPrime(next)) {
				   System.out.println("the next mega prime for"+num+"value is:"+next);
				   break;
			   }
		   }
	 }
}
