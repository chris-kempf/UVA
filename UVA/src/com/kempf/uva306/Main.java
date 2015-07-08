package com.kempf.uva306;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int codeLen;
		String mess;

		StringBuilder buffer = new StringBuilder( 8096 );
		while ( ( codeLen = reader.nextInt() ) != 0 ) {
			int[] subs = new int[ codeLen ];

			for ( int i = 0; i < codeLen; ++i ) {
				subs[i] = reader.nextInt() - 1;
			}

			CipherManager cipher = new CipherManager( subs, codeLen );
			while ( !( mess = reader.readln() ).equals( "0" ) ) {
				int firstSpace = mess.indexOf( ' ' );
				int k = Integer.parseInt( mess.substring( 0, firstSpace ) );
				mess = mess.substring( firstSpace + 1 );

				cipher.encode( mess, k, buffer );
				buffer.append( '\n' );
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class CipherManager {
		private static final int MAX_CYCLE = 201;
		private static int[][] switches = new int[ MAX_CYCLE ][ MAX_CYCLE ];
		private static int[] cycleLens = new int[ MAX_CYCLE ];
		private int len;

		public CipherManager( int[] switches, int len ) {
			this.len = len;

			for ( int j = 0; j < len; ++j ) {
				int next = switches[j];
				CipherManager.switches[j][1] = next;

				if ( next == j ) {
					cycleLens[j] = 1;
					continue;
				}

				for ( int k = 2; k < MAX_CYCLE; ++k ) {
					next = switches[next];

					CipherManager.switches[j][k] = next;
					if ( next == j ) {
						cycleLens[j] = k;
						break;
					}
				}
			}
		}

		public void encode( String mess, int k, StringBuilder buffer ) {
			char[] plain = packMessage( mess );
			char[] enc = new char[ len ];

			for ( int j = 0; j < len; ++j ) {
				int cycleLen = cycleLens[j];
				int kCycle = k;

				if ( kCycle % cycleLen == 0 ) {
					kCycle = cycleLen;
				} else {
					kCycle = k % cycleLen;
				}

				enc[CipherManager.switches[j][kCycle]] = plain[j];
			}

			buffer.append( enc );
		}

		private char[] packMessage( String mess ) {
			char[] plain = new char[ len ];
			char[] cs = mess.toCharArray();

			for ( int i = 0; i < len; ++i ) {
				if ( i >= cs.length ) {
					plain[i] = ' ';
				} else {
					plain[i] = cs[i];
				}
			}

			return plain;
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
