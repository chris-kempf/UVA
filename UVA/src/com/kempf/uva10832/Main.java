package com.kempf.uva10832;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private List<Buoy> bs;
	private double tripDist;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int serial = 1;

		while ( true ) {
			int fuel = reader.nextInt();
			int burnRate = reader.nextInt();
			int speed = reader.nextInt();
			int buoys = reader.nextInt();

			if ( fuel == 0 && burnRate == 0 && speed == 0 && buoys == 0 ) {
				break;
			}

			buffer.append( "Mission " ).append( serial++ ).append( ": " );
			bs = new ArrayList<Buoy>();
			for ( int b = 0; b < buoys; ++b ) {
				bs.add( new Buoy( reader.nextInt(), reader.nextInt(), reader.nextInt() ) );
			}

			List<Buoy> course = plotCourse();
			Buoy current = new Buoy( 0, 0, 1 );

			double fuelAvailable = fuel;
			double brps = burnRate;
			double lyps = speed;
			double distTraveled = 0.0;
			double elapsedTime = 0.0;
			boolean succeeded = true;

			for ( int i = 0; i < buoys && succeeded; ++i ) {
				Buoy next = course.get( i );
				double distToNextBuoy = current.dist( next );
				double time = distToNextBuoy / lyps;
				double fuelused = brps * time;

				if ( fuelused > fuelAvailable ) {
					succeeded = false;
					double timeLeft = fuelAvailable / brps;
                    distTraveled += timeLeft * lyps;
				} else {
					fuelAvailable -= fuelused;
					current = next;
					distTraveled += distToNextBuoy;
					elapsedTime += time;
				}
			}

			if ( succeeded ) {
				buffer.append( "SUCCESS!! Time: " ).append( String.format( "%.2f", elapsedTime ) ).append( "  Traveled: " )
						.append( String.format( "%.2f", tripDist ) ).append( "  Fuel Left: " ).append( String.format( "%.2f", fuelAvailable ) );
			} else {
				buffer.append( "FAILURE!! Traveled: " ).append( String.format( "%.2f", distTraveled ) ).append( "  From Home: " )
						.append( String.format( "%.2f", tripDist - distTraveled ) );
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private List<Buoy> plotCourse() {
		List<Buoy> course = new ArrayList<Buoy>();
		boolean[] seen = new boolean[ bs.size() ];
		int buoys = seen.length;
		Buoy current = new Buoy( 0, 0, 1 );
		tripDist = 0.0;

		while ( course.size() != buoys ) {
			double dist = Double.MAX_VALUE;
			int bestidx = -1;

			for ( int i = 0; i < buoys; ++i ) {
				if ( !seen[i] ) {
					double cur = current.dist( bs.get( i ) );

					if ( Math.abs( cur - dist ) < 1e-9 ) {
						continue;
					}
					if ( cur < dist ) {
						bestidx = i;
						dist = cur;
					}
				}
			}

			tripDist += dist;
			current = bs.get( bestidx );
			course.add( current );
			seen[bestidx] = true;
		}

		return course;
	}

	private static class Buoy {
		private double x;
		private double y;
		private double z;

		public Buoy( double x, double y, double z ) {
			this.x = x;
			this.y = y;
			this.z = z;
		}

		public double dist( Buoy o ) {
			return Math.sqrt( ( x - o.x ) * ( x - o.x ) + ( y - o.y ) * ( y - o.y ) + ( z - o.z ) * ( z - o.z ) );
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
		new Main().solve();
	}

}
