package com.kempf.uva10408;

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
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 8096 );

		while ( true ) {
			int n = reader.nextInt();

			if ( n == -1 ) {
				break;
			}

			int k = reader.nextInt();
			Set<Fraction> fracts = new HashSet<Fraction>();
			for ( int i = 1; i < n; ++i ) {
				for ( int j = i; j <= n; ++j ) {
					fracts.add( new Fraction( i, j ) );
				}
			}

			List<Fraction> fl = new ArrayList<Fraction>( fracts );
			Collections.sort( fl );
			Fraction kth = fl.get( k - 1 );

			buffer.append( kth.num ).append( '/' ).append( kth.denom ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Fraction implements Comparable<Fraction> {
		private int num;
		private int denom;
		private double dec;

		public Fraction( int num, int denom ) {
			this.num = num;
			this.denom = denom;
			this.dec = (double) num / (double) denom;

			int gcd = gcd( num, denom );
			this.num /= gcd;
			this.denom /= gcd;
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

		private int gcd( int a, int b ) {
			while ( b != 0 ) {
				int temp = b;
				b = a % b;
				a = temp;
			}

			return a;
		}

		@Override
		public int compareTo( Fraction o ) {
			return Double.compare( dec, o.dec );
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
