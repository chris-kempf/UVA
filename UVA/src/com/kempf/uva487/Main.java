package com.kempf.uva487;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static int[] dr = new int[] { -1, -1, -1, 0, 1, 1, 1, 0 };
	private static int[] dc = new int[] { 1, 0, -1, -1, -1, 0, 1, 1 };
	private static Comparator<String> comp = new LengthThenAsciibetical();

	private Set<String> words = new HashSet<String>();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 32000 );

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				buffer.append( '\n' );
			}

			int N = reader.nextInt();

			char[][] bog = new char[ N ][];
			for ( int j = 0; j < N; ++j ) {
				bog[j] = reader.next().toCharArray();
			}

			boggle( bog, N, buffer );
		}

		System.out.print( buffer );
	}

	private void boggle( char[][] bog, int N, StringBuilder buffer ) {
		words.clear();
		char[] word = new char[ N * N ];

		for ( int i = 0; i < N; ++i ) {
			for ( int j = 0; j < N; ++j ) {
				char copy = bog[i][j];
				word[0] = copy;
				bog[i][j] = 0;
				backtrack( i, j, bog, N, word, 1 );
				bog[i][j] = copy;
			}
		}

		List<String> wordList = new ArrayList<String>( words );
		Collections.sort( wordList, comp );
		for ( String w : wordList ) {
			buffer.append( w ).append( '\n' );
		}
	}

	private void backtrack( int r, int c, char[][] bog, int N, char[] word, int widx ) {
		if ( widx >= 3 ) {
			words.add( new String( word ).trim() );
		}

		char last = word[widx - 1];
		for ( int del = 0; del < dr.length; ++del ) {
			int nr = r + dr[del];
			int nc = c + dc[del];

			if ( nr >= 0 && nr < N && nc >= 0 && nc < N ) {
				char avail = bog[nr][nc];

				if ( avail > last ) {
					word[widx] = avail;
					bog[nr][nc] = 0;
					backtrack( nr, nc, bog, N, word, widx + 1 );
					bog[nr][nc] = avail;
					word[widx] = 0;
				}
			}
		}
	}

	protected static class LengthThenAsciibetical implements Comparator<String> {

		@Override
		public int compare( String o1, String o2 ) {
			int lenDif = o1.length() - o2.length();

			if ( lenDif != 0 ) {
				return lenDif;
			}

			return o1.compareTo( o2 );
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
