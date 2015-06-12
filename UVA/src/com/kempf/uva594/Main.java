package com.kempf.uva594;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String num;

		while ( ( num = reader.next() ) != null ) {
			long decimal = Long.parseLong( num );
			char[] bits = get32bitRep( decimal );
			char[] flipped = flipBytes( bits );
			int otherEnd = getNum( flipped );

			System.out.println( String.format( "%s converts to %d", num, otherEnd ) );
		}
	}

	private int getNum( char[] bits ) {
		boolean neg = false;
		if ( bits[0] == '1' ) {
			bits = twosComp( bits );
			neg = true;
		}

		int num = 0;
		int mult = 1;
		for ( int i = 31; i >= 0; --i ) {
			if ( bits[i] == '1' ) {
				num += mult;
			}

			mult *= 2;
		}

		if ( neg ) {
			return -num;
		}

		return num;
	}

	private char[] flipBytes( char[] bits ) {
		char[] flipped = new char[ bits.length ];

		System.arraycopy( bits, 0, flipped, 24, 8 );
		System.arraycopy( bits, 8, flipped, 16, 8 );
		System.arraycopy( bits, 16, flipped, 8, 8 );
		System.arraycopy( bits, 24, flipped, 0, 8 );

		return flipped;
	}

	protected char[] twosComp( char[] bits ) {
		bits = flip( bits );
		return addOne( bits );
	}

	protected char[] addOne( char[] bits ) {
		char carry = '1';

		for ( int i = 31; i >= 0 && carry != '0'; --i ) {
			char next = bits[i];

			if ( carry == '1' && next == '1' ) {
				bits[i] = '0';
				carry = '1';
			} else if ( carry == '1' && next == '0' ) {
				bits[i] = '1';
				carry = '0';
			} else if ( next == '0' && carry == '1' ) {
				bits[i] = '1';
				carry = '0';
			}
		}

		return bits;
	}

	protected char[] flip( char[] bits ) {
		for ( int i = 0; i < bits.length; ++i ) {
			if ( bits[i] == '1' ) {
				bits[i] = '0';
			} else {
				bits[i] = '1';
			}
		}

		return bits;
	}

	protected char[] get32bitRep( long num ) {
		boolean neg = false;

		if ( num < 0 ) {
			neg = true;
			num = -num;
		}

		char[] bits = new char[ 32 ];
		for ( int i = 31; i >= 0; --i ) {
			if ( num % 2 == 1 ) {
				bits[i] = '1';
			} else {
				bits[i] = '0';
			}

			num /= 2;
		}

		if ( neg ) {
			return twosComp( bits );
		}

		return bits;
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
