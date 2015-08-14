package com.kempf.uva260;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int game = 1;
		StringBuilder buffer = new StringBuilder( 1024 );

		while ( true ) {
			int n = reader.nextInt();

			if ( n == 0 ) {
				break;
			}

			char[][] bo = new char[ n ][];
			for ( int i = 0; i < n; ++i ) {
				bo[i] = reader.next().toCharArray();
			}

			play( buffer, game++, bo, n );
		}

		System.out.print( buffer );
	}

	private void play( StringBuilder buffer, int game, char[][] bo, int n ) {
		if ( colsConnect( bo, n ) ) {
			buffer.append( game ).append( ' ' ).append( 'W' ).append( '\n' );
		} else {
			buffer.append( game ).append( ' ' ).append( 'B' ).append( '\n' );
		}
	}

	private boolean colsConnect( char[][] bo, int n ) {
		for ( int r = 0; r < n; ++r ) {
			if ( bo[r][0] == 'w' ) {
				if ( madeOtherSide( r, bo, n ) ) {
					return true;
				}
			}
		}

		return false;
	}

	private boolean madeOtherSide( int r, char[][] bo, int n ) {
		Loc start = new Loc( r, 0 );
		Queue<Loc> bfs = new LinkedList<Loc>();
		bfs.add( start );
		boolean[][] visited = new boolean[ n ][ n ];

		while ( !bfs.isEmpty() ) {
			Loc next = bfs.remove();

			if ( !visited[next.r][next.c] && bo[next.r][next.c] == 'w' ) {
				if ( next.c == n - 1 ) {
					return true;
				}

				visited[next.r][next.c] = true;
				next.neighbors( n, bfs );
			}
		}

		return false;
	}

	private static class Loc {
		private static int[] dr = new int[] { -1, 0, 1, -1, 0, 1 };
		private static int[] dc = new int[] { -1, -1, 0, 0, 1, 1 };

		private int r;
		private int c;

		public Loc( int r, int c ) {
			this.r = r;
			this.c = c;
		}

		public void neighbors( int n, Collection<Loc> col ) {
			for ( int del = 0; del < dr.length; ++del ) {
				int nr = r + dr[del];
				int nc = c + dc[del];

				if ( nr >= 0 && nr < n && nc >= 0 && nc < n ) {
					col.add( new Loc( nr, nc ) );
				}
			}
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + c;
			result = prime * result + r;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			Loc other = (Loc) obj;
			if ( c != other.c )
				return false;
			if ( r != other.r )
				return false;
			return true;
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
