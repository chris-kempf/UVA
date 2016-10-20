package com.kempf.algo.worldcode.hack42.B;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private static final int NEG_INF = -200000;
	private static final int POS_INF = 200000;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int Q = reader.nextInt();
		Point[] ps = new Point[ 10 ];

		for ( int q = 0; q < Q; ++q ) {
			int N = reader.nextInt();

			int top = NEG_INF;
			int bot = POS_INF;
			int left = POS_INF;
			int right = NEG_INF;

			for ( int n = 0; n < N; ++n ) {
				Point p = new Point( reader.nextInt(), reader.nextInt() );
				ps[n] = p;

				if ( p.x < left ) {
					left = p.x;
				}

				if ( p.x > right ) {
					right = p.x;
				}

				if ( p.y > top ) {
					top = p.y;
				}

				if ( p.y < bot ) {
					bot = p.y;
				}
			}

			boolean good = true;

			for ( int n = 0; n < N; ++n ) {
				Point cur = ps[n];
				if ( cur.y != top && cur.y != bot ) {
					if ( cur.x != left && cur.x != right ) {
						good = false;
					}
				}

				if ( cur.x != left && cur.x != right ) {
					if ( cur.y != top && cur.y != bot ) {
						good = false;
					}
				}
			}
			
			buffer.append( good ? "YES" : "NO" ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Point {
		private int x;
		private int y;

		public Point( int x, int y ) {
			this.x = x;
			this.y = y;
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
