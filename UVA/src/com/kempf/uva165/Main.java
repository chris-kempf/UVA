package com.kempf.uva165;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		while ( ( input = readNextNonEmptyLine() ) != null ) {
			data = new StringTokenizer( input );

			int stampsPerEnvelope = Integer.parseInt( data.nextToken() );
			int numStampDenoms = Integer.parseInt( data.nextToken() );

			if ( stampsPerEnvelope == 0 && numStampDenoms == 0 ) {
				break;
			}

			calcDenoms( stampsPerEnvelope, numStampDenoms );
		}
	}

	private void calcDenoms( int stampsPerEnvelope, int numStampDenoms ) {
		NKResult result = new NKResult();
		List<Integer> denoms = new ArrayList<Integer>();
		denoms.add( 1 );

		buildNK( denoms, result, stampsPerEnvelope, numStampDenoms );
		System.out.println( result );
	}

	private void buildNK( List<Integer> denoms, NKResult result, int stampsPerEnvelope, int numStampDenoms ) {
		int maxRun = maxRun( stampsPerEnvelope, denoms );

		if ( maxRun > result.getMax() ) {
			result.setMax( maxRun );
			result.setDenoms( denoms );
		}

		if ( denoms.size() < numStampDenoms ) {
			int startDenom = denoms.get( denoms.size() - 1 ) + 1;
			for ( int nextDenom = startDenom; nextDenom < startDenom + stampsPerEnvelope * 5; ++nextDenom ) {
				List<Integer> copy = copy( denoms );
				copy.add( nextDenom );
				buildNK( copy, result, stampsPerEnvelope, numStampDenoms );
			}
		}
	}

	private List<Integer> copy( List<Integer> source ) {
		List<Integer> copy = new ArrayList<Integer>( source.size() );

		for ( int i : source ) {
			copy.add( i );
		}

		return copy;
	}

	private int maxRun( int stampsPerEnvelope, List<Integer> denoms ) {
		int[] numCoins = new int[ 100 ];
		numCoins[1] = 1;
		int numD = denoms.size();

		for ( int i = 2; i < numCoins.length; ++i ) {
			int curBest = numCoins[i - 1] + 1;

			for ( int j = 0; j < numD; ++j ) {
				int cur = denoms.get( j );

				if ( i >= cur ) {
					int withCoin = numCoins[i - cur] + 1;

					if ( withCoin < curBest ) {
						curBest = withCoin;
					}
				}
			}

			numCoins[i] = curBest;

			if ( numCoins[i] > stampsPerEnvelope ) {
				return i - 1;
			}
		}

		return 1;
	}

	private static class NKResult {
		private List<Integer> denoms;
		private int max;

		public List<Integer> getDenoms() {
			return denoms;
		}

		public void setDenoms( List<Integer> denoms ) {
			this.denoms = denoms;
		}

		public int getMax() {
			return max;
		}

		public void setMax( int max ) {
			this.max = max;
		}

		public String toString() {
			StringBuilder buffer = new StringBuilder( 64 );

			for ( int d : denoms ) {
				buffer.append( String.format( "%3d", d ) );
			}

			buffer.append( " ->" ).append( String.format( "%3d", max ) );
			return buffer.toString();
		}

	}

	
	
	private static final class Stamps {
		private List<Integer> stamps = new ArrayList<Integer>();
		private int max;
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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
