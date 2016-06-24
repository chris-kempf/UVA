package com.kempf.uva11281;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 1e-8;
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

				double[] tri = new double[] { reader.nextDouble(), reader.nextDouble(), reader.nextDouble() };
				double circumscribed = enclosingDiameter( tri );

				for ( int h = 1; h <= holes; ++h ) {
					double d = dias[h];

					if ( circumscribed < d || Math.abs( d - circumscribed ) < 1e-8 ) {
						fits.add( h );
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

	private double enclosingDiameter( double[] tri ) {
		Arrays.sort( tri );

		double absq = tri[0] * tri[0] + tri[1] * tri[1];
		double csq = tri[2] * tri[2];
		double dif = Math.abs( absq - csq );

		if ( dif < EPS || absq > csq ) {
			double A = tri[0];
			double B = tri[1];
			double C = tri[2];
			double cosA = ( B * B + C * C - A * A ) / ( 2 * B * C );
			double alpha = Math.acos( cosA );
			return A / Math.sin( alpha );
		} else {
			return tri[2];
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
