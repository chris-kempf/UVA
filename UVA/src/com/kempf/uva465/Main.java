package com.kempf.uva465;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		BigInteger max = BigInteger.valueOf( Integer.MAX_VALUE );
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 8096 );
		String exp;

		while ( ( exp = reader.readln() ) != null ) {
			if ( "xyz".equals( exp ) ) {
				break;
			}
			String[] chunks = exp.split( "\\+|\\*" );
			boolean plus = exp.indexOf( '+' ) != -1;

			BigInteger a = new BigInteger( chunks[0].trim() );
			BigInteger b = new BigInteger( chunks[1].trim() );

			buffer.append( exp ).append( '\n' );
			if ( a.compareTo( max ) == 1 ) {
				buffer.append( "first number too big\n" );
			}

			if ( b.compareTo( max ) == 1 ) {
				buffer.append( "second number too big\n" );
			}

			if ( plus ) {
				if ( a.add( b ).compareTo( max ) == 1 ) {
					buffer.append( "result too big\n" );
				}
			} else {
				if ( a.multiply( b ).compareTo( max ) == 1 ) {
					buffer.append( "result too big\n" );
				}
			}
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
