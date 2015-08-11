package com.kempf.uva10950;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private Set<String> plains = new HashSet<String>();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int codes;

		while ( ( codes = reader.nextInt() ) != 0 ) {
			CodeManager manager = new CodeManager( codes );

			for ( int i = 0; i < codes; ++i ) {
				manager.add( new Code( reader.next().charAt( 0 ), reader.next().toCharArray() ) );
			}

			char[] cipherText = reader.next().toCharArray();
			plains.clear();
			backtrack( cipherText, manager, new char[ cipherText.length ], 0, 0 );

			List<String> cs = new ArrayList<String>( plains );
			Collections.sort( cs );
			int lim = Math.min( cs.size(), 100 );

			for ( int i = 0; i < lim; ++i ) {
				System.out.println( cs.get( i ) );
			}
		}
	}

	private void backtrack( char[] cipherText, CodeManager manager, char[] plainText, int cipheridx, int plainidx ) {
		if ( cipherText.length == cipheridx ) {
			plains.add( new String( plainText ).trim() );
		} else {
			for ( Code code : manager.codes ) {
				if ( code.isSingleLetter() ) {
					if ( code.code[0] == cipherText[cipheridx] ) {
						plainText[plainidx] = code.letter;
						backtrack( cipherText, manager, plainText, cipheridx + 1, plainidx + 1 );
						plainText[plainidx] = 0;
					}

					if ( cipheridx + 1 < cipherText.length && cipherText[cipheridx] == '0' && cipherText[cipheridx + 1] == code.code[0] ) {
						plainText[plainidx] = code.letter;
						backtrack( cipherText, manager, plainText, cipheridx + 2, plainidx + 1 );
						plainText[plainidx] = 0;
					}
				} else {
					if ( cipheridx + 1 < cipherText.length && cipherText[cipheridx] == code.code[0] && cipherText[cipheridx + 1] == code.code[1] ) {
						plainText[plainidx] = code.letter;
						backtrack( cipherText, manager, plainText, cipheridx + 2, plainidx + 1 );
						plainText[plainidx] = 0;
					}
				}
			}
		}
	}

	private static class CodeManager {
		private Code[] codes;
		private int idx;

		public CodeManager( int numCodes ) {
			codes = new Code[ numCodes ];
		}

		public void add( Code code ) {
			codes[idx++] = code;
		}
	}

	private static class Code {
		private char letter;
		private char[] code;

		public Code( char letter, char[] code ) {
			this.letter = letter;
			this.code = code;
		}

		public boolean isSingleLetter() {
			return code.length == 1;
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
