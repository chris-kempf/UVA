package com.kempf.uva617;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int lights;
		List<TrafficLight> trafficLights = new ArrayList<TrafficLight>();
		List<Integer> speeds = new ArrayList<Integer>();
		int caseId = 1;

		while ( ( lights = reader.nextInt() ) != -1 ) {
			trafficLights.clear();
			speeds.clear();

			for ( int i = 0; i < lights; ++i ) {
				trafficLights.add( new TrafficLight( reader.nextDouble(), reader.nextInt(), reader.nextInt(), reader.nextInt() ) );
			}

			for ( int speed = 30; speed <= 60; ++speed ) {
				boolean valid = true;

				for ( TrafficLight light : trafficLights ) {
					if ( light.colorGivenSpeed( speed ) == LightColor.Red ) {
						valid = false;
						break;
					}
				}

				if ( valid ) {
					speeds.add( speed );
				}
			}

			printRange( speeds, caseId++ );
		}
	}

	private void printRange( List<Integer> speeds, int caseId ) {
		StringBuilder buffer = new StringBuilder( 256 );
		List<Range> ranges = getRanges( speeds );

		buffer.append( "Case " ).append( caseId ).append( ':' );

		if ( ranges.isEmpty() ) {
			buffer.append( " No acceptable speeds." );
		} else {
			for ( Range range : ranges ) {
				buffer.append( ' ' ).append( range.toString() ).append( ',' );
			}

			buffer.setLength( buffer.length() - 1 );
		}

		System.out.println( buffer );
	}

	private List<Range> getRanges( List<Integer> speeds ) {
		List<Range> ranges = new ArrayList<Range>();
		Range current = null;

		for ( int speed : speeds ) {
			if ( current != null && current.doesExtend( speed ) ) {
				current.extendEnd( speed );
			} else {
				current = new Range( speed );
				ranges.add( current );
			}
		}

		return ranges;
	}

	private static class Range {
		private int start;
		private int end;

		public Range( int start ) {
			this.start = start;
			this.end = start;
		}

		@Override
		public String toString() {
			if ( start == end ) {
				return start + "";
			} else {
				return start + "-" + end;
			}
		}

		public boolean doesExtend( int speed ) {
			return speed == end + 1;
		}

		public void extendEnd( int end ) {
			this.end = end;
		}
	}

	private static enum LightColor {
		Green,
		Yellow,
		Red;
	}

	private static class TrafficLight {
		private static double EPS = 10e-8;
		private double loc;
		private int g;
		private int y;
		private int r;

		public TrafficLight( double loc, int g, int y, int r ) {
			this.loc = loc;
			this.g = g;
			this.y = y;
			this.r = r;
		}

		public LightColor colorGivenSpeed( int speed ) {
			double timeHittingLight = loc / (double) speed * 3600;
			double[] lightTimes = new double[] { g, y, r };
			double time = 0.0;
			int timeIdx = 0;
			LightColor color = LightColor.Green;

			while ( true ) {
				time += lightTimes[timeIdx % 3];
				++timeIdx;
				color = LightColor.values()[timeIdx % 3];

				if ( Math.abs( time - timeHittingLight ) < EPS ) {
					if ( color == LightColor.Red ) {
						return LightColor.Yellow;
					}

					return color;
				}

				double nextChangeTime = time + lightTimes[timeIdx % 3];
				if ( Math.abs( nextChangeTime - timeHittingLight ) < EPS ) {
					if ( color == LightColor.Red ) {
						return LightColor.Yellow;
					}
				}

				if ( nextChangeTime > timeHittingLight ) {
					break;
				}
			}

			return color;
		}

	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
