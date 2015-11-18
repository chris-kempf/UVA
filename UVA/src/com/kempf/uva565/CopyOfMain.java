package com.kempf.uva565;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class CopyOfMain {
	private static int TOP_STATES = (int) Math.pow( 2, 16 );
	private static int[] masks;

	static {
		masks = new int[ 16 ];
		masks[0] = 1;

		for ( int i = 1; i < masks.length; ++i ) {
			masks[i] = masks[i - 1] << 1;
		}
	}

	private StringBuilder buffer = new StringBuilder( 16384 );
	private List<PrefList> prefs = new ArrayList<PrefList>();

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
			} else {
				prefs.add( new PrefList( next.substring( 0, next.length() - 1 ) ) );
			}
		}

		System.out.print( buffer );
	}

	private void makePie2() {
		boolean[] tops = new boolean[ 16 ];

		for ( int i = 0; i < 16; ++i ) {
			for ( PrefList list : prefs ) {

			}
		}
	}

	private void makePie() {
		for ( int s = 1; s < TOP_STATES; ++s ) {
			boolean consistent = true;

			for ( PrefList list : prefs ) {
				if ( !list.consistent( s ) ) {
					consistent = false;
					break;
				}
			}

			if ( consistent ) {
				outputToppings( s );
				return;
			}
		}

		buffer.append( "No pizza can satisfy these requests.\n" );
	}

	private void outputToppings( int s ) {
		buffer.append( "Toppings: " );

		for ( int i = 0; i < masks.length; ++i ) {
			if ( ( masks[i] & s ) == masks[i] ) {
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
					this.prefs[tidx] = PrefType.Like;
				} else if ( lh == '-' ) {
					this.prefs[tidx] = PrefType.Hate;
				} else {
					this.prefs[tidx] = PrefType.NoPref;
				}
			}
		}

		public boolean wants( int top ) {
			return prefs[top] == PrefType.Like;
		}

		public boolean hates( int top ) {
			return prefs[top] == PrefType.Hate;
		}

		public boolean consistent( int state ) {
			boolean likeOne = false;

			for ( int i = 0; i < prefs.length; ++i ) {
				if ( prefs[i] != PrefType.NoPref ) {
					if ( ( masks[i] & state ) == masks[i] ) {
						if ( prefs[i] == PrefType.Like ) {
							likeOne = true;
						}
						if ( prefs[i] == PrefType.Hate ) {
							return false;
						}
					} else {
						if ( prefs[i] == PrefType.Hate ) {
							likeOne = true;
						}
					}
				}
			}

			return likeOne;
		}
	}

	private static enum PrefType {
		Like,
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
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
