package com.bussinessLayer;

public class Digits {
  public void sumOfDigits(int num) {
	  int sum=0;
	  while(num>0) {
		  int ld=num%10;
		  sum=sum+ld;
		  num=num/10;
	  }
	  System.out.println("the sum of digits:"+sum);
  }
  public void productOfDigits(int num) {
	  int product=1;
	  while(num>0) {
		  int ld=num%10;
		  product=product*ld;
		  num=num/10;
	  }
	  System.out.println("the product of digits:"+product);
  }
  public void sumOfEvenDigits(int num) {
	  int sum=0;
	  while(num>0) {
		  int ld=num%10;
		  if(ld%2==0) {
			  sum=sum+ld;
			 
		  }
		  num=num/10;
	  }
	  System.out.println("the sum of even digits:"+sum);
  }
  public void sumOfExtremeAndMean(int num) {
	  int lastdigit=num%10;
	  num=num/10;
	  int summean=0;
	  while(num>9) {
		  int meandigit=num%10;
		  summean=summean+meandigit;
		  num=num/10;
	  }
	  int sumextreme=num+lastdigit;
	  System.out.println("sum of extreme of number:"+sumextreme);
	  System.out.println("sum of mean of number:"+summean);
  }
  public int countDigits(int num) {
	  int count=0;
	  while(num>0) {
		  num=num/10;
		  count++;
	  }
	  return count;
  }
  public int placeValue(int count) {
	  int place=1;
	  for(int i=1;i<=count/2;i++) {
		  place=place*10;
	  }
	  return place;
  }
  public void sumOfFirstHalfSecondHalf(int num) {
	  int countN=countDigits(num);
	 int place=placeValue(countN);
	 int firsthalf=num/place;
	 int secondhalf=num%place;
	 int sum=firsthalf+secondhalf;
	 System.out.println("the sum of firsthalf and second half of a "+num+" is "+sum);
  }
}
