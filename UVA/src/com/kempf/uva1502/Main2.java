package com.kempf.uva1502;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main2 {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<Word> w = new ArrayList<Word>();

		for ( int i = 1; i <= cases; ++i ) {
			buffer.append( "Case #" ).append( i ).append( ": " );
			w.clear();
			int sz = reader.nextInt();

			for ( int j = 0; j < sz; ++j ) {
				w.add( new Word( reader.next(), reader.nextInt(), j ) );
			}

			int maxScore = 0;
			for ( int j = 0; j < sz; ++j ) {
				Word word = w.get( j );
				int score = word.score;

				if ( score > 0 ) {
					for ( int k = j + 1; k < sz; ++k ) {
						Word next = w.get( k );

						if ( next.score > 0 && next.word.startsWith( word.word ) && next.idx > word.idx ) {
							score += next.score;
							word = next;
						}
					}
				}

				if ( score > maxScore ) {
					maxScore = score;
				}
			}

			buffer.append( maxScore ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Word implements Comparable<Word> {
		private String word;
		private int score;
		private int idx;

		public Word( String word, int score, int idx ) {
			this.word = word;
			this.score = score;
			this.idx = idx;
		}

		@Override
		public int compareTo( Word o ) {
			int wdif = word.compareTo( o.word );

			if ( wdif != 0 ) {
				return wdif;
			}

			return idx - o.idx;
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

	public static void main( String args[] ) throws IOException {
		new Main2().solve();
	}

}
