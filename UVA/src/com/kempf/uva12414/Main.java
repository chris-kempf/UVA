package com.kempf.uva12414;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private StringBuilder aux = new StringBuilder( 128 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String name;

		while ( ( name = reader.readln() ) != null ) {
			name = name.trim();

			if ( "-1".equals( name ) ) {
				break;
			}

			yaunfen( name );
		}

		System.out.print( buffer );
	}

	private void yaunfen( String str ) {
		char[] cs = str.toCharArray();
		for ( int ST = 1; ST <= 10000; ++ST ) {
			aux.setLength( 0 );

			for ( int i = 0; i < cs.length; ++i ) {
				aux.append( cs[i] - 'A' + ST );
			}

			String nums = aux.toString();
			while ( !nums.equals( "100" ) && nums.length() > 2 ) {
				aux.setLength( 0 );

				for ( int j = 0, lim = nums.length(); j < lim - 1; ++j ) {
					int next = nums.charAt( j ) - '0' + nums.charAt( j + 1 ) - '0';
					aux.append( next % 10 );
				}

				nums = aux.toString();
			}

			if ( "100".equals( nums ) ) {
				buffer.append( ST ).append( '\n' );
				return;
			}
		}

		buffer.append( ":(\n" );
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
