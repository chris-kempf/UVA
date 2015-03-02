package com.kempf.uva121;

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

		while ( ( input = Main.readln() ) != null ) {
			data = new StringTokenizer( input );

			double a = Double.parseDouble( data.nextToken() );
			double b = Double.parseDouble( data.nextToken() );

			List<PackingConfiguration> results = getResults( a, b );
			Collections.sort( results );
			PackingConfiguration result = results.get( 2 );
			System.out.println( result.pipes + " " + result.type );
		}
	}

	private List<PackingConfiguration> getResults( double a, double b ) {
		List<PackingConfiguration> results = new ArrayList<PackingConfiguration>();

		results.add( new PackingConfiguration( (int) a * (int) b, PackType.grid ) );
		results.add( getSkew( a, b ) );
		results.add( getSkew( b, a ) );

		return results;
	}

	private PackingConfiguration getSkew( double a, double b ) {
		int x = (int) Math.floor( a );
		int y = (int) ( 1 + Math.floor( ( b - 1 ) / ( Math.sqrt( 3 ) / 2 ) ) );
		int x2;
		if ( a - (float) x >= 0.5 ) {
			x2 = x;
		} else {
			x2 = x - 1;
		}

		if ( y % 2 == 0 ) {
			return new PackingConfiguration( ( y / 2 ) * ( x + x2 ), PackType.skew );
		} else {
			return new PackingConfiguration( ( y / 2 ) * ( x + x2 ) + x, PackType.skew );
		}
	}

	private static enum PackType {
		grid, skew
	}

	private static class PackingConfiguration implements Comparable<PackingConfiguration> {
		private int pipes;
		private PackType type;

		public PackingConfiguration( int pipes, PackType type ) {
			this.pipes = pipes;
			this.type = type;
		}

		@Override
		public int compareTo( PackingConfiguration o ) {
			int dif = pipes - o.pipes;

			if ( dif == 0 ) {
				return o.type == PackType.grid ? -1 : 1;
			}

			return dif;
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
