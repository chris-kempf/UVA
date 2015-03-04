package com.kempf.uva194;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		StringTokenizer data;
		int numParameterSets = Integer.parseInt( Main.readln() );
		int numParameterSetsProcessed = 0;

		List<Double> inputs = new ArrayList<Double>();

		while ( numParameterSetsProcessed != numParameterSets ) {
			data = new StringTokenizer( Main.readln() );

			while ( data.hasMoreElements() ) {
				inputs.add( Double.parseDouble( data.nextToken() ) );

				if ( inputs.size() == 6 ) {
					processTriangle( inputs );
					inputs.clear();
					++numParameterSetsProcessed;
				}
			}
		}
	}

	private void processTriangle( List<Double> inputs ) {

	}

	private static enum TriangleParamResults {
		Invalid( "Invalid input." ), Multiple( "More than one solution." ), Solo( "Yay!" );

		private String desc;

		public String getResultDesc() {
			return desc;
		}

		private TriangleParamResults( String desc ) {
			this.desc = desc;
		}
	}

	private static class Triangle {
		private static final double EPS = 10e-7;
		private static final double UNSET = -1.0;

		private double a;
		private double b;
		private double c;
		private double alpha;
		private double beta;
		private double gamma;

		public Triangle( List<Double> params ) {
			a = params.get( 0 );
			alpha = params.get( 1 );
			b = params.get( 2 );
			beta = params.get( 3 );
			c = params.get( 4 );
			gamma = params.get( 5 );

			init();
		}

		private void init() {
			computeFromTwoSidesAndOppositeAngle();

		}

		private boolean computeFromTwoSidesAndOppositeAngle() {
			if ( isUnset( alpha ) && !isUnset( a ) && !isUnset( c ) ) {
				alpha = Math.atan( a / c ) + Math.PI / 2.0;
				return true;
			}

			if ( isUnset( alpha ) && !isUnset( a ) && !isUnset( c ) ) {
				alpha = Math.atan( a / c ) + Math.PI / 2.0;
				return true;
			}
			
			return false;
		}

		private void computeA() {
			if ( !isUnset( b ) && !isUnset( beta ) && !isUnset( alpha ) ) {
				a = Math.sin( alpha ) * b / Math.sin( beta );
			}

			if ( !isUnset( b ) && !isUnset( c ) && !isUnset( alpha ) ) {
				a = Math.sqrt( b * b + c * c - 2.0 * b * c * Math.cos( alpha ) );
			}

			if ( !isUnset( b ) && !isUnset( c ) && !isUnset( gamma ) && !isUnset( beta ) ) {
				a = b * Math.cos( gamma ) + c * Math.cos( beta );
			}
		}

		private void calcAnglesFromSides() {
			if ( isUnset( alpha ) && !isUnset( a ) && !isUnset( c ) ) {
				alpha = Math.atan( a / c ) + Math.PI / 2.0;
			}

			if ( isUnset( alpha ) && !isUnset( a ) && !isUnset( b ) ) {
				alpha = Math.asin( a / b ) + Math.PI / 2.0;
			}

			if ( isUnset( alpha ) && !isUnset( a ) && !isUnset( b ) ) {

			}
		}

		private boolean isUnset( double field ) {
			return Math.abs( 1.0 + field ) < EPS;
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
