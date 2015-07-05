package com.kempf.uva306;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Copy_2_of_Main {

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
		private int[] switches;
		private int len;

		public CipherManager( int[] switches, int len ) {
			this.switches = switches;
			this.len = len;
		}

		public void encode( String mess, int k, StringBuilder buffer ) {
			char[] plain = packMessage( mess );
			char[] enc = new char[ len ];
			List<String> trans = new ArrayList<String>();
			Set<String> transSet = new HashSet<String>();
			String packed = new String( plain );
			trans.add( packed );
			transSet.add( packed );
			int numTs = 0;
			while ( true ) {
				for ( int j = 0; j < len; ++j ) {
					enc[switches[j]] = plain[j];
				}

				System.arraycopy( enc, 0, plain, 0, len );
				String next = new String( enc );
				++numTs;

				if ( transSet.contains( next ) ) {
					k %= trans.size();
					buffer.append( trans.get( k ) );
					break;
				} else if ( numTs == k ) {
					buffer.append( next );
					break;
				} else {
					trans.add( next );
					transSet.add( next );
				}
			}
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
		Copy_2_of_Main solver = new Copy_2_of_Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
