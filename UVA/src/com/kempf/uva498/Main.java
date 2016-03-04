package com.kempf.uva498;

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

		while ( true ) {
			String coeffs = reader.readln();

			if ( coeffs == null || coeffs.isEmpty() ) {
				break;
			}

			eval( toInt( coeffs ), toInt( reader.readln() ) );
		}

		System.out.print( buffer );
	}

	private BigInteger[] toInt( String s ) {
		String[] strs = s.trim().split( "\\s+" );
		BigInteger[] ints = new BigInteger[ strs.length ];

		for ( int i = 0; i < strs.length; ++i ) {
			ints[i] = new BigInteger( strs[i] );
		}

		return ints;
	}

	private void eval( BigInteger[] cs, BigInteger[] xs ) {
		for ( int i = 0; i < xs.length; ++i ) {
			BigInteger x = xs[i];
			BigInteger xp = BigInteger.ONE;
			BigInteger fn = cs[cs.length - 1];

			for ( int idx = cs.length - 2; idx >= 0; --idx ) {
				xp = xp.multiply( x );
				fn = fn.add( cs[idx].multiply( xp ) );
			}

			buffer.append( fn );

			if ( i < xs.length - 1 ) {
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
