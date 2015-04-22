package com.kempf.uva10901;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		Queue<Car> left = new LinkedList<Car>();
		Queue<Car> right = new LinkedList<Car>();

		for ( int i = 0; i < cases; ++i ) {
			int capacity = reader.nextInt();
			int crossTime = reader.nextInt();
			int cars = reader.nextInt();

			for ( int j = 0; j < cars; ++j ) {
				int timeOfNextCarArrival = reader.nextInt();

				if ( "right".equals( reader.next() ) ) {
					right.add( new Car( timeOfNextCarArrival, j ) );
				} else {
					left.add( new Car( timeOfNextCarArrival, j ) );
				}
			}

			ferry( left, right, crossTime, capacity );
			if ( i < cases - 1 ) {
				System.out.println();
			}
		}
	}

	private void ferry( Queue<Car> left, Queue<Car> right, int crossTime, int capacity ) {
		List<Car> cars = new ArrayList<Car>( left.size() + right.size() );
		int time = 0;
		boolean onLeft = true;

		while ( !( left.isEmpty() && right.isEmpty() ) ) {
			if ( !left.isEmpty() && !right.isEmpty() ) {
				int nextLeft = left.peek().waitStart;
				int nextRight = right.peek().waitStart;

				if ( onLeft && nextLeft <= time ) {
					drainQueue( left, cars, time, crossTime, capacity );
				} else if ( onLeft && nextRight > nextLeft ) {
					if ( nextLeft > time ) {
						time = nextLeft;
					}
					drainQueue( left, cars, time, crossTime, capacity );
				} else if ( onLeft && nextRight < nextLeft ) {
					if ( nextRight > time ) {
						time = nextRight;
					}
				} else if ( onLeft && nextRight == nextLeft ) {
					time = nextLeft;
					drainQueue( left, cars, time, crossTime, capacity );
				} else if ( !onLeft && nextRight <= time ) {
					drainQueue( right, cars, time, crossTime, capacity );
				} else if ( !onLeft && nextLeft > nextRight ) {
					if ( nextRight > time ) {
						time = nextRight;
					}
					drainQueue( right, cars, time, crossTime, capacity );
				} else if ( !onLeft && nextLeft < nextRight ) {
					if ( nextLeft > time ) {
						time = nextLeft;
					}
				} else if ( !onLeft && nextRight == nextLeft ) {
					time = nextRight;
					drainQueue( right, cars, time, crossTime, capacity );
				}
			} else if ( left.isEmpty() ) {
				if ( !onLeft ) {
					if ( right.peek().waitStart <= time ) {
						drainQueue( right, cars, time, crossTime, capacity );
					} else {
						if ( right.peek().waitStart > time ) {
							time = right.peek().waitStart;
						}
						drainQueue( right, cars, time, crossTime, capacity );
					}
				} else {
					if ( right.peek().waitStart > time ) {
						time = right.peek().waitStart;
					}
				}
			} else if ( right.isEmpty() ) {
				if ( onLeft ) {
					if ( left.peek().waitStart <= time ) {
						drainQueue( left, cars, time, crossTime, capacity );
					} else {
						if ( left.peek().waitStart > time ) {
							time = left.peek().waitStart;
						}
						drainQueue( left, cars, time, crossTime, capacity );
					}
				} else {
					if ( left.peek().waitStart > time ) {
						time = left.peek().waitStart;
					}
				}
			}

			time += crossTime;
			onLeft = !onLeft;
		}

		printCars( cars );
	}

	private void printCars( List<Car> cars ) {
		Collections.sort( cars );

		for ( Car car : cars ) {
			System.out.println( car.arrived );
		}
	}

	private void drainQueue( Queue<Car> q, List<Car> cars, int curTime, int crossTime, int capacity ) {
		while ( !q.isEmpty() && q.peek().waitStart <= curTime && capacity > 0 ) {
			Car next = q.remove();
			next.arrived = curTime + crossTime;
			cars.add( next );
			--capacity;
		}
	}

	private static class Car implements Comparable<Car> {
		private int idx;
		private int waitStart;
		private int arrived;

		public Car( int waitStart, int idx ) {
			this.waitStart = waitStart;
			this.idx = idx;
		}

		@Override
		public int compareTo( Car o ) {
			return idx - o.idx;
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
