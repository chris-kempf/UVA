package com.kempf.uva11697;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 8096 );

		for ( int i = 0; i < cases; ++i ) {
			String passPhrase = reader.readln();
			String plaintext = reader.readln();
			buffer.append( new PlayFair( passPhrase ).encrypt( plaintext ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class PlayFair {
		private static final char FILLER = 'X';
		private char[][] passPhraseGrid = new char[ 5 ][ 5 ];
		private Map<Character, Coord> charToCoord = new HashMap<Character, Coord>();
		private int gidx = 0;

		public PlayFair( String key ) {
			init( key );
		}

		public String encrypt( String plain ) {
			plain = plain.replaceAll( " ", "" );
			StringBuilder buffer = new StringBuilder( plain.length() );
			char[] ps = plain.toUpperCase().toCharArray();

			for ( int i = 0; i < ps.length; i += 2 ) {
				char a = ps[i];
				char b = i + 1 < ps.length ? ps[i + 1] : FILLER;

				if ( a == b ) {
					b = FILLER;
					--i;
				}

				encyptPair( a, b, buffer );
			}

			return buffer.toString();
		}

		private void encyptPair( char a, char b, StringBuilder buffer ) {
			Coord c1 = charToCoord.get( a );
			Coord c2 = charToCoord.get( b );

			if ( c1.r == c2.r ) {
				buffer.append( shiftCol( c1 ) );
				buffer.append( shiftCol( c2 ) );
			} else if ( c1.c == c2.c ) {
				buffer.append( shiftRow( c1 ) );
				buffer.append( shiftRow( c2 ) );
			} else {
				buffer.append( passPhraseGrid[c1.r][c2.c] );
				buffer.append( passPhraseGrid[c2.r][c1.c] );
			}
		}

		private char shiftRow( Coord c ) {
			int row = c.r + 1;

			if ( row == 5 ) {
				row = 0;
			}

			return passPhraseGrid[row][c.c];
		}

		private char shiftCol( Coord c ) {
			int col = c.c + 1;

			if ( col == 5 ) {
				col = 0;
			}

			return passPhraseGrid[c.r][col];
		}

		private void init( String key ) {
			key = key.toUpperCase();
			boolean[] seen = new boolean[ 26 ];

			for ( char ch : key.toCharArray() ) {
				if ( ch >= 'A' && ch <= 'Z' ) {
					int idx = ch - 'A';

					if ( !seen[idx] ) {
						seen[idx] = true;
						addPhraseChar( ch );
					}
				}
			}

			for ( int i = 0; i < seen.length; ++i ) {
				if ( !seen[i] ) {
					addPhraseChar( (char) ( i + 'A' ) );
				}
			}
		}

		private void addPhraseChar( char ch ) {
			if ( ch == 'Q' ) {
				return;
			}

			Coord coord = new Coord( gidx / 5, gidx % 5 );
			charToCoord.put( ch, coord );
			passPhraseGrid[coord.r][coord.c] = ch;
			++gidx;
		}
	}

	private static class Coord {
		private int r;
		private int c;

		public Coord( int r, int c ) {
			this.r = r;
			this.c = c;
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
