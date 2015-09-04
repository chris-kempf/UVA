package com.kempf.uva10083;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 8096 );

		while ( true ) {
			int t = reader.nextInt();
			if ( t == -1 ) {
				break;
			}

			int a = reader.nextInt();
			int b = reader.nextInt();

			buffer.append( '(' ).append( t ).append( '^' ).append( a ).append( "-1)/(" ).append( t ).append( '^' ).append( b ).append( "-1) " );
			if ( t == 1 ) {
				buffer.append( "is not an integer with less than 100 digits.\n" );
			} else if ( a == b ) {
				buffer.append( "1\n" );
			} else if ( a == 0 ) {
				buffer.append( "0\n" );
			} else if ( notAnInteger( t, a, b ) ) {
				buffer.append( "is not an integer with less than 100 digits.\n" );
			} else {
				BigInteger bt = BigInteger.valueOf( t );
				BigInteger ta = bt.pow( a ).subtract( BigInteger.ONE );
				BigInteger tb = bt.pow( b ).subtract( BigInteger.ONE );
				BigInteger div = ta.divide( tb );

				String str = div.toString();

				if ( str.length() >= 100 ) {
					buffer.append( "is not an integer with less than 100 digits.\n" );
				} else {
					buffer.append( str ).append( '\n' );
				}
			}
		}

		System.out.print( buffer );
	}

	private boolean notAnInteger( int t, int a, int b ) {
		if ( a % b != 0 || t == 1 ) {
			return true;
		}

		double tlog = Math.log( t ) / Math.log( 10 );
		return ( a - b ) * tlog > 110.0;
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
