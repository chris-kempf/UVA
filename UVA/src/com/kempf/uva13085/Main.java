package com.kempf.uva13085;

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
	private StringBuilder buffer = new StringBuilder( 16384 );
	private static final long MOD = 1000000007;

	private static long[] facts;
	static {
		facts = new long[ 1000001 ];
		facts[0] = 1;
		facts[1] = 1;

		for ( long f = 2; f < facts.length; ++f ) {
			facts[(int) f] = facts[(int) ( f - 1 )] * f % MOD;
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<Integer> teamSize = new ArrayList<Integer>();

		for ( int i = 1; i <= cases; ++i ) {
			int N = reader.nextInt();
			long ways = 0;

			if ( N == 1 ) {
				ways = 1;
			} else {
				factors( N, teamSize );

				for ( int ts : teamSize ) {
					if ( ts == 1 || ts == N ) {
						ways += 1;
						ways %= MOD;
					} else {
						int team = N;
						long curWays = 1;
						long numToChoose = team / ts;

						while ( team > ts ) {
							long nfact = facts[team];
							long nrfact = facts[ts] * facts[team - ts] % MOD;
							long comb = nfact / nrfact;
							long thisways = comb / numToChoose;
							
							if ( thisways == 0 ) {
								thisways = 1;
							}
							
							curWays *= comb / numToChoose;
							curWays %= MOD;
							team -= ts;
							--numToChoose;
						}

						ways += curWays;
						ways %= MOD;
					}
				}
			}

			buffer.append( ways ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void factors( int N, List<Integer> fs ) {
		Set<Integer> fset = new HashSet<Integer>();
		fs.clear();
		int lim = (int) Math.ceil( Math.sqrt( N ) );

		for ( int f = 1; f <= lim; ++f ) {
			if ( N % f == 0 ) {
				fset.add( f );
				int other = N / f;

				if ( other != f ) {
					fset.add( other );
				}
			}
		}

		fs.addAll( fset );
		Collections.sort( fs );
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
