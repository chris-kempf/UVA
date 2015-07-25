package com.kempf.uva10037;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 32000 );
		StringBuilder tempA = new StringBuilder( 10000 );
		StringBuilder tempB = new StringBuilder( 10000 );

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				buffer.append( '\n' );
			}

			int n = reader.nextInt();
			int[] times = new int[ n ];
			for ( int j = 0; j < n; ++j ) {
				times[j] = reader.nextInt();
			}
			Arrays.sort( times );

			cross( n, times, buffer, tempA, tempB );
		}

		System.out.print( buffer );
	}

	private int cross( int n, int[] left, StringBuilder mainBuffer, StringBuilder buffA, StringBuilder buffB ) {
		int aTime = new BridgeCrosser( left ).cross( buffA, BridgeCrosser.styleA );
		int bTime = new BridgeCrosser( left ).cross( buffB, BridgeCrosser.styleB );

		if ( aTime < bTime ) {
			mainBuffer.append( aTime ).append( '\n' );
			mainBuffer.append( buffA );
		} else {
			mainBuffer.append( bTime ).append( '\n' );
			mainBuffer.append( buffB );
		}

		return aTime;
	}

	private static class BridgeCrosser {
		public static CrossState[] styleA = new CrossState[] { CrossState.Shortest2, CrossState.Shortest1, CrossState.Tallest2, CrossState.Shortest1 };
		public static CrossState[] styleB = new CrossState[] { CrossState.Shortest1Tallest1, CrossState.Shortest1 };

		private LinkedList<Integer> left = new LinkedList<Integer>();
		private LinkedList<Integer> right = new LinkedList<Integer>();

		public BridgeCrosser( int[] sortedCrossers ) {
			for ( int crosser : sortedCrossers ) {
				left.add( crosser );
			}
		}

		public int cross( StringBuilder buffer, CrossState[] crossStyle ) {
			buffer.setLength( 0 );
			int ct = 0;
			boolean onLeft = true;
			int crossIdx = 0;
			int mod = crossStyle.length;

			while ( !left.isEmpty() ) {
				CrossState state = crossStyle[crossIdx % mod];

				if ( onLeft ) {
					ct += effectCross( state, left, right, buffer );
				} else {
					ct += effectCross( state, right, left, buffer );
				}

				++crossIdx;
				onLeft = !onLeft;
			}

			return ct;
		}

		private int effectCross( CrossState state, LinkedList<Integer> from, LinkedList<Integer> to, StringBuilder buffer ) {
			switch ( state ) {
				case Shortest2 : {
					int s1 = from.removeFirst();
					int s2 = from.removeFirst();
					to.addFirst( s2 );
					to.addFirst( s1 );
					buffer.append( s1 ).append( ' ' ).append( s2 ).append( '\n' );
					return Math.max( s1, s2 );
				}
				case Shortest1 : {
					int s1 = from.removeFirst();
					to.addFirst( s1 );
					buffer.append( s1 ).append( '\n' );
					return s1;
				}
				case Tallest2 : {
					int t1 = from.removeLast();
					int t2 = from.removeLast();
					to.addLast( t2 );
					to.addLast( t1 );
					buffer.append( t1 ).append( ' ' ).append( t2 ).append( '\n' );
					return Math.max( t1, t2 );
				}
				case Shortest1Tallest1 : {
					int s1 = from.removeFirst();
					int t1 = from.removeLast();
					to.addFirst( s1 );
					to.addLast( t1 );
					buffer.append( s1 ).append( ' ' ).append( t1 ).append( '\n' );
					return Math.max( s1, t1 );
				}
			}

			return 0;
		}
	}

	private static enum CrossState {
		Shortest2,
		Shortest1,
		Shortest1Tallest1,
		Tallest2;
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
