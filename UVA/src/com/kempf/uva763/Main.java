package com.kempf.uva763;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private BigInteger[] f;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		precalc();
		boolean first = true;

		while ( true ) {
			String a = reader.next();

			if ( a == null || a.equals( "d" ) ) {
				break;
			}

			if ( !first ) {
				buffer.append( '\n' );
			}

			String b = reader.next();
			add( a, b );
			first = false;
		}

		System.out.print( buffer );
	}

	private void add( String a, String b ) {
		refib( value( a ).add( value( b ) ) );
	}

	private void refib( BigInteger num ) {
		boolean appending = false;

		for ( int idx = f.length - 1; idx >= 0; --idx ) {
			int comp = num.compareTo( f[idx] );

			if ( comp >= 0 ) {
				appending = true;
				num = num.subtract( f[idx] );
				buffer.append( '1' );
			} else if ( appending ) {
				buffer.append( '0' );
			}
		}

		if ( !appending ) {
			buffer.append( '0' );
		}
		
		buffer.append( '\n' );
	}

	private BigInteger value( String fib ) {
		BigInteger val = BigInteger.ZERO;
		int fidx = fib.length() - 1;

		for ( int i = 0, lim = fib.length(); i < lim; ++i ) {
			if ( fib.charAt( i ) == '1' ) {
				val = val.add( f[fidx] );
			}

			--fidx;
		}

		return val;
	}

	private void precalc() {
		f = new BigInteger[ 120 ];
		f[0] = BigInteger.ONE;
		f[1] = BigInteger.valueOf( 2 );

		for ( int i = 2; i < f.length; ++i ) {
			f[i] = f[i - 1].add( f[i - 2] );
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
		new Main().solve();
	}

}
