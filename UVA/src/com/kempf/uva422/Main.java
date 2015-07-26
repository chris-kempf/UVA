package com.kempf.uva422;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static final int[] dr = new int[] { 0, 1, 1, 1, 0, -1, -1, -1 };
	private static final int[] dc = new int[] { -1, -1, 0, 1, 1, 1, 0, -1 };

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();

		char[][] grid = new char[ N ][];
		for ( int i = 0; i < N; ++i ) {
			grid[i] = reader.next().toCharArray();
		}

		List<String> words = new ArrayList<String>();
		while ( true ) {
			String word = reader.next();

			if ( "0".equals( word ) ) {
				break;
			}

			words.add( word );
		}

		processResults( words, search( words, grid, N ) );
	}

	private void processResults( List<String> words, ResultManager manager ) {
		StringBuilder buffer = new StringBuilder( 16384 );

		for ( String word : words ) {
			SearchResults res = manager.wordToResults.get( word );

			if ( res.found() ) {
				buffer.append( res.start.toString() ).append( ' ' ).append( res.end.toString() );
			} else {
				buffer.append( "Not found" );
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private ResultManager search( List<String> words, char[][] grid, int N ) {
		ResultManager manager = new ResultManager( words );
		Set<String> wordSet = new HashSet<String>( words );
		StringBuilder buffer = new StringBuilder( 64 );

		for ( int r = 0; r < N; ++r ) {
			for ( int c = 0; c < N; ++c ) {
				for ( int del = 0; del < dr.length; ++del ) {
					buffer.setLength( 0 );
					int limit = manager.longestWordForStart( grid[r][c] );
					buffer.append( grid[r][c] );

					if ( wordSet.contains( buffer.toString() ) ) {
						manager.setCoordForWord( buffer.toString(), new Coord( r, c ), new Coord( r, c ) );
					}

					for ( int len = 1; len <= limit; ++len ) {
						int nr = r + len * dr[del];
						int nc = c + len * dc[del];

						if ( nr < 0 || nr >= N || nc < 0 || nc >= N ) {
							break;
						}

						buffer.append( grid[nr][nc] );
						if ( wordSet.contains( buffer.toString() ) ) {
							manager.setCoordForWord( buffer.toString(), new Coord( r, c ), new Coord( nr, nc ) );
						}
					}
				}
			}
		}

		return manager;
	}

	private static class ResultManager {
		private Map<String, SearchResults> wordToResults = new HashMap<String, SearchResults>();
		private WordHelper[] wordsByFirst = new WordHelper[ 26 ];

		public ResultManager( List<String> words ) {
			for ( int i = 0; i < 26; ++i ) {
				wordsByFirst[i] = new WordHelper();
			}

			for ( String word : words ) {
				wordToResults.put( word, new SearchResults() );
				char first = word.charAt( 0 );
				wordsByFirst[first - 'A'].addWord( word );
			}
		}

		public int longestWordForStart( char c ) {
			return wordsByFirst[c - 'A'].longestWordLen;
		}

		public void setCoordForWord( String word, Coord start, Coord end ) {
			wordToResults.get( word ).addCoord( start, end );
		}
	}

	private static class WordHelper {
		private Set<String> words = new HashSet<String>();
		private int longestWordLen;

		public void addWord( String word ) {
			words.add( word );

			if ( word.length() > longestWordLen ) {
				longestWordLen = word.length();
			}
		}
	}

	private static class SearchResults {
		private Coord start;
		private Coord end;

		public void addCoord( Coord start, Coord end ) {
			this.start = start;
			this.end = end;
		}

		public boolean found() {
			return start != null;
		}
	}

	private static class Coord {
		private int r;
		private int c;

		public Coord( int r, int c ) {
			this.r = r + 1;
			this.c = c + 1;
		}

		public String toString() {
			return r + "," + c;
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
