package com.kempf.uva10611;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		int N = reader.nextInt();
		int[] nums = new int[ N ];
		for ( int i = 0; i < N; ++i ) {
			nums[i] = reader.nextInt();
		}

		StringBuilder buffer = new StringBuilder( 10000 );
		int qs = reader.nextInt();
		for ( int i = 0; i < qs; ++i ) {
			int h = reader.nextInt();
			int loc = Arrays.binarySearch( nums, h );

			int tallerIdx = loc + 1;
			if ( loc < 0 ) {
				tallerIdx = -( loc + 1 );
			}

			while ( tallerIdx < N && nums[tallerIdx] == h ) {
				++tallerIdx;
			}

			int shorterIdx = loc - 1;
			if ( loc < 0 ) {
				shorterIdx = -( loc + 1 ) - 1;
			}
			while ( shorterIdx >= 0 && nums[shorterIdx] == h ) {
				--shorterIdx;
			}

			if ( shorterIdx < 0 ) {
				buffer.append( "X " );
			} else {
				buffer.append( nums[shorterIdx] ).append( ' ' );
			}

			if ( tallerIdx >= N ) {
				buffer.append( "X\n" );
			} else {
				buffer.append( nums[tallerIdx] ).append( '\n' );
			}

		}

		System.out.print( buffer );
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
