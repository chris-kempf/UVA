package com.kempf.uva10215;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			double l = reader.nextDouble();

			if ( l < 0.0 ) {
				break;
			}

			double w = reader.nextDouble();
			optimize( l, w );
		}

		System.out.print( buffer );
	}

	private void optimize( double l, double w ) {
		double c = l * w;
		double b = ( -2 * l + -2 * w ) * 2;
		double a = 12;
		double worst = Math.min( l, w ) / 2.0;

		double sol = solve( a, b, c, true );
		if ( sol < 0.0 || sol >= worst || Math.abs( sol - worst ) < 10e-8 ) {
			sol = solve( a, b, c, false );
		}

		buffer.append( String.format( "%.3f %.3f %.3f\n", sol, 0.0, Math.min( l, w ) / 2.0 ) );
	}

	private double solve( double a, double b, double c, boolean add ) {
		double bsq = b * b;
		double dis = Math.sqrt( bsq - ( 4 * a * c ) );

		if ( add ) {
			return ( -b + dis ) / ( 2 * a );
		} else {
			return ( -b - dis ) / ( 2 * a );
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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
