package com.kempf.uva13083;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private Map<Key, Long> gcd = new HashMap<Key, Long>();
	private Key k = new Key( 0, 0 );
	private Map<Long, Long> ans = new HashMap<Long, Long>();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<Long> factors = new ArrayList<Long>();

		for ( int i = 0; i < cases; ++i ) {
			buffer.append( "Case " ).append( i + 1 ).append( ": " );
			long N = reader.nextLong();

			Long a = ans.get( N );
			if ( a != null ) {
				buffer.append( a ).append( '\n' );
			} else {
				divs( N, factors );
				long sum = 0;

				System.out.println( i + " " + factors.size() );
				for ( int j = 0, lim = factors.size(); j < lim; ++j ) {
					for ( int k = j; k < lim; ++k ) {
						if ( j == k ) {
							sum += gcd( factors.get( j ), factors.get( k ) );
						} else {
							sum += gcd( factors.get( j ), factors.get( k ) ) * 2;
						}
					}
				}

				ans.put( N, sum );
				buffer.append( sum ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private long gcd( long a, long b ) {
		k.a = a;
		k.b = b;
		Long ans = gcd.get( k );

		if ( ans != null ) {
			return ans;
		}

		while ( b != 0 ) {
			long t = b;
			b = a % b;
			a = t;
		}

		gcd.put( new Key( k.a, k.b ), a );
		return a;
	}

	private void divs( long num, List<Long> factors ) {
		Set<Long> fs = new HashSet<Long>();
		factors.clear();
		int lim = (int) Math.ceil( Math.sqrt( num ) );

		for ( long i = 1; i <= lim; ++i ) {
			if ( num % i == 0 ) {
				fs.add( i );
				fs.add( num / i );
			}
		}

		factors.addAll( fs );
		Collections.sort( factors );
	}

	private static class Key {
		private long a;
		private long b;

		public Key( long a, long b ) {
			this.a = a;
			this.b = b;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + (int) ( a ^ ( a >>> 32 ) );
			result = prime * result + (int) ( b ^ ( b >>> 32 ) );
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
			Key other = (Key) obj;
			if ( a != other.a )
				return false;
			if ( b != other.b )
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
