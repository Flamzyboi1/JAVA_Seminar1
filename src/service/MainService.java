package service;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Random;

public class MainService {
	//final- constant variable
	private static final double GRAVITY = -9.81;
	public static void main(String[] args) {
		try {
			double resultFromFunc1 = positionCalc (3, 0, 100);
			System.out.println(resultFromFunc1);
			
		}
		catch (Exception e) {
			System.out.println (e.getMessage());
		}
			
			try {
				double resultFromFunc2 = factorialForLoop(4);
				System.out.println(resultFromFunc2);
			}
			catch (Exception e) {
				System.out.println (e.getMessage());
			}
			try {
				double[] resultFromFunc3 = generateArray(6, 0.99, 9.99);
				System.out.println(Arrays.toString(resultFromFunc3));
				double resultFromFunc4 = calculateAvgValue(resultFromFunc3);
				System.out.println("Avg:"+ resultFromFunc4);
				double resultFromFunc5 = getMin(resultFromFunc3) ;
				System.out.println("Min Value: " + resultFromFunc5);
				
			}
			catch (Exception e) {
				System.out.println (e.getMessage());
			}
		
			
		
	}
	public static double positionCalc(double initialVelocity, double
			initialPosition, double fallingTime) throws Exception{
		if(initialVelocity > 0 && initialPosition >= 0&& fallingTime >0) {
			double result = 0.5 * GRAVITY * Math.pow(fallingTime, 2) +  initialVelocity * fallingTime + initialPosition;
			return result;
		}
		else
		{
			//simple style to inform user about wrong parameters
			/*System.out.println("Input params are not correct");
			return 0;
			*/
			//better style - to use Exception
			Exception myExc = new Exception ("Input params are not correct");
			throw myExc;
		}
	}
	public static int factorialForLoop(int N) throws Exception {
		if(N >= 0) {
			
		int result = 1;
		for(int i = 2; i <= N; i++) {
			result *= i;
		}
	
		return result;
	}
	else 
	{
		Exception  myExc = new  Exception("It is not possible to calculate a factorial because N < 0");
		throw myExc;
	}
	
	}
	public static double[] generateArray(int N, double lower, double upper) throws Exception {
		if (N > 0 && lower <= upper) {
			Random myRandom = new Random();
			double[] result = new double[N];
			for(int i = 0; i < N; i++) {
				result[i] = myRandom.nextDouble(lower, upper);
			}
			return result;
		
		}
		else 
		{
			Exception  myExc = new  Exception("It is not possible to generate array because N < 0");
			throw myExc;
		}
	}
	public static double calculateAvgValue(double[]array) throws Exception{
		if(array.length != 0) {
			
		double sum = 0;
		for(int i = 0; i <array.length; i++) {
			sum += array[i];
		}
			double result = sum / array.length;
			return result;
		}
		else 
		{
			Exception  myExc = new  Exception("It is not possible to calculate avaerage value if array is empty ");
			throw myExc;
		}
		
	}
	public static double getMin(double[] array) throws Exception {
		if(array.length != 0) {
			double minValue = array[0];
			for(int i = 1; i <array.length; i++) {
				if(array[i] <minValue) {
					minValue = array[i];
				}
			}
			return minValue;
			
		}
		else 
		{
			Exception  myExc = new  Exception("It is not possible to find min value if array is empty ");
			throw myExc;
		}
	}
	
}
