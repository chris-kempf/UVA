package com.kempf.uva10341;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class CopyOfMain {
	private static final double EPS = 10E-6;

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
				JackedExpressionDy jacky = new JackedExpressionDy( p, q, r, s, t, u );
				double x = 0.0;

				if ( Math.abs( jack.evaluate( 0.0 ) ) < EPS ) {
					x = 0.0;
				} else if ( Math.abs( jack.evaluate( 1.0 ) ) < EPS ) {
					x = 1.0;
				} else {
					for ( double in = 0.10; in < 1.1; in += 0.1 ) {
						int its = 0;
						x = in;

						while ( true ) {
							double xn = x - jack.evaluate( x ) / jacky.evaluate( x );

							if ( Math.abs( x - xn ) < EPS ) {
								x = xn;
								break;
							}

							x = xn;
							++its;

							if ( its > 100 ) {
								break;
							}
						}

						if ( its <= 100 && x >= 0.0 && x <= 1.0 ) {
							break;
						}
					}
				}

				System.out.println( String.format( "%.4f", x ) );
			} else {
				System.out.println( "No solution" );
			}
		}
	}

	private static class JackedExpressionDy {
		private double p;
		private double q;
		private double r;
		private double s;
		private double t;
		private double u;

		public JackedExpressionDy( double p, double q, double r, double s, double t, double u ) {
			this.p = p;
			this.q = q;
			this.r = r;
			this.s = s;
			this.t = t;
			this.u = u;
		}

		public double evaluate( double x ) {
			return -p * Math.pow( Math.E, -x ) + q * Math.cos( x ) + r - Math.sin( x ) + s * 1 / Math.sin( x ) + 2 * t * x;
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

		public boolean hasRoot() {
			return evaluate( 0.0 ) * evaluate( 1.0 ) <= 0.0;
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
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
