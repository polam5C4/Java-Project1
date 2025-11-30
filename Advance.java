package com.bussinessLayer;

public class Advance {
	public boolean checkPalindrome(int num) {
		int temp = num;
		int reverse = 0;
		while (num > 0) {
			int ld = num % 10;
			reverse = reverse * 10 + ld;
			num = num / 10;
		}
		return reverse == temp;
	}

	public void NthPalindrome(int n) {
		int count = 0;
		for (int i = 1;; i++) {
			int num = i;
			if (checkPalindrome(num)) {
				count++;
			}
			if (count == n) {
				System.out.println("the" + n + "th palindrome number is" + num);
				break;
			}
		}
	}

	/*
	  9.Series terms  ii)perfect squares a)first n perfect squares b)Nth
	 * perfect square
	 */
	public int sumOfDigits(int num) {
		int sum = 0;
		while (num > 0) {
			int ld = num % 10;
			sum = sum + ld;
			num = num / 10;
		}
		return sum;
	}

	public int productOfDigits(int num) {
		int product = 1;
		while (num > 0) {
			int ld = num % 10;
			product = product * ld;
			num = num / 10;
		}
		return product;
	}

	public void checkSpyNumber(int num) {
		int sum = sumOfDigits(num);
		int product = productOfDigits(num);
		if (sum == product) {
			System.out.println(num + " is a spy number");
		} else {
			System.out.println(num + " is a not spy number");
		}
	}

	public int countDigits(int num) {
		int count = 0;
		while (num > 0) {
			num = num / 10;
			count++;
		}
		return count;
	}

	public int Exponential(int base, int power) {
		int expo = 1;
		for (int i = 1; i <= power; i++) {
			expo = expo * base;
		}
		return expo;
	}

	public int sumExponential(int num) {
		int power = countDigits(num);
		int sum = 0;
		while (num > 0) {
			int ld = num % 10;
			int expo = Exponential(ld, power);
			sum = sum + expo;
			num = num / 10;
		}
		return sum;
	}

	public boolean checkArmStrong(int num) {
		int temp = num;
		int sum = sumExponential(num);
		if (sum == temp) {
			return true;
		} else {
			return false;
		}
	}

	public void NthArmStrong(int n) {
		int count = 0;
		for (int i = 1;; i++) {
			int num = i;
			if (checkArmStrong(num)) {
				count++;
			}
			if (count == n) {
				System.out.println("the" + n + "th arm strong number is" + num);
				break;
			}
		}
	}

	public int placeValue(int count) {
		int place = 1;
		for (int i = 1; i <= count / 2; i++) {
			place = place * 10;
		}
		return place;
	}

	public void checkTechNumber(int num) {
		int count = countDigits(num);
		if (count % 2 == 0) {
			int square = num * num;
			int counts = countDigits(square);
			if (counts % 2 == 0) {
				int place = placeValue(counts);
				int firsthalf = square / place;
				int secondhalf = square % place;
				int sum = firsthalf + secondhalf;
				if (sum == num)
					System.out.println(num + "is a tech number ");
				else
					System.out.println(num + "is a not tech number ");
			} else {
				System.out.println(num + "is not tech number");
			}
		} else {
			System.out.println(num + "is not tech number");
		}
	}

	public int squareSum(int num) {
		int sum = 0;
		while (num > 0) {
			int ld = num % 10;
			System.out.println("the lastdigit:" + ld);
			int square = ld * ld;
			System.out.println("square:" + square);
			sum = sum + (square);
			num = num / 10;
		}
		return sum;
	}

	public boolean checkHappy(int num) {
		while (true) {
			num = squareSum(num);
			if (num == 1 || num == 4)
				break;
		}
		return num == 1;
	}

	public void NthHappy(int n) {
		int count = 0;
		for (int i = 1;; i++) {
			int num = i;
			if (checkHappy(num)) {
				count++;
			}
			if (count == n) {
				System.out.println("the" + n + "th happy number is" + num);
				break;
			}
		}
	}

	public boolean checkMagic(int num) {
		int sum = num;
		while (sum > 9) {
			sum = sumOfDigits(sum);
		}
		if (sum == 1) {
			return true;
		} else {
			return false;
		}
	}

