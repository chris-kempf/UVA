package com.kempf.algo.worldcode.week23.C;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class SolutionOrig {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		double x0 = reader.nextInt();
		double y0 = reader.nextInt();
		double a = reader.nextInt();
		double b = reader.nextInt();

		double m = b / a;
		double mperp = -a / b;
		double M0 = mperp * -x0 + y0;
		double xintersect = M0 / ( m - mperp );

		double k = xintersect / a;
		System.out.println( String.format( "%.12f", k ) );

		double yintersect = m * xintersect;
		double dely = y0 - yintersect;
		double n = dely / b;

		if ( Math.abs( n ) < 1e-4 ) {
			n = 0.0;
		}

		System.out.println( String.format( "%.12f", n ) );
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

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new SolutionOrig().solve();
	}

}
