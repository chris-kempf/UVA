package com.kempf.uva449;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 16384 );
		String noteStr;

		while ( ( noteStr = reader.next() ) != null ) {
			if ( noteStr.equals( "xyz" ) ) {
				break;
			}

			buffer.append( "Key of " ).append( noteStr ).append( '\n' );
			Note note = Note.parse( noteStr );
			String requests = reader.readln();
			String[] reqs = requests.split( ";" );
			Note[] scale = ScaleManager.getScale( note );

			for ( String req : reqs ) {
				StringTokenizer tokes = new StringTokenizer( req );
				String reqNote = tokes.nextToken();
				buffer.append( reqNote ).append( ": " );
				Note requestedNote = Note.parse( reqNote );

				String dir = tokes.nextToken();
				String distStr = tokes.nextToken();

				boolean found = false;
				int idx;
				for ( idx = 0; idx < scale.length; ++idx ) {
					if ( scale[idx] == requestedNote ) {
						found = true;
						break;
					}
				}

				if ( !found ) {
					buffer.append( "invalid note for this key" );
				} else {
					buffer.append( dir ).append( ' ' ).append( distStr ).append( " > " );
					int dist = Dist.valueOf( distStr ).d;

					if ( "DOWN".equals( dir ) ) {
						dist = -dist;
					}

					int noteIdx = idx + dist;
					if ( noteIdx < 0 ) {
						noteIdx += 7;
					}
					if ( noteIdx > 6 ) {
						noteIdx %= 7;
					}

					buffer.append( scale[noteIdx].desc );
				}

				buffer.append( '\n' );
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private static enum Dist {
		SECOND(
				1 ),
		THIRD(
				2 ),
		FOURTH(
				3 ),
		FIFTH(
				4 ),
		SIXTH(
				5 ),
		SEVENTH(
				6 ),
		OCTAVE(
				7 );

		private int d;

		private Dist( int d ) {
			this.d = d;
		}
	}

	private static class ScaleManager {
		private static Note[] C = new Note[] { Note.C, Note.D, Note.E, Note.F, Note.G, Note.A, Note.B };
		private static Note[] DF = new Note[] { Note.Df, Note.Ef, Note.F, Note.Gf, Note.Af, Note.Bf, Note.C };
		private static Note[] D = new Note[] { Note.D, Note.E, Note.Fs, Note.G, Note.A, Note.B, Note.Cs };
		private static Note[] EF = new Note[] { Note.Ef, Note.F, Note.G, Note.Af, Note.Bf, Note.C, Note.D };
		private static Note[] E = new Note[] { Note.E, Note.Fs, Note.Gs, Note.A, Note.B, Note.Cs, Note.Ds };
		private static Note[] F = new Note[] { Note.F, Note.G, Note.A, Note.Bf, Note.C, Note.D, Note.E };
		private static Note[] GF = new Note[] { Note.Gf, Note.Af, Note.Bf, Note.Cf, Note.Df, Note.Ef, Note.F };
		private static Note[] G = new Note[] { Note.G, Note.A, Note.B, Note.C, Note.D, Note.E, Note.Fs };
		private static Note[] AF = new Note[] { Note.Af, Note.Bf, Note.C, Note.Df, Note.Ef, Note.F, Note.G };
		private static Note[] A = new Note[] { Note.A, Note.B, Note.Cs, Note.D, Note.E, Note.Fs, Note.Gs };
		private static Note[] BF = new Note[] { Note.Bf, Note.C, Note.D, Note.Ef, Note.F, Note.G, Note.A };
		private static Note[] B = new Note[] { Note.B, Note.Cs, Note.Ds, Note.E, Note.Fs, Note.Gs, Note.As };

		public static Note[] getScale( Note note ) {
			switch ( note ) {
				case C :
					return C;
				case Df :
					return DF;
				case D :
					return D;
				case Ef :
					return EF;
				case E :
					return E;
				case F :
					return F;
				case Gf :
					return GF;
				case G :
					return G;
				case Af :
					return AF;
				case A :
					return A;
				case Bf :
					return BF;
				case B :
					return B;
			}

			return null;
		}
	}

	private static enum Scale {
		CB(
				Note.C,
				Note.Bs ),
		CD(
				Note.Df,
				Note.Cs ),
		DD(
				Note.D,
				Note.D ),
		DE(
				Note.Ef,
				Note.Ds ),
		EF(
				Note.Ff,
				Note.E ),
		FE(
				Note.F,
				Note.Es ),
		FG(
				Note.Gf,
				Note.Fs ),
		GG(
				Note.G,
				Note.G ),
		GA(
				Note.Af,
				Note.Gs ),
		AA(
				Note.A,
				Note.A ),
		AB(
				Note.Bf,
				Note.As ),
		BC(
				Note.Cf,
				Note.B );

		public Note getSharp() {
			return sharp;
		}

		public Note getFlat() {
			return flat;
		}

		private Note sharp;
		private Note flat;

		private Scale( Note flat, Note sharp ) {
			this.flat = flat;
			this.sharp = sharp;
		}
	}

	private static enum Note {
		C(
				"C" ),
		Bs(
				"B#" ),
		Cs(
				"C#" ),
		Df(
				"Db" ),
		D(
				"D" ),
		Ds(
				"D#" ),
		Ef(
				"Eb" ),
		E(
				"E" ),
		Ff(
				"Fb" ),
		F(
				"F" ),
		Es(
				"E#" ),
		Fs(
				"F#" ),
		Gf(
				"Gb" ),
		G(
				"G" ),
		Gs(
				"G#" ),
		Af(
				"Ab" ),
		A(
				"A" ),
		As(
				"A#" ),
		Bf(
				"Bb" ),
		B(
				"B" ),
		Cf(
				"Cb" );

		public static Note parse( String note ) {
			char main = note.charAt( 0 );
			boolean isSharpFlat = note.length() > 1;
			char sf = isSharpFlat ? note.charAt( 1 ) : 0;

			switch ( main ) {
				case 'C' :
					if ( sf == 0 ) {
						return C;
					} else if ( sf == SHARP ) {
						return Cs;
					} else {
						return Cf;
					}
				case 'B' :
					if ( sf == 0 ) {
						return B;
					} else if ( sf == SHARP ) {
						return Bs;
					} else {
						return Bf;
					}
				case 'D' :
					if ( sf == 0 ) {
						return D;
					} else if ( sf == SHARP ) {
						return Ds;
					} else {
						return Df;
					}
				case 'E' :
					if ( sf == 0 ) {
						return E;
					} else if ( sf == SHARP ) {
						return Es;
					} else {
						return Ef;
					}
				case 'F' :
					if ( sf == 0 ) {
						return F;
					} else if ( sf == SHARP ) {
						return Fs;
					} else {
						return Ff;
					}
				case 'G' :
					if ( sf == 0 ) {
						return G;
					} else if ( sf == SHARP ) {
						return Gs;
					} else {
						return Gf;
					}
				case 'A' :
					if ( sf == 0 ) {
						return A;
					} else if ( sf == SHARP ) {
						return As;
					} else {
						return Af;
					}
			}

			return null;
		}

		private String desc;

		private Note( String desc ) {
			this.desc = desc;
		}

		private static final char FLAT = 'b';
		private static final char SHARP = '#';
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
