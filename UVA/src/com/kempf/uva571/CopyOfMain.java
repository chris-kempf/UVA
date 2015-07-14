package com.kempf.uva571;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class CopyOfMain {

	private JugAct[] acts = new JugAct[ 2000 ];
	private int actLen;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		JugAct[] jugs = new JugAct[ 2000 ];
		StringBuilder buffer = new StringBuilder( 2048 );

		while ( true ) {
			buffer.setLength( 0 );
			int Ca = reader.nextInt();
			int Cb = reader.nextInt();
			int N = reader.nextInt();

			actLen = 0;
			jugPlay( Ca, Cb, 0, 0, N, jugs, 0 );
			writeSolution( buffer );
			System.out.print( buffer );
		}
	}

	private void writeSolution( StringBuilder buffer ) {
		for ( int i = 0; i < actLen; ++i ) {
			buffer.append( acts[i].desc ).append( '\n' );
		}
	}

	private void jugPlay( int Ca, int Cb, int a, int b, int N, JugAct[] acts, int jidx ) {
		if ( a == N || b == N ) {
			if ( actLen == 0 ) {
				saveSolution( acts, jidx );
			}
		} else {
			if ( b != 0 && a < Ca ) {
				acts[jidx] = JugAct.PourBA;
				int aCap = Ca - a;

				if ( b <= aCap ) {
					b = 0;
					a += b;
				} else {
					b -= aCap;
					a += aCap;
				}

				jugPlay( Ca, Cb, a, b, N, acts, jidx + 1 );
			}

			if ( a != 0 && b < Cb ) {
				acts[jidx] = JugAct.PourAB;
				int bCap = Cb - b;

				if ( a <= bCap ) {
					a = 0;
					b += bCap;
				} else {
					a -= bCap;
					b += bCap;
				}

				jugPlay( Ca, Cb, a, b, N, acts, jidx + 1 );
			}
			
			if ( a == 0 ) {
				acts[jidx] = JugAct.FillA;
				jugPlay( Ca, Cb, Ca, b, N, acts, jidx + 1 );
			}

			if ( b == 0 ) {
				acts[jidx] = JugAct.FillB;
				jugPlay( Ca, Cb, a, Cb, N, acts, jidx + 1 );
			}

			if ( a != 0 ) {
				acts[jidx] = JugAct.EmptyA;
				jugPlay( Ca, Cb, 0, b, N, acts, jidx + 1 );
			}

			if ( b != 0 ) {
				acts[jidx] = JugAct.EmptyB;
				jugPlay( Ca, Cb, a, 0, N, acts, jidx + 1 );
			}
		}
	}

	private void saveSolution( JugAct[] acts, int len ) {
		actLen = len;
		System.arraycopy( acts, 0, this.actLen, 0, len );
	}

	private static enum JugAct {
		FillA(
				"fill A" ),
		FillB(
				"fill B" ),
		EmptyA(
				"empty A" ),
		EmptyB(
				"empty B" ),
		PourAB(
				"pour A B" ),
		PourBA(
				"pour B A" ),
		Sucess(
				"success" );

		private String desc;

		private JugAct( String desc ) {
			this.desc = desc;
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
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
