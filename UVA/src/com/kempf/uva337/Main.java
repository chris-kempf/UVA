package com.kempf.uva337;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int dataLines;
		int caseId = 1;
		StringBuilder buffer = new StringBuilder( 16384 );

		while ( ( dataLines = reader.nextInt() ) != 0 ) {
			buffer.append( "Case " ).append( caseId ).append( '\n' );

			WordProc proc = new WordProc();
			for ( int i = 0; i < dataLines; ++i ) {
				proc.process( reader.readln() );
			}

			proc.print( buffer );
			++caseId;
		}

		System.out.print( buffer );
	}

	private static class WordProc {
		private static final String BOX = "+----------+\n";
		private static final char COMMAND = '^';
		private static final int MAX_R = 10;
		private static final int MAX_C = 10;

		private boolean insert = false;
		private int r;
		private int c;

		private char[][] screen = new char[ MAX_R ][ MAX_C ];

		public WordProc() {
			clear();
		}

		public void print( StringBuilder buffer ) {
			buffer.append( BOX );

			for ( int ridx = 0; ridx < MAX_R; ++ridx ) {
				buffer.append( '|' );
				for ( int cidx = 0; cidx < MAX_C; ++cidx ) {
					buffer.append( screen[ridx][cidx] );
				}

				buffer.append( "|\n" );
			}

			buffer.append( BOX );
		}

		public void process( String line ) {
			int len = line.length();

			for ( int i = 0; i < len; ++i ) {
				char next = line.charAt( i );

				if ( next == COMMAND ) {
					char commandChar = line.charAt( i + 1 );
					Command command = Command.parse( commandChar );

					switch ( command ) {
						case rl :
							r = commandChar - '0';
							c = line.charAt( i + 2 ) - '0';
							++i;
							break;
						case circ :
							append( commandChar );
							break;
						case b :
							c = 0;
							break;
						case c :
							clear();
							break;
						case d :
							if ( r < 9 ) {
								++r;
							}
							break;
						case e :
							erase();
							break;
						case h :
							r = 0;
							c = 0;
							break;
						case i :
							insert = true;
							break;
						case l :
							if ( c > 0 ) {
								--c;
							}
							break;
						case o :
							insert = false;
							break;
						case r :
							if ( c < 9 ) {
								++c;
							}
							break;
						case u :
							if ( r > 0 ) {
								--r;
							}
							break;
					}

					++i;
				} else {
					append( next );
				}
			}
		}

		private void erase() {
			for ( int cidx = c; cidx < MAX_C; ++cidx ) {
				screen[r][cidx] = ' ';
			}
		}

		private void clear() {
			for ( int r = 0; r < MAX_R; ++r ) {
				Arrays.fill( screen[r], ' ' );
			}
		}

		private void append( char ch ) {
			if ( insert ) {
				for ( int cidx = 8; cidx >= c; --cidx ) {
					screen[r][cidx + 1] = screen[r][cidx];
				}
			}

			if ( r < MAX_R && c < MAX_C ) {
				screen[r][c] = ch;
				++c;

				if ( c == 10 ) {
					c = 9;
				}
			}
		}
	}

	private static enum Command {
		b,
		c,
		d,
		e,
		h,
		i,
		l,
		o,
		r,
		u,
		circ,
		rl;

		public static Command parse( char ch ) {
			switch ( ch ) {
				case 'b' :
					return b;
				case 'c' :
					return c;
				case 'd' :
					return d;
				case 'e' :
					return e;
				case 'h' :
					return h;
				case 'i' :
					return i;
				case 'l' :
					return l;
				case 'o' :
					return o;
				case 'r' :
					return r;
				case 'u' :
					return u;
				case '^' :
					return circ;
				default:
					return rl;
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
