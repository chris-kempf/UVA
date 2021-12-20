package com.kempf.uva11692;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 1e-8;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			calc( reader.nextDouble(), reader.nextDouble(), reader.nextDouble(), reader.nextDouble(), reader.nextDouble() );
		}

		System.out.print( buffer );
	}

	private void calc( double leakHeight, double leakRate, double rainDuration, double measuringLapse, double waterHeight ) {
		if ( waterHeight < leakHeight ) {
			formatDouble( waterHeight, waterHeight );
		} else if ( Math.abs( leakHeight - waterHeight ) < EPS ) {
			formatDouble( waterHeight, maxRainForHeight( leakHeight, leakRate, rainDuration, measuringLapse, waterHeight ) );
		} else {
			double rain = maxRainForHeight( leakHeight, leakRate, rainDuration, measuringLapse, waterHeight );
			formatDouble( rain, rain );
		}

		buffer.append( '\n' );
	}

	private double maxRainForHeight( double leakHeight, double leakRate, double rainDuration, double measuringLapse, double waterHeight ) {
		double left = 0.0;
		double right = 100_000_000.0;

		while ( Math.abs( left - right ) > EPS ) {
			double mid = ( left + right ) / 2.0;

			double height = this.heightAtEndOfRain( mid, rainDuration, leakHeight, leakRate );
			height = Math.max( leakHeight, height - measuringLapse * leakRate );
			if ( height > waterHeight ) {
				right = mid;
			} else {
				left = mid;
			}
		}

		return left;
	}

	private double heightAtEndOfRain( double totalRain, double rainDuration, double leakHeight, double leakRate ) {
		double rate = totalRain / rainDuration;
		double timeToFull = leakHeight / rate;

		return leakHeight + ( rainDuration - timeToFull ) * ( rate - leakRate );
	}

	private void formatDouble( double min, double max ) {
		buffer.append( String.format( "%.10f %.10f", min, max ) );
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
