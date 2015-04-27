package com.kempf.uva10424;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String name1;

		while ( ( name1 = Main.readln() ) != null ) {
			String name2 = Main.readln();

			double one = score( name1.toUpperCase() );
			double two = score( name2.toUpperCase() );

			double love = one / two * 100.0;
			if ( one > two ) {
				love = two / one * 100.0;
			}

			System.out.println( String.format( "%.2f %%", love ) );
		}
	}

	private int score( String name ) {
		int sum = 0;

		for ( char c : name.toCharArray() ) {
			if ( Character.isAlphabetic( c ) ) {
				sum += c - 'A' + 1;
			}
		}

		return reduce( sum );
	}

	private int reduce( int num ) {
		while ( num > 9 ) {
			int newNum = 0;

			while ( num > 0 ) {
				newNum += num % 10;
				num /= 10;
			}

			num = newNum;
		}

		return num;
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
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
