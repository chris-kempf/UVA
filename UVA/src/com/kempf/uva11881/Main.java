package com.kempf.uva11881;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 0.0001;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		double[] cf = new double[ 10 ];
		int t;

		while ( ( t = reader.nextInt() ) != 0 ) {
			int cf0 = reader.nextInt();

			for ( int i = 0; i < t; ++i ) {
				cf[i] = reader.nextInt();
			}

			calcIRR( cf0, cf, t );
		}
	}

	private void calcIRR( double cf0, double[] cf, int t ) {
		double left = -0.999;
		double right = 10000 * ( t + 1 );

		while ( left < right ) {
			double mid = ( left + right ) / 2.0;
			double val = irr( mid, cf, t );

			if ( Math.abs( cf0 + val ) < EPS ) {
				left = mid;
				break;
			}

			if ( cf0 + val < 0.0 ) {
				right = mid - EPS;
			} else {
				left = mid + EPS;
			}
		}

		System.out.println( String.format( "%.2f", left ) );
	}

	private double irr( double irr, double[] cf, int t ) {
		double val = 0.0;
		double oneIrrDx = 1.0 + irr;
		double oneIrr = oneIrrDx;

		for ( int i = 0; i < t; ++i ) {
			val += cf[i] / oneIrr;
			oneIrr *= oneIrrDx;
		}

		return val;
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
