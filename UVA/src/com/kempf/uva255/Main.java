package com.kempf.uva255;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static int[] dr = new int[] { -1, 0, 1, 0 };
	private static int[] dc = new int[] { 0, -1, 0, 1 };

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 8096 );
		Set<Integer> kingMoves = new HashSet<Integer>();
		Set<Integer> queenMoves = new HashSet<Integer>();

		while ( true ) {
			int king = reader.nextInt();

			if ( king == -1 ) {
				break;
			}

			int queenStart = reader.nextInt();
			int queenEnd = reader.nextInt();

			if ( king == queenStart ) {
				buffer.append( "Illegal state\n" );
			} else {
				kingLegal( king, queenStart, kingMoves );
				queenLegal( king, queenStart, queenMoves );

				if ( !queenMoves.contains( queenEnd ) ) {
					buffer.append( "Illegal move\n" );
				} else if ( notAllowed( queenMoves, kingMoves, queenEnd ) ) {
					buffer.append( "Move not allowed\n" );
				} else {
					kingLegal( king, queenEnd, kingMoves );
					queenLegal( king, queenEnd, queenMoves );

					if ( kingCanMove( queenMoves, kingMoves ) ) {
						buffer.append( "Continue\n" );
					} else {
						buffer.append( "Stop\n" );
					}
				}
			}
		}

		System.out.print( buffer );
	}

	private boolean kingCanMove( Set<Integer> q, Set<Integer> k ) {
		k.removeAll( q );
		return !k.isEmpty();
	}

	private boolean notAllowed( Set<Integer> q, Set<Integer> k, int queenEnd ) {
		return q.contains( queenEnd ) && k.contains( queenEnd );
	}

	private void kingLegal( int k, int q, Set<Integer> moves ) {
		moves.clear();

		for ( int del = 0; del < dr.length; ++del ) {
			int nr = k / 8 + dr[del];
			int nc = k % 8 + dc[del];

			if ( onBoard( nr, nc ) ) {
				moves.add( nr * 8 + nc );
			}
		}
	}

	private void queenLegal( int k, int q, Set<Integer> moves ) {
		moves.clear();
		int qr = q / 8;
		int qc = q % 8;
		int kr = k / 8;
		int kc = k % 8;

		for ( int del = 0; del < dr.length; ++del ) {
			for ( int dist = 1; dist < 8; ++dist ) {
				int nr = qr + dr[del] * dist;
				int nc = qc + dc[del] * dist;

				if ( onBoard( nr, nc ) ) {
					if ( nr == kr && nc == kc ) {
						break;
					} else {
						moves.add( nr * 8 + nc );
					}
				}
			}
		}
	}

	private boolean onBoard( int nr, int nc ) {
		return nr >= 0 && nr < 8 && nc >= 0 && nc < 8;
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
