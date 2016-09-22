package com.kempf.algo.worldcode.week23.F;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private static final double TWO_PI = 2 * Math.PI;

	private StringBuilder buffer = new StringBuilder( 16384 );
	private int[] as;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		as = new int[ N ];
		int perimeter = 0;

		for ( int n = 0; n < N; ++n ) {
			as[n] = reader.nextInt();
			perimeter += as[n];
		}

		double r = r( perimeter );

		append( 0.0 );
		append( 0.0 );
		buffer.append( '\n' );

		append( 0.0 );
		append( as[0] );

		double initialAngle = Math.asin( as[0] / ( 2 * r ) );
		double xoffset = Math.cos( initialAngle ) * r;
		double yoffset = Math.sin( initialAngle ) * r;

		double theta = Math.PI + initialAngle - theta( r, as[0] );
		for ( int n = 1; n < N - 1; ++n ) {
			buffer.append( '\n' );
			theta -= theta( r, as[n] );

			double x = r * Math.cos( theta ) + xoffset;
			double sin = Math.sin( theta );
			double rsin = r * sin;
			double y = rsin + yoffset;
			append( x );
			append( y );
		}

		System.out.print( buffer );
	}

	private void append( double val ) {
		buffer.append( String.format( "%.5f", val ) ).append( '\n' );
	}

	private double r( double perimeter ) {
		double left = 0.0;
		double right = perimeter;

		while ( Math.abs( left - right ) > 1e-5 ) {
			double mid = ( left + right ) / 2;
			double theta = twoPi( mid );

			if ( Double.isNaN( theta ) ) {
				left = mid;
			} else if ( theta < TWO_PI ) {
				right = mid;
			} else {
				left = mid;
			}
		}

		return left;
	}

	private double theta( double r, double side ) {
		return 2.0 * Math.asin( side / ( 2 * r ) );
	}

	private double twoPi( double r ) {
		double theta = 0.0;

		for ( int n = 0; n < as.length; ++n ) {
			theta += theta( r, as[n] );
		}

		return theta;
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
		new Solution().solve();
	}

}
