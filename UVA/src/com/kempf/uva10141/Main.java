package com.kempf.uva10141;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		int rfpId = 1;
		boolean printedOne = false;
		while ( ( input = Main.readln() ) != null ) {
			data = new StringTokenizer( input );

			int req = Integer.parseInt( data.nextToken() );
			int props = Integer.parseInt( data.nextToken() );

			if ( req == 0 && props == 0 ) {
				break;
			}

			if ( printedOne ) {
				System.out.println();
			}

			for ( int i = 0; i < req; ++i ) {
				Main.readln();
			}

			List<Proposal> proposals = new ArrayList<Proposal>();
			for ( int p = 0; p < props; ++p ) {
				String name = Main.readln();

				data = new StringTokenizer( Main.readln() );
				double cost = Double.parseDouble( data.nextToken() );
				int metReqs = Integer.parseInt( data.nextToken() );

				for ( int k = 0; k < metReqs; ++k ) {
					Main.readln();
				}

				proposals.add( new Proposal( name, p, metReqs, cost ) );
			}

			process( proposals, rfpId );
			++rfpId;
			printedOne = true;
		}
	}

	private void process( List<Proposal> proposals, int rfpId ) {
		Collections.sort( proposals );
		System.out.println( String.format( "RFP #%d", rfpId ) );
		System.out.println( proposals.get( 0 ).name );
	}

	private static class Proposal implements Comparable<Proposal> {
		private String name;
		private int id;
		private int reqCount;
		private double cost;

		public Proposal( String name, int id, int reqCount, double cost ) {
			this.name = name;
			this.id = id;
			this.reqCount = reqCount;
			this.cost = cost;
		}

		@Override
		public int compareTo( Proposal o ) {
			int reqDif = o.reqCount - reqCount;

			if ( reqDif != 0 ) {
				return reqDif;
			}

			double rawCostDif = cost - o.cost;
			int costDif = 1;
			if ( Math.abs( rawCostDif ) < 10e-8 ) {
				costDif = 0;
			} else if ( costDif > 0.0 ) {
				costDif = -1;
			}

			if ( costDif != 0 ) {
				return costDif;
			}

			return id - o.id;
		}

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
