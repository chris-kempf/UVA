package com.kempf.uva1714;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

class Main2 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int rows = reader.nextInt();

			if ( rows == -1 ) {
				break;
			}

			int cols = reader.nextInt();

			char[][] keys = new char[ rows ][];
			for ( int r = 0; r < rows; ++r ) {
				keys[r] = reader.readln().toCharArray();
			}

			type( ( reader.readln() + '*' ).toCharArray(), keys, rows, cols );
		}

		System.out.print( buffer );
	}

	//TODO change to dfs
	private void type( char[] message, char[][] keys, int rows, int cols ) {
		int mlen = message.length;
		int[] dists = shortest( mlen );
		Queue<State> bfs = new LinkedList<State>();
		bfs.add( new State( 0, 0, 0, 0, new StateManager() ) );

		while ( !bfs.isEmpty() ) {
			State cur = bfs.remove();

			if ( cur.idx == mlen ) {
				if ( cur.strokes < dists[mlen - 1] ) {
					dists[mlen - 1] = cur.strokes;
				}
			} else {
				char targ = message[cur.idx];

				if ( targ == keys[cur.row][cur.col] ) {
					if ( cur.strokes <= dists[cur.idx] ) {
						dists[cur.idx] = cur.strokes;
						bfs.add( new State( cur.idx + 1, cur.strokes + 1, cur.row, cur.col, new StateManager( targ ) ) );
					}
				} else {
					cur.manager.visit( keys[cur.row][cur.col] );
					int nextStroke = cur.strokes + 1;

					if ( nextStroke < dists[cur.idx + 1] ) {
						for ( int d = 0; d < State.dr.length; ++d ) {
							State next = cur.next( keys, State.dr[d], State.dc[d], rows, cols );

							if ( next != State.INVALID ) {
								bfs.add( next );
							}
						}
					}
				}
			}
		}

		buffer.append( dists[mlen - 1] ).append( '\n' );
	}

	private int[] shortest( int len ) {
		int[] dists = new int[ len + 1 ];
		Arrays.fill( dists, Integer.MAX_VALUE );
		return dists;
	}

	private static class State {
		public static final State INVALID = new State();
		public static final int[] dr = new int[] { -1, 0, 1, 0 };
		public static final int[] dc = new int[] { 0, -1, 0, 1 };

		private int idx;
		private int strokes;
		private int row;
		private int col;
		private StateManager manager;

		public State() {

		}

		public State( int idx, int strokes, int row, int col, StateManager manager ) {
			this.idx = idx;
			this.strokes = strokes;
			this.row = row;
			this.col = col;
			this.manager = manager;
		}

		public State next( char[][] keys, int dr, int dc, int rows, int cols ) {
			for ( int del = 1;; ++del ) {
				int nr = row + del * dr;
				int nc = col + del * dc;

				if ( nr < 0 || nr >= rows || nc < 0 || nc >= cols ) {
					return INVALID;
				}

				if ( keys[row][col] != keys[nr][nc] ) {
					if ( manager.visited( keys[nr][nc] ) ) {
						return INVALID;
					}

					return new State( idx, strokes + 1, nr, nc, new StateManager( manager ) );
				}
			}
		}

	}

	private static class StateManager {
		private KempfBitSet bits = new KempfBitSet( 64 );

		public StateManager() {

		}

		public StateManager( StateManager other ) {
			bits = new KempfBitSet( other.bits );
		}

		public StateManager( char start ) {
			bits.setBit( getBitIdx( start ) );
		}

		public void visit( char c ) {
			bits.setBit( getBitIdx( c ) );
		}

		public boolean visited( char c ) {
			return bits.isBitSet( getBitIdx( c ) );
		}

		private int getBitIdx( char c ) {
			if ( c >= 'A' && c <= 'Z' ) {
				return (int) ( c - 'A' );
			} else if ( c >= '0' && c <= '9' ) {
				return 26 + c - '0';
			} else if ( c == '-' ) {
				return 36;
			} else {
				return 37;
			}
		}
	}

	private static class KempfBitSet {
		private static long[] bitOffsets;

		static {
			bitOffsets = new long[ 64 ];
			long offset = 1;

			for ( int i = 0; i < 64; ++i ) {
				bitOffsets[i] = offset;
				offset <<= 1;
			}
		}

		private int capacity;
		private long[] bits;

		public KempfBitSet( KempfBitSet other ) {
			this.capacity = other.capacity;
			this.bits = new long[ other.bits.length ];
			System.arraycopy( other.bits, 0, this.bits, 0, other.bits.length );
		}

		public KempfBitSet( int numBits ) {
			bits = new long[ getNumLongsNeeded( numBits ) ];
			capacity = bits.length * 64;
		}

		public void clear() {
			for ( int i = 0; i < bits.length; ++i ) {
				bits[i] = 0;
			}
		}

		public int getCapacity() {
			return capacity;
		}

		public boolean isBitSet( int bit ) {
			int idx = bit / 64;
			int offset = bit % 64;

			return ( bits[idx] & bitOffsets[offset] ) == bitOffsets[offset];
		}

		public void setBit( int bit ) {
			int idx = bit / 64;
			int offset = bit % 64;
			bits[idx] |= bitOffsets[offset];
		}

		private int getNumLongsNeeded( int numBits ) {
			int bits = numBits / 64;

			if ( numBits % 64 != 0 ) {
				++bits;
			}

			return bits;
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
		Main2 solver = new Main2();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
