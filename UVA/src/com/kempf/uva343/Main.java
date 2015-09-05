package com.kempf.uva343;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 16384 );

		while ( true ) {
			String a = reader.next();

			if ( a == null || "xyz".equals( a ) ) {
				break;
			}

			String b = reader.next();

			boolean converted = false;
			for ( int abase = getMinStartBase( a ); !converted && abase <= 36; ++abase ) {
				for ( int bbase = getMinStartBase( b ); !converted && bbase <= 36; ++bbase ) {
					BigInteger a10 = convert( a, abase );
					BigInteger b10 = convert( b, bbase );

					if ( a10.equals( b10 ) ) {
						buffer.append( a ).append( " (base " ).append( abase ).append( ") = " ).append( b ).append( " (base " ).append( bbase )
								.append( ")\n" );
						converted = true;
					}
				}
			}

			if ( !converted ) {
				buffer.append( a ).append( " is not equal to " ).append( b ).append( " in any base 2..36\n" );
			}
		}

		System.out.print( buffer );
	}

	private int getMinStartBase( String num ) {
		int startBase = 2;

		for ( char ch : num.toCharArray() ) {
			if ( Character.isDigit( ch ) ) {
				int cur = ch - '0' + 1;

				if ( cur > startBase ) {
					startBase = cur;
				}
			} else {
				int cur = ch - 'A' + 11;

				if ( cur > startBase ) {
					startBase = cur;
				}
			}
		}

		return startBase;
	}

	private BigInteger convert( String num, int base ) {
		BigInteger base10 = BigInteger.ZERO;
		BigInteger mult = BigInteger.ONE;
		BigInteger posValue = BigInteger.valueOf( base );

		for ( int idx = num.length() - 1; idx >= 0; --idx ) {
			base10 = base10.add( mult.multiply( BigInteger.valueOf( val( num.charAt( idx ), base ) ) ) );
			mult = mult.multiply( posValue );
		}

		return base10;
	}

	private int val( char digit, int base ) {
		if ( digit >= '0' && digit <= '9' ) {
			return digit - '0';
		}

		return digit - 'A' + 10;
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
