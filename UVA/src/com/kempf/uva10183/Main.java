package com.kempf.uva10183;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

class Main {

	private static BigInteger[] fibo;

	static {
		fibo = new BigInteger[ 500 ];
		fibo[1] = BigInteger.ONE;
		fibo[2] = BigInteger.ONE;

		for ( int i = 3; i < fibo.length; ++i ) {
			fibo[i] = fibo[i - 1].add( fibo[i - 2] );
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 8096 );

		while ( true ) {
			BigInteger a = new BigInteger( reader.next() );
			BigInteger b = new BigInteger( reader.next() );

			if ( a.equals( BigInteger.ZERO ) && b.equals( BigInteger.ZERO ) ) {
				break;
			}

			int count = 0;
			for ( int i = 2; i < fibo.length; ++i ) {
				int ac = fibo[i].compareTo( a );
				int bc = fibo[i].compareTo( b );

				if ( ac >= 0 && bc <= 0 ) {
					++count;
				}

				if ( bc > 0 ) {
					break;
				}
			}

			buffer.append( count ).append( '\n' );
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
