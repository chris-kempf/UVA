package com.kempf.uva10341;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 10E-8;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		double p;

		while ( ( p = reader.nextInt() ) != InputReader.EOF ) {
			double q = reader.nextInt();
			double r = reader.nextInt();
			double s = reader.nextInt();
			double t = reader.nextInt();
			double u = reader.nextInt();

			JackedExpression jack = new JackedExpression( p, q, r, s, t, u );

			if ( jack.hasRoot() ) {
				double left = 0.0;
				double right = 1.0;
				double root = Double.NaN;

				while ( Math.abs( left - right ) > EPS ) {
					double mid = ( left + right ) / 2.0;

					if ( jack.bracketsRoot( left, mid ) ) {
						right = mid;
					} else if ( jack.bracketsRoot( mid, right ) ) {
						left = mid;
					} else {
						root = mid;
					}
				}

				if ( Double.isNaN( root ) ) {
					root = ( left + right ) / 2.0;
				}
				System.out.println( String.format( "%.4f", root ) );
			} else {
				System.out.println( "No solution" );
			}
		}
	}

	private static class JackedExpression {
		private double p;
		private double q;
		private double r;
		private double s;
		private double t;
		private double u;

		public JackedExpression( double p, double q, double r, double s, double t, double u ) {
			this.p = p;
			this.q = q;
			this.r = r;
			this.s = s;
			this.t = t;
			this.u = u;
		}

		public double evaluate( double x ) {
			return p * Math.pow( Math.E, -x ) + q * Math.sin( x ) + r * Math.cos( x ) + s * Math.tan( x ) + t * x * x + u;
		}

		private boolean bracketsRoot( double x1, double x2 ) {
			int x1sig = (int) Math.signum( evaluate( x1 ) );
			int x2sig = (int) Math.signum( evaluate( x2 ) );

			return x1sig * x2sig <= 0.0;
		}

		public boolean hasRoot() {
			return bracketsRoot( 0.0, 1.0 );
		}

	}

	static class InputReader {
		public static final int EOF = -1000;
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
				return EOF;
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
