package com.kempf.algo.worldcode.week23.F;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution2 {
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

		buffer.append( "0.00\n" );
		buffer.append( "0.00\n\n" );
		buffer.append( "0.00\n" );
		buffer.append( as[0] ).append( '\n' );

		double x = 0.0;
		double y = as[0];
		double theta = Math.PI - theta( r, as[0] );
		for ( int n = 1; n < N; ++n ) {
			buffer.append( '\n' );
			theta -= theta( r, as[n] );

			x += r * Math.cos( theta );
			y += r * Math.sin( theta );

			buffer.append( x ).append( '\n' ).append( y ).append( '\n' );
		}
		
		System.out.print( buffer );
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
		new Solution2().solve();
	}

}
