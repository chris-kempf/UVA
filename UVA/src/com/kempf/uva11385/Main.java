package com.kempf.uva11385;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	private static int[] fibo;

	static {
		fibo = new int[ 45 ];
		fibo[0] = 1;
		fibo[1] = 2;

		for ( int i = 2; i < fibo.length; ++i ) {
			fibo[i] = fibo[i - 1] + fibo[i - 2];
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 128 );

		for ( int i = 0; i < cases; ++i ) {
			int N = reader.nextInt();
			int fibs[] = new int[ N ];
			int maxFib = 0;

			for ( int j = 0; j < N; ++j ) {
				fibs[j] = reader.nextInt();

				if ( fibs[j] > maxFib ) {
					maxFib = fibs[j];
				}
			}

			String cipher = reader.readln();
			char[] decrypted = init( 100, fibs, maxFib );
			int fibIdx = 0;

			for ( int j = 0, len = cipher.length(); j < len && fibIdx < N; ++j ) {
				char next = cipher.charAt( j );

				if ( next >= 'A' && next <= 'Z' ) {
					int idx = Arrays.binarySearch( fibo, fibs[fibIdx++] );
					decrypted[idx] = next;
				}
			}

			buffer.setLength( 0 );
			for ( char c : decrypted ) {
				if ( c != 0 ) {
					buffer.append( c );
				}
			}
			System.out.println( buffer.toString() );
		}
	}

	private char[] init( int len, int[] fibos, int maxFib ) {
		char[] decrypted = new char[ len ];
		Set<Integer> fibsToMax = new HashSet<Integer>();
		for ( int i = 0; i < fibo.length; ++i ) {
			if ( fibo[i] <= maxFib ) {
				fibsToMax.add( fibo[i] );
			}
		}

		for ( int used : fibos ) {
			fibsToMax.remove( used );
		}

		for ( int spaceIdx : fibsToMax ) {
			int idx = Arrays.binarySearch( fibo, spaceIdx );
			decrypted[idx] = ' ';
		}

		return decrypted;
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String readln() throws IOException {
			return reader.readLine();
		}

		public String next() {
			while ( tokenizer == null || !tokenizer.hasMoreTokens() ) {
				try {
					tokenizer = new StringTokenizer( reader.readLine() );
				} catch ( Throwable e ) {
					return null;
				}

			}

			return tokenizer.nextToken();
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
