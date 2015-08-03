package com.kempf.uva10503;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class CopyOfMain {
	private boolean canPlace = false;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int spaces;

		while ( ( spaces = reader.nextInt() ) != 0 ) {
			int pieces = reader.nextInt();
			order( new Domino( reader.nextInt(), reader.nextInt() ), new Domino( reader.nextInt(), reader.nextInt() ), readDominos( pieces, reader ),
					spaces );
		}
	}

	private void order( Domino left, Domino right, Domino[] pieces, int spaces ) {
		canPlace = false;
		int dlen = spaces + 2;

		Domino[] order = new Domino[ dlen ];
		order[0] = left;
		order[dlen - 1] = right;
		backtrack( order, 1, 0, pieces, left.rightPips );

//		if ( !canPlace ) {
//			order[0] = left.flipped();
//			backtrack( order, 1, 0, pieces, left.flipped().rightPips );
//		}
//
//		if ( !canPlace ) {
//			order[dlen - 1] = right.flipped();
//			backtrack( order, 1, 0, pieces, left.flipped().rightPips );
//		}
//
//		if ( !canPlace ) {
//			order[0] = left;
//			backtrack( order, 1, 0, pieces, left.rightPips );
//		}

		if ( canPlace ) {
			System.out.println( "YES" );
		} else {
			System.out.println( "NO" );
		}
	}

	private void backtrack( Domino[] order, int spaceIdx, int didx, Domino[] pieces, int pipsOpen ) {
		if ( canPlace ) {
			return;
		}

		if ( spaceIdx == order.length - 1 ) {
			if ( pipsOpen == order[order.length - 1].leftPips ) {
				canPlace = true;
			}
		} else {
			for ( int i = didx; i < pieces.length; ++i ) {
				if ( pipsOpen == pieces[i].leftPips ) {
					order[spaceIdx] = pieces[i];
					backtrack( order, spaceIdx + 1, i + 1, pieces, pieces[i].rightPips );
				} else if ( pipsOpen == pieces[i].rightPips ) {
					order[spaceIdx] = pieces[i];
					backtrack( order, spaceIdx + 1, i + 1, pieces, pieces[i].leftPips );
				}
			}
		}
	}

	private Domino[] readDominos( int pieces, InputReader reader ) {
		Domino[] domino = new Domino[ pieces ];

		for ( int i = 0; i < pieces; ++i ) {
			domino[i] = new Domino( reader.nextInt(), reader.nextInt() );
		}

		return domino;
	}

	private static class Domino {
		private int leftPips;
		private int rightPips;
		private Domino flipped;

		public Domino( int leftPips, int rightPips ) {
			this.leftPips = leftPips;
			this.rightPips = rightPips;
		}

		public Domino flipped() {
			if ( flipped == null ) {
				flipped = new Domino( rightPips, leftPips );
			}

			return flipped;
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
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
