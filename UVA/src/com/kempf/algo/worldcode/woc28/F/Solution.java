package com.kempf.algo.worldcode.woc28.F;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private static char[] aux = new char[ 1001 ];

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int Q = reader.nextInt();

		for ( int q = 0; q < Q; ++q ) {
			String s = reader.readln().trim();
			char[] sorted = s.toCharArray();
			Arrays.sort( sorted );

			buffer.append( bestRotation( new Rotation( s, new String( sorted ), 0 ) ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int bestRotation( Rotation rot ) {
		int best = Integer.MAX_VALUE;
		Queue<Rotation> q = new LinkedList<Rotation>();
		q.add( rot );

		while ( !q.isEmpty() ) {
			Rotation next = q.remove();

			if ( next.ordered() ) {
				return next.rots;
			} else {
				next.rotate( q );
			}
		}

		return best;
	}

	protected static class Rotation {
		private String cs;
		private String targ;
		private int rots;

		public Rotation( String cs, String targ, int rots ) {
			this.cs = cs;
			this.targ = targ;
			this.rots = rots;
		}

		public void rotate( Collection<Rotation> rotations ) {
			if ( !ordered() ) {
				if ( cs.charAt( 0 ) == targ.charAt( 0 ) ) {
					int idx = 1;

					while ( idx < cs.length() && cs.charAt( idx ) == targ.charAt( idx ) ) {
						++idx;
					}
					
					rotations.add( new Rotation( cs.substring( idx ), targ.substring( idx ), rots ) );
				} else {
					char needed = targ.charAt( 0 );
					char[] ar = cs.toCharArray();
					int N = ar.length;
					int flips = N - 1;

					for ( int i = 0; i < flips; ++i ) {
						System.arraycopy( ar, 0, aux, 0, N );

						ar[0] = aux[N - 1];
						for ( int j = 0; j < N - 1; ++j ) {
							ar[j + 1] = aux[j];
						}

						if ( ar[0] == needed ) {
							rotations.add( new Rotation( new String( ar ).substring( 1 ), targ.substring( 1 ), rots + 1 ) );
						}
					}
				}
			}
		}

		public boolean ordered() {
			for ( int i = 0; i < cs.length(); ++i ) {
				if ( targ.charAt( i ) != cs.charAt( i ) ) {
					return false;
				}
			}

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
		new Solution().solve();
	}

}
