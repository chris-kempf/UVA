package com.kempf.uva373;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.StringTokenizer;

class Main2 {
	private StringBuilder aux1 = new StringBuilder( 64 );
	private StringBuilder aux2 = new StringBuilder( 64 );
	private boolean[] pguks;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String text = null;

		while ( ( text = reader.readln() ) != null ) {
			String rom = processPguks( text.toCharArray() );

			while ( true ) {
				String prev = rom;
				rom = processPguks( rom.toCharArray() );
				rom = romulate( rom );

				if ( rom.equals( prev ) ) {
					break;
				}
			}

			System.out.println( rom );
		}
	}

	private String processPguks( char[] cs ) {
		pguks = new boolean[ cs.length ];
		aux2.setLength( 0 );
		aux1.setLength( 0 );

		for ( int i = 0; i < cs.length; ++i ) {
			if ( Character.isAlphabetic( cs[i] ) ) {
				aux2.append( cs[i] );
				char cur = Character.toLowerCase( cs[i] );
				aux1.append( cur );

				if ( aux1.toString().endsWith( "gpuk" ) ) {
					aux2.setLength( aux2.length() - 4 );

					aux2.append( cs[i - 2] );
					aux2.append( cs[i - 3] );
					aux2.append( cs[i - 1] );
					aux2.append( cs[i] );
					for ( int j = i - 3; j <= i; ++j ) {
						pguks[j] = true;
					}
				} else if ( aux1.toString().endsWith( "pguk" ) ) {
					for ( int j = i - 3; j <= i; ++j ) {
						pguks[j] = true;
					}
				}
			} else {
				aux1.setLength( 0 );
				aux2.append( cs[i] );
			}
		}

		return aux2.toString();
	}

	private String romulate( String line ) {
		aux2.setLength( 0 );
		char[] cs = line.toCharArray();

		for ( int i = 0; i < cs.length; ++i ) {
			if ( Character.isAlphabetic( cs[i] ) ) {
				char cur = Character.toLowerCase( cs[i] );

				if ( cur == 'e' ) {
					aux2.append( cs[i] );

					if ( needFlip( cs, i + 1 ) ) {
						aux2.append( cs[i + 2] ).append( cs[i + 1] );
						i += 2;
					}
				} else if ( cur == 'p' && i + 1 < cs.length && !pguks[i + 1] && Character.toLowerCase( cs[i + 1] ) == 'g' ) {
					if ( i - 1 >= 0 && Character.toLowerCase( cs[i - 1] ) == 'e' ) {
						aux2.append( cs[i] );
					} else {
						aux2.append( cs[i + 1] ).append( cs[i] );
						++i;
					}
				} else {
					aux2.append( cs[i] );
				}
			} else {
				aux2.append( cs[i] );
			}
		}

		return aux2.toString();
	}

	private boolean needFlip( char[] rom, int idx ) {
		if ( ( idx + 1 ) < rom.length ) {
			return !pguks[idx] && !pguks[idx + 1] && rom[idx] == 'g' && rom[idx + 1] == 'p';
		}

		return false;
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) throws UnsupportedEncodingException {
			reader = new BufferedReader( new InputStreamReader( stream, "ISO-8859-1" ), 65536 );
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

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return 0;
			}

			return Long.parseLong( next );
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
		new Main2().solve();
	}

}
