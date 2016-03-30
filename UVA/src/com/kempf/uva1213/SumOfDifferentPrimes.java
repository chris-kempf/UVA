package com.kempf.uva1213;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;

public class SumOfDifferentPrimes {
	public static void main( final String[] args ) throws Exception {
		final Q1213 myClassInstance = new Q1213();
		myClassInstance.process( System.in, System.out );
	}

	static class Q1213 {
		static int MAX_NUMBER = 1121;
		static int SUBSET_SIZE = 15;
		static int PRIME_SIZE = 187;
		static Integer[] PRIME_NUMBERS = { 2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97, 101, 103,
				107, 109, 113, 127, 131, 137, 139, 149, 151, 157, 163, 167, 173, 179, 181, 191, 193, 197, 199, 211, 223, 227, 229, 233, 239, 241, 251,
				257, 263, 269, 271, 277, 281, 283, 293, 307, 311, 313, 317, 331, 337, 347, 349, 353, 359, 367, 373, 379, 383, 389, 397, 401, 409, 419,
				421, 431, 433, 439, 443, 449, 457, 461, 463, 467, 479, 487, 491, 499, 503, 509, 521, 523, 541, 547, 557, 563, 569, 571, 577, 587, 593,
				599, 601, 607, 613, 617, 619, 631, 641, 643, 647, 653, 659, 661, 673, 677, 683, 691, 701, 709, 719, 727, 733, 739, 743, 751, 757, 761,
				769, 773, 787, 797, 809, 811, 821, 823, 827, 829, 839, 853, 857, 859, 863, 877, 881, 883, 887, 907, 911, 919, 929, 937, 941, 947, 953,
				967, 971, 977, 983, 991, 997, 1009, 1013, 1019, 1021, 1031, 1033, 1039, 1049, 1051, 1061, 1063, 1069, 1087, 1091, 1093, 1097, 1103,
				1109, 1117 };

		static int NUM_WAYS[][] = new int[ MAX_NUMBER + 1 ][ SUBSET_SIZE + 1 ];

		public Q1213() {
			populateNumWays();
		}

		public void process( final InputStream is, final PrintStream ps ) throws IOException {
			final BufferedReader reader = new BufferedReader( new InputStreamReader( is ) );
			String line;
			while ( ( line = reader.readLine() ) != null ) {
				String result = processLine( line );
				if ( result == "-1" ) {
					break;
				}
				ps.println( result );
			}
		}

		public static void populateNumWays() {
			NUM_WAYS[0][0] = 1;

			for ( int num = 0; num < PRIME_SIZE; num++ ) {
				for ( int i = MAX_NUMBER; i >= PRIME_NUMBERS[num]; i-- ) {
					for ( int j = 1; j < SUBSET_SIZE; j++ ) {
						NUM_WAYS[i][j] += NUM_WAYS[i - PRIME_NUMBERS[num]][j - 1];
					}
				}
			}
		}

		public String processLine( final String line ) {
			int number = 0, steps = 0;
			final String[] numbers = line.trim().split( "\\s+" );
			try {
				number = Integer.parseInt( numbers[0] );
			} catch ( final NumberFormatException e ) {}
			try {
				steps = Integer.parseInt( numbers[1] );
			} catch ( final NumberFormatException e ) {}
			if ( number == 0 && steps == 0 )
				return "-1";
			final int result = findNumberOfWays( number, steps );
			return String.valueOf( result );
		}

		public static int findNumberOfWays( int number, int steps ) {
			return NUM_WAYS[number][steps];
		}
	}
}