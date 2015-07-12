package com.kempf.uva391;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String line;
		StringBuilder buffer = new StringBuilder( 8096 );
		boolean suppressMarkup = true;
		
		while ( ( line = reader.readln() ) != null ) {
			if ( line.equals( "klem" ) ) {
				break;
			}
			
			char[] ls = line.toCharArray();
			for ( int i = 0; i < ls.length; ++i ) {
				char lookahead = lookahead( ls, i );
				Marks mark = Marks.Unset;

				if ( ls[i] == '\\' ) {
					switch ( lookahead ) {
						case 'b' :
							mark = Marks.Bold;
							break;
						case 'i' :
							mark = Marks.Italic;
							break;
						case 's' :
							mark = Marks.Font;
							break;
						case '*' :
							mark = Marks.Toggle;
					}

					if ( mark == Marks.Toggle ) {
						suppressMarkup = !suppressMarkup;
						++i;
					} else if ( suppressMarkup ) {
						if ( mark == Marks.Bold || mark == Marks.Italic ) {
							++i;
						} else if ( mark == Marks.Font ) {
							i += 2;

							while ( i < ls.length && ( ls[i] == '.' || ls[i] >= '0' && ls[i] <= '9' ) ) {
								++i;
							}
							--i;
						} else if ( mark == Marks.Unset && lookahead != 0 ) {
							buffer.append( lookahead );
							++i;
						}
					} else {
						buffer.append( ls[i] );
					}
				} else {
					buffer.append( ls[i] );
				}
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private char lookahead( char[] ls, int i ) {
		if ( i + 1 < ls.length ) {
			return ls[i + 1];
		}

		return 0;
	}

	private static enum Marks {
		Unset,
		Bold,
		Italic,
		Font,
		Toggle;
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
