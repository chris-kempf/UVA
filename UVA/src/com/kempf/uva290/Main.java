package com.kempf.uva290;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 8096 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			String num = reader.next();

			if ( num == null || "xyz".equals( num ) ) {
				break;
			}

			for ( int b = 15; b >= 2; --b ) {
				if ( b != 15 ) {
					buffer.append( ' ' );
				}

				int steps = checkStepsForBase( num, b );
				if ( steps == -1 ) {
					buffer.append( '?' );
				} else {
					buffer.append( steps );
				}
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private int checkStepsForBase( String num, int base ) {
		int steps = 0;

		while ( true ) {
			if ( !isValidBaseForNum( num, base ) ) {
				return -1;
			}

			if ( isPal( num ) ) {
				return steps;
			}

			num = convertTo( convertFrom( num, base ).add( convertFrom( rev( num ), base ) ), base ).toString();
			++steps;

			if ( steps > 100 ) {
				return steps;
			}
		}
	}

	private String rev( String num ) {
		aux.setLength( 0 );

		for ( int i = num.length() - 1; i >= 0; --i ) {
			aux.append( num.charAt( i ) );
		}

		return aux.toString();
	}

	private boolean isPal( String num ) {
		int len = num.length();

		for ( int i = 0, lim = len / 2; i < lim; ++i ) {
			if ( num.charAt( i ) != num.charAt( len - i - 1 ) ) {
				return false;
			}
		}

		return true;
	}

	private String convertTo( BigInteger val, int base ) {
		if ( val.equals( BigInteger.ZERO ) ) {
			return "0";
		}

		aux.setLength( 0 );
		BigInteger baseDiv = BigInteger.valueOf( base );

		while ( val.compareTo( BigInteger.ZERO ) == 1 ) {
			int digit = val.mod( baseDiv ).intValue();
			val = val.divide( baseDiv );

			switch ( digit ) {
				case 0 :
					aux.insert( 0, '0' );
					break;
				case 1 :
					aux.insert( 0, '1' );
					break;
				case 2 :
					aux.insert( 0, '2' );
					break;
				case 3 :
					aux.insert( 0, '3' );
					break;
				case 4 :
					aux.insert( 0, '4' );
					break;
				case 5 :
					aux.insert( 0, '5' );
					break;
				case 6 :
					aux.insert( 0, '6' );
					break;
				case 7 :
					aux.insert( 0, '7' );
					break;
				case 8 :
					aux.insert( 0, '8' );
					break;
				case 9 :
					aux.insert( 0, '9' );
					break;
				case 10 :
					aux.insert( 0, 'A' );
					break;
				case 11 :
					aux.insert( 0, 'B' );
					break;
				case 12 :
					aux.insert( 0, 'C' );
					break;
				case 13 :
					aux.insert( 0, 'D' );
					break;
				case 14 :
					aux.insert( 0, 'E' );
					break;
				case 15 :
					aux.insert( 0, 'F' );
					break;
			}
		}

		return aux.toString();
	}

	private boolean isValidBaseForNum( String num, int base ) {
		char basec = (char) ( base + '0' );
		if ( base >= 10 ) {
			basec = (char) ( base - 10 + 'A' );
		}

		for ( char ch : num.toCharArray() ) {
			if ( ch >= basec ) {
				return false;
			}
		}

		return true;
	}

	private BigInteger convertFrom( String num, int base ) {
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
