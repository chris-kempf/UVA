package com.kempf.algo.worldcode.sprint8.E;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Solution2 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		DeciBin[] b = load( 10000 );
		int x = 1;
		for ( DeciBin bin : b ) {
			System.out.println( x + "\t" + bin.num + "\t" + bin.val );
			++x;
		}

		System.out.print( buffer );
	}

	private DeciBin[] load( int N ) {
		DeciBin[] bin = new DeciBin[ N + 1 ];

		for ( int i = 0; i <= N; ++i ) {
			bin[i] = new DeciBin( i );
		}

		Arrays.sort( bin );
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
		new Solution2().solve();
	}

}
