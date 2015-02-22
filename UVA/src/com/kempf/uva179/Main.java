package com.kempf.uva179;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Main {
	private static char NULL = (char) 200;

	void solve() throws IOException {
		String plainText;

		while ( ( plainText = readNextNonEmptyLine() ) != null ) {
			plainText = plainText.trim();

			if ( plainText.startsWith( "#" ) ) {
				break;
			}

			String cipherText = readNextNonEmptyLine();
			String cipherToDecrypt = readNextNonEmptyLine();

			int[] permIndices = getPermIndices( plainText, cipherText );

			if ( permIndices == null ) {
				System.out.println( cipherToDecrypt );
			} else {
				String res = new String( substituteForDecryption( cipherToDecrypt, permIndices ) );
				System.out.println( res );
			}

		}
	}

	private int[] getPermIndices( String plain, String cipher ) {
		for ( int k = 1; k <= plain.length(); ++k ) {
			int[] permOrder = getNLengthPermOrder( plain, cipher, k );

			if ( permOrder != null ) {
				return permOrder;
			}
		}

		return null;
	}

	private int[] getNLengthPermOrder( String plain, String cipher, int k ) {
		int[] perm = new int[ k ];
		char[] plainChars = plain.toCharArray();
		char[] cipherChars = cipher.toCharArray();

		for ( int start = 0; start <= plainChars.length - k; start += k ) {
			perm = new int[ k ];

			for ( int i = start; i < k + start; ++i ) {
				char cur = plainChars[i];

				boolean foundChar = false;
				for ( int j = start + k - 1; j >= start && !foundChar; --j ) {
					if ( cipherChars[j] == cur ) {
						perm[i % k] = j % k;
						cipherChars[j] = NULL;
						foundChar = true;
					}
				}

				if ( !foundChar ) {
					perm = null;
					break;
				}
			}

			if ( perm != null ) {
				if ( checkPerm( perm, plain, cipher ) ) {
					return perm;
				}
			}
		}

		return null;
	}

	private boolean checkPerm( int[] perm, String plain, String cipher ) {
		int k = perm.length;
		int idx = 0;

		while ( idx < cipher.length() ) {
			String nextPlainChunk = getNextChunk( plain, idx, k );
			String nextCipherChunk = getNextChunk( cipher, idx, k );

			String encrypted = new String( substituteForEncryption( nextPlainChunk, perm ) );

			if ( nextCipherChunk.length() < encrypted.length() ) {
				encrypted = encrypted.substring( 0, nextCipherChunk.length() );
			}

			if ( !nextCipherChunk.equals( encrypted ) ) {
				return false;
			}

			idx += k;
		}

		return true;
	}

	private String getNextChunk( String s, int idx, int k ) {
		if ( idx + k > s.length() ) {
			return s.substring( idx );
		}

		return s.substring( idx, idx + k );
	}

	private char[] substituteForEncryption( String plain, int[] perm ) {
		int k = perm.length;
		String plainExtended = extendToMultipleOfK( k, plain );
		char[] subs = new char[ plainExtended.length() ];
		char[] plainChars = plainExtended.toCharArray();

		for ( int pIdx = 0; pIdx < subs.length; ++pIdx ) {
			int lookup = pIdx % k;
			int offset = pIdx / k;

			int replacementIdx = perm[lookup];
			subs[offset * k + replacementIdx] = plainChars[pIdx];
		}

		return subs;
	}

	private char[] substituteForDecryption( String cipher, int[] perm ) {
		int k = perm.length;
		String plainExtended = extendToMultipleOfK( k, cipher );
		char[] subs = new char[ plainExtended.length() ];
		char[] plainChars = plainExtended.toCharArray();

		for ( int pIdx = 0; pIdx < subs.length; ++pIdx ) {
			int lookup = pIdx % k;
			int offset = pIdx / k;

			int replacementIdx = perm[lookup];
			subs[pIdx] = plainChars[offset * k + replacementIdx];
		}

		return subs;
	}

	private String extendToMultipleOfK( int k, String plain ) {
		while ( plain.length() % k != 0 ) {
			plain += "?";
		}

		return plain;
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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
