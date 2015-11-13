package com.kempf.uva10382;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 1e-9;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int n = reader.nextInt();

			if ( n == -1 ) {
				break;
			}

			double length = reader.nextInt();
			double width = reader.nextInt();

			List<Sprinkler> sprinklers = new ArrayList<Sprinkler>();
			for ( int i = 0; i < n; ++i ) {
				Sprinkler sp = new Sprinkler( reader.nextDouble(), reader.nextDouble(), width );

				if ( !sp.useless ) {
					sprinklers.add( sp );
				}
			}

			Collections.sort( sprinklers );
			buffer.append( water( sprinklers, length ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static boolean eq( double x1, double x2, double EPS ) {
		return Math.abs( x1 - x2 ) < EPS;
	}

	public int water( List<Sprinkler> sprinks, double length ) {
		int N = sprinks.size();
		double rightx = 0.0;
		int idx = 0;
		int sprinklers = 0;
		boolean sprinkled = true;

		while ( rightx < length && sprinkled ) {
			sprinkled = false;
			int activeidx = idx;
			double farthestRight = 0.0;

			for ( int k = idx; k < N; ++k ) {
				Sprinkler next = sprinks.get( k );

				if ( next.leftx <= rightx || eq( next.leftx, rightx, EPS ) ) {
					if ( next.rightx > rightx && next.rightx > farthestRight ) {
						activeidx = k;
						farthestRight = next.rightx;
						sprinkled = true;
					}
				}
			}

			++sprinklers;
			rightx = farthestRight;
			idx = activeidx;
		}

		if ( !sprinkled ) {
			return -1;
		}

		return sprinklers;
	}

	private static class Sprinkler implements Comparable<Sprinkler> {
		private double x;
		private double r;
		private double leftx;
		private double rightx;
		private boolean useless = false;

		public Sprinkler( double x, double r, double width ) {
			this.x = x;
			this.r = r;

			init( width );
		}

		private void init( double width ) {
			double dist = r * r - ( width / 2.0 ) * ( width / 2.0 );

			if ( dist < 0.0 ) {
				useless = true;
			}

			double delx = Math.sqrt( dist );
			leftx = x - delx;
			rightx = x + delx;
		}

		@Override
		public int compareTo( Sprinkler o ) {
			double dif = leftx - o.leftx;

			if ( Math.abs( dif ) < EPS ) {
				return 0;
			}

			return dif < 0 ? -1 : 1;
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
