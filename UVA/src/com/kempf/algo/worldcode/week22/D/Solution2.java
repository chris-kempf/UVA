package com.kempf.algo.worldcode.week22.D;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Solution2 {
	private static final long MOD = 1000000007;

	private int N;
	private int[] ns;
	private int[] mods;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		N = reader.nextInt();

		ns = new int[ N ];
		mods = new int[ N ];
		Arrays.fill( mods, -1 );

		for ( int n = 0; n < N; ++n ) {
			ns[n] = reader.nextInt();

			if ( ns[n] > n ) {
				System.out.println( 0 );
				break;
			}
		}

		boolean inconsistent = false;

		boolean[] ps = sieve( N );
		for ( int p = 2; p < N; ++p ) {
			if ( ps[p] ) {
				int nextMod = computeModForPrime( p );

				if ( nextMod == Integer.MAX_VALUE ) {
					inconsistent = true;
					break;
				}
			}
		}

		if ( inconsistent ) {
			System.out.println( 0 );
		} else {
			long totalWays = 1;

			for ( int i = 1; i < N; ++i ) {
				if ( ns[i] == -1 ) {
					if ( mods[i] == -1 ) {
						totalWays *= ( i + 1 );
					} else {
						totalWays *= ( i + 1 ) / mods[i];
					}

					totalWays %= MOD;
				}
			}

			System.out.println( totalWays );
		}
	}

	private int computeModForPrime( int p ) {
		int idx = p - 1;
		int mod = -1;

		if ( ns[idx] != -1 ) {
			mod = ns[idx];
		}

		for ( int i = idx + p; i < N; i += p ) {
			int next = ns[i];

			if ( next != -1 ) {
				if ( mod == -1 ) {
					mod = next % p;
				} else {
					if ( next % p != mod ) {
						return Integer.MAX_VALUE;
					}
				}
			}
		}

		if ( mod == -1 ) {
			return -1;
		}

		for ( int i = idx; i < N; i += p ) {
			if ( mods[i] == -1 ) {
				mods[i] = mod;
			} else if ( mods[i] != mod ) {
				return Integer.MAX_VALUE;
			}
		}

		return mod;
	}

	private boolean[] sieve( int N ) {
		boolean[] ps = new boolean[ N + 1 ];
		Arrays.fill( ps, true );
		ps[0] = false;
		ps[1] = false;

		int lim = (int) Math.ceil( Math.sqrt( N ) );
		for ( int inc = 2; inc <= lim; ++inc ) {
			for ( int comp = inc + inc; comp <= N; comp += inc ) {
				ps[comp] = false;
			}
		}

		return ps;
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
