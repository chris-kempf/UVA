package com.kempf.uva10057;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;

		while ( ( N = reader.nextInt() ) != -1 ) {
			int[] counts = new int[ 65536 ];
			int[] nums = new int[ N ];

			for ( int i = 0; i < N; ++i ) {
				nums[i] = reader.nextInt();
				++counts[nums[i]];
			}

			Arrays.sort( nums );
			int A = 0;
			int matches = 0;
			int uns = 1;
			if ( N % 2 == 0 ) {
				int mid = N / 2;
				A = nums[mid - 1];
				matches = counts[A];
				int difSmallSide = maxDif( nums, A );
				int difBigSide = maxDif( nums, nums[mid] );

				if ( difSmallSide == difBigSide && A != nums[mid] ) {
					uns = nums[mid] - A + 1;
					matches += counts[nums[mid]];
				}
			} else {
				A = nums[N / 2];
				matches = counts[A];
			}

			System.out.println( String.format( "%d %d %d", A, matches, uns ) );
		}
	}

	private int maxDif( int[] ns, int median ) {
		int absDif = 0;

		for ( int i = 0; i < ns.length; ++i ) {
			absDif += Math.abs( ns[i] - median );
		}

		return absDif;
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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
