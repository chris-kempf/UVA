package com.kempf.uva1502b;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		String gre = "";
		int score = 0;
		for ( int i = 1; i <= cases; ++i ) {
			buffer.append( "Case #" ).append( i ).append( ": " );

			int sz = reader.nextInt();
			int max = 0;
			for ( int j = 0; j < sz; ++j ) {
				String entry = reader.readln();

				String[] chunks = entry.split( "\\s+" );
				if ( chunks.length == 2 ) {
					gre = chunks[0].trim();
					score = Integer.parseInt( chunks[1] );
				} else if ( chunks.length == 1 ) {
					String lower = gre.toLowerCase();

					if ( lower.matches( "^[0-9].*$" ) ) {
						gre = "";
						score = Integer.parseInt( lower );
					} else {
						gre = lower;
						score = 0;
					}
				}

			}

			buffer.append( max ).append( '\n' );
		}

		System.out.print( buffer );
	}

	protected static class Trie {
		private static final int DEFAULT_NWAY = 26;
		private int nway;
		private TrieNode root;

		public Trie() {
			this( DEFAULT_NWAY );
		}

		public Trie( int nway ) {
			this.nway = nway;
			root = new TrieNode( 0, nway );
		}

		public int insert( String str, int val ) {
			TrieNode cur = root;
			int total = 0;

			for ( char c : str.toCharArray() ) {
				if ( c >= 'a' && c <= 'z' ) {
					TrieNode next = cur.children[c - 'a'];

					if ( next == null ) {
						next = new TrieNode( 0, nway );
						cur.children[c - 'a'] = next;
					}

					total += next.val;
					cur = next;
				}
			}

			if ( cur != null ) {
				cur.val += val;
				return total + val;
			}

			return 0;
		}

		private static class TrieNode {
			private int val;
			private TrieNode[] children;

			public TrieNode( int val, int nway ) {
				this.val = val;
				children = new TrieNode[ nway ];
			}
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
		new Main().solve();
	}

}
