package com.kempf.uva320;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 8096 );

		for ( int i = 1; i <= cases; ++i ) {
			processPath( i, reader.nextInt(), reader.nextInt(), reader.next(), buffer );
		}

		System.out.print( buffer );
	}

	private void processPath( int caseId, int x, int y, String dir, StringBuilder buffer ) {
		char[][] map = new char[ 32 ][ 32 ];
		int cx = x;
		int cy = 32 - y - 1;

		for ( char ch : dir.toCharArray() ) {
			if ( ch == '.' ) {
				break;
			}

			Dir move = Dir.valueOf( String.valueOf( ch ) );

			switch ( move ) {
				case E :
					++cx;
					map[cy][cx] = '.';

					break;
				case N :
					--cy;
					map[cy][cx] = '.';

					break;
				case W :
					--cx;
					map[cy][cx] = '.';

					break;
				case S :
					++cy;
					map[cy][cx] = '.';

			}
		}

		display( map, caseId, buffer );
	}

	private void display( char[][] map, int id, StringBuilder buffer ) {
		buffer.append( "Bitmap #" ).append( id ).append( '\n' );

		for ( int r = 0; r < 32; ++r ) {
			for ( int c = 0; c < 32; ++c ) {
				if ( map[r][c] == '.' ) {
					buffer.append( 'X' );
				} else {
					buffer.append( '.' );
				}
			}
			buffer.append( '\n' );
		}
	}

	private static enum Dir {
		E(
				1,
				0 ),
		N(
				0,
				-1 ),
		W(
				-1,
				0 ),
		S(
				1,
				0 );

		private int dx;
		private int dy;

		private Dir( int dx, int dy ) {
			this.dx = dx;
			this.dy = dy;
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
