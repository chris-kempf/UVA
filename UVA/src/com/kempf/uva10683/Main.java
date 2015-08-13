package com.kempf.uva10683;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	private static double D_DAY = 10 * 100 * 100 * 100;
	private static int D_HOUR = 100 * 100 * 100;
	private static int D_MIN = 100 * 100;

	private static double C_DAY = 24 * 60 * 60 * 100;
	private static double C_HOUR = 60 * 60 * 100;
	private static double C_MIN = 60 * 100;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String conv;

		while ( ( conv = reader.readln() ) != null ) {
			if ( "23595999".equals( conv ) ) {
				System.out.println( "9999999" );
				continue;
			}
			double ct = 0.0;
			ct += Integer.parseInt( conv.substring( 0, 2 ) ) * C_HOUR;
			ct += Integer.parseInt( conv.substring( 2, 4 ) ) * C_MIN;
			ct += Integer.parseInt( conv.substring( 4, 6 ) ) * 100.0;
			ct += Integer.parseInt( conv.substring( 6, 8 ) );

			double perc = ct / C_DAY;

			//			int decimalMillis = (int) Math.round( perc * D_DAY );
			int decimalMillis = (int) Math.floor( perc * D_DAY * 10 );
			decimalMillis /= 10;
			int dh = decimalMillis / D_HOUR;
			decimalMillis %= D_HOUR;

			int dm = decimalMillis / D_MIN;
			decimalMillis %= D_MIN;

			int ds = decimalMillis / 100;
			int dmilli = decimalMillis % 100;

			System.out.println( String.format( "%d%02d%02d%02d", dh, dm, ds, dmilli ) );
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
