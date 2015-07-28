package com.kempf.uva10659;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<List<String>> words = new ArrayList<List<String>>();

		for ( int i = 0; i < cases; ++i ) {
			int lines = reader.nextInt();
			words.clear();

			for ( int j = 0; j < lines; ++j ) {
				List<String> lineList = new ArrayList<String>();
				StringTokenizer toke = new StringTokenizer( reader.readln() );

				while ( toke.hasMoreTokens() ) {
					lineList.add( toke.nextToken() );
				}

				words.add( lineList );
			}

			int colPts = reader.nextInt();
			int rowPts = reader.nextInt();
			powerpoint( words, colPts, rowPts );
		}
	}

	private int rowsUsed( List<String> words, int colPts, int rowPts, int font ) {
		int nw = words.size();
		int widx = 0;
		int maxRows = rowPts / font;
		int r = 0;
		int c = 0;

		while ( widx < nw && r < maxRows ) {
			String next = words.get( widx++ );
			int minNeeded = next.length() * font;

			if ( c + minNeeded > colPts ) {
				++r;
				--widx;
				c = 0;
			} else {
				c += minNeeded + font;
			}
		}

		return r + 1;
	}

	private void powerpoint( List<List<String>> words, int colPts, int rowPts ) {
		boolean fit = false;
		int bestFont = -1;

		for ( int font = 28; font >= 8 && !fit; --font ) {
			int maxRows = rowPts / font;
			int r = 0;

			for ( int idx = 0, limit = words.size(); idx < limit; ++idx ) {
				r += rowsUsed( words.get( idx ), colPts, rowPts, font );

				if ( r <= maxRows ) {
					fit = true;
					bestFont = font;
				}
			}
		}

		if ( bestFont == -1 ) {
			System.out.println( "No solution" );
		} else {
			System.out.println( bestFont );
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
