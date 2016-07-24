package com.kempf.algo.worldcode.sprint5.G;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Solution {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int M = reader.nextInt();
		int clusters = reader.nextInt();
		List<Mine> mines = new ArrayList<Mine>( M );

		for ( int m = 0; m < M; ++m ) {
			mines.add( new Mine( reader.nextInt(), reader.nextInt() ) );
		}

		while ( mines.size() > clusters ) {
			int idx = 0;
			long cost = Long.MAX_VALUE;

			for ( int i = 0, lim = mines.size(); i < lim - 1; ++i ) {
				long cur = mines.get( i ).cost( mines.get( i + 1 ) );

				if ( cur < cost ) {
					cost = cur;
					idx = i;
				}
			}

			Mine right = mines.remove( idx + 1 );
			Mine left = mines.remove( idx );
			Mine combined = right.combine( left );
			mines.add( idx, combined );
		}

		long cost = 0;
		for ( Mine m : mines ) {
			cost += m.tally();
		}

		System.out.println( cost );
	}

	private static class Mine {
		private int x;
		private long gold;
		private long allGold;
		private List<Mine> mines = new ArrayList<Mine>();

		public Mine( int x, long gold ) {
			this.x = x;
			this.gold = gold;
			allGold = gold;
		}

		public Mine combine( Mine other ) {
			int d = d( other );
			long c1 = allGold * d;
			long c2 = other.allGold * d;

			if ( c1 < c2 ) {
				other.mines.addAll( this.mines );
				other.mines.add( this );
				other.allGold += this.allGold;
				return other;
			} else {
				mines.addAll( other.mines );
				mines.add( other );
				allGold += other.allGold;
				return this;
			}
		}

		public long tally() {
			long tally = 0;

			for ( Mine m : mines ) {
				int d = d( m );
				tally += d * m.gold;
			}

			return tally;
		}

		public long cost( Mine other ) {
			int d = d( other );
			return Math.min( allGold * d, other.allGold * d );
		}

		private int d( Mine other ) {
			return Math.abs( x - other.x );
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
