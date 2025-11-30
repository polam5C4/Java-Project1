package com.bussinessLayer;

public class MegaPrime {
	 public boolean checkPrime(int num) {
		   int count=0;
		   for(int i=1;i<=num;i++) {
			   if(num%i==0) {
				   count++;
			   }
		   }
		   return (count==2) ;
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
	 public void nextTMegaPrime(int num) {
		   for(int i=num+1; ;i++) {
			   int next=i;
			   if(checkMegaPrime(next)) {
				   System.out.println("the next mega prime for"+num+"value is:"+next);
				   break;
			   }
		   }
	 }
}
