package com.kempf.uva10093;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String num;

		while ( ( num = reader.next() ) != null ) {
			if ( "#".equals( num ) ) {
				break;
			}

			char lead = num.charAt( 0 );

			if ( lead == '+' || lead == '-' ) {
				num = num.substring( 1 );
			}

			boolean converted = false;
			for ( int base = getMinStartBase( num ); !converted && base < 63; ++base ) {
				BigInteger mod = BigInteger.valueOf( base - 1 );
				BigInteger inty = convert( num, base );

				if ( inty.mod( mod ).equals( BigInteger.ZERO ) ) {
					buffer.append( base ).append( '\n' );
					converted = true;
				}
			}

			if ( !converted ) {
				buffer.append( "such number is impossible!\n" );
			}
		}

		System.out.print( buffer );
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

	private int getMinStartBase( String num ) {
		int startBase = 2;

		for ( char ch : num.toCharArray() ) {
			if ( Character.isDigit( ch ) ) {
				int cur = ch - '0' + 1;

				if ( cur > startBase ) {
					startBase = cur;
				}
			} else if ( ch >= 'A' && ch <= 'Z' ) {
				int cur = ch - 'A' + 11;

				if ( cur > startBase ) {
					startBase = cur;
				}
			} else if ( ch >= 'a' && ch <= 'z' ) {
				int cur = ch - 'a' + 37;

				if ( cur > startBase ) {
					startBase = cur;
				}
			}
		}

		return startBase;
	}

	private int val( char digit, int base ) {
		if ( digit >= '0' && digit <= '9' ) {
			return digit - '0';
		}

		if ( digit >= 'A' && digit <= 'Z' ) {
			return digit - 'A' + 10;
		}

		return digit - 'a' + 36;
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
