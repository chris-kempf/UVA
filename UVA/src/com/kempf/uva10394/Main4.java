package com.kempf.uva10394;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main4 {
	private static int MAXSIEVE = 20000000;
	private static int MAXSIEVEHALF = MAXSIEVE / 2;
	private static int MAXSQRT = 2250; // sqrt(MAXSIEVE)/2
	private static byte[] ps = new byte[ MAXSIEVE / 16 + 2 ];
	private static int[] a;
	private static int[] b;

	private static boolean isPrime( int n ) {
		return ( ps[( n ) >> 4] & ( 1 << ( ( ( n ) >> 1 ) & 7 ) ) ) > 0; // Works when n is odd
	}

	static {
		ps[0] = (byte) 0xFE;
		Arrays.fill( ps, (byte) 255 );

		for ( int i = 1; i < MAXSQRT; i++ ) {
			if ( ( ps[i >> 3] & ( 1 << ( i & 7 ) ) ) > 0 ) {
				for ( int j = i + i + i + 1; j < MAXSIEVEHALF; j += i + i + 1 ) {
					ps[j >> 3] &= ~( 1 << ( j & 7 ) );
				}
			}
		}

		a = new int[ 100001 ];
		b = new int[ 100001 ];
		a[1] = 3;
		b[1] = 5;
		a[2] = 5;
		b[2] = 7;
		int tpidx = 3;
		int num = 6;

		while ( tpidx < a.length ) {
			num += 6;

			if ( isPrime( num - 1 ) && isPrime( num + 1 ) ) {
				a[tpidx] = num - 1;
				b[tpidx] = num + 1;
				++tpidx;
			}
		}
	}

	private StringBuilder buffer = new StringBuilder( 1048576 );

	void solve() throws IOException {
		//		InputReader reader = new InputReader( System.in );
		FastIntInputReader reader = new FastIntInputReader( System.in );
		int p;

		try {
			while ( ( p = reader.nextInt() ) != -1 ) {
				buffer.append( '(' ).append( a[p] ).append( ", " ).append( b[p] ).append( ")\n" );
			}
		} catch ( Throwable t ) {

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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main4().solve();
	}

}
