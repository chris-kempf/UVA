package com.kempf.uva10341;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 0.00001;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		double p;

		while ( ( p = reader.nextInt() ) != InputReader.EOF ) {
			double q = reader.nextInt();
			double r = reader.nextInt();
			double s = reader.nextInt();
			double t = reader.nextInt();
			double u = reader.nextInt();

			for ( double x = 0.0001; x <= 1.0; x += 0.0001 ) {
				double left = p * Math.pow( Math.E, -x ) + q * Math.sin( x ) + r * Math.cos( x ) + s * Math.tan( x );
				double right = -u - t * x * x;
				if ( Math.abs( left + right ) < EPS ) {
					System.out.println( x );
					break;
				}
			}
		}
	}

	static class InputReader {
		public static final int EOF = -1000;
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
				return EOF;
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
