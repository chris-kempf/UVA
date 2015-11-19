package com.kempf.uva565;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private List<PrefList> prefs = new ArrayList<PrefList>();
	private boolean[] inc;
	private boolean[] ex;
	private boolean[] sol = new boolean[ 16 ];
	private boolean madeOrder;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String next;

		while ( ( next = reader.readln() ) != null ) {
			if ( "done".equals( next ) ) {
				break;
			}

			if ( ".".equals( next ) ) {
				makePie();
				prefs.clear();
			} else if ( !next.isEmpty() ) {
				prefs.add( new PrefList( next.substring( 0, next.length() - 1 ) ) );
			}
		}

		System.out.print( buffer );
	}

	private void makePie() {
		inc = new boolean[ 16 ];
		ex = new boolean[ 16 ];

		madeOrder = false;

		backtrack( 0 );

		if ( madeOrder ) {
			outputToppings( sol );
		} else {
			buffer.append( "No pizza can satisfy these requests.\n" );
		}
	}

	private void backtrack( int idx ) {
		if ( madeOrder ) {
			return;
		}

		if ( idx < prefs.size() ) {
			PrefList list = prefs.get( idx );

			for ( int i = 0; i < 16; ++i ) {
				if ( list.loves( i ) ) {
					if ( !ex[i] && !inc[i] ) {
						inc[i] = true;
						backtrack( idx + 1 );
						inc[i] = false;
					} else if ( inc[i] ) {
						backtrack( idx + 1 );
					}
				} else if ( list.hates( i ) ) {
					if ( !inc[i] && !ex[i] ) {
						ex[i] = true;
						backtrack( idx + 1 );
						ex[i] = false;
					} else if ( ex[i] ) {
						backtrack( idx + 1 );
					}
				}
			}
		} else {
			boolean satisfied = true;
			for ( PrefList p : prefs ) {
				if ( !p.consistentWith( inc ) ) {
					satisfied = false;
					break;
				}
			}

			if ( satisfied ) {
				madeOrder = true;
				System.arraycopy( inc, 0, sol, 0, 16 );
			}
		}
	}

	private void outputToppings( boolean[] inc ) {
		buffer.append( "Toppings: " );

		for ( int i = 0; i < inc.length; ++i ) {
			if ( inc[i] ) {
				buffer.append( (char) ( i + 'A' ) );
			}
		}

		buffer.append( '\n' );
	}

	private static class PrefList {
		private PrefType[] prefs = new PrefType[ 16 ];

		public PrefList( String prefs ) {
			for ( int i = 0, lim = prefs.length(); i < lim; i += 2 ) {
				char lh = prefs.charAt( i );
				int tidx = prefs.charAt( i + 1 ) - 'A';

				if ( lh == '+' ) {
					this.prefs[tidx] = PrefType.Love;
				} else if ( lh == '-' ) {
					this.prefs[tidx] = PrefType.Hate;
				}
			}
		}

		public boolean consistentWith( boolean[] pies ) {
			boolean satisfied = false;

			for ( int i = 0; i < prefs.length; ++i ) {
				if ( prefs[i] != PrefType.NoPref ) {
					if ( pies[i] ) {
						if ( prefs[i] == PrefType.Love ) {
							satisfied = true;
						}
					} else {
						if ( prefs[i] == PrefType.Hate ) {
							satisfied = true;
						}
					}
				}
			}

			return satisfied;
		}

		public boolean loves( int top ) {
			return prefs[top] == PrefType.Love;
		}

		public boolean hates( int top ) {
			return prefs[top] == PrefType.Hate;
		}

	}

	private static enum PrefType {
		Love,
		Hate,
		NoPref;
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
