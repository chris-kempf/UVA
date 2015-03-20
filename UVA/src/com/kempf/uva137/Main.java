package com.kempf.uva137;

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

		while ( ( input = Main.readln() ) != null ) {
			data = new StringTokenizer( input );
			ConvexPolygon one = loadPolygon( data );
			data = new StringTokenizer( Main.readln() );
			ConvexPolygon two = loadPolygon( data );

			calcArea( one, two );
		}
	}

	private void calcArea( ConvexPolygon one, ConvexPolygon two ) {

	}

	private ConvexPolygon loadPolygon( StringTokenizer data ) {
		ConvexPolygon polygon = new ConvexPolygon();

		int points = Integer.parseInt( data.nextToken() );
		for ( int i = 0; i < points; ++i ) {
			polygon.addPoint( new Point( Integer.parseInt( data.nextToken() ), Integer.parseInt( data.nextToken() ) ) );
		}

		return polygon;
	}

	private static class ConvexPolygon {
		private List<Point> corners = new ArrayList<Point>();

		public void addPoint( Point point ) {
			corners.add( point );
		}
	}

	private static class Point {
		private int x;
		private int y;

		public Point( int x, int y ) {
			this.x = x;
			this.y = y;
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
