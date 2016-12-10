package com.kempf.algo.worldcode.week26.D;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Solution {
	private int N;
	private int[] ns;
	private int hmin;
	private int hmax;

	public Solution() {

	}

	public Solution( int N, int[] ns, int hmin, int hmax ) {
		this.N = N;
		this.ns = ns;
		this.hmin = hmin;
		this.hmax = hmax;
	}

	void solve() {
		InputReader reader = new InputReader( System.in );
		N = reader.nextInt();
		ns = new int[ N ];

		for ( int n = 0; n < N; ++n ) {
			ns[n] = reader.nextInt();
		}

		int M = reader.nextInt();
		hmin = reader.nextInt();
		hmax = reader.nextInt();

		List<Interval> cuts = cut();

		for ( Interval cut : cuts ) {
			Walk walk = cut.walk( M );

			if ( walk.len != -1 ) {
				System.out.println( walk.x );
				break;
			}
		}
	}

	protected List<Interval> cut() {
		List<Interval> inty = new ArrayList<Interval>();

		int left = 0;
		for ( int right = 1; right < N; ++right ) {
			int dist = ns[right] - ns[right - 1];

			if ( dist < hmin || dist > hmax ) {
				inty.add( new Interval( left, right - 1 ) );
				left = right;
			}
		}

		inty.add( new Interval( left, N - 1 ) );
		return inty;
	}

	protected static class Walk {
		private final int x;
		private final int len;

		public Walk( int x, int len ) {
			this.x = x;
			this.len = len;
		}

		public int getX() {
			return x;
		}

		public int getLen() {
			return len;
		}

	}

	protected class Interval {
		private int sidx;
		private int eidx;

		public Interval( int sidx, int eidx ) {
			this.sidx = sidx;
			this.eidx = eidx;
		}

		public Walk walk( int M ) {
			int s = sidx;
			int e = sidx;
			int walk = 0;

			while ( s <= eidx ) {
				if ( walk == M ) {
					return new Walk( ns[s], M );
				}

				if ( walk < M ) {
					int need = M - walk;

					if ( canExtendLeft( s ) ) {
						int max = maxLeft( s );
						long withLeft = max + walk;

						if ( withLeft >= M ) {
							return new Walk( ns[s] - need, M );
						}
					}

					if ( canExtendRight( e ) ) {
						int max = maxRight( e );
						long withRight = max + walk;

						if ( withRight >= M ) {
							return new Walk( ns[s], M );
						}
					}

					if ( canExtendLeft( s ) && canExtendRight( e ) ) {
						long max = maxLeft( s ) + maxRight( e );
						long withBoth = max + walk;

						if ( withBoth >= M ) {
							int smallest = 2 * hmin;
							if ( walk + smallest == M ) {
								return new Walk( ns[s] - hmin, M );
							}

							int moreLeft = maxLeft( s ) + hmin;
							if ( moreLeft + walk >= M ) {
								return new Walk( ns[s] - ( need - hmin ), M );
							}

							return new Walk( ns[s] - maxLeft( s ), M );
						}
					}
				}

				++e;
				if ( e > eidx ) {
					break;
				}

				walk += ns[e] - ns[e - 1];
				if ( walk > M ) {
//					walk = 0;
//					++s;
//					e = s;
					walk -= ns[s];
					++s;
					walk -= ns[e];
					--e;
				}
			}

			return new Walk( 0, -1 );
		}

		public int maxRight( int idx ) {
			if ( idx == N - 1 ) {
				return hmax;
			}

			return Math.min( ns[idx + 1] - ns[idx], hmax );
		}

		public boolean canExtendRight() {
			return canExtendRight( eidx );
		}

		public boolean canExtendRight( int idx ) {
			return idx == N - 1 || ns[idx + 1] - ns[idx] >= hmin;
		}

		public int maxLeft( int idx ) {
			if ( idx == 0 ) {
				return hmax;
			}

			return Math.min( ns[idx] - ns[idx - 1], hmax );
		}

		public boolean canExtendLeft() {
			return canExtendLeft( sidx );
		}

		public boolean canExtendLeft( int idx ) {
			return idx == 0 || ns[idx] - ns[idx - 1] >= hmin;
		}

		public int len() {
			return ns[eidx] - ns[sidx];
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
		new Solution().solve();
	}

}
