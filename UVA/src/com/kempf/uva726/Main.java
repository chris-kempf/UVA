package com.kempf.uva726;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String line;
		StringBuilder buffer = new StringBuilder( 8096 );

		while ( ( line = reader.readln() ) != null ) {
			if ( line.isEmpty() ) {
				break;
			}

			buffer.append( line ).append( '\n' );
		}

		Freq[] plain = buildFreqs( buffer );
		buffer.setLength( 0 );
		while ( ( line = reader.readln() ) != null ) {
			if ( line.equals( "for-test@" ) ) {
				break;
			}
			buffer.append( line ).append( '\n' );
		}

		Freq[] cipher = buildFreqs( buffer );
		int len = buffer.length();
		StringBuilder mess = new StringBuilder( len );
		char[] code = breakCipher( plain, cipher );

		for ( int i = 0; i < len; ++i ) {
			char next = buffer.charAt( i );

			if ( next >= 'a' && next <= 'z' ) {
				mess.append( code[next - 'a'] );
			} else if ( next >= 'A' && next <= 'Z' ) {
				mess.append( Character.toUpperCase( code[next - 'A'] ) );
			} else {
				mess.append( next );
			}
		}

		System.out.print( mess );
	}

	private char[] breakCipher( Freq[] plainText, Freq[] cipherText ) {
		char[] cipher = new char[ 26 ];

		for ( int i = 0; i < 26; ++i ) {
			cipher[cipherText[i].lc - 'a'] = plainText[i].lc;
		}

		return cipher;
	}

	private Freq[] buildFreqs( StringBuilder buffer ) {
		Freq[] freqs = initFreq();

		int len = buffer.length();
		for ( int i = 0; i < len; ++i ) {
			char next = Character.toLowerCase( buffer.charAt( i ) );

			if ( next >= 'a' && next <= 'z' ) {
				++freqs[next - 'a'].occ;
			}
		}

		Arrays.sort( freqs );
		return freqs;
	}

	private Freq[] initFreq() {
		Freq[] freqs = new Freq[ 26 ];

		for ( char lc = 'a'; lc <= 'z'; ++lc ) {
			freqs[lc - 'a'] = new Freq( lc );
		}

		return freqs;
	}

	private static class Freq implements Comparable<Freq> {
		private char lc;
		private int occ;

		public Freq( char lc ) {
			this.lc = lc;
		}

		@Override
		public int compareTo( Freq o ) {
			int dif = o.occ - occ;

			if ( dif != 0 ) {
				return dif;
			}

			return lc - o.lc;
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
