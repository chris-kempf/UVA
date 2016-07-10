package com.kempf.uva10466;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main2 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int P;

		while ( ( P = reader.nextInt() ) != -1 ) {
			int time = reader.nextInt();
			double loc = 0.0;

			for ( int p = 0; p < P; ++p ) {
				loc += distAtT( reader.nextDouble(), reader.nextInt(), time );

				if ( p > 0 ) {
					buffer.append( ' ' );
				}

				buffer.append( String.format( "%.4f", Math.abs( loc ) ) );
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private double distAtT( double r, int tr, int time ) {
		int normalized = time % tr;
		double theta = ( (double) normalized / (double) tr ) * Math.PI * 2;
		double x = Math.cos( theta );
       
		return x * r;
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
		new Main2().solve();
	}

}
