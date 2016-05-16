package com.kempf.uva10800;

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

		for ( int i = 0; i < cases; ++i ) {
			String s = reader.readln().trim().toUpperCase();
			buffer.append( "Case #" ).append( i + 1 ).append( ":\n" );
			int height = 1;
			int max = 1;
			int min = 1;

			for ( char c : s.toCharArray() ) {
				if ( c == 'R' ) {
					++height;

					if ( height > max ) {
						max = height;
					}
				} else if ( c == 'F' ) {
					--height;

					if ( height < min ) {
						min = height;
					}
				}
			}

			int h = min == 1 ? max + 1 : max - min + 1;

			graph( s, h, min > 0 ? 1 : -min + 2 );
		}

		System.out.print( buffer );
	}

	private void graph( String s, int height, int startY ) {
		StringBuilder[] buf = new StringBuilder[ height + 1 ];
		for ( int i = 0; i < buf.length; ++i ) {
			buf[i] = new StringBuilder( 64 );

			if ( i > 0 ) {
				buf[i].append( '|' );
			}
		}

		buf[0].append( '+' );
		for ( int i = 1, max = s.length() + 3; i < max; ++i ) {
			buf[0].append( '-' );
		}

		int x = 2;
		int y = startY;
		for ( char c : s.toCharArray() ) {
			char app = '_';
			if ( c == 'R' ) {
				app = '/';
			} else if ( c == 'F' ) {
				app = '\\';
			}

			if ( c == 'F' ) {
				--y;
			}

			while ( buf[y].length() < x ) {
				buf[y].append( ' ' );
			}

			buf[y].append( app );
			if ( c == 'R' ) {
				++y;
			}

			++x;
		}

		for ( int h = height; h >= 0; --h ) {
			if ( buf[h].length() != 1 ) {
				buffer.append( buf[h].toString() ).append( '\n' );
			}
		}

		buffer.append( '\n' );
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
