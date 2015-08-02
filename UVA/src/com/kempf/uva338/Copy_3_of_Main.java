package com.kempf.uva338;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

class Copy_3_of_Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 16384 );
		boolean didOne = false;

		while ( true ) {
			long a = reader.nextLong();
			long b = reader.nextLong();

			if ( a == 0 && b == -1 ) {
				break;
			}

			if ( didOne ) {
				buffer.append( '\n' );
			}
			mult( a, b, buffer );
			didOne = true;
		}

		System.out.print( buffer );
	}

	private void mult( long a, long b, StringBuilder buffer ) {
		BigInteger prod = BigInteger.valueOf( a ).multiply( BigInteger.valueOf( b ) );
		String result = prod.toString();
		int len = result.length();
		char[] ac = String.valueOf( a ).toCharArray();
		char[] bc = String.valueOf( b ).toCharArray();

		if ( a == 0 || b == 0 ) {
			len = Math.max( ac.length, bc.length );
			appendNums( ac, bc, len, buffer );
			appendNum( result.toCharArray(), buffer, len );
			return;
		}

		int az = nonZero( ac );
		int bz = nonZero( bc );

		if ( az == 1 || bz == 1 ) {
			appendNums( ac, bc, len, buffer );
			appendNum( result.toCharArray(), buffer, len );
			return;
		}

		appendNums( ac, bc, len, buffer );

		if ( ac.length < bc.length ) {
			mult( b, bc, ac, len, buffer );
		} else {
			mult( a, ac, bc, len, buffer );
		}

		if ( ac.length > 1 || bc.length > 1 ) {
			appendDashes( len, len, buffer );
			appendNum( result.toCharArray(), buffer, len );
		}
	}

	private int nonZero( char[] num ) {
		int nz = 0;

		for ( int i = 0; i < num.length; ++i ) {
			if ( num[i] != '0' ) {
				++nz;
			}
		}

		return nz;
	}

	private void appendNums( char[] ac, char[] bc, int len, StringBuilder buffer ) {
		appendNum( ac, buffer, len );
		appendNum( bc, buffer, len );

		int max = Math.max( ac.length, bc.length );
		appendDashes( max, len, buffer );
	}

	private void appendDashes( int num, int len, StringBuilder buffer ) {
		int spaces = len - num;

		for ( int i = 0; i < spaces; ++i ) {
			buffer.append( ' ' );
		}

		for ( int i = 0; i < num; ++i ) {
			buffer.append( '-' );
		}

		buffer.append( '\n' );
	}

	private void appendNum( char[] cs, StringBuilder buffer, int len ) {
		int spaces = len - cs.length;
		for ( int i = 0; i < spaces; ++i ) {
			buffer.append( ' ' );
		}

		for ( int i = 0; i < cs.length; ++i ) {
			buffer.append( cs[i] );
		}

		buffer.append( '\n' );
	}

	private void mult( long tNum, char[] top, char[] bottom, int len, StringBuilder buffer ) {
		int off = 0;

		for ( int i = bottom.length - 1; i >= 0; --i ) {
			long res = tNum * ( bottom[i] - '0' );

			if ( res != 0 ) {
				mult( len, top, bottom[i], off, buffer );
			}

			++off;
		}
	}

	private void mult( int len, char[] top, char num, int off, StringBuilder buffer ) {
		int[] carry = new int[ len ];
		int[] res = new int[ len ];

		int place = len - off - 1;
		int bot = num - '0';
		int cidx = len - 2;
		for ( int i = top.length - 1; i >= 0; --i ) {
			int cur = bot * ( top[i] - '0' ) + carry[cidx + 1];

			res[place] = cur % 10;
			carry[cidx] = cur / 10;

			if ( i == 0 && place - 1 >= 0 ) {
				res[place - 1] = carry[cidx];
			}

			--place;
			--cidx;
		}

		appendMult( res, buffer, len, off );
	}

	private void appendMult( int[] res, StringBuilder buffer, int len, int off ) {
		boolean append = false;

		for ( int i = 0; i < len - off; ++i ) {
			if ( res[i] != 0 ) {
				append = true;
			}

			if ( append ) {
				buffer.append( res[i] );
			} else {
				buffer.append( ' ' );
			}
		}

		buffer.append( '\n' );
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
		Copy_3_of_Main solver = new Copy_3_of_Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
