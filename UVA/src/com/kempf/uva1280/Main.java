package com.kempf.uva1280;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final String INF = "insufficient volume";
	private static final double EPS = 1e-5;

	private StringBuilder buffer = new StringBuilder( 16384 );
	private Polynomial integral;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int serial = 1;

		while ( true ) {
			int deg = reader.nextInt();

			if ( deg == -1 ) {
				break;
			}

			buffer.append( "Case " ).append( serial++ ).append( ": " );
			double[] poly = new double[ deg + 1 ];
			for ( int d = 0; d <= deg; ++d ) {
				poly[d] = reader.nextDouble();
			}

			double xlow = reader.nextDouble();
			double xhigh = reader.nextDouble();
			double volumeIncrement = reader.nextDouble();

			integral = new Polynomial( poly ).square().integrate();
			buffer.append( String.format( "%.2f", volume( xhigh, xlow ) ) ).append( '\n' );

			double[] marks = new double[ 8 ];
			int midx = 0;
			double x = xlow;
			while ( x < xhigh && midx < 8 ) {
				x = xForVolume( x, xhigh, volumeIncrement );

				if ( Double.isNaN( x ) ) {
					break;
				}

				marks[midx++] = x;
			}
			if ( midx == 0 ) {
				buffer.append( INF ).append( '\n' );
			} else {
				for ( int i = 0; i < midx; ++i ) {
					if ( i > 0 ) {
						buffer.append( ' ' );
					}

					buffer.append( String.format( "%.2f", marks[i] - xlow ) );
				}

				buffer.append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private double volume( double xhigh, double xlow ) {
		return Math.PI * ( integral.evaluate( xhigh ) - integral.evaluate( xlow ) );
	}

	private double xForVolume( double xstart, double xhigh, double targetVolume ) {
		double low = xstart;
		double high = xhigh * 10;

		while ( Math.abs( low - high ) > EPS ) {
			double mid = ( low + high ) / 2.0;

			double volume = volume( mid, xstart );
			if ( volume > targetVolume ) {
				high = mid;
			} else {
				low = mid;
			}
		}

		if ( low > xhigh ) {
			return Double.NaN;
		}

		return low;
	}

	private static class Polynomial {
		private double[] poly;

		public Polynomial( double[] poly ) {
			this.poly = poly;
		}

		public int degree() {
			return poly.length - 1;
		}

		public double evaluate( double x ) {
			double ans = poly[0];
			double variable = x;

			for ( int d = 1, degree = degree(); d <= degree; ++d ) {
				ans += poly[d] * variable;
				variable *= x;
			}

			return ans;
		}

		public Polynomial integrate() {
			int degree = degree();
			double[] integral = new double[ degree + 2 ];
			double div = 1.0;

			for ( int d = 1; d < integral.length; ++d ) {
				integral[d] = poly[d - 1] / div;
				div += 1.0;
			}

			return new Polynomial( integral );
		}

		public Polynomial square() {
			int degree = degree();
			int sqDeg = degree * 2;
			double[] sq = new double[ sqDeg + 1 ];

			for ( int d1 = 0; d1 <= degree; ++d1 ) {
				for ( int d2 = 0; d2 <= degree; ++d2 ) {
					sq[d1 + d2] += poly[d1] * poly[d2];
				}
			}

			return new Polynomial( sq );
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
