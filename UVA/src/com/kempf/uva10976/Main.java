package com.kempf.uva10976;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		Set<FractionSum> sums = new HashSet<FractionSum>();

		while ( ( input = Main.readln() ) != null ) {
			sums.clear();
			int n = Integer.parseInt( input.trim() );
			Fraction base = new Fraction( 1, n );
			int lim = 2 * n;

			for ( int i = n; i <= lim; ++i ) {
				Fraction other = base.sub( new Fraction( 1, i ) );

				if ( other.num == 1 ) {
					sums.add( new FractionSum( n, i, other.denom ) );
				}
			}

			List<FractionSum> sumList = new ArrayList<FractionSum>( sums );
			Collections.sort( sumList );
			System.out.println( sums.size() );
			for ( FractionSum sum : sumList ) {
				System.out.println( sum );
			}
		}
	}

	private static class Fraction {
		private int num;
		private int denom;

		public Fraction( int num, int denom ) {
			this.num = num;
			this.denom = denom;

			lowestTerms();
		}

		public Fraction sub( Fraction other ) {
			return new Fraction( num * other.denom - denom * other.num, denom * other.denom );
		}

		public Fraction div( Fraction other ) {
			return new Fraction( num * other.denom, denom * other.num );
		}

		public Fraction mult( Fraction other ) {
			return new Fraction( num * other.num, denom * other.denom );
		}

		public Fraction add( Fraction other ) {
			return new Fraction( num * other.denom + denom * other.num, denom * other.denom );
		}

		private void lowestTerms() {
			int gcd = gcd( Math.abs( num ), Math.abs( denom ) );

			num /= gcd;
			denom /= gcd;
		}

		private int gcd( int a, int b ) {
			while ( b != 0 ) {
				int t = b;
				b = a % b;
				a = t;
			}

			return a;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + denom;
			result = prime * result + num;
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

	private static class FractionSum implements Comparable<FractionSum> {
		private int startDenom;
		private int denom1;
		private int denom2;

		public FractionSum( int startDenom, int denom1, int denom2 ) {
			this.startDenom = startDenom;

			if ( denom1 < denom2 ) {
				this.denom2 = denom1;
				this.denom1 = denom2;
			} else {
				this.denom1 = denom1;
				this.denom2 = denom2;
			}
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + denom1;
			result = prime * result + denom2;
			result = prime * result + startDenom;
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
			FractionSum other = (FractionSum) obj;
			if ( denom1 != other.denom1 )
				return false;
			if ( denom2 != other.denom2 )
				return false;
			if ( startDenom != other.startDenom )
				return false;
			return true;
		}

		public String toString() {
			StringBuilder buffer = new StringBuilder( 32 );

			buffer.append( "1/" ).append( startDenom );
			buffer.append( " = 1/" ).append( denom1 ).append( " + 1/" ).append( denom2 );

			return buffer.toString();
		}

		@Override
		public int compareTo( FractionSum o ) {
			return o.denom1 - denom1;
		}

	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	private static int nextInt() throws IOException {
		int A = 0, x;
		boolean parsingNum = false;

		while ( true ) {
			x = br.read();

			if ( x >= 48 && x <= 57 ) {
				parsingNum = true;
				A *= 10;
				A += ( x - 48 );
			} else if ( parsingNum ) {
				return A;
			}
		}
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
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
