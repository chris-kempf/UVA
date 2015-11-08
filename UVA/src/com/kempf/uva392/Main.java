package com.kempf.uva392;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			String next = reader.readln();

			if ( next == null || next.equals( "no" ) ) {
				break;
			}

			if ( !next.isEmpty() ) {
				new Polynomial( next.trim() ).append();
			}
		}

		System.out.print( buffer );
	}

	private class Polynomial {
		private int[] cos = new int[ 9 ];

		public Polynomial( String poly ) {
			String[] chunks = poly.split( "\\s+" );

			for ( int i = 0; i < cos.length; ++i ) {
				cos[i] = Integer.parseInt( chunks[i] );
			}
		}

		public void append() {
			boolean appendedOne = false;
			int x = 8;

			for ( int i = 0; i < cos.length; ++i ) {
				if ( cos[i] != 0 ) {
					if ( appendedOne ) {
						buffer.append( ' ' );
					}

					if ( appendedOne ) {
						if ( cos[i] < 0 ) {
							buffer.append( "- " );
						} else {
							buffer.append( "+ " );
						}
					} else if ( cos[i] < 0 ) {
						buffer.append( '-' );
					}

					if ( ( x > 0 && Math.abs( cos[i] ) != 1 ) || x == 0 ) {
						buffer.append( Math.abs( cos[i] ) );
					}

					if ( x > 0 ) {
						buffer.append( 'x' );
					}

					if ( x > 1 ) {
						buffer.append( '^' ).append( x );
					}

					appendedOne = true;
				}

				--x;
			}

			if ( !appendedOne ) {
				buffer.append( 0 );
			}
			buffer.append( '\n' );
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
