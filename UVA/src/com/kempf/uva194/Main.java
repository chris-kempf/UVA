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
		Triangle triangle = new Triangle( inputs );
		TriangleParamResult result = triangle.getResult();

		switch ( result ) {
			case Invalid :
				System.out.println( result.getResultDesc() );
				break;
			case Multiple :
				System.out.println( result.getResultDesc() );
				break;
			default:
				System.out.println( triangle.toString() );
		}
	}

	private static enum TriangleParamResult {
		Invalid( "Invalid input." ), Multiple( "More than one solution." ), Solo( "Yay!" );

		private String desc;

		public String getResultDesc() {
			return desc;
		}

		private TriangleParamResult( String desc ) {
			this.desc = desc;
		}
	}

	private static class Triangle {
		private static final double EPS = 10e-7;
		private static final double PI2 = Math.PI / 2.0;

		private double a;
		private double b;
		private double c;
		private double alpha;
		private double beta;
		private double gamma;
		private TriangleParamResult result;

		public Triangle( List<Double> params ) {
			a = params.get( 0 );
			alpha = params.get( 1 );
			b = params.get( 2 );
			beta = params.get( 3 );
			c = params.get( 4 );
			gamma = params.get( 5 );

			init();
		}

		public TriangleParamResult getResult() {
			return result;
		}

		@Override
		public String toString() {
			StringBuilder buffer = new StringBuilder( 128 );

			buffer.append( a ).append( ' ' );
			buffer.append( alpha ).append( ' ' );
			buffer.append( b ).append( ' ' );
			buffer.append( beta ).append( ' ' );
			buffer.append( c ).append( ' ' );
			buffer.append( gamma );

			return buffer.toString();
		}

		private void init() {
			boolean keepCalcing = false;

			do {
				keepCalcing = compute();
			} while ( keepCalcing );

			checkTriangle();
		}

		private void checkTriangle() {
			if ( isUnset( a ) && isUnset( b ) && isUnset( c ) && !isUnset( alpha ) && !isUnset( beta ) && !isUnset( gamma ) ) {
				result = TriangleParamResult.Multiple;
			} else if ( isUnset( a ) || isUnset( b ) || isUnset( c ) || isUnset( alpha ) || isUnset( beta ) || isUnset( gamma ) ) {
				result = TriangleParamResult.Invalid;
			} else if ( Math.abs( alpha + beta + gamma - Math.PI ) > EPS || !allRatiosCheck() ) {
				result = TriangleParamResult.Invalid;
			} else {
				result = TriangleParamResult.Solo;
			}
		}

		private boolean allRatiosCheck() {
			double sinAlpha = Math.sin( alpha );
			double sinBeta = Math.sin( beta );
			double sinGamma = Math.sin( gamma );

			double aOverSinAlpha = a / sinAlpha;
			double bOverSinBeta = b / sinBeta;
			double cOverSinGamma = c / sinGamma;
			return Math.abs( aOverSinAlpha - bOverSinBeta ) < EPS && Math.abs( aOverSinAlpha - cOverSinGamma ) < EPS
					&& Math.abs( bOverSinBeta - cOverSinGamma ) < EPS;
		}

		private boolean compute() {
			return computeFromTwoAngles() || computeFromTwoSidesAndOppositeAngle() || computeFromAllThreeSides() || computeFromTwoSidesAndTwoAngles()
					|| computeFromTwoAnglesAndAnySide();
		}

		private boolean computeFromTwoAnglesAndAnySide() {
			if ( isUnset( b ) && !isUnset( beta ) && !isUnset( alpha ) && !isUnset( a ) ) {
				b = a * Math.sin( beta ) / Math.sin( alpha );
				return true;
			}

			if ( isUnset( b ) && !isUnset( beta ) && !isUnset( gamma ) && !isUnset( c ) ) {
				b = c * Math.sin( beta ) / Math.sin( gamma );
				return true;
			}

			if ( isUnset( a ) && !isUnset( alpha ) && !isUnset( beta ) && !isUnset( b ) ) {
				a = b * Math.sin( alpha ) / Math.sin( beta );
				return true;
			}

			if ( isUnset( a ) && !isUnset( alpha ) && !isUnset( gamma ) && !isUnset( c ) ) {
				a = c * Math.sin( gamma ) / Math.sin( alpha );
				return true;
			}

			if ( isUnset( c ) && !isUnset( gamma ) && !isUnset( beta ) && !isUnset( b ) ) {
				c = b * Math.sin( gamma ) / Math.sin( beta );
				return true;
			}

			if ( isUnset( c ) && !isUnset( gamma ) && !isUnset( alpha ) && !isUnset( a ) ) {
				c = a * Math.sin( gamma ) / Math.sin( alpha );
				return true;
			}

			return false;
		}

		private boolean computeFromTwoAngles() {
			if ( isUnset( alpha ) && !isUnset( beta ) && !isUnset( gamma ) ) {
				alpha = Math.PI - beta - gamma;
				return true;
			}

			if ( isUnset( beta ) && !isUnset( alpha ) && !isUnset( gamma ) ) {
				beta = Math.PI - alpha - gamma;
				return true;
			}

			if ( isUnset( gamma ) && !isUnset( alpha ) && !isUnset( beta ) ) {
				gamma = Math.PI - alpha - beta;
				return true;
			}

			return false;
		}

		private boolean computeFromTwoSidesAndTwoAngles() {
			if ( isUnset( a ) && !isUnset( b ) && !isUnset( c ) && !isUnset( beta ) && !isUnset( gamma ) ) {
				a = b * Math.cos( gamma ) + c * Math.cos( beta );
				return true;
			}

			if ( isUnset( b ) && !isUnset( a ) && !isUnset( c ) && !isUnset( alpha ) && !isUnset( gamma ) ) {
				b = a * Math.cos( gamma ) + c * Math.cos( alpha );
				return true;
			}

			if ( isUnset( c ) && !isUnset( a ) && !isUnset( b ) && !isUnset( alpha ) && !isUnset( beta ) ) {
				c = a * Math.cos( beta ) + b * Math.cos( alpha );
				return true;
			}

			return false;
		}

		private boolean computeFromAllThreeSides() {
			if ( !isUnset( a ) && !isUnset( b ) && !isUnset( c ) ) {
				double asq = a * a;
				double bsq = b * b;
				double csq = c * c;

				if ( isUnset( alpha ) ) {
					alpha = Math.acos( ( asq - bsq - csq ) / ( -2.0 * b * c ) ) + PI2;
					return true;
				}

				if ( isUnset( beta ) ) {
					beta = Math.acos( ( bsq - asq - csq ) / ( -2.0 * a * c ) ) + PI2;
					return true;
				}

				if ( isUnset( gamma ) ) {
					gamma = Math.acos( ( csq - asq - bsq ) / ( -2.0 * a * b ) ) + PI2;
					return true;
				}
			}

			return false;
		}

		private boolean computeFromTwoSidesAndOppositeAngle() {
			if ( isUnset( alpha ) && !isUnset( a ) && !isUnset( b ) && !isUnset( beta ) ) {
				alpha = Math.asin( a * Math.sin( beta ) / b ) + PI2;
				return true;
			}

			if ( isUnset( alpha ) && !isUnset( a ) && !isUnset( c ) && !isUnset( gamma ) ) {
				alpha = Math.asin( a * Math.sin( gamma ) / c ) + PI2;
				return true;
			}

			if ( isUnset( beta ) && !isUnset( b ) && !isUnset( a ) && !isUnset( alpha ) ) {
				beta = Math.asin( b * Math.sin( alpha ) / a ) + PI2;
				return true;
			}

			if ( isUnset( beta ) && !isUnset( b ) && !isUnset( c ) && !isUnset( gamma ) ) {
				beta = Math.asin( b * Math.sin( gamma ) / c ) + PI2;
				return true;
			}

			if ( isUnset( gamma ) && !isUnset( c ) && !isUnset( a ) && !isUnset( alpha ) ) {
				gamma = Math.asin( c * Math.sin( alpha ) / a ) + PI2;
				return true;
			}

			if ( isUnset( gamma ) && !isUnset( c ) && !isUnset( b ) && !isUnset( beta ) ) {
				gamma = Math.asin( c * Math.sin( beta ) / b ) + PI2;
				return true;
			}

			return false;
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
