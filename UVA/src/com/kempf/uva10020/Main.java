package com.kempf.uva10020;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private List<Segment> segs = new ArrayList<Segment>();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				buffer.append( '\n' );
			}

			int M = reader.nextInt();
			segs.clear();

			while ( true ) {
				int left = reader.nextInt();
				int right = reader.nextInt();

				if ( left == 0 && right == 0 ) {
					break;
				}

				segs.add( new Segment( left, right ) );
			}

			Collections.sort( segs );
			findMinSegs( segs, M );
		}

		System.out.print( buffer );
	}

	private void findMinSegs( List<Segment> segs, int M ) {
		int x = 0;
		boolean extended = true;
		List<Segment> mins = new ArrayList<Segment>();
		int leftIdx = 0;
		int N = segs.size();

		while ( x < M && extended ) {
			extended = false;
			int farthestRight = 0;

			for ( int idx = leftIdx; idx < N; ++idx ) {
				Segment next = segs.get( idx );

				if ( next.left <= x && next.right >= farthestRight ) {
					leftIdx = idx;
					farthestRight = next.right;
					extended = true;
				}
			}

			if ( extended ) {
				x = farthestRight;
				mins.add( segs.get( leftIdx ) );
				++leftIdx;
			}
		}

		if ( extended ) {
			output( mins );
		} else {
			buffer.append( "0\n" );
		}
	}

	private void output( List<Segment> segs ) {
		buffer.append( segs.size() ).append( '\n' );

		for ( Segment seg : segs ) {
			buffer.append( seg.left ).append( ' ' ).append( seg.right ).append( '\n' );
		}
	}

	private static class Segment implements Comparable<Segment> {
		private int left;
		private int right;

		public Segment( int left, int right ) {
			this.left = left;
			this.right = right;
		}

		@Override
		public int compareTo( Segment o ) {
			return left - o.left;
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
