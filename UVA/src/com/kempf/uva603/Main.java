package com.kempf.uva603;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 8096 );
		int cases = reader.nextInt();
		reader.readln();

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				buffer.append( '\n' );
			}

			Lot lot = new Lot();
			boolean parking = false;

			while ( true ) {
				String next = reader.readln();

				if ( next == null || next.isEmpty() ) {
					break;
				} else {
					int slot = Integer.parseInt( next.trim() );

					if ( slot == 99 ) {
						parking = true;
					} else if ( parking ) {
						lot.park( slot );
					} else {
						lot.addWaiting( slot );
					}
				}
			}

			lot.appendResults( buffer );
		}

		System.out.print( buffer );
	}

	private static class Car {
		private int id;

		public Car( int id ) {
			super();
			this.id = id;
		}

	}

	private static class Lot {
		private Car[] waiting;
		private boolean[] occupied;
		private int[] parked;
		private List<Integer> order = new ArrayList<Integer>();

		public Lot() {
			parked = new int[ 20 ];
			Arrays.fill( parked, -1 );

			waiting = new Car[ 20 ];
			occupied = new boolean[ 20 ];
			Arrays.fill( occupied, true );
		}

		public void appendResults( StringBuilder buffer ) {
			for ( int spot : order ) {
				if ( parked[spot] != -1 ) {
					buffer.append( "Original position " ).append( spot + 1 ).append( " parked in " ).append( parked[spot] + 1 ).append( '\n' );
				} else {
					buffer.append( "Original position " ).append( spot + 1 ).append( " did not park\n" );
				}
			}
		}

		public void park( int slot ) {
			--slot;
			
			int idx = slot + 20;
			int moves = 0;
			while ( idx >= 0 ) {
				if ( waiting[idx % 20] != null ) {
					int effectiveCarIdx = idx % 20;
					Car car = waiting[effectiveCarIdx];
					occupied[effectiveCarIdx] = true;
					parked[car.id] = slot;
					waiting[effectiveCarIdx] = null;
					break;
				} else {
					++moves;
					--idx;
				}
			}

			advanceCars( moves );
		}

		private void advanceCars( int move ) {
			Car[] rem = new Car[ 20 ];

			for ( int i = 0; i < waiting.length; ++i ) {
				if ( waiting[i] != null ) {
					rem[( i + move ) % 20] = waiting[i];
				}
			}

			waiting = rem;
		}

		public void addWaiting( int slot ) {
			--slot;

			waiting[slot] = new Car( slot );
			order.add( slot );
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
