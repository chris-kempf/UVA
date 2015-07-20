package com.kempf.uva10528;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String song;
		Note[] notes = Note.values();
		ScaleManager scales = new ScaleManager();
		StringBuilder keys = new StringBuilder( 1024 );

		while ( ( song = reader.readln() ) != null ) {
			if ( "END".equals( song ) ) {
				break;
			}

			Note[] songNotes = loadNotes( song );
			int[] counts = new int[ 12 ];
			for ( int k = 0; k < songNotes.length; ++k ) {
				++counts[songNotes[k].ordinal()];
			}

			boolean haveKey = false;
			for ( int i = 0; i < notes.length; ++i ) {
				Note[] notIn = scales.getAntiScale( notes[i] );
				boolean inKey = true;

				for ( int j = 0; j < notIn.length; ++j ) {
					if ( notIn[j] != null ) {
						if ( counts[notIn[j].ordinal()] != 0 ) {
							inKey = false;
						}
					}
				}

				if ( inKey ) {
					if ( haveKey ) {
						keys.append( ' ' );
					}

					keys.append( notes[i].note );
					haveKey = true;
				}
			}

			keys.append( '\n' );
		}

		System.out.print( keys );
	}

	private Note[] loadNotes( String song ) {
		StringTokenizer tokes = new StringTokenizer( song );
		Note[] notes = new Note[ tokes.countTokens() ];

		for ( int i = 0; i < notes.length; ++i ) {
			notes[i] = Note.parse( tokes.nextToken() );
		}

		return notes;
	}

	private static class ScaleManager {
		private static Note[][] scales = new Note[ 12 ][ 8 ];
		private static Note[][] notesNotIn = new Note[ 12 ][ 8 ];
		private static int[] toneDels = new int[] { 2, 2, 1, 2, 2, 2, 1 };

		static {
			Note[] notes = Note.values();
			int numNotes = notes.length;

			for ( int i = 0; i < numNotes; ++i ) {
				int idx = i;
				scales[i][0] = notes[i];

				for ( int j = 1; j < 8; ++j ) {
					idx += toneDels[j - 1];

					scales[i][j] = notes[idx % numNotes];
				}
			}

			for ( int i = 0; i < numNotes; ++i ) {
				Note[] notesIn = scales[i];
				int nidx = 0;

				for ( int j = 0; j < numNotes; ++j ) {
					boolean notIn = true;

					for ( int k = 0; k < 8; ++k ) {
						if ( notesIn[k] == notes[j] ) {
							notIn = false;
						}
					}

					if ( notIn ) {
						notesNotIn[i][nidx++] = notes[j];
					}
				}
			}
		}

		public Note[] getAntiScale( Note note ) {
			return notesNotIn[note.ordinal()];
		}

		public Note[] getScale( Note note ) {
			return scales[note.ordinal()];
		}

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
