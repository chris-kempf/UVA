package com.kempf.uva190;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		while ( ( input = readNextNonEmptyLine() ) != null ) {
			data = new StringTokenizer( input );

			Point A = new Point( Double.parseDouble( data.nextToken() ), Double.parseDouble( data.nextToken() ) );
			Point B = new Point( Double.parseDouble( data.nextToken() ), Double.parseDouble( data.nextToken() ) );
			Point C = new Point( Double.parseDouble( data.nextToken() ), Double.parseDouble( data.nextToken() ) );
		}
	}

	private static class CircleEquation {
		
		public CircleEquation( Point one, Point two ) {
			
		}
	}
	
	private static class Point {
		private double x;
		private double y;

		public Point( double x, double y ) {
			this.x = x;
			this.y = y;
		}

		public double getX() {
			return x;
		}

		public double getY() {
			return y;
		}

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
