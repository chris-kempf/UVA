package com.kempf.uva12526;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main2 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;

		String[] dict = null;
		while ( ( N = reader.nextInt() ) != -1 ) {
			dict = new String[ N ];
			Trie t = new Trie();

			for ( int n = 0; n < N; ++n ) {
				dict[n] = reader.readln().trim();
				t.add( dict[n] );
			}

			double words = N;
			double len = 0.0;

			for ( String s : dict ) {
				len += t.score( s );
			}

			buffer.append( String.format( "%.2f%n", len / words ) );
		}

		System.out.print( buffer );
	}

	private static class Trie {
		private TrieNode root = new TrieNode();

		public void add( String word ) {
			add( root, word.length(), word, 0 );
		}

		public int score( String word ) {
			int score = 1;
			TrieNode next = root.nodes[word.charAt( 0 ) - 'a'];
			int ct = next.occs;

			for ( int i = 1, len = word.length(); i < len && ct > 1; ++i ) {
				next = next.nodes[word.charAt( i ) - 'a'];

				if ( next.occs != ct ) {
					++score;
					ct = next.occs;
				}
			}

			return score;
		}

		private void add( TrieNode root, int len, String word, int idx ) {
			while ( idx < len ) {
				TrieNode nextRoot = null;
				int tidx = word.charAt( idx ) - 'a';

				if ( root.nodes[tidx] == null ) {
					nextRoot = root.nodes[tidx] = new TrieNode();
					nextRoot.occs = 1;
				} else {
					nextRoot = root.nodes[tidx];
					++nextRoot.occs;
				}

				root = nextRoot;
				++idx;
			}
		}
	}

	private static class TrieNode {
		private int occs;
		private TrieNode[] nodes = new TrieNode[ 26 ];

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
		new Main2().solve();
	}

}
