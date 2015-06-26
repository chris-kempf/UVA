package com.kempf.uva10474;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int caseId = 1;
		StringBuilder buffer = new StringBuilder( 8096 );

		while ( true ) {
			int N = reader.nextInt();
			int qs = reader.nextInt();

			if ( N == 0 && qs == 0 ) {
				break;
			}

			buffer.append( "CASE# " ).append( caseId ).append( ":\n" );
			int[] nums = new int[ N ];
			for ( int i = 0; i < N; ++i ) {
				nums[i] = reader.nextInt();
			}

			Arrays.sort( nums );
			for ( int j = 0; j < qs; ++j ) {
				int targ = reader.nextInt();
				int loc = Arrays.binarySearch( nums, targ );

				if ( loc >= 0 ) {
					while ( loc >= 0 && nums[loc] == targ ) {
						--loc;
					}
					++loc;
					buffer.append( targ ).append( " found at " ).append( loc + 1 ).append( '\n' );
				} else {
					buffer.append( targ ).append( " not found" ).append( '\n' );
				}
			}

			++caseId;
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
