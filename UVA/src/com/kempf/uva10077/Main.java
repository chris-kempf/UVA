package com.kempf.uva10077;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		
		while ( true ) {
			int num = reader.nextInt();
			int den = reader.nextInt();

			if ( num == 1 && den == 1 ) {
				break;
			}

			aux.setLength( 0 );
			FractalAdder left = new FractalAdder( 0, 1 );
			FractalAdder right = new FractalAdder( 1, 0 );
			Fraction target = new Fraction( num, den );
			Fraction fraction = new Fraction( 1, 1 );

			while ( !target.equals( fraction ) ) {
				if ( target.compareTo( fraction ) < 0 ) {
					int curNum = left.num + fraction.num;
					int curDenom = left.denom + fraction.denom;
					right.set( fraction );
					fraction.set( curNum, curDenom );
					aux.append( 'L' );
				} else {
					int curNum = right.num + fraction.num;
					int curDenom = right.denom + fraction.denom;
					left.set( fraction );
					fraction.set( curNum, curDenom );
					aux.append( 'R' );
				}
			}

			buffer.append( aux.toString() ).append( '\n' );
		}
		System.out.print( buffer );
	}

	private static class FractalAdder {
		private int num;
		private int denom;

		public FractalAdder( int num, int denom ) {
			this.num = num;
			this.denom = denom;
		}

		public void set( Fraction other ) {
			num = other.num;
			denom = other.denom;
		}
	}

	private static class Fraction implements Comparable<Fraction> {
		private int num;
		private int denom;

		public Fraction( int num, int denom ) {
			this.num = num;
			this.denom = denom;

			lowestTerms();
		}

		public void set( int num, int denom ) {
			this.num = num;
			this.denom = denom;
		}

		public double asDouble() {
			return (double) num / (double) denom;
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

		@Override
		public int compareTo( Fraction o ) {
			return Double.compare( this.asDouble(), o.asDouble() );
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
