package com.kempf.algo.worldcode.sprint4.C;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		PrintWriter writer = new PrintWriter( new OutputStreamWriter( System.out, "ISO-8859-1" ) );
		InputReader reader = new InputReader( System.in );
		int Q = reader.nextInt();

		for ( int q = 0; q < Q; ++q ) {
			int K = reader.nextInt();

			String a = reader.next();
			String b = reader.next();
			String c = reader.next();

			int len = Math.max( a.length(), Math.max( b.length(), c.length() ) );
			Hexy A = new Hexy( len, a );
			Hexy B = new Hexy( len, b );
			Hexy C = new Hexy( len, c );

			int k = 0;
			for ( int hidx = 0; hidx < len; ++hidx ) {
				for ( int bit = 0; bit < 4; ++bit ) {
					byte abit = A.getBit( hidx, bit );
					byte bbit = B.getBit( hidx, bit );
					byte cbit = C.getBit( hidx, bit );

					if ( ( abit | bbit ) != cbit ) {
						if ( cbit == 1 ) {
							B.flip( hidx, bit );
							++k;
						} else {
							if ( abit == 1 ) {
								A.flip( hidx, bit );
								++k;
							}

							if ( bbit == 1 ) {
								B.flip( hidx, bit );
								++k;
							}
						}
					}
				}
			}

			for ( int hidx = 0; hidx < len && k < K; ++hidx ) {
				for ( int bit = 0; bit < 4 && k < K; ++bit ) {
					byte abit = A.getBit( hidx, bit );
					byte bbit = B.getBit( hidx, bit );
					byte cbit = C.getBit( hidx, bit );

					if ( cbit == 1 && bbit == 1 && abit == 1 ) {
						A.flip( hidx, bit );
						++k;
					}
				}
			}
			if ( k <= K ) {
				A.print( buffer );
				B.print( buffer );
			} else {
				buffer.append( "-1\n" );
			}
		}

		writer.print( buffer );
		writer.flush();
	}

	private static class Hexy {
		private static byte[] masks = new byte[] { 8, 4, 2, 1 };
		private byte[] hexs;

		public Hexy( int len, String h ) {
			hexs = new byte[ len ];

			int idx = len - 1;
			for ( int cidx = h.length() - 1; cidx >= 0; --cidx ) {
				hexs[idx--] = fromHex( h.charAt( cidx ) );
			}
		}

		public void flip( int hidx, int bit ) {
			byte b = getBit( hidx, bit );
			if ( b == 1 ) {
				hexs[hidx] ^= masks[bit];
			} else {
				hexs[hidx] |= masks[bit];
			}
		}

		public byte getBit( int hidx, int bit ) {
			return ( hexs[hidx] & masks[bit] ) == masks[bit] ? (byte) 1 : 0;
		}

		public void print( StringBuilder buffer ) {
			boolean appendZeros = false;

			for ( int bidx = 0; bidx < hexs.length; ++bidx ) {
				if ( hexs[bidx] != 0 ) {
					buffer.append( toHex( hexs[bidx] ) );
					appendZeros = true;
				} else if ( appendZeros ) {
					buffer.append( '0' );
				}
			}

			if ( !appendZeros ) {
				buffer.append( 0 );
			}
			buffer.append( '\n' );
		}

		private char toHex( byte hex ) {
			if ( hex >= 0 && hex <= 9 ) {
				return (char) ( hex + '0' );
			} else {
				return (char) ( hex - 10 + 'A' );
			}
		}

		private byte fromHex( char h ) {
			if ( h >= '0' && h <= '9' ) {
				return (byte) ( h - '0' );
			} else {
				return (byte) ( h - 'A' + 10 );
			}
		}
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) throws UnsupportedEncodingException {
			reader = new BufferedReader( new InputStreamReader( stream, "ISO-8859-1" ) );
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
		new Solution().solve();
	}

}
