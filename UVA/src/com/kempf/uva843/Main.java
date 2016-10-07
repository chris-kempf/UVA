package com.kempf.uva843;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int words = reader.nextInt();
		Dictionary d = new Dictionary();

		for ( int w = 0; w < words; ++w ) {
			d.addWord( reader.next() );
		}

		String enc = null;
		while ( ( enc = reader.readln() ) != null ) {
			if ( "-1".equals( enc ) ) {
				break;
			}

			buffer.append( new Decrypter( enc, d ).decrypt() ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Decrypter {
		private static final char[] stars = "*****************************************************".toCharArray();

		private String[] words;
		private char[] backtrackedCipherToClear = new char[ 26 ];
		private char[] backtrackedClearToCipher = new char[ 26 ];
		private char[] validSubs = new char[ 26 ];
		private int[] subCounts = new int[ 26 ];
		private boolean validDecrypt;
		private Dictionary d;
		private String ciphertext;

		public Decrypter( String ciphertext, Dictionary d ) {
			this.ciphertext = ciphertext;
			this.d = d;

			init();
		}

		private String decrypt() {
			validDecrypt = false;
			decryptBacktrack( words.length - 1 );

			if ( validDecrypt ) {
				return clearText( validSubs );
			} else {
				return clearText( stars );
			}
		}

		private String clearText( char[] subs ) {
			StringBuilder buffer = new StringBuilder( 128 );

			for ( int i = 0, lim = ciphertext.length(); i < lim; ++i ) {
				char c = ciphertext.charAt( i );

				if ( c == ' ' ) {
					buffer.append( ' ' );
				} else {
					buffer.append( subs[c - 'a'] );
				}
			}

			return buffer.toString();
		}

		private void decryptBacktrack( int ciphertextIdx ) {
			if ( ciphertextIdx == -1 ) {
				validDecrypt = true;
				System.arraycopy( backtrackedCipherToClear, 0, validSubs, 0, 26 );
			} else {
				String ciphertext = words[ciphertextIdx];

				for ( String word : d.getWordsForLen( ciphertext.length() ) ) {
					if ( validSub( ciphertext, word ) ) {
						sub( ciphertext, word );
						decryptBacktrack( ciphertextIdx - 1 );
						unsub( ciphertext );
					}
				}
			}
		}

		private boolean validSub( String ciphertext, String dictWord ) {
			char[] localClearToCipher = new char[ 26 ];
			char[] localCipherToClear = new char[ 26 ];

			for ( int idx = 0, len = ciphertext.length(); idx < len; ++idx ) {
				char cipher = ciphertext.charAt( idx );
				int cidx = cipher - 'a';
				char clear = dictWord.charAt( idx );

				if ( backtrackedCipherToClear[cidx] != 0 && backtrackedCipherToClear[cidx] != clear ) {
					return false;
				} else if ( backtrackedClearToCipher[clear - 'a'] != 0 && backtrackedClearToCipher[clear - 'a'] != cipher ) {
					return false;
				} else if ( localClearToCipher[clear - 'a'] != 0 && localClearToCipher[clear - 'a'] != cipher ) {
					return false;
				} else if ( localCipherToClear[cidx] != 0 && localCipherToClear[cidx] != clear ) {
					return false;
				} else {
					localClearToCipher[clear - 'a'] = cipher;
					localCipherToClear[cidx] = clear;
				}
			}

			return true;
		}

		private void unsub( String cipher ) {
			for ( int idx = 0, len = cipher.length(); idx < len; ++idx ) {
				int cidx = cipher.charAt( idx ) - 'a';
				--subCounts[cidx];

				if ( subCounts[cidx] == 0 ) {
					char clear = backtrackedCipherToClear[cidx];
					backtrackedCipherToClear[cidx] = 0;
					backtrackedClearToCipher[clear - 'a'] = 0;
				}
			}
		}

		private boolean sub( String cipher, String dictWord ) {
			for ( int idx = 0, len = cipher.length(); idx < len; ++idx ) {
				int cidx = cipher.charAt( idx ) - 'a';
				char clear = dictWord.charAt( idx );
				backtrackedCipherToClear[cidx] = clear;
				backtrackedClearToCipher[clear - 'a'] = cipher.charAt( idx );
				++subCounts[cidx];
			}

			return true;
		}

		private void init() {
			words = ciphertext.split( "\\s+" );
			Arrays.sort( words );
		}
	}

	private static class Dictionary {
		private Set<String>[] wordsByLen;

		public Dictionary() {
			init();
		}

		public Set<String> getWordsForLen( int len ) {
			return wordsByLen[len];
		}

		public void addWord( String word ) {
			wordsByLen[word.length()].add( word );
		}

		@SuppressWarnings( "unchecked" )
		private void init() {
			wordsByLen = new Set[ 17 ];
			for ( int i = 0; i < wordsByLen.length; ++i ) {
				wordsByLen[i] = new HashSet<String>();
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
