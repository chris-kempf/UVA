package com.kempf.uva865;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		reader.readln();
		StringBuilder buffer = new StringBuilder( 8096 );
		String plain = null;
		PrintWriter writer = new PrintWriter( new OutputStreamWriter( System.out, "ISO-8859-1" ) );

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				writer.println();
			}

			buffer.setLength( 0 );
			Cipher cipher = new Cipher( reader );

			buffer.append( cipher.cipher ).append( '\n' );
			buffer.append( cipher.plain ).append( '\n' );
			while ( ( plain = reader.readln() ) != null ) {
				if ( plain.length() == 0 ) {
					break;
				}

				for ( char p : plain.toCharArray() ) {
					buffer.append( cipher.getCipher( p ) );
				}

				buffer.append( '\n' );
			}

			writer.print( buffer );
		}

		writer.flush();
	}

	private static class Cipher {
		private Map<Character, Character> plainToCipher = new HashMap<Character, Character>();
		private String plain;
		private String cipher;

		public Cipher( InputReader reader ) throws IOException {
			init( plain = reader.readln(), cipher = reader.readln() );
		}

		public char getCipher( char plain ) {
			Character cipher = plainToCipher.get( plain );

			if ( cipher == null ) {
				return plain;
			}

			return cipher;
		}

		private void init( String plain, String cipher ) {
			for ( int i = 0; i < cipher.length(); ++i ) {
				plainToCipher.put( plain.charAt( i ), cipher.charAt( i ) );
			}
		}

	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) throws UnsupportedEncodingException {
			reader = new BufferedReader( new InputStreamReader( System.in, "ISO-8859-1" ), 65536 );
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
