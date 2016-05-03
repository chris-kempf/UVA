package com.kempf.codejam20161B;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class B {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			char[] coders = reader.next().toCharArray();
			char[] jammers = reader.next().toCharArray();

			StringBuilder cs = new StringBuilder( coders.length );
			StringBuilder js = new StringBuilder( coders.length );

			for ( int j = 0; j < coders.length; ++j ) {
				if ( coders[j] == '?' && jammers[j] == '?' ) {
					cs.append( '0' );
					js.append( '0' );
				} else if ( coders[j] == '?' && jammers[j] != '?' ) {
					cs.append( jammers[j] );
					js.append( jammers[j] );

				} else if ( coders[j] != '?' && jammers[j] == '?' ) {
					cs.append( coders[j] );
					js.append( coders[j] );
				} else {
					int delta = coders[j] - jammers[j];

					if ( delta < -5 ) {
						if ( j - 1 >= 0 && coders[j - 1] == '?' ) {
							cs.setLength( cs.length() - 1 );
							if ( jammers[j - 1] == '?' ) {
								cs.append( '1' );
								fill( j, coders, cs, false );
								fill( j, jammers, js, true );
							} else {
								char n = (char) ( jammers[j - 1] + 1 );
								if ( n == ':' ) {
									n = jammers[j - 1];
								}
								cs.append( j );
								fill( j, coders, cs, false );
								fill( j, jammers, js, true );
							}
						} else {
							fill( j, coders, cs, true );
							fill( j, jammers, js, false );
						}

						break;
					} else if ( delta > 5 ) {
						if ( j - 1 >= 0 && jammers[j - 1] == '?' ) {
							js.setLength( cs.length() - 1 );
							if ( coders[j - 1] == '?' ) {
								js.append( '1' );
								fill( j, coders, cs, true );
								fill( j, jammers, js, false );
							} else {
								char n = (char) ( coders[j - 1] + 1 );
								if ( n == ':' ) {
									n = coders[j - 1];
								}
								js.append( n );
								fill( j, coders, cs, false );
								fill( j, jammers, js, true );
							}
						} else {
							fill( j, coders, cs, false );
							fill( j, jammers, js, true );
						}
						break;
					} else if ( delta == 0 ) {
						cs.append( coders[j] );
						js.append( jammers[j] );
					} else {
						if ( coders[j] > jammers[j] ) {
							fill( j, coders, cs, false );
							fill( j, jammers, js, true );
						} else {
							fill( j, coders, cs, true );
							fill( j, jammers, js, false );
						}
						break;
					}
				}
			}

			buffer.append( "Case #" ).append( i ).append( ": " );
			buffer.append( cs.toString() ).append( ' ' ).append( js.toString() ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void fill( int idx, char[] team, StringBuilder buf, boolean biggest ) {
		char fill = biggest ? '9' : '0';

		for ( int i = idx; i < team.length; ++i ) {
			if ( team[i] == '?' ) {
				buf.append( fill );
			} else {
				buf.append( team[i] );
			}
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

	public static void main( String args[] ) throws IOException {
		new B().solve();
	}

}
