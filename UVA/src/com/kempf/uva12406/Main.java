package com.kempf.uva12406;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	private static long[] twoq;

	static {
		twoq = new long[ 18 ];
		twoq[1] = 2;

		for ( int i = 2; i < twoq.length; ++i ) {
			twoq[i] = twoq[i - 1] << 1;
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		NumManager nums = new NumManager();

		for ( int i = 1; i <= cases; ++i ) {
			int digits = reader.nextInt();
			int q = reader.nextInt();

			long maxDiv = Long.MIN_VALUE;
			long minDiv = Long.MAX_VALUE;
			boolean setOne = false;
			long div = twoq[q];

			for ( long pos : nums.getList( digits ) ) {
				if ( pos % div == 0 ) {
					if ( pos > maxDiv ) {
						maxDiv = pos;
					}

					if ( pos < minDiv ) {
						minDiv = pos;
					}

					setOne = true;
				}
			}

			if ( setOne ) {
				if ( maxDiv == minDiv ) {
					System.out.println( String.format( "Case %d: %d", i, minDiv ) );
				} else {
					System.out.println( String.format( "Case %d: %d %d", i, minDiv, maxDiv ) );
				}
			} else {
				System.out.println( String.format( "Case %d: impossible", i ) );
			}
		}
	}

	private static class NumManager {
		@SuppressWarnings("rawtypes")
		private List[] nums;

		public NumManager() {
			nums = new List[ 18 ];

			for ( int i = 0; i < nums.length; ++i ) {
				nums[i] = new ArrayList<Long>();
			}

			init();
		}

		@SuppressWarnings("unchecked")
		public List<Long> getList( int digits ) {
			return (List<Long>) nums[digits];
		}

		private void init() {
			search( 0, 0 );
		}

		@SuppressWarnings({ "unchecked" })
		private void search( long num, int pow ) {
			if ( pow <= 17 ) {
				nums[pow].add( num );
				long next = num * 10L;
				search( next + 1, pow + 1 );
				search( next + 2, pow + 1 );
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
