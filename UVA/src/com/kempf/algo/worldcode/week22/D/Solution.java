package com.kempf.algo.worldcode.week22.D;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution {
	private static final long MOD = 1000000007;

	private int N;
	private int[] ns;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		N = reader.nextInt();

		ns = new int[ N + 1 ];
		Set<Integer>[] ss = sets( N );

		for ( int n = 1; n <= N; ++n ) {
			ns[n] = reader.nextInt();

			if ( ns[n] > n ) {
				System.out.println( 0 );
				break;
			}

			if ( ns[n] == -1 ) {
				for ( int i = 0; i < n; ++i ) {
					ss[n].add( i );
				}
			} else {
				ss[n].add( ns[n] );
			}
		}

		for ( int j = 0; j < 2; ++j ) {
			boolean[] ps = sieve( N );
			for ( int p = 2; p < ps.length; ++p ) {
				if ( ps[p] ) {
					int mod = computeModForPrime( p );

					if ( mod == Integer.MAX_VALUE ) {
						ss[p].clear();
						break;
					} else if ( mod != -1 ) {
						for ( int k = p; k <= N; k += p ) {
							for ( Iterator<Integer> its = ss[k].iterator(); its.hasNext(); ) {
								if ( its.next() % p != mod ) {
									its.remove();
								}
							}
						}
					}
				}
			}
		}

		long ways = 1;
		for ( int i = 1; i <= N; ++i ) {
			ways *= ss[i].size();
			ways %= MOD;
		}

		System.out.println( ways );
	}

	private int computeModForPrime( int p ) {
		int idx = p;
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

		return mod;
	}

	private Set<Integer>[] sets( int N ) {
		Set<Integer>[] ss = new Set[ N + 1 ];

		for ( int i = 1; i <= N; ++i ) {
			ss[i] = new HashSet<Integer>( N );
		}

		return ss;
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
		new Solution().solve();
	}

}
