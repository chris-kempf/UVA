package com.kempf.uva576;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String haiku;

		while ( ( haiku = reader.readln() ) != null ) {
			haiku = haiku.toLowerCase();

			if ( "e/o/i".equals( haiku ) ) {
				break;
			}

			String[] lines = haiku.split( "/" );
			if ( !hasSyllables( lines[0], 5 ) ) {
				System.out.println( "1" );
			} else if ( lines.length == 1 ||  !hasSyllables( lines[1], 7 ) ) {
				System.out.println( "2" );
			} else if ( lines.length == 2 || !hasSyllables( lines[2], 5 ) ) {
				System.out.println( "3" );
			} else {
				System.out.println( "Y" );
			}
		}
	}

	private boolean hasSyllables( String line, int count ) {
		String[] words = line.split( " " );
		int syls = 0;

		for ( String word : words ) {
			syls += syllablesInWord( word );
		}

		return syls == count;
	}

	private int syllablesInWord( String word ) {
		int syl = 0;

		boolean lastVow = false;
		for ( char ch : word.toCharArray() ) {
              if ( isVowel( ch ) ) {
            	  if ( !lastVow ) {
            		  ++syl;
            	  }
            	  
            	  lastVow = true;
              } else {
            	  lastVow = false;
              }
		}
		
		return syl;
	}

	private boolean isVowel( char ch ) {
		return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'y';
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
