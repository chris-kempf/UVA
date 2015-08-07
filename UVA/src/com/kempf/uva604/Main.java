package com.kempf.uva604;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 8096 );
		boolean processedOne = false;

		while ( true ) {
			char first = reader.next().charAt( 0 );

			if ( first == '#' ) {
				break;
			}

			if ( processedOne ) {
				buffer.append( '\n' );
			}

			char[][] b1 = new char[ 4 ][ 4 ];
			char[][] b2 = new char[ 4 ][ 4 ];
			boolean isFirst = true;
			b1[0][0] = first;
			int row = 0;

			while ( row < 4 ) {
				int start = isFirst ? 1 : 0;
				isFirst = false;

				for ( int c = start; c < 4; ++c ) {
					b1[row][c] = reader.next().charAt( 0 );
				}

				for ( int c = 0; c < 4; ++c ) {
					b2[row][c] = reader.next().charAt( 0 );
				}

				++row;
			}

			boggle( b1, b2, buffer );
			processedOne = true;
		}

		System.out.print( buffer );
	}

	private void boggle( char[][] a, char[][] b, StringBuilder buffer ) {
		Set<String> pa = pigewu( a );
		Set<String> pb = pigewu( b );

		List<String> ws = new ArrayList<String>();
		for ( String paa : pa ) {
			if ( pb.contains( paa ) ) {
				ws.add( paa );
			}
		}

		if ( ws.isEmpty() ) {
			buffer.append( "There are no common words for this pair of boggle boards.\n" );
		} else {
			Collections.sort( ws );
			for ( String s : ws ) {
				buffer.append( s ).append( '\n' );
			}
		}
	}

	private Set<String> pigewu( char[][] a ) {
		Set<String> pigs = new HashSet<String>();

		for ( int loc = 0; loc < 16; ++loc ) {
			dfs( pigs, a, loc );
		}

		return pigs;
	}

	private void dfs( Set<String> pigs, char[][] a, int loc ) {
		int r = loc / 4;
		int c = loc % 4;

		Stack<Pigewu> piggy = new Stack<Pigewu>();
		Pigewu first = new Pigewu();
		first.extend( a[r][c], loc );
		piggy.push( first );

		while ( !piggy.isEmpty() ) {
			Pigewu pig = piggy.pop();

			if ( pig.isDone() ) {
				if ( pig.isValid() ) {
					pigs.add( new String( pig.w ) );
				}

				continue;
			}

			int lastLoc = pig.lastLoc();
			r = lastLoc / 4;
			c = lastLoc % 4;

			for ( int del = 0; del < Pigewu.dr.length; ++del ) {
				int nr = r + Pigewu.dr[del];
				int nc = c + Pigewu.dc[del];

				if ( nr >= 0 && nr < 4 && nc >= 0 && nc < 4 ) {
					int nloc = nr * 4 + nc;

					if ( pig.canExtend( a[nr][nc], nloc ) ) {
						Pigewu copy = new Pigewu( pig );
						copy.extend( a[nr][nc], nloc );
						piggy.push( copy );
					}
				}
			}
		}
	}

	private static class Pigewu {
		public static int[] dr = new int[] { -1, -1, 0, 1, 1, 1, 0, -1 };
		public static int[] dc = new int[] { 0, -1, -1, -1, 0, 1, 1, 1 };
		private static final String VOW = "AEIOUY";

		private int idx;
		private char[] w = new char[ 4 ];
		private int[] locs = new int[ 4 ];

		public Pigewu() {

		}

		public Pigewu( Pigewu other ) {
			this.idx = other.idx;

			for ( int i = 0; i < idx; ++i ) {
				w[i] = other.w[i];
				locs[i] = other.locs[i];
			}
		}

		public boolean isDone() {
			return idx == 4;
		}

		public boolean isValid() {
			int vs = 0;

			for ( int i = 0; i < 4; ++i ) {
				if ( VOW.indexOf( w[i] ) != -1 ) {
					++vs;
				}
			}

			return vs == 2;
		}

		public int lastLoc() {
			return locs[idx - 1];
		}

		public boolean canExtend( char let, int loc ) {
			for ( int i = 0; i < idx; ++i ) {
				if ( locs[i] == loc ) {
					return false;
				}
			}

			return true;
		}

		public void extend( char let, int loc ) {
			locs[idx] = loc;
			w[idx] = let;
			++idx;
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
