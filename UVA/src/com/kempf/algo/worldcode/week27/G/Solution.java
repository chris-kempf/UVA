package com.kempf.algo.worldcode.week27.G;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		int Q = reader.nextInt();
		String s = reader.readln().trim();

		subs( s );
//		for ( int q = 0; q < Q; ++q ) {
//			buffer.append( subs( s.substring( reader.nextInt(), reader.nextInt() + 1 ) ) ).append( '\n' );
//		}

		System.out.print( buffer );
	}

	private int subs( String s ) {
		int ans = 0;
		Trie t = new Trie();

		for ( int i = 0, lim = s.length(); i < lim; ++i ) {
			ans += t.add( s.substring( i ) );
		}

		return ans;
	}

	private static class Trie {
		private TrieNode root = new TrieNode();

		public int add( String word ) {
			return add( root, word.length(), word, 0 );
		}

		private int add( TrieNode root, int len, String word, int idx ) {
			int adds = 0;

			while ( idx < len ) {
				TrieNode nextRoot = null;
				int tidx = word.charAt( idx ) - 'a';

				if ( root.nodes[tidx] == null ) {
					nextRoot = root.nodes[tidx] = new TrieNode();
					++adds;
				} else {
					nextRoot = root.nodes[tidx];
				}

				root = nextRoot;
				++idx;
			}

			return adds;
		}
	}

	private static class TrieNode {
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
		new Solution().solve();
	}

}
