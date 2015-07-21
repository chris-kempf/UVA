package com.kempf.uva346;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String song;
		Note[] notes = Note.values();
		StringBuilder keys = new StringBuilder( 1024 );

		while ( ( song = reader.readln() ) != null ) {
			Note[] songNotes = loadNotes( song );
			Arrays.sort( songNotes );

			int[] dists = new int[ 2 ];
			for ( int i = 0; i < songNotes.length - 1; ++i ) {
				int dist = 0;
				int start = songNotes[i].ordinal();
				Note targ = songNotes[i + 1];

				while ( notes[( dist + start ) % 12] != targ ) {
					++dist;
				}

				dists[i] = dist;
			}

			if ( dists[0] == 4 && dists[1] == 3 ) {
				System.out.println( song + " is a Major" );
			} else if ( dists[0] == 3 && dists[1] == 4 ) {
				System.out.println( song + " is a Minor" );
			} else {
				System.out.println( song + " isn't shit!" );
			}
		}

		System.out.print( keys );
	}

	private Note[] loadNotes( String song ) {
		StringTokenizer tokes = new StringTokenizer( song );
		Note[] notes = new Note[ tokes.countTokens() ];

		for ( int i = 0; i < notes.length; ++i ) {
			String toke = tokes.nextToken();
			String note = toke.toUpperCase();

			if ( note.length() == 2 && note.charAt( 1 ) == 'B' ) {
				note = note.charAt( 0 ) + "b";
			}

			notes[i] = Note.parse( note );
		}

		return notes;
	}

	private static enum Note {
		C(
				"C" ),
		CS(
				"C#" ),
		D(
				"D" ),
		DS(
				"D#" ),
		E(
				"E" ),
		F(
				"F" ),
		FS(
				"F#" ),
		G(
				"G" ),
		GS(
				"G#" ),
		A(
				"A" ),
		AS(
				"A#" ),
		B(
				"B" );

		public static Note parse( String note ) {
			if ( "Bb".equals( note ) ) {
				return AS;
			} else if ( "Db".equals( note ) ) {
				return CS;
			} else if ( "Eb".equals( note ) ) {
				return DS;
			} else if ( "Gb".equals( note ) ) {
				return FS;
			} else if ( "Ab".equals( note ) ) {
				return GS;
			}

			char base = note.charAt( 0 );
			int len = note.length();

			switch ( base ) {
				case 'C' :
					if ( len == 1 ) {
						return C;
					} else {
						return CS;
					}
				case 'D' :
					if ( len == 1 ) {
						return D;
					} else {
						return DS;
					}
				case 'E' :
					return E;
				case 'F' :
					if ( len == 1 ) {
						return F;
					} else {
						return FS;
					}
				case 'G' :
					if ( len == 1 ) {
						return G;
					} else {
						return GS;
					}
				case 'A' :
					if ( len == 1 ) {
						return A;
					} else {
						return AS;
					}
				case 'B' :
					return B;
			}

			return null;
		}

		private String note;

		private Note( String note ) {
			this.note = note;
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
