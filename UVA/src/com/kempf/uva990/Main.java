package com.kempf.uva990;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 8096 );
		int[] depths = new int[ 30 ];
		int[] coins = new int[ 30 ];
		int[] diveTimes = new int[ 30 ];
		boolean first = true;

		while ( true ) {
			buffer.setLength( 0 );
			int t = reader.nextInt();

			if ( t == -1 ) {
				break;
			}

			if ( !first ) {
				buffer.append( '\n' );
			}

			first = false;
			int w = reader.nextInt();
			int treasures = reader.nextInt();

			for ( int j = 0; j < treasures; ++j ) {
				depths[j] = reader.nextInt();
				diveTimes[j] = w * depths[j] * 3;
				coins[j] = reader.nextInt();
			}

			int[][] maxTreasures = diveForGold( t, treasures, coins, diveTimes );
			buffer.append( maxTreasures[treasures][t] ).append( '\n' );

			List<Integer> includedTreasures = getTreasureIdxs( maxTreasures, treasures, diveTimes, t );
			buffer.append( includedTreasures.size() ).append( '\n' );

			for ( int idx : includedTreasures ) {
				buffer.append( depths[idx] ).append( ' ' ).append( coins[idx] ).append( '\n' );
			}

			System.out.print( buffer );
		}
	}

	private List<Integer> getTreasureIdxs( int[][] maxTreasures, int treasures, int[] diveTimes, int t ) {
		LinkedList<Integer> treasureIdxs = new LinkedList<Integer>();

		int curTime = t;
		int curTreasureIdx = treasures;
		while ( curTreasureIdx > 0 ) {
			if ( maxTreasures[curTreasureIdx - 1][curTime] != maxTreasures[curTreasureIdx][curTime] ) {
				treasureIdxs.addFirst( curTreasureIdx - 1 );
				curTime -= diveTimes[curTreasureIdx - 1];
			}

			--curTreasureIdx;
		}
		return treasureIdxs;
	}

	private int[][] diveForGold( int time, int treasure, int[] coins, int[] diveTimes ) {
		int[][] recoveredTreasure = new int[ treasure + 1 ][ time + 1 ];

		for ( int i = 1; i <= treasure; ++i ) {
			for ( int j = 0; j <= time; ++j ) {
				if ( diveTimes[i - 1] <= j ) {
					recoveredTreasure[i][j] = Math.max( recoveredTreasure[i - 1][j], recoveredTreasure[i - 1][j - diveTimes[i - 1]] + coins[i - 1] );
				} else {
					recoveredTreasure[i][j] = recoveredTreasure[i - 1][j];
				}
			}
		}

		return recoveredTreasure;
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
