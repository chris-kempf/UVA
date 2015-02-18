package com.kempf.uva188;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		Set<String> words = new HashSet<String>();

		while ( ( input = Main.readln() ) != null ) {
			System.out.println( input.trim() );
			words.clear();
			data = new StringTokenizer( input );

			while ( data.hasMoreTokens() ) {
				words.add( data.nextToken() );
			}

			processWordList( new ArrayList<String>( words ) );
		}
	}

	private void processWordList( List<String> words ) {
		int n = words.size();
		long[] c = getNumericReps( words );
		long[] bucketResults = new long[ words.size() ];
		long C = c[0];
		for ( int i = 1; i < c.length; ++i ) {
			if ( c[i] < C ) {
				C = c[i];
			}
		}

		boolean done = false;

		while ( !done ) {
			calcBuckets( C, c, n, bucketResults );
			long nextC = C;

			for ( int i = 0; i < n; ++i ) {
				for ( int j = i + 1; j < n; ++j ) {
					if ( bucketResults[i] == bucketResults[j] ) {
						long tempC = Math.min( ( C / c[i] + 1 ) * c[i], ( C / c[j] + 1 ) * c[j] );

						if ( tempC > nextC ) {
							nextC = tempC;
						}
					}
				}
			}

			if ( nextC == C ) {
				System.out.println( C );
				System.out.println();
				done = true;
			} else {
				C = nextC;
			}
		}
	}

	public void calcBuckets( long C, long[] numerics, int n, long[] bucketResults ) {
		for ( int i = 0; i < n; ++i ) {
			bucketResults[i] = ( C / numerics[i] ) % n;
		}
	}

	private long[] getNumericReps( List<String> words ) {
		long[] numericReps = new long[ words.size() ];
		int idx = 0;

		for ( String word : words ) {
			numericReps[idx++] = getNumericRep( word );
		}

		return numericReps;
	}

	private long getNumericRep( String word ) {
		long result = 0;
		long tmp = 1;

		for ( int i = word.length() - 1; i >= 0; i-- ) {
			result += ( word.charAt( i ) - 'a' + 1 ) * tmp;
			tmp *= 32;
		}

		return result;

	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		Main myWork = new Main();

		try {
			myWork.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
