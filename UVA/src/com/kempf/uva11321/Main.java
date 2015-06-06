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
			int m = reader.nextInt();

			System.out.println( n + " " + m );
			if ( n == 0 && m == 0 ) {
				break;
			}

			Integer[] nums = new Integer[ n ];
			for ( int i = 0; i < n; ++i ) {
				nums[i] = reader.nextInt();
			}

			Arrays.sort( nums, new SortSortSort( m ) );

			for ( int num : nums ) {
				buffer.append( num ).append( '\n' );
			}

			System.out.print( buffer );
		}
	}

	public static class SortSortSort implements Comparator<Integer> {
		private int m;

		public SortSortSort( int m ) {
			this.m = m;
		}

		@Override
		public int compare( Integer o1, Integer o2 ) {
			int o1m = o1 % m;
			int o2m = o2 % m;

			int dif = o1m - o2m;
			if ( dif != 0 ) {
				return dif;
			}

			if ( Math.abs( o1 % 2 ) == 1 && Math.abs( o2 % 2 ) == 1 ) {
				if ( o1 > o2 ) {
					return -1;
				} else if ( o2 > o1 ) {
					return 1;
				} else {
					return 0;
				}
			}

			if ( Math.abs( o1 % 2 ) == 1 && Math.abs( o2 % 2 ) == 0 ) {
				return -1;
			}

			if ( Math.abs( o2 % 2 ) == 1 && Math.abs( o1 % 2 ) == 0 ) {
				return 1;
			}

			return o1 < o2 ? -1 : 1;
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
