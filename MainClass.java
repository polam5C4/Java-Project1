package com.userLayer;
import java.util.Scanner;

import com.bussinessLayer.Advance;
import com.bussinessLayer.Digits;
import com.bussinessLayer.Exponential;
import com.bussinessLayer.Factorial;
import com.bussinessLayer.Factors;
import com.bussinessLayer.PrimeTwistedMega;
public class MainClass {
   public static void main(String[]args) {
	   Scanner sc=new Scanner(System.in);
	   boolean cond=true;
	   while(cond) {
		  System.out.println("Select the operation....");
		   System.out.println("1.Factorial");
		   System.out.println("2.Factors");
		   System.out.println("3.Prime");
		   System.out.println("4.Digits");
		   System.out.println("5.Exponential");
		   System.out.println("6.Advance");
		   System.out.println("7.Exit");
		   System.out.println("Enter the option");
		   int option=sc.nextInt();
		   switch(option) {
		       case 1:{
		    	    boolean choiceCond=true;
		    	    Factorial fact=new Factorial();
		    	    while(choiceCond) {
		    	    	 System.out.println("Select the operation....");
				    	   System.out.println("1.find the factorial");
				    	   System.out.println("2.Sum of the factorial of each digit");
				    	   System.out.println("3.Sum of the factorial of even digit");
				    	   System.out.println("4.Sum of the factorial of prime digit");
				    	   System.out.println("5.back to Main menu");
				    	   System.out.println("Enter the choice..");
				    	   int choice=sc.nextInt();
				    	   if(choice==1) {
				    		   System.out.println("enter the number...");
				    		   int num=sc.nextInt();
				    		   int factorial=fact.findFactorial(num);
				    		   System.out.println("the factorial of "+num+"is"+factorial);
				    	   }
				    	   else if(choice==2) {
				    		   System.out.println("enter the number...");
				    		   int num=sc.nextInt();
				    		   int sumOfFactorial=fact.sumOfFactorial(num);
				    		   System.out.println("the sum of factorial of each digit of "+num+"is"+sumOfFactorial);
				    	   }
				    	   else if(choice==3) {
				    		   System.out.println("enter the number...");
				    		   int num=sc.nextInt();
				    		   int sumOfFactorialOfEvenDigits=fact.sumOfFactorialEvenDigits(num);
				    	       if(sumOfFactorialOfEvenDigits==0) {
				    	    	   System.out.println("no even digits present in the given number:"+num);
				    	       }
				    	       else {
				    	    	   System.out.println("the sum of factorial of even digits of "+num+"is"+sumOfFactorialOfEvenDigits);
				    	       }
				    	   }
				    	   else if(choice==4) {
				    		   System.out.println("enter the number...");
				    		   int num=sc.nextInt();
				    		   int sumOfFactorialOfPrimeDigits=fact.sumOfFactorialPrimeDigits(num);
				    	       if(sumOfFactorialOfPrimeDigits==0) {
				    	    	   System.out.println("no Prime digits present in the given number:"+num);
				    	       }
				    	       else {
				    	    	   System.out.println("the sum of factorial of Prime digits of"+num+"is"+sumOfFactorialOfPrimeDigits);
				    	       }
				    	   }
				    	   else if(choice==5) {
				    		   choiceCond=false;
				    	   }
				    	   else {
				    		   System.out.println("Invalid choice..");
				    	   }
		    	    }
		       }
		    	   break;
		       case 2:{
		    	   boolean choiceCond=true;
		    	    Factors factors=new Factors();
		    	    while(choiceCond) {
		    	    	 System.out.println("Select the operation....");
				    	   System.out.println("1.find the factors");
				    	   System.out.println("2.Sum of the factors");
				    	   System.out.println("3.product of the factors");
				    	   System.out.println("4.factors of each digit");
				    	   System.out.println("5.back to Main menu");
				    	   System.out.println("Enter the choice..");
				    	   int choice=sc.nextInt();
				    	   if(choice==1) {
				    		   System.out.println("enter the number...");
				    		   int num=sc.nextInt();
				    		   factors.printFactors(num);
				    		
				    	   }
				    	   else if(choice==2) {
				    		   System.out.println("enter the number...");
				    		   int num=sc.nextInt();
				    		   int SumOfFactors=factors.sumOfFactors(num);
				    		   System.out.println("\n");
				    		   System.out.println("the sum of factors of "+num+"is"+SumOfFactors);
				    	   }
				    	   else if(choice==3) {
				    		   System.out.println("enter the number...");
				    		   int num=sc.nextInt();
				    		   int ProductOfFactors=factors.productOfFactors(num);
				    		   System.out.println("\n");
				    	       System.out.println("the product of factors of "+num+"is"+ProductOfFactors);
				    	       
				    	   }
				    	   else if(choice==4) {
				    		   System.out.println("enter the number...");
				    		   int num=sc.nextInt();
				    		   factors.factorsOfEachDigit(num);
				    	       
				    	   }
				    	   else if(choice==5) {
				    		   choiceCond=false;
				    	   }
				    	   else {
				    		   System.out.println("Invalid choice..");
				    	   }
		    	    }
		       }break;
		       case 3:{
		    	   boolean choiceCond=true;
		    	   PrimeTwistedMega prime=new PrimeTwistedMega();
		    	    while(choiceCond) {
		    	    	 System.out.println("Select the operation....");
				    	   System.out.println("1.prime number");
				    	   System.out.println("2.twisted prime");
				    	   System.out.println("3.mega prime");
				    	   System.out.println("4.back to Main menu");
				    	   System.out.println("Enter the choice..");
				    	   int choice=sc.nextInt();
				    	   switch(choice) {
				    	   case 1:{
				    		   boolean subPrime = true;
				                while (subPrime) {
				                    //System.out.println("----- Prime Submenu -----");
				                    System.out.println("1. Check Prime");
				                    System.out.println("2. Nth Prime");
				                    System.out.println("3. Next Prime");
				                    System.out.println("4. Back to Prime Menu");
				                    System.out.print("Choose the way: ");
				                    int choose = sc.nextInt();

				                    switch (choose) {
				                        case 1:{
				                            System.out.print("Enter a number: ");
				                            int num = sc.nextInt();
				                            if (prime.checkPrime(num))
				                                System.out.println(num + " is a prime number");
				                            else
				                                System.out.println(num + " is not a prime number");
				                            break;
				                        }
				                        case 2:{
				                            System.out.print("Enter Nth value: ");
				                            int n = sc.nextInt();
				                            prime.NthPrime(n);
				                            break;
				                        }
				                        case 3:{
				                            System.out.print("Enter a number: ");
				                            int num1 = sc.nextInt();
				                            prime.nextPrime(num1);
				                            break;
				                        }
				                        case 4:{
				                            subPrime = false;
				                            break;
				                        }
				                        default:
				                            System.out.println("Invalid choice!");
				                    }
				                }
				    	   }
				    	   break;
				    	   case 2:{
				    		   boolean subTwisted = true;
				                while (subTwisted) {
				                    //System.out.println("----- Twisted Prime Submenu -----");
				                    System.out.println("1. Check Twisted Prime");
				                    System.out.println("2. Nth Twisted Prime");
				                    System.out.println("3. Next Twisted Prime");
				                    System.out.println("4. Back to Prime Menu");
				                    System.out.print("Choose the way: ");
				                    int choose = sc.nextInt();

				                    switch (choose) {
				                        case 1:{
				                            System.out.print("Enter a number: ");
				                            int num = sc.nextInt();
				                            if (prime.checkTwistedPrime(num))
				                                System.out.println(num + " is a twisted prime number");
				                            else
				                                System.out.println(num + " is not a twisted prime number");
				                            break;
				                        }
				                        case 2:{
				                            System.out.print("Enter Nth value: ");
				                            int n = sc.nextInt();
				                            prime.NthTwistedPrime(n);
				                            break;
				                        }
				                        case 3:{
				                            System.out.print("Enter a number: ");
				                            int num1 = sc.nextInt();
				                            prime.nextTwistedPrime(num1);
				                            break;
				                        }
				                        case 4:{
				                            subTwisted = false;
				                            break;
				                        }
				                        default:
				                            System.out.println("Invalid choice!");
				                    }
				                }
				    	   }
				    	   break;
				    	   case 3:{
				    		   boolean subMega = true;
				                while (subMega) {
				                    //System.out.println("----- Mega Prime Submenu -----");
				                    System.out.println("1. Check Mega Prime");
				                    System.out.println("2. Nth Mega Prime");
				                    System.out.println("3. Next Mega Prime");
				                    System.out.println("4. Back to Prime Menu");
				                    System.out.print("Choose the way: ");
				                    int choose = sc.nextInt();

				                    switch (choose) {
				                        case 1:{
				                            System.out.print("Enter a number: ");
				                            int num3 = sc.nextInt();
				                            if (prime.checkMegaPrime(num3))
				                                System.out.println(num3 + " is a mega prime number");
				                            else
				                                System.out.println(num3 + " is not a mega prime number");
				                            break;
				                        }
				                        case 2:{
				                            System.out.print("Enter N: ");
				                            int n3 = sc.nextInt();
				                            prime.NthMegaPrime(n3);
				                            break;
				                        }
				                        case 3:{
				                            System.out.print("Enter a number: ");
				                            int np3 = sc.nextInt();
				                            prime.nextMegaPrime(np3);
				                            break;
				                            }
				                        case 4:{
				                            subMega = false;
				                            break;
				                        }
				                        default:
				                            System.out.println("Invalid choice!");
				                      }
				                   }
		                    }break;
				    	   case 4: {
				    		    choiceCond = false;  // Exit main Prime menu
				    		    System.out.println("Returning to Main Menu...");
				    		} break;
				    	  }
		    	    }
		       }break;
				    	
		            case 4:{
		    	      boolean choiceCond=true;
		    	      Digits digit=new Digits();
		    	      while(choiceCond) {
		    	    	 System.out.println("Select the operation....");
				    	   System.out.println("1.sum of digits");
				    	   System.out.println("2.product of digits");
				    	   System.out.println("3.sum of even digits");
				    	   System.out.println("4.sum of extreme and sum of mean digits");
				    	   System.out.println("5.sum of first half and second half digits");
				    	   System.out.println("6.back to Main menu");
				    	   System.out.println("Enter the choice..");
				    	   int choice=sc.nextInt();
				    	   if(choice==1) {
				    		   System.out.println("enter the number...");
				    		   int num=sc.nextInt();
				    		   digit.sumOfDigits(num);
				    	   }
				    	   else if(choice==2) {
				    		   System.out.println("enter the number...");
				    		   int num=sc.nextInt();
				    		   digit.productOfDigits(num);
				    	   }
				    	   else if(choice==3) {
				    		   System.out.println("enter the number...");
				    		   int num=sc.nextInt();
				    		   digit.sumOfEvenDigits(num);
				    	   }
				    	   else if(choice==4) {
				    		   System.out.println("enter the number...");
				    		   int num=sc.nextInt();
				    		   digit.sumOfExtremeAndMean(num);
				    	   }
				    	   else if(choice==5) {
				    		   System.out.println("enter the number...");
				    		   int num=sc.nextInt();
				    		   digit.sumOfFirstHalfSecondHalf(num);
				    	   }
				    	   else if(choice==6) {
				    		   choiceCond=false;
				    	   }
				    	   else {
				    		   System.out.println("Invalid choice..");
				    	   }
		    	    }
		       }break;
		       case 5:{
		    	   boolean choiceCond=true;
		    	    Exponential expo=new Exponential();
		    	    while(choiceCond) {
		    	    	 System.out.println("Select the operation....");
				    	   System.out.println("1.Exponential of each digit to count of digits");
				    	   System.out.println("2.sum of Exponential of each digit to count of digits");
				    	   System.out.println("3.sum of Exponential of even digit to count of digits");
				    	   System.out.println("4.sum of Exponential of odd digit to count of even digits");
				    	   System.out.println("5.back to Main menu");
				    	   System.out.println("Enter the choice..");
				    	   int choice=sc.nextInt();
				    	   if(choice==1) {
				    		   System.out.println("enter the number...");
				    		   int num=sc.nextInt();
				    		   expo.ExponentialDigits(num);
				    		  
				    	   }
				    	   else if(choice==2) {
				    		   System.out.println("enter the number...");
				    		   int num=sc.nextInt();
				    		   expo.sumOfExponentialOfEachDigit(num);
				    		   
				    	   }
				    	   else if(choice==3) {
				    		   System.out.println("enter the number...");
				    		   int num=sc.nextInt();
				    		   expo.sumOfExponentialOfEvenDigit(num);
				    	      
				    	   }
				    	   else if(choice==4) {
				    		   System.out.println("enter the number...");
				    		   int num=sc.nextInt();
				    		   expo.sumOfExponentialOfOddDigit(num);
				    	       
				    	   }
				    	   else if(choice==5) {
				    		   choiceCond=false;
				    	   }
				    	   else {
				    		   System.out.println("Invalid choice..");
				    	   }
		    	    }
		       }break;
		       case 6:{
		    	   boolean choiceCond=true;
		    	    Advance advance=new Advance();
		    	   while(choiceCond) {
		    	    	 System.out.println("Select the operation....");
				    	   System.out.println("1.palindrome");
				    	   System.out.println("2.spy");
				    	   System.out.println("3.ArmStrong");
				    	   System.out.println("4.Tech number");
				    	   System.out.println("5.Happy number");
				    	   System.out.println("6.Magic number");
				    	   System.out.println("7.HCF and LCM of two numbers");
				    	   System.out.println("8.Conversions");
				    	   System.out.println("9.Series terms");
				    	   System.out.println("10.back to Main menu");
				    	   System.out.println("Enter the choice..");
				    	   int choice=sc.nextInt();
				    	   switch(choice) {
				    	   case 1:{
				    		   		boolean palindrom = true;
				    		   		while(palindrom)
				    		   		{
				    		   			   System.out.println("1.check Palindrome");
							    		   System.out.println("2.Nth Palindrome");
							    		   System.out.println("3.back to Advance Menu");
							    		   System.out.println("choose the way");
							    		   int choose=sc.nextInt();
							    		   if(choose==1) {
							    			   System.out.println("enter the number");
							    			   int num=sc.nextInt();
							    			   if(advance.checkPalindrome(num)) {
							    				   System.out.println(num+"is a palindrome number");
							    			   }
							    			   else {
							    				   System.out.println(num+"is a not palindrome number");
							    			   }
							    		   }
							    		   else if(choose==2) {
							    			   System.out.println("enter the nth value");
							    			   int n=sc.nextInt();
							    			   advance.NthPalindrome(n);
							    		   }
							    		   
							    		   else if(choose==3) {
							    			   palindrom=false;
								    	   }
								    	   else {
								    		   System.out.println("Invalid choice..");
								    	   } 
				    		   		}
				    	   }
				    	   break;
				    	   
				    	   
				    	   case 2:{
				    		   boolean spy = true;
			    		   		while(spy)
			    		   		{
			    		   			   System.out.println("1.check SpyNumber");
						    		  
						    		   System.out.println("2.back to Advance Menu");
						    		   System.out.println("choose the way");
						    		   int choose=sc.nextInt();
						    		   if(choose==1) {
						    			   System.out.println("enter the number");
						    			   int num=sc.nextInt();
						    			   advance.checkSpyNumber(num);
						    				
						    		   }
						    		  
						    		   
						    		   else if(choose==2) {
						    			   spy=false;
							    	   }
							    	   else {
							    		   System.out.println("Invalid choice..");
							    	   } 
			    		   		}
				    	   }break;
				    	   case 3:{
				    		   boolean armstrong = true;
			    		   		while(armstrong)
			    		   		{
			    		   			   System.out.println("1.check ArmStrong");
						    		   System.out.println("2.Nth ArmStrong");
						    		   System.out.println("3.back to Advance Menu");
						    		   System.out.println("choose the way");
						    		   int choose=sc.nextInt();
						    		   if(choose==1) {
						    			   System.out.println("enter the number");
						    			   int num=sc.nextInt();
						    			   if(advance.checkArmStrong(num)) {
						    				   System.out.println(num+"is a armstrong number");
						    			   }
						    			   else {
						    				   System.out.println(num+"is a not armstrong number");
						    			   }
						    		   }
						    		   else if(choose==2) {
						    			   System.out.println("enter the nth value");
						    			   int n=sc.nextInt();
						    			   advance.NthArmStrong(n);
						    		   }
						    		   
						    		   else if(choose==3) {
						    			   armstrong=false;
							    	   }
							    	   else {
							    		   System.out.println("Invalid choice..");
							    	   } 
			    		   		}
				    	   }break;
				    	   case 4:{
				    		   boolean technumber = true;
			    		   		while(technumber)
			    		   		{
			    		   			   System.out.println("1.check tech number");
						    		   
						    		   System.out.println("2.back to Advance Menu");
						    		   System.out.println("choose the way");
						    		   int choose=sc.nextInt();
						    		   if(choose==1) {
						    			   System.out.println("enter the number");
						    			   int num=sc.nextInt();
						    			   advance.checkTechNumber(num);
						    			
						    		   }
						    		 
						    		   else if(choose==2) {
						    			   technumber=false;
							    	   }
							    	   else {
							    		   System.out.println("Invalid choice..");
							    	   } 
			    		   		}
				    	   }break;
				    	   case 5:{
				    		   boolean happy = true;
			    		   		while(happy)
			    		   		{
			    		   			   System.out.println("1.check Happy number");
						    		   System.out.println("2.Nth Happy nUmber");
						    		   System.out.println("3.back to Advance Menu");
						    		   System.out.println("choose the way");
						    		   int choose=sc.nextInt();
						    		   if(choose==1) {
						    			   System.out.println("enter the number");
						    			   int num=sc.nextInt();
						    			   if(advance.checkHappy(num)) {
						    				   System.out.println(num+"is a Happy number");
						    			   }
						    			   else {
						    				   System.out.println(num+"is a not Happy number");
						    			   }
						    		   }
						    		   else if(choose==2) {
						    			   System.out.println("enter the nth value");
						    			   int n=sc.nextInt();
						    			   advance.NthHappy(n);
						    		   }
						    		   
						    		   else if(choose==3) {
						    			   happy=false;
							    	   }
							    	   else {
							    		   System.out.println("Invalid choice..");
							    	   } 
			    		   		}
				    	   }break;
				    	   case 6:{
				    		   boolean Magic = true;
			    		   		while(Magic)
			    		   		{
			    		   			   System.out.println("1.check Magic Number");
						    		   System.out.println("2.Nth Magic Number");
						    		   System.out.println("3.back to Advance Menu");
						    		   System.out.println("choose the way");
						    		   int choose=sc.nextInt();
						    		   if(choose==1) {
						    			   System.out.println("enter the number");
						    			   int num=sc.nextInt();
						    			   if(advance.checkMagic(num)) {
						    				   System.out.println(num+"is a magic number");
						    			   }
						    			   else {
						    				   System.out.println(num+"is a not magic number");
						    			   }
						    		   }
						    		   else if(choose==2) {
						    			   System.out.println("enter the nth value");
						    			   int n=sc.nextInt();
						    			   advance.NthMagic(n);
						    		   }
						    		   
						    		   else if(choose==3) {
						    			   Magic=false;
							    	   }
							    	   else {
							    		   System.out.println("Invalid choice..");
							    	   } 
			    		   		}
				    	   }break;
				    	   case 7:{
				    		   boolean HCFLCM=true;
				    		   while(HCFLCM) {
				    			   System.out.println("1.HCF");
					    		   System.out.println("2.LCM");
					    		   System.out.println("3.back to Advance Menu");
					    		   System.out.println("choose the way");
					    		   int choose=sc.nextInt();
					    		   if(choose==1) {
					    			   System.out.println("enter the number");
					    			   int n1=sc.nextInt();
					    			   System.out.println("enter the number");
					    			   int n2=sc.nextInt();
					    			   advance.checkHCF(n1,n2);
					    				
					    		   }
					    		   else if(choose==2) {
					    			   System.out.println("enter the number");
					    			   int n1=sc.nextInt();
					    			   System.out.println("enter the number");
					    			   int n2=sc.nextInt();
					    			   advance.checkLCM(n1,n2);
					    		   }
					    		   
					    		   else if(choose==3) {
						    		   HCFLCM=false;
						    	   }
						    	   else {
						    		   System.out.println("Invalid choice..");
						    	   } 
				    		   }
				    	   }break;
				    	   case 8:{
				    		  boolean conversion=true;
				    		  while(conversion) {
				    			  System.out.println("1.Decimal to Binary");
					    		   System.out.println("2.Binary to Decimal");
					    		   System.out.println("3.back to Advance Menu");
					    		   System.out.println("choose the way");
					    		   int choose=sc.nextInt();
					    		   if(choose==1) {
					    			   System.out.println("enter the number");
					    			   int num=sc.nextInt();
					    			   advance.decimalToBinary(num);
					    				
					    		   }
					    		   else if(choose==2) {
					    			   System.out.println("enter the binary number");
					    			   int binary=sc.nextInt();
					    			   advance.binaryToDecimal(binary);
					    		   }
					    		   
					    		   else if(choose==3) {
						    		   conversion=false;
						    	   }
						    	   else {
						    		   System.out.println("Invalid choice..");
						    	   } 
				    		  }
				    	   }break;
				    	   case 9:{
				    		   boolean seriesMenu=true;
				    		   while(seriesMenu) {
				    			   System.out.println("select the operation");
					    		   System.out.println("1.Fibonacci Series");
					    		   System.out.println("2.Perfect Squares");
					    		   System.out.println("3.back to Advance menu");
					    		   System.out.println("enter the select option");
					    		   int selectoption=sc.nextInt();
					    		   switch(selectoption) {
					    		      case 1:{
					    		    	  boolean fibbo=true;
					    		    	   while(fibbo) {
					    		    		   System.out.println("1.first N Terms");
								    		   System.out.println("2.Nth Fibonacci");
								    		   System.out.println("3.back to series menu");
								    		   System.out.println("choose the number");
								    		   int choose=sc.nextInt();
								    		   if(choose==1) {
								    			   System.out.println("enter the number");
								    			   int num=sc.nextInt();
								    			   advance.firstNTerms(num);
								    				
								    		   }
								    		   else if(choose==2) {
								    			   System.out.println("enter the nth value");
								    			   int n=sc.nextInt();
								    			   advance.NthFibonacci(n);
								    		   }
								    		   else if(choose==3) {
									    		   fibbo=false;
									    	   }
									    	   else {
									    		   System.out.println("Invalid choice..");
									    	   } 
					    		    	   }
					    		      }break;
					    		      case 2:{
					    		    	   boolean perfect=true;
					    		    	   while(perfect) {
					    		    		   System.out.println("1.first N perfect squares");
								    		   System.out.println("2.Nth perfect square");
								    		   System.out.println("3.back to series menu");
								    		   System.out.println("choose the number");
								    		   int choose=sc.nextInt();
								    		   if(choose==1) {
								    			   System.out.println("enter the number");
								    			   int num=sc.nextInt();
								    			   advance.firstNPerfectSquares(num);
								    				
								    		   }
								    		   else if(choose==2) {
								    			   System.out.println("enter the nth value");
								    			   int n=sc.nextInt();
								    			   advance.NthPerfectSquare(n);
								    		   }
								    		   else if(choose==3) {
									    		   perfect=false;
									    	   }
									    	   else {
									    		   System.out.println("Invalid choice..");
									    	   } 
					    		    	   }
					    		      }break;
					    		      case 3:{
					    		    	  seriesMenu=false;
					    		    	  System.out.println("return to Advance menu");
					    		      }break;
					    		     /* default:
					    		    	  System.out.println("Invalid choice in Series menu..");
					    		    	  */
					    		   }
				    		   }
				    	   }break;
				
				    	   case 10: {   // ✅ Exit to main menu
				                choiceCond = false;
				                System.out.println("Returning to main Menu...");
				            } break;

				           /* default: {   // ✅ Catch invalid inputs like 11, -1
				                System.out.println("Invalid choice, please try again.");
				            }*/
				    	 }
		    	       
		    	    }
		    	   
		       }break;
		       case 7:{cond=false;
		               System.out.println("thank you 😃😃😃😃");
		             }
		             break;
		     
	           }
	       }
	   sc.close();
	  }
}  

