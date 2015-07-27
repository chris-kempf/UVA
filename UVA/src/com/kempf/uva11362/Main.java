package com.kempf.uva11362;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		Operator op = new Operator();

		for ( int i = 0; i < cases; ++i ) {
			op.clear();
			int J = reader.nextInt();

			for ( int j = 0; j < J; ++j ) {
				op.addNumber( reader.readln().trim() );
			}

			System.out.println( op.consistent() ? "YES" : "NO" );
		}
	}

	private static class Operator {
		@SuppressWarnings("rawtypes")
		private List[] nums;

		public Operator() {
			init();
		}

		public boolean consistent() {
			sort();

			for ( int i = 1; i < nums.length; ++i ) {
				int count = nums[i].size();

				for ( int j = 0; j < count; ++j ) {
					if ( !cons( (String) nums[i].get( j ) ) ) {
						return false;
					}
				}
			}

			return true;
		}

		@SuppressWarnings("unchecked")
		private void sort() {
			for ( int i = 1; i < nums.length; ++i ) {
				Collections.sort( nums[i] );
			}
		}

		@SuppressWarnings("unchecked")
		private boolean cons( String num ) {
			int len = num.length();

			for ( int k = len + 1; k < nums.length; ++k ) {
				if ( !nums[k].isEmpty() ) {
					int idx = Collections.binarySearch( nums[k], num );
					idx = -( idx + 1 );

					if ( idx < nums[k].size() ) {
						if ( ( (String) nums[k].get( idx ) ).startsWith( num ) ) {
							return false;
						}
					}
				}
			}

			return true;
		}

		@SuppressWarnings("unchecked")
		public void addNumber( String num ) {
			int len = num.length();
			nums[len].add( num );
		}

		public void clear() {
			for ( int i = 0; i < nums.length; ++i ) {
				nums[i].clear();
			}
		}

		private void init() {
			nums = new List[ 11 ];

			for ( int i = 0; i < nums.length; ++i ) {
				nums[i] = new ArrayList<String>();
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
