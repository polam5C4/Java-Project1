package com.bussinessLayer;

public class Exponential {
	 public int countDigits(int num) {
		  int count=0;
		  while(num>0) {
			  num=num/10;
			  count++;
		  }
		  return count;
	  }
	 public int countEvenDigits(int num) {
		  int count=0;
		  while(num>0) {
			  int ld=num%10;
			  if(ld%2==0) {
				  count++;
			  }
			  num=num/10;
			 
		  }
		  return count;
	  }
	 public void ExponentialDigits(int num) {
		 int power=countDigits(num);
		 while(num>0) {
			 int ld=num%10;
			 int expo=1;
			 for(int i=1;i<=power;i++) {
				 expo=expo*ld;
			 }
            System.out.println(ld+"to the power of"+power+" "+expo);
            num=num/10;
		 }
	 }
	 public void sumOfExponentialOfEachDigit(int num) {
		 int power=countDigits(num);
		 int sum=0;
		 while(num>0) {
			 int ld=num%10;
			 int expo=1;
			 for(int i=1;i<=power;i++) {
				 expo=expo*ld;
			 }
			sum=sum+expo;
            num=num/10;
		 }
		 System.out.println("the sum of exponential of each digit to count of digits "+sum);
	 }
	 //3.sum of Exponential of even digit to count of digits
	 public void sumOfExponentialOfEvenDigit(int num) {
		 int power=countDigits(num);
		 int sum=0;
		 while(num>0) {
			 int ld=num%10;
			 if(ld%2==0) {
				 int expo=1;
				 for(int i=1;i<=power;i++) {
					 expo=expo*ld;
				 }
				 sum=sum+expo;
			 }
            num=num/10;
		 }
		 System.out.println("the sum of exponential of even digit to count of digits "+sum);
	 }
	 //4.sum of Exponential of odd digit to count of even digits
	 public void sumOfExponentialOfOddDigit(int num) {
		 int power=countEvenDigits(num);
		 int sum=0;
		 while(num>0) {
			 int ld=num%10;
			 if(ld%2!=0) {
				 int expo=1;
				 for(int i=1;i<=power;i++) {
					 expo=expo*ld;
				 }
				 sum=sum+expo;
			 }
            num=num/10;
		 }
		 System.out.println("the sum of exponential of odd digit to count of even digits "+sum);
	 }
}
