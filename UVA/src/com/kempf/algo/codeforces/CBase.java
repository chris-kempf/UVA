package com.kempf.algo.codeforces;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CBase {

	public void solve() throws IOException {
		String input;
		while ( ( input = CBase.readln() ) != null ) {
			int len = input.length();

			if ( input.contains( "CODEFORCES" ) ) {
				System.out.println( "YES" );
			} else {
				boolean matched = false;

				for ( int i = 0; i < len && !matched; ++i ) {
					for ( int j = i + 1; j < len; ++j ) {
						String p = input.substring( 0, i ) + input.substring( j );

						if ( p.equals( "CODEFORCES" ) ) {
							System.out.println( "YES" );
							matched = true;
							break;
						}
					}
				}

				if ( !matched ) {
					System.out.println( "NO" );
				}
			}
		}
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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
		CBase solver = new CBase();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
