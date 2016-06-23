package com.kempf.uva11281;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		List<Integer> fits = new ArrayList<Integer>();

		while ( true ) {
			int holes = reader.nextInt();

			if ( holes == -1 ) {
				break;
			}

			double[] dias = new double[ holes + 1 ];
			for ( int h = 1; h <= holes; ++h ) {
				dias[h] = reader.nextDouble();
			}

			int tris = reader.nextInt();

			for ( int t = 0; t < tris; ++t ) {
				fits.clear();
				double A = reader.nextDouble();
				double B = reader.nextDouble();
				double C = reader.nextDouble();

				double[] cs = new double[] { cd( A, B, C ), cd( B, A, C ), cd( C, A, B ) };

				for ( int h = 1; h <= holes; ++h ) {
					double d = dias[h];

					for ( int cidx = 0; cidx < cs.length; ++cidx ) {
						double circumscribed = cs[cidx];
						if ( circumscribed < d || Math.abs( d - circumscribed ) < 1e-8 ) {
							fits.add( h );
							break;
						}
					}
				}

				buffer.append( "Peg " ).append( (char) ( t + 'A' ) ).append( " will " );
				if ( fits.isEmpty() ) {
					buffer.append( "not fit into any holes\n" );
				} else {
					buffer.append( "fit into hole(s):" );

					for ( int h : fits ) {
						buffer.append( ' ' ).append( h );
					}

					buffer.append( '\n' );
				}
			}
		}

		System.out.print( buffer );
	}

	private double cd( double A, double B, double C ) {
		double cosA = ( B * B + C * C - A * A ) / ( 2 * B * C );
		double alpha = Math.acos( cosA );
		return A / Math.sin( alpha );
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
