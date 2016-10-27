package com.kempf.uva12894;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private static final Fraction lw = new Fraction( 5, 3 );
	private static final Fraction rad = new Fraction( 5, 1 );
	private static final Fraction goofyCenter = new Fraction( 9, 20 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			int x0 = reader.nextInt();
			int y0 = reader.nextInt();
			int x1 = reader.nextInt();
			int y1 = reader.nextInt();

			int cx = reader.nextInt();
			int cy = reader.nextInt();
			int r = reader.nextInt();

			boolean good = true;
			int length = x1 - x0;
			int width = y1 - y0;

			Fraction centerLoc = new Fraction( length, 1 ).mult( goofyCenter );
			if ( !centerLoc.isInteger() ) {
				good = false;
			}

			if ( x0 + centerLoc.num != cx || y0 + width / 2 != cy ) {
				good = false;
			}

			Fraction lwp = new Fraction( length, width );
			if ( !lwp.equals( lw ) ) {
				good = false;
			}

			Fraction lr = new Fraction( length, r );
			if ( !lr.equals( rad ) ) {
				good = false;
			}

			buffer.append( good ? "YES\n" : "NO\n" );
		}

		System.out.print( buffer );
	}

	private static class Fraction implements Comparable<Fraction> {
		private long num;
		private long denom;

		public Fraction( long num, long denom ) {
			this.num = num;
			this.denom = denom;

			lowestTerms();
		}

		public boolean isInteger() {
			return denom == 1;
		}

		public Fraction mult( Fraction other ) {
			return new Fraction( num * other.num, denom * other.denom );
		}

		public Fraction add( Fraction other ) {
			return new Fraction( num * other.denom + other.num * denom, denom * other.denom );
		}

		private void lowestTerms() {
			long gcd = gcd( Math.abs( num ), Math.abs( denom ) );

			num /= gcd;
			denom /= gcd;
		}

		private long gcd( long a, long b ) {
			while ( b != 0 ) {
				long t = b;
				b = a % b;
				a = t;
			}

			return a;
		}

		@Override
		public int compareTo( Fraction o ) {
			return num * o.denom < o.num * denom ? -1 : 1;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + (int) ( denom ^ ( denom >>> 32 ) );
			result = prime * result + (int) ( num ^ ( num >>> 32 ) );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			Fraction other = (Fraction) obj;
			if ( denom != other.denom )
				return false;
			if ( num != other.num )
				return false;
			return true;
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
