package com.kempf.uva10063;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String abc;
		boolean first = true;

		while ( ( abc = reader.next() ) != null ) {
			if ( !first ) {
				System.out.println();
			}

			buffer.setLength( 0 );
			//			permute( String.valueOf( abc.charAt( 0 ) ), abc.toCharArray(), 1 );
			StringBuilder buf1 = new StringBuilder( 10 );
			buf1.setLength( 0 );
			buf1.append( abc.charAt( 0 ) );
			permute2( buf1, abc.toCharArray(), 1, new StringBuilder( 10 ) );
			System.out.print( buffer );
			first = false;
		}
	}

	private void permute2( StringBuilder cur, char[] cs, int idx, StringBuilder temp ) {
		if ( idx == cs.length ) {
			buffer.append( cur ).append( '\n' );
		} else {
			int len = cur.length();
			System.out.println( len );
			char c = cs[idx];

			for ( int i = 0; i <= len; ++i ) {
				temp.setLength( 0 );
				temp.append( cur.substring( 0, i ) );
				temp.append( c );
				temp.append( cur.substring( i ) );

				cur.setLength( 0 );
				System.out.println( temp.toString() + '|' );
				cur.append( temp.toString() );
				permute2( cur, cs, idx + 1, temp );
			}
		}
	}

	private void permute( String cur, char[] cs, int idx ) {
		if ( cur.length() == cs.length ) {
			buffer.append( cur ).append( '\n' );
		} else {
			int len = cur.length();
			char c = cs[idx];

			for ( int i = 0; i <= len; ++i ) {
				permute( cur.substring( 0, i ) + c + cur.substring( i ), cs, idx + 1 );
			}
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
