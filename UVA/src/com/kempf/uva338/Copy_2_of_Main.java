package com.kempf.uva338;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.StringTokenizer;

class Copy_2_of_Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 16384 );

		while ( true ) {
			long a = reader.nextLong();
			long b = reader.nextLong();

			if ( a == 0 && b == -1 ) {
				break;
			}

			mult( a, b, buffer );
		}

		System.out.print( buffer );
	}

	private void mult( long a, long b, StringBuilder buffer ) {
		BigInteger prod = BigInteger.valueOf( a ).multiply( BigInteger.valueOf( b ) );
		int len = prod.toString().length();
		char[] ac = String.valueOf( a ).toCharArray();
		char[] bc = String.valueOf( b ).toCharArray();

		if ( a < b ) {
			mult( bc, ac, len, buffer );
		} else {
			mult( ac, bc, len, buffer );
		}
	}

	private void appendNums( char[] ac, char[] bc, int len, StringBuilder buffer ) {
		appendNum( ac, buffer, len );
		appendNum( bc, buffer, len );

		int max = Math.max( ac.length, bc.length );
		appendDashes( max, len, buffer );
	}

	private void appendDashes( int num, int len, StringBuilder buffer ) {
		int spaces = len - num;

		for ( int i = 0; i < spaces; ++i ) {
			buffer.append( ' ' );
		}

		for ( int i = 0; i < num; ++i ) {
			buffer.append( '-' );
		}

		buffer.append( '\n' );
	}

	private void appendNum( char[] cs, StringBuilder buffer, int len ) {
		int spaces = len - cs.length;
		for ( int i = 0; i < spaces; ++i ) {
			buffer.append( ' ' );
		}

		for ( int i = 0; i < cs.length; ++i ) {
			buffer.append( cs[i] );
		}

		buffer.append( '\n' );
	}

	private void mult( char[] top, char[] bottom, int len, StringBuilder buffer ) {
		appendNums( top, bottom, len, buffer );
		int packedLen = 20;
		int[][] grid = new int[ bottom.length + 2 ][ packedLen ];

		int idx = 1;
		int packed = 0;
		int blen = bottom.length - 1;
		int tlen = top.length - 1;

		for ( int i = blen; i >= 0; --i ) {
			clearCarry( grid[0] );
			char dig = bottom[i];
			int b = dig - '0';
			int carryIdx = packedLen - 2;
			int startIdx = packedLen - packed - 1;

			for ( int j = tlen; j >= 0; --j ) {
				int t = top[j] - '0';
				int val = b * t;

				val += grid[0][startIdx];

				grid[0][carryIdx] = val / 10;
				grid[idx][startIdx] = val % 10;

				if ( startIdx - 1 == 0 ) {
					grid[idx][carryIdx] = grid[0][carryIdx];
				}

				--carryIdx;
				--startIdx;
			}

			++idx;
			++packed;
		}

		addAll( grid, packedLen );
		appendResults( grid, buffer, packedLen );
	}

	private void appendResults( int[][] grid, StringBuilder buffer, int len ) {
		int row = 1;
		int lim = grid.length - 1;
		for ( int i = 0; i < lim; ++i ) {
			boolean append = false;

			for ( int j = 0; j < len; ++j ) {
				if ( grid[row][j] != 0 ) {
					append = true;
				}

				if ( append ) {
					buffer.append( grid[row][j] );
				} else {
					buffer.append( ' ' );
				}
			}

			buffer.append( '\n' );
			++row;
		}
	}

	private void clearCarry( int[] carry ) {
		Arrays.fill( carry, 0 );
	}

	private void addAll( int[][] grid, int len ) {
		clearCarry( grid[0] );
		int resRow = grid.length - 1;

		for ( int i = len - 1; i >= 0; --i ) {
			int sum = 0;

			for ( int j = 0; j < resRow; ++j ) {
				sum += grid[j][i];
			}

			if ( i > 0 ) {
				grid[0][i - 1] = sum / 10;
			}
			
			grid[resRow][i] = sum % 10;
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
		Copy_2_of_Main solver = new Copy_2_of_Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
