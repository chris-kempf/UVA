package com.kempf.uva10293;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String line;
		WordCounter counter = new WordCounter();
		StringBuilder buffer = new StringBuilder( 2048 );
		int curLen = 0;

		while ( ( line = reader.readln() ) != null ) {
			if ( "#".equals( line.trim() ) ) {
				printCounts( counter, buffer );
				counter = new WordCounter();
				System.out.println( buffer );
				buffer.setLength( 0 );
			} else {
				int len = line.length();

				for ( int i = 0; i < len; ++i ) {
					char ch = line.charAt( i );

					if ( isWordBreak( ch ) ) {
						counter.addWord( curLen );
						curLen = 0;
					} else if ( ch != '-' && ch != '\'' ) {
						++curLen;
					}
				}

				if ( len > 0 && line.charAt( len - 1 ) != '-' ) {
					counter.addWord( curLen );
					curLen = 0;
				}
			}
		}
	}

	private boolean isWordBreak( char ch ) {
		return ch == ' ' || ch == '?' || ch == '!' || ch == '.' || ch == ',';
	}

	private void printCounts( WordCounter wordCounts, StringBuilder buffer ) {
		for ( int i = 1; i < wordCounts.counts.length; ++i ) {
			if ( wordCounts.counts[i] > 0 ) {
				buffer.append( i ).append( ' ' ).append( wordCounts.counts[i] ).append( '\n' );
			}
		}
	}

	private static class WordCounter {
		private int[] counts = new int[ 31 ];

		public void addWord( int len ) {
			++counts[len];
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
