package com.kempf.uva12970;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int serial = 1;

		while ( true ) {
			long v1 = reader.nextLong();
			long d1 = reader.nextLong();
			long v2 = reader.nextLong();
			long d2 = reader.nextLong();

			if ( v1 == 0 && d1 == 0 && v2 == 0 && d2 == 0 ) {
				break;
			}

			buffer.append( "Case #" ).append( serial++ ).append( ": " );

			Fraction captain = new Fraction( d1, v1 );
			Fraction other = new Fraction( d2, v2 );

			int comp = captain.compareTo( other );
			if ( comp == -1 ) {
				buffer.append( "You owe me a beer!\n" );
			} else {
				buffer.append( "No beer for the captain.\n" );
			}

			buffer.append( "Avg. arrival time: " );
			Fraction avg = captain.add( other ).divideByTwo();
			if ( avg.denom == 1 ) {
				buffer.append( avg.num ).append( '\n' );
			} else {
				buffer.append( avg.num ).append( '/' ).append( avg.denom ).append( '\n' );
			}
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

		public Fraction divideByTwo() {
			return new Fraction( num, denom * 2 );
		}

		public Fraction add( Fraction other ) {
			return new Fraction( num * other.denom + other.num * denom, denom * other.denom );
		}

		public double asDouble() {
			return (double) num / (double) denom;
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
