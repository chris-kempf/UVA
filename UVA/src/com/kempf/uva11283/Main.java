package com.kempf.uva11283;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int games = reader.nextInt();
		reader.readln();

		for ( int i = 0; i < games; ++i ) {
			char[][] bog = new char[ 4 ][];
			for ( int j = 0; j < 4; ++j ) {
				bog[j] = reader.next().toUpperCase().toCharArray();
			}

			Set<String> dict = new HashSet<String>();
			int sz = reader.nextInt();
			for ( int j = 0; j < sz; ++j ) {
				dict.add( reader.readln().trim().toUpperCase() );
			}

			boggle( bog, dict, i + 1 );
			reader.readln();
		}
	}

	private void boggle( char[][] board, Set<String> dict, int gameNo ) {
		Set<String> found = new HashSet<String>();
		StringBuilder buffer = new StringBuilder( 16 );

		for ( int i = 0; i < 16; ++i ) {
			playFromStart( i, board, dict, buffer, found );
		}

		int score = 0;
		for ( String word : found ) {
			int len = word.length();

			switch ( len ) {
				case 3 :
				case 4 :
					score += 1;
					break;
				case 5 :
					score += 2;
					break;
				case 6 :
					score += 3;
					break;
				case 7 :
					score += 5;
					break;
				case 8 :
				case 9 :
				case 10 :
				case 11 :
				case 12 :
				case 13 :
				case 14 :
				case 15 :
				case 16 :
					score += 11;
					break;
			}
		}

		System.out.println( String.format( "Score for Boggle game #%d: %d", gameNo, score ) );
	}

	private void playFromStart( int start, char[][] board, Set<String> dict, StringBuilder buffer, Set<String> found ) {
		Dictionary dictionary = new Dictionary( dict );
		Stack<State> dfsStack = new Stack<State>();
		State first = new State();
		first.extend( start );
		dfsStack.push( first );

		while ( !dfsStack.isEmpty() ) {
			State cur = dfsStack.pop();
			String word = cur.toWord( board, buffer );

			if ( dict.contains( word ) ) {
				found.add( word );
				dictionary.remove( word );
			}

			if ( dictionary.worthExtending( word ) ) {
				int lastUsed = cur.lastUsed();
				int r = lastUsed / 4;
				int c = lastUsed % 4;

				for ( int i = 0; i < State.dr.length; ++i ) {
					int nr = r + State.dr[i];
					int nc = c + State.dc[i];

					if ( nr >= 0 && nr < 4 && nc >= 0 && nc < 4 ) {
						int nextUsed = nr * 4 + nc;

						if ( cur.canExtend( nextUsed ) ) {
							State nextState = new State( cur );
							nextState.extend( nextUsed );
							dfsStack.push( nextState );
						}
					}
				}
			}
		}
	}

	private static class Dictionary {
		@SuppressWarnings("rawtypes")
		private List[] wordsByStart = new List[ 26 ];

		@SuppressWarnings("unchecked")
		public Dictionary( Set<String> words ) {
			for ( int i = 0; i < 26; ++i ) {
				wordsByStart[i] = new ArrayList<String>();
			}

			for ( String w : words ) {
				wordsByStart[w.charAt( 0 ) - 'A'].add( w );
			}
		}

		@SuppressWarnings("unchecked")
		public void remove( String word ) {
			List<String> bucket = wordsByStart[word.charAt( 0 ) - 'A'];
			bucket.remove( word );
		}

		@SuppressWarnings("unchecked")
		public boolean worthExtending( String word ) {
			List<String> bucket = wordsByStart[word.charAt( 0 ) - 'A'];

			for ( int i = 0, lim = bucket.size(); i < lim; ++i ) {
				if ( bucket.get( i ).startsWith( word ) ) {
					return true;
				}
			}

			return false;
		}

	}

	private static class State {
		public static int[] dr = new int[] { -1, -1, 0, 1, 1, 1, 0, -1 };
		public static int[] dc = new int[] { 0, -1, -1, -1, 0, 1, 1, 1 };

		private int[] used = new int[ 16 ];
		private int idx;

		public State() {

		}

		public State( State other ) {
			System.arraycopy( other.used, 0, used, 0, 16 );
			this.idx = other.idx;
		}

		public int lastUsed() {
			return used[idx - 1];
		}

		public void extend( int next ) {
			used[idx++] = next;
		}

		public boolean canExtend( int next ) {
			for ( int i = 0; i < idx - 1; ++i ) {
				if ( used[i] == next ) {
					return false;
				}
			}

			return true;
		}

		public String toWord( char[][] bo, StringBuilder buffer ) {
			buffer.setLength( 0 );

			for ( int i = 0; i < idx; ++i ) {
				int cur = used[i];
				buffer.append( bo[cur / 4][cur % 4] );
			}

			return buffer.toString();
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
