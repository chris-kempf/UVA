package com.kempf.uva10134;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		StringBuilder buffer = new StringBuilder( 1024 );
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		reader.readln();

		for ( int i = 0; i < cases; ++i ) {
			Fishery fishy = new Fishery();
			if ( i > 0 ) {
				buffer.append( '\n' );
			}

			while ( true ) {
				String nextCOD = reader.readln();

				if ( nextCOD == null || nextCOD.isEmpty() ) {
					buffer.append( fishy.caught ).append( '\n' );
					break;
				} else {
					fishy.process( COD.valueOf( nextCOD.trim() ) );
				}
			}
		}

		System.out.print( buffer );
	}

	private static class Fishery {
		private int baitInstrs;
		private int baitsReady;
		private int caught;
		private int timeOfLastCatch;
		private int time;
		private int successfulFishInstrs;

		public void process( COD cod ) {
			switch ( cod ) {
				case bait :
					bait();
					break;
				case fish :
					fish();
					break;
				case lunch :
			}

			++time;
		}

		private void fish() {
			if ( baitsReady > 0 ) {
				++successfulFishInstrs;

				if ( timeOfLastCatch == 0 || ( time - timeOfLastCatch >= 7 && successfulFishInstrs >= 3 ) ) {
					++caught;
					timeOfLastCatch = time;
					successfulFishInstrs = 0;
					--baitsReady;
				}
			}
		}

		private void bait() {
			if ( baitsReady == 3 ) {
				return;
			}
			
			++baitInstrs;

			if ( baitInstrs == 2 ) {
				if ( baitsReady < 3 ) {
					++baitsReady;
				}

				baitInstrs = 0;
			}
		}
	}

	protected static enum COD {
		fish,
		bait,
		lunch;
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
