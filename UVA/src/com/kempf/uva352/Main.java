package com.kempf.uva352;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 8096 );
	private static final char NULL = '\0';

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int id = 1;

		while ( true ) {
			int N = reader.nextInt();

			if ( N == -1 ) {
				break;
			}

			char[][] country = new char[ N ][];
			for ( int i = 0; i < N; ++i ) {
				country[i] = reader.readln().toCharArray();
			}

			findWarEagle( id++, country, N );
		}

		System.out.print( buffer );
	}

	private void findWarEagle( int id, char[][] country, int N ) {
		int eagles = 0;

		for ( int r = 0; r < N; ++r ) {
			for ( int c = 0; c < N; ++c ) {
				if ( country[r][c] == '1' ) {
					++eagles;
					flood( r, c, country, N );
				}
			}
		}

		buffer.append( "Image number " ).append( id ).append( " contains " ).append( eagles ).append( " war eagles.\n" );
	}

	private void flood( int r, int c, char[][] country, int N ) {
		country[r][c] = NULL;
		Stack<Coord> flood = new Stack<Coord>();
		flood.push( new Coord( r, c ) );

		while ( !flood.isEmpty() ) {
			Coord cur = flood.pop();

			for ( Coord next : cur.surrounding( N ) ) {
				if ( country[next.r][next.c] == '1' ) {
					country[next.r][next.c] = NULL;
					flood.push( next );
				}
			}
		}
	}

	private static class Coord {
		private static final int[] dr = new int[] { -1, -1, -1, 0, 1, 1, 1, 0 };
		private static final int[] dc = new int[] { 1, 0, -1, -1, -1, 0, 1, 1 };

		private static List<Coord> coords = new ArrayList<Coord>();
		private int r;
		private int c;

		public Coord( int r, int c ) {
			this.r = r;
			this.c = c;
		}

		public List<Coord> surrounding( int N ) {
			coords.clear();

			for ( int i = 0; i < dr.length; ++i ) {
				int nr = r + dr[i];
				int nc = c + dc[i];

				if ( nr >= 0 && nr < N && nc >= 0 && nc < N ) {
					coords.add( new Coord( nr, nc ) );
				}
			}

			return coords;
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
