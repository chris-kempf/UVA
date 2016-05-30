package com.kempf.uva12703;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int n = reader.nextInt();
			int a = reader.nextInt();
			int b = reader.nextInt();

			Factors[] f = new Factors[ n + 1 ];
			f[0] = Factors.factors( a );
			f[1] = Factors.factors( b );

			for ( int j = 2; j <= n; ++j ) {
				f[j] = f[j - 1].multiply( f[j - 2] );
			}

			List<Integer> factors = new ArrayList<Integer>( f[n].factors.keySet() );
			Collections.sort( factors );
			for ( int fact : factors ) {
				buffer.append( fact ).append( ' ' ).append( f[n].factors.get( fact ).count ).append( '\n' );
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Factors {

		public static Factors factors( int num ) {
			Map<Integer, Factor> factors = new HashMap<Integer, Factor>();

			for ( int i = 2; i <= num; ++i ) {
				int count = 0;

				while ( num % i == 0 ) {
					++count;
					num /= i;
				}

				if ( count > 0 ) {
					factors.put( i, new Factor( i, count ) );
				}
			}

			return new Factors( factors );
		}

		private Map<Integer, Factor> factors = new HashMap<Integer, Factor>();

		private Factors( Map<Integer, Factor> factors ) {
			this.factors = factors;
		}

		public Factors multiply( Factors other ) {
			Map<Integer, Factor> multiplied = new HashMap<Integer, Factor>();

			for ( int factor : factors( other ) ) {
				Factor a = factors.get( factor );
				Factor b = other.factors.get( factor );

				if ( a == null || b == null ) {
					multiplied.put( factor, a == null ? b : a );
				} else {
					multiplied.put( factor, a.multiply( b ) );
				}
			}

			return new Factors( multiplied );
		}

		private Collection<Integer> factors( Factors other ) {
			Collection<Integer> all = new HashSet<Integer>( factors.keySet() );
			all.addAll( other.factors.keySet() );
			return all;
		}

	}

	private static class Factor {
		private int factor;
		private int count;

		public Factor( int factor, int count ) {
			this.factor = factor;
			this.count = count;
		}

		public Factor multiply( Factor other ) {
			return new Factor( factor, count + other.count );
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
