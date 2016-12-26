package com.kempf.algo.worldcode.sprint8.E;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

public class Solution3 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		List<DeciBin> b = load( 212000000 );

		System.out.println( "********** ANS ***********" );
		for ( int i = 0; i < 10000; ++i ) {
			System.out.println( b.get( i ).num + "\t" + b.get( i ).val );
		}

		System.out.print( buffer );
	}

	private List<DeciBin> load( int N ) {
		List<DeciBin> bin = new ArrayList<DeciBin>( 500000 );

		for ( int i = 0; i <= N; ++i ) {
			if ( i % 100000 == 0 ) {
				System.out.println( i );
			}

			DeciBin db = new DeciBin( i );

			if ( db.val < 1200 ) {
				bin.add( db );
			}
		}

		Collections.sort( bin );
		return bin;
	}

	private static class DeciBin implements Comparable<DeciBin> {
		private int num;
		private int val;

		public DeciBin( int num ) {
			this.num = num;
			this.val = val( num );
		}

		private int val( int n ) {
			int val = 0;
			int pow = 1;

			while ( n > 0 ) {
				val += n % 10 * pow;
				pow *= 2;
				n /= 10;
			}

			return val;
		}

		@Override
		public int compareTo( DeciBin o ) {
			int d = val - o.val;
			if ( d != 0 ) {
				return d;
			}

			return num - o.num;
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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Solution3().solve();
	}

}