	public void NthMagic(int n) {
		int count = 0;
		for (int i = 1;; i++) {
			int num = i;
			if (checkMagic(num)) {
				count++;
			}
			if (count == n) {
				System.out.println("the" + n + "th magic number is" + num);
				break;
			}
		}
	}//ctrl+shift+f
	public void checkHCF(int n1,int n2) {
		int range=0;
		if(n1<=n2) {
			range=n1;
		}
		else {
			range=n2;
		}
		System.out.println(range);
		int hcf=0;
		for(int i=range;i>=1;i--) {
			if(n1%i==0 && n2%i==0) {
				hcf=i;
				break;
			}
		}
		System.out.println("hcf of "+n1+" and "+n2+" is "+hcf);
	}
	public void checkLCM(int n1,int n2) {
		int range=0;
		if(n1<=n2) {
			range=n1;
		}
		else {
			range=n2;
		}
		System.out.println(range);
		int hcf=0;
		for(int i=range;i>=1;i--) {
			if(n1%i==0 && n2%i==0) {
				hcf=i;
				break;
			}
		}
		System.out.println("HCF of "+n1+" and "+n2+" is "+hcf);
		int lcm=(n1*n2)/hcf;
		System.out.println("LCM of "+n1+" and "+n2+" is "+lcm);
	}
	public void decimalToBinary(int num) {
		int temp=num;
		int place=1;
		int binary=0;
		while(num>0) {
			int rem=num%2;
			binary=binary+(rem*place);
			place=place*10;
			num=num/2;
		}
		System.out.println("the binary value of "+temp+" is "+binary);
	}
	public void binaryToDecimal(int binary) {
		int temp=binary;
		int power=0;
		int decimal=0;
		if(binary==0) {
			System.out.println(binary+" is a decimal number");
		}
		else {
			while(binary>0) {
				int ld=binary%10;
				if(ld==1) {
					int expo=1;
					for(int i=1;i<=power;i++) {
						expo=expo*2;
					}
					decimal=decimal+expo;
				}
				power++;
				binary=binary/10;
			}
			System.out.println("the decimal form of "+temp+" = "+decimal);
		}
	}
	public void firstNTerms(int n) {
        int a = 0, b = 1;
        System.out.println("First " + n + " terms in the Fibonacci series:");
        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int c = a + b;
            a = b;
            b = c;
        }
        System.out.println();
    }
	// Method to check if a number is in Fibonacci series
    public boolean checkFibonacci(int num) {
        if (num == 0 || num == 1) {
            return true; // 0 and 1 are part of Fibonacci
        }

        int a = 0, b = 1;
        while (b <= num) {
            if (b == num) {
                return true; // number found in Fibonacci sequence
            }
            int c = a + b;
            a = b;
            b = c;
        }
        return false; // number not in series
    }
   
    public void NthFibonacci(int n) {
        int a = 0, b = 1;

        if (n == 1) {
            System.out.println("The 1st Fibonacci is " + a);
            return;
        }
        if (n == 2) {
            System.out.println("The 2nd Fibonacci is " + b);
            return;
        }

        int c = 0;
        for (int i = 3; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        System.out.println("The " + n + "th Fibonacci is " + b);
    }

    public void firstNPerfectSquares(int n) {
        
        System.out.println("First " + n + " terms in the perfect square series:");
        for (int i = 1; i <= n; i++) {
           int perfectSquare=i*i;
           System.out.print(perfectSquare+" ");
         
        }
        System.out.println();
    }
    public boolean checkPerfectSquare(int num) {
    	if(num<0) {
    		return false;//negative numbers are not perfect squares
    	}
    	for(int i=1;i*i<=num;i++) {
    		if(i*i==num) {
    			return true;//found perfect square
    		}
    	}
    	return false;//not a perfect square
    }
    public void NthPerfectSquare(int n) {
 	   int count=0;
 	   for(int i=1; ;i++) {
 		   int num=i;
 		   if(checkPerfectSquare(num)) {
 			   count++;
 		   }
 		   if(count==n) {
 			   System.out.println("the"+n+"th perfect square is"+num);
 			   break;
 		   }
 	   }
    }
}
