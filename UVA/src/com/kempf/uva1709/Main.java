package com.kempf.uva1709;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	private static final double PI2 = Math.PI * 2.0;
	private StringBuilder buffer = new StringBuilder( 8096 );
	private double ak;
	private double ck;
	private TrigFunction basic = new BasicTrigFunction();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int p = reader.nextInt();

			if ( p == -1 ) {
				break;
			}

			simulate( p, reader.nextInt(), reader.nextInt(), reader.nextInt(), reader.nextInt(), reader.nextInt() );
		}

		System.out.print( buffer );
	}

	private void simulate( double p, double a, double b, double c, double d, int n ) {
		ak = b;
		ck = d;
		double p1 = calcPriceAtK( p, a, c );
		p1 = actual( p );
		double maxLoss = 0.0;
		double maxHigh = p1;
		double maxLow = p1;

		for ( int k = 2; k <= n; ++k ) {
			double next = calcPriceAtK( p, a, c );

			if ( next > maxHigh ) {
				maxHigh = actual( p );
				maxLow = Double.NaN;
			} else if ( !Double.isNaN( maxLow ) && next < maxLow ) {
				maxLow = actual( p );
				double gap = maxHigh - maxLow;

				if ( gap > maxLoss ) {
					maxLoss = gap;
				}
			} else if ( Double.isNaN( maxLow ) ) {
				maxLow = actual( p );
			}
		}

		buffer.append( String.format( "%.6f\n", maxLoss ) );
	}

	private double calcPriceAtK( double p, double a, double c ) {
		ak += a;
		ck += c;

		double adjak = ak - (int) Math.floor( ak / PI2 ) * PI2;
		double adjck = ck - (int) Math.floor( ck / PI2 ) * PI2;

		return p * ( basic.sin( adjak ) + basic.cos( adjck ) + 2 );
	}

	private double actual( double p ) {
		return p * ( Math.sin( ak ) + Math.cos( ck ) + 2 );
	}

	private void debug( double p ) {
		double adjak = ak - (int) Math.floor( ak / PI2 ) * PI2;
		double adjck = ck - (int) Math.floor( ck / PI2 ) * PI2;

		System.out.println( "adjs = " + Math.sin( adjak ) );
		System.out.println( "adjc = " + Math.cos( adjck ) );

		System.out.println( "raws = " + Math.sin( ak ) );
		System.out.println( "rawc= " + Math.sin( ck ) );
	}

	private static interface TrigFunction {

		public double sin( double theta );

		public double cos( double theta );

		public double round( double val );

	}

	private static class BasicTrigFunction implements TrigFunction {
		private static final double TMIL = 10e7;

		@Override
		public double sin( double theta ) {
			return Math.sin( theta );
		}

		@Override
		public double cos( double theta ) {
			return Math.cos( theta );
		}

		@Override
		public double round( double val ) {
			return Math.round( val * TMIL ) / TMIL;
		}
	}

	@SuppressWarnings("unused")
	private static class CachingTrigFunction implements TrigFunction {
		private static final int PRE = (int) ( Math.PI * 2 * 1000000 );

		private double[] sin = new double[ PRE ];
		private double[] cos = new double[ PRE ];

		public CachingTrigFunction() {
			for ( double i = 0; i < PRE; ++i ) {
				sin[(int) i] = Math.sin( i / 1000000 );
				cos[(int) i] = Math.cos( i / 1000000 );
			}
		}

		@Override
		public double sin( double theta ) {
			return sin[index( theta )];
		}

		@Override
		public double cos( double theta ) {
			return cos[index( theta )];
		}

		private int index( double theta ) {
			return (int) Math.round( theta * 1000000 );
		}

		@Override
		public double round( double val ) {
			// TODO Auto-generated method stub
			return 0;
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
