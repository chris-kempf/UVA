package com.kempf.uva11321;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 100000 );

		while ( true ) {
			buffer.setLength( 0 );
			int n = reader.nextInt();
			long m = reader.nextInt();

			System.out.println( n + " " + m );
			if ( n == 0 && m == 0 ) {
				break;
			}

			Long[] nums = new Long[ n ];
			for ( int i = 0; i < n; ++i ) {
				nums[i] = reader.nextLong();
			}

			Arrays.sort( nums, new SortSortSort( m ) );
			for ( long num : nums ) {
				buffer.append( num ).append( '\n' );
			}

			System.out.print( buffer );
		}
	}

	public static class SortSortSort implements Comparator<Long> {
		private long m;

		public SortSortSort( long m ) {
			this.m = m;
		}

		public int compare( Long o1, Long o2 ) {
			long o1m = o1 % m;
			long o2m = o2 % m;

			if ( o1m < o2m ) {
				return -1;
			}
			if ( o1m > o2m ) {
				return 1;
			}

			//there is a tie, so we go to tie-breakers
			boolean oneEven = Math.abs( o1 ) % 2 == 0;
			boolean twoEven = Math.abs( o2 ) % 2 == 0;

			// 1) odd/even, odd first
			if ( !oneEven && twoEven ) {
				return -1;
			} else if ( oneEven && !twoEven ) {
				return 1;
			}

			// 2) odd/odd
			if ( !oneEven && !twoEven ) {
				if ( o1 > o2 ) {
					return -1;
				} else {
					return 1;
				}
			}

			// 3) even/even
			if ( o1 < o2 ) {
				return -1;
			} else {
				return 1;
			}
		}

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

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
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
