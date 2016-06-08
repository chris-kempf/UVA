package com.kempf.uva12790;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main2 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			RPS[] a = getThrows( reader.readln().trim() );
			RPS[] b = getThrows( reader.readln().trim() );
			double[] rps = new double[ 3 ];

			for ( int j = 0; j < 3; ++j ) {
				rps[j] = (double) reader.nextInt() / 100.0;
			}

			int aActual = 0;
			double aStrat = 0.0;
			RPS stratThrow = null;

			for ( int j = 0; j < a.length; ++j ) {
				RPS at = a[j];
				RPS bt = b[j];

				Winner w = Winner.score( at, bt );
				if ( w == Winner.A ) {
					++aActual;
				} else if ( w == Winner.B ) {
					--aActual;
				}

				if ( stratThrow == null ) {
					double total = rps[bt.beatenBy().ordinal()] + rps[bt.beats().ordinal()];
					aStrat += rps[bt.beatenBy().ordinal()] / total;
					aStrat -= rps[bt.beats().ordinal()] / total;
				} else {
					Winner stratWinner = Winner.score( stratThrow, bt );
					if ( stratWinner == Winner.A ) {
						double total = rps[stratThrow.ordinal()] + rps[stratThrow.beatenBy().ordinal()];
						aStrat += rps[stratThrow.ordinal()] / total;
						aStrat -= rps[stratThrow.beatenBy().ordinal()] / total;
						//						aStrat += 1.0;
					} else if ( stratWinner == Winner.B ) {
						double total = rps[stratThrow.ordinal()] + rps[bt.beatenBy().ordinal()];
						aStrat -= rps[stratThrow.ordinal()] / total;
						aStrat += rps[bt.beatenBy().ordinal()] / total;
						//						aStrat -= 1.0;
					}
				}

				if ( w == Winner.A ) {
					stratThrow = at;
				} else if ( w == Winner.B ) {
					stratThrow = bt.beats();
				} else {
					stratThrow = null;
				}
			}

			buffer.append( aActual ).append( String.format( " %.4f", aStrat ) ).append( ' ' ).append( aStrat > aActual ? 'Y' : 'N' ).append( '\n' );
		}
		System.out.print( buffer );
	}

	private RPS[] getThrows( String t ) {
		RPS[] ts = new RPS[ t.length() ];

		for ( int i = 0, lim = t.length(); i < lim; ++i ) {
			ts[i] = RPS.valueOf( String.valueOf( t.charAt( i ) ) );
		}

		return ts;
	}

	private static enum Winner {
		A, B, Tie;

		public static Winner score( RPS a, RPS b ) {
			if ( a == b ) {
				return Tie;
			}

			if ( a == RPS.P && b == RPS.R ) {
				return A;
			} else if ( b == RPS.P && a == RPS.R ) {
				return B;
			}

			if ( a == RPS.S && b == RPS.P ) {
				return A;
			} else if ( b == RPS.S && a == RPS.P ) {
				return B;
			}

			if ( a == RPS.R && b == RPS.S ) {
				return A;
			} else if ( b == RPS.R && a == RPS.S ) {
				return B;
			}

			return Tie;
		}
	}

	private static enum RPS {
		R {
			@Override
			public RPS beats() {
				return S;
			}

			@Override
			public RPS beatenBy() {
				return P;
			}
		},
		P {
			@Override
			public RPS beats() {
				return R;
			}

			@Override
			public RPS beatenBy() {
				return S;
			}
		},
		S {
			@Override
			public RPS beats() {
				return P;
			}

			@Override
			public RPS beatenBy() {
				return R;
			}
		};

		public abstract RPS beats();

		public abstract RPS beatenBy();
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
