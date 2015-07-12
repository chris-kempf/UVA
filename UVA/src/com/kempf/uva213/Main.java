package com.kempf.uva213;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {
	private static final String BREG = "^[01]*$";

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		PrintWriter writer = new PrintWriter( new OutputStreamWriter( System.out, "ISO-8859-1" ) );

		List<Code> codes = read( reader );
		for ( Code code : codes ) {
			String bStr = code.code;
			int len = bStr.length();
			bStr = bStr.substring( 0, len - 3 );
			process( code.header, bStr, writer );
		}
	}

	private List<Code> read( InputReader reader ) throws IOException {
		List<Code> codes = new ArrayList<Code>();
		String header = null;
		StringBuilder buffer = new StringBuilder( 1048 );

		while ( true ) {
			String next = reader.readln();

			if ( next == null || next.equals( "END" ) ) {
				break;
			}

			if ( next.matches( BREG ) ) {
				buffer.append( next );
			} else {
				if ( header != null ) {
					codes.add( new Code( header, buffer.toString() ) );
					buffer.setLength( 0 );
				}

				header = next;
			}
		}

		codes.add( new Code( header, buffer.toString() ) );
		return codes;
	}

	private void process( String header, String code, PrintWriter writer ) {
		int len = getCipherLen( code.substring( 0, 3 ) );
		Cipher cipher = new Cipher( header );
		StringBuilder plainBuffer = new StringBuilder( 256 );
		int codeIdx = 3;
		int messLen = code.length();
		String key;

		while ( codeIdx < messLen ) {
			key = code.substring( codeIdx, codeIdx + len );
			char next = cipher.getPlain( key );

			if ( next == 0 ) {
				codeIdx += len;
				if ( codeIdx >= messLen ) {
					break;
				}

				len = getCipherLen( code.substring( codeIdx, codeIdx + 3 ) );

				if ( len == 0 ) {
					break;
				}

				codeIdx += 3;
			} else {
				plainBuffer.append( next );
				codeIdx += len;
			}
		}

		writer.println( plainBuffer );
		writer.flush();
	}

	private int getCipherLen( String code ) {
		int len = 0;

		len += code.charAt( 0 ) == '1' ? 4 : 0;
		len += code.charAt( 1 ) == '1' ? 2 : 0;
		len += code.charAt( 2 ) == '1' ? 1 : 0;

		return len;
	}

	private static class Code {
		private String header;
		private String code;

		public Code( String header, String code ) {
			this.header = header;
			this.code = code;
		}

	}

	protected static class CipherKeyGen {
		private static String[][] keyLists = new String[ 8 ][];

		static {
			for ( int len = 1; len <= 7; ++len ) {
				int numKeys = (int) Math.pow( 2, len ) - 1;
				keyLists[len] = new String[ numKeys ];

				for ( int i = 0; i < numKeys; ++i ) {
					keyLists[len][i] = getKey( i, len );
				}
			}
		}

		public static String[] keys( int len ) {
			return keyLists[len];
		}

		private static String getKey( int key, int len ) {
			String keyStr = "";

			while ( key > 0 ) {
				if ( key % 2 == 1 ) {
					keyStr = '1' + keyStr;
				} else {
					keyStr = '0' + keyStr;
				}

				key >>= 1;
			}

			return extend( keyStr, len );
		}

		private static String extend( String key, int len ) {
			while ( key.length() < len ) {
				key = '0' + key;
			}

			return key;
		}
	}

	protected static class Cipher {
		private Map<String, Character> keyToChar = new HashMap<String, Character>();

		public Cipher( String header ) {
			init( header );
		}

		public char getPlain( String key ) {
			Character plain = keyToChar.get( key );

			if ( plain != null ) {
				return plain;
			}

			return 0;
		}

		private void init( String header ) {
			int keyLen = 1;
			String[] keys = CipherKeyGen.keys( keyLen );
			int kIdx = 0;

			for ( char ch : header.toCharArray() ) {
				if ( kIdx == keys.length ) {
					++keyLen;
					keys = CipherKeyGen.keys( keyLen );
					kIdx = 0;
				}

				keyToChar.put( keys[kIdx++], ch );
			}
		}
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) throws UnsupportedEncodingException {
			reader = new BufferedReader( new InputStreamReader( System.in, "ISO-8859-1" ) );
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
