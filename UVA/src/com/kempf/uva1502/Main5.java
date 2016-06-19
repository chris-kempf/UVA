package com.kempf.uva1502;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.StringTokenizer;

class Main5 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			buffer.append( "Case #" ).append( i ).append( ": " );

			int sz = reader.nextInt();
			int max = 0;
			Trie trie = new Trie();

			for ( int j = 0; j < sz; ++j ) {
				String w = reader.next().toLowerCase();
				int score = reader.nextInt();

				if ( score > 0 ) {
					int cur = trie.score( w, score );

					if ( cur > max ) {
						max = cur;
					}
				}
			}

			buffer.append( max ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Trie {
		private Node root = new Node();
		private int lastScore;

		public int score( String word, int score ) {
			lastScore = 0;
			score( root, word, score );
			return lastScore;
		}

		private void score( Node root, String word, int score ) {
			char c = word.charAt( 0 );
			Node next = root.get( c );

			if ( word.length() == 1 ) {
				next.score += score;
				lastScore += next.score;
			} else {
				lastScore += next.score;
				score( next, word.substring( 1 ), score );
			}
		}
	}

	private static class Node {
		private int score;
		private Node[] children = new Node[ 26 ];

		public Node get( char a ) {
			int idx = a - 'a';
			Node node = children[idx];

			if ( node == null ) {
				node = new Node();
				children[idx] = node;
			}

			return node;
		}
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) throws UnsupportedEncodingException {
			reader = new BufferedReader( new InputStreamReader( stream, "ISO-8859-1" ), 65536 );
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

			try {
				return Integer.parseInt( next );
			} catch ( Throwable t ) {
				return -1;
			}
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
		new Main5().solve();
	}

}
