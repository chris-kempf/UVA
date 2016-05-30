package com.kempf.uva12702;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private InputReader reader;

	void solve() throws IOException {
		reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			buffer.append( "Case " ).append( i ).append( ":\n" );
			int rows = reader.nextInt();
			int cols = reader.nextInt();
			byte[][] image = load( rows, cols );
			byte[][] imageCopy = copy( image, rows, cols );

			int sr = reader.nextInt();
			int sc = reader.nextInt();

			byte[][] struct = load( sr, sc );

			int or = sr / 2;
			int oc = sc / 2;

			for ( int r = 1; r < rows - 1; ++r ) {
				for ( int c = 1; c < cols - 1; ++c ) {
					if ( imageCopy[r][c] == 1 ) {
						int br = r - or;
						int bc = c - oc;

						for ( int rp = 0; rp < sr; ++rp ) {
							for ( int cp = 0; cp < sc; ++cp ) {
								int nr = br + rp;
								int nc = bc + cp;

								if ( nr >= 0 && nr < rows && nc >= 0 && nc < cols ) {
									image[nr][nc] |= struct[rp][cp];
								}
							}
						}
					}
				}
			}

			blur( image, rows, cols );
		}

		System.out.print( buffer );
	}

	private byte[][] copy( byte[][] orig, int rows, int cols ) {
		byte[][] copy = new byte[ rows ][ cols ];

		for ( int r = 0; r < rows; ++r ) {
			System.arraycopy( orig[r], 0, copy[r], 0, cols );
		}

		return copy;
	}

	private void blur( byte[][] image, int rows, int cols ) {
		for ( int r = 0; r < rows; ++r ) {
			for ( int c = 0; c < cols; ++c ) {
				if ( image[r][c] == 0 ) {
					buffer.append( '0' );
				} else {
					buffer.append( '1' );
				}

				if ( c < cols - 1 ) {
					buffer.append( ' ' );
				}
			}

			buffer.append( '\n' );
		}
	}

	private byte[][] load( int rows, int cols ) {
		byte[][] bytes = new byte[ rows ][ cols ];

		for ( int r = 0; r < rows; ++r ) {
			for ( int c = 0; c < cols; ++c ) {
				bytes[r][c] = (byte) ( reader.nextInt() == 1 ? 1 : 0 );
			}
		}

		return bytes;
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
