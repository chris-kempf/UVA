package com.kempf.uva10886;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main2 {
	private static final double EPS = 1e-8;
	private static final double Z = 1.0 / ( 1l << 32 );
	private static final long MASK = ( 1l << 32 ) - 1;

	private StringBuilder buffer = new StringBuilder( 16384 );
	private BigInteger seed;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		double rand;
		Set<Double> seen = new HashSet<Double>();
		Set<String> seenstr = new HashSet<String>();
		List<Double> rands = new ArrayList<Double>();
		for ( int i = 1; i <= cases; ++i ) {
			int N = reader.nextInt();
			seed = BigInteger.valueOf( reader.nextLong() );
			rands.clear();
			seen.clear();
			double runningTotal = 0.0;

			while ( true ) {
				rand = next();
				String str = String.format( "%.5f", rand );

				if ( rands.size() >= N || Math.abs( rand ) < EPS || seenstr.contains( str ) ) {
					System.out.println( rands.size() );
					break;
				}

				runningTotal += rand;
				rands.add( rand );
				seen.add( rand );
				seenstr.add( str );
			}

			std( i, rands, N, runningTotal );
		}

		System.out.print( buffer );
	}

	private void std( int serial, List<Double> rands, int N, double runningTotal ) {
		double avg = runningTotal / N;
		double sqres = 0.0;

		for ( int i = 0, lim = rands.size(); i < lim; ++i ) {
			double dif = rands.get( i ) - avg;
			sqres += dif * dif;
		}

		int left = N - rands.size();
		sqres += left * ( avg * avg );
		buffer.append( String.format( "Case #%d %.5f%n", serial, Math.sqrt( sqres / N ) ) );
	}

	private double next() {
		seed = seed.shiftRight( 16 );
		seed = seed.and( BigInteger.valueOf( MASK ) );
		seed = seed.multiply( seed );
		BigDecimal d = BigDecimal.valueOf( Z );
		return new BigDecimal( seed ).multiply( d ).doubleValue();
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
