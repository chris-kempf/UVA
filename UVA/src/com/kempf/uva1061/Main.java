package com.kempf.uva1061;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static final String HUH = "?";

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		int caseId = 1;

		while ( ( input = readNextNonEmptyLine() ) != null ) {
			data = new StringTokenizer( input );

			String parent1 = data.nextToken();
			String parent2 = data.nextToken();
			String child = data.nextToken();

			if ( "E".equals( parent1 ) && "N".equals( parent2 ) && "D".equals( child ) ) {
				break;
			}

			bleedTheFreak( caseId, parent1, parent2, child );
			++caseId;
		}
	}

	private void bleedTheFreak( int caseId, String parent1, String parent2, String child ) {
		if ( HUH.equals( parent1 ) ) {
			findParentType( caseId, true, parent2, child );
		} else if ( HUH.equals( parent2 ) ) {
			findParentType( caseId, false, parent1, child );
		} else {
			findChildType( caseId, parent1, parent2 );
		}
	}

	private void findParentType( int caseId, boolean p1IsMissing, String otherParent, String child ) {
		TypeAndRh t1 = TypeAndRh.fromString( otherParent );
		TypeAndRh ch = TypeAndRh.fromString( child );
		List<TypeAndRh> valid = new ArrayList<TypeAndRh>();

		for ( TypeAndRh pos : TypeAndRh.allPossible() ) {
			if ( TypeAndRh.consistent( t1, pos, ch ) ) {
				valid.add( pos );
			}
		}

		if ( p1IsMissing ) {
			print( caseId, getTypeString( valid ), otherParent, child );
		} else {
			print( caseId, otherParent, getTypeString( valid ), child );
		}
	}

	private void findChildType( int caseId, String parent1, String parent2 ) {
		TypeAndRh t1 = TypeAndRh.fromString( parent1 );
		TypeAndRh t2 = TypeAndRh.fromString( parent2 );

		List<ABOCombo> p1 = new ArrayList<ABOCombo>();
		List<ABOCombo> p2 = new ArrayList<ABOCombo>();

		ABOCombo.getComboForType( t1.type, p1 );
		ABOCombo.getComboForType( t2.type, p2 );

		Set<BloodType> possibleTypes = new HashSet<BloodType>();

		for ( ABOCombo p1Combo : p1 ) {
			String p1Str = p1Combo.toString();
			char p1First = p1Str.charAt( 0 );
			char p1Second = p1Str.charAt( 1 );

			for ( ABOCombo p2Combo : p2 ) {
				String p2Str = p2Combo.toString();
				char p2First = p2Str.charAt( 0 );
				char p2Second = p2Str.charAt( 1 );

				possibleTypes.add( BloodType.fromTypeStr( "" + p1First + p2First ) );
				possibleTypes.add( BloodType.fromTypeStr( "" + p1First + p2Second ) );
				possibleTypes.add( BloodType.fromTypeStr( "" + p1Second + p2First ) );
				possibleTypes.add( BloodType.fromTypeStr( "" + p1Second + p2Second ) );
			}
		}

		checkRhPrintResults( caseId, parent1, parent2, t1, t2, possibleTypes );
	}

	private void print( int caseId, String parent1, String parent2, String child ) {
		System.out.println( String.format( "Case %d: %s %s %s", caseId, parent1, parent2, child ) );
	}

	private void checkRhPrintResults( int caseId, String parent1, String parent2, TypeAndRh t1, TypeAndRh t2, Set<BloodType> possibleTypes ) {
		List<TypeAndRh> pos = new ArrayList<TypeAndRh>();
		boolean negOnly = bothMatchRh( t1, t2, Rh.Neg );

		for ( BloodType type : possibleTypes ) {
			if ( negOnly ) {
				pos.add( new TypeAndRh( type, Rh.Neg ) );
			} else {
				pos.add( new TypeAndRh( type, Rh.Neg ) );
				pos.add( new TypeAndRh( type, Rh.Pos ) );
			}
		}

		print( caseId, parent1, parent2, getTypeString( pos ) );
	}

	private String getTypeString( List<TypeAndRh> types ) {
		if ( types.size() == 0 ) {
			return "IMPOSSIBLE";
		}

		StringBuilder buffer = new StringBuilder( 64 );
		int count = 0;

		for ( TypeAndRh type : types ) {
			buffer.append( type.type );
			if ( type.rh == Rh.Neg ) {
				buffer.append( "-, " );
			} else {
				buffer.append( "+, " );
			}

			++count;
		}

		String bts = buffer.toString();
		if ( count == 1 ) {
			return bts.substring( 0, bts.length() - 2 );
		} else {
			return "{" + bts.substring( 0, bts.length() - 2 ) + "}";
		}
	}

	private boolean bothMatchRh( TypeAndRh t1, TypeAndRh t2, Rh targ ) {
		return t1.rh == targ && t2.rh == targ;
	}

	private static class TypeAndRh {
		private BloodType type;
		private Rh rh;

		public static List<TypeAndRh> allPossible() {
			List<TypeAndRh> all = new ArrayList<TypeAndRh>();

			for ( BloodType type : BloodType.values() ) {
				all.add( new TypeAndRh( type, Rh.Pos ) );
				all.add( new TypeAndRh( type, Rh.Neg ) );
			}

			return all;
		}

		public static TypeAndRh fromString( String typeAndRh ) {
			return new TypeAndRh( BloodType.fromTypeStr( typeAndRh ), Rh.fromRhStr( typeAndRh ) );
		}

		public TypeAndRh( BloodType type, Rh rh ) {
			this.type = type;
			this.rh = rh;
		}

		public static boolean consistent( TypeAndRh t1, TypeAndRh t2, TypeAndRh ch ) {
			if ( t1.rh == Rh.Neg && t2.rh == Rh.Neg && ch.rh != Rh.Neg ) {
				return false;
			}

			List<ABOCombo> p1 = new ArrayList<ABOCombo>();
			List<ABOCombo> p2 = new ArrayList<ABOCombo>();

			ABOCombo.getComboForType( t1.type, p1 );
			ABOCombo.getComboForType( t2.type, p2 );

			for ( ABOCombo p1Combo : p1 ) {
				String p1Str = p1Combo.toString();
				char p1First = p1Str.charAt( 0 );
				char p1Second = p1Str.charAt( 1 );

				for ( ABOCombo p2Combo : p2 ) {
					String p2Str = p2Combo.toString();
					char p2First = p2Str.charAt( 0 );
					char p2Second = p2Str.charAt( 1 );

					if ( BloodType.fromTypeStr( "" + p1First + p2First ) == ch.type ) {
						return true;
					}

					if ( BloodType.fromTypeStr( "" + p1First + p2Second ) == ch.type ) {
						return true;
					}

					if ( BloodType.fromTypeStr( "" + p1Second + p2First ) == ch.type ) {
						return true;
					}

					if ( BloodType.fromTypeStr( "" + p1Second + p2Second ) == ch.type ) {
						return true;
					}
				}
			}

			return false;
		}

		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ( ( rh == null ) ? 0 : rh.hashCode() );
			result = prime * result + ( ( type == null ) ? 0 : type.hashCode() );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			TypeAndRh other = (TypeAndRh) obj;
			if ( rh != other.rh )
				return false;
			if ( type != other.type )
				return false;
			return true;
		}

	}

	private static enum Rh {
		Pos, Neg;

		public static Rh fromRhStr( String ps ) {
			char sign = ps.charAt( ps.length() - 1 );

			if ( sign == '+' ) {
				return Pos;
			} else {
				return Neg;
			}
		}
	}

	private static enum BloodType {
		A, AB, B, O;

		public static BloodType fromTypeStr( String type ) {
			if ( type.startsWith( "AB" ) || type.startsWith( "BA" ) ) {
				return AB;
			} else if ( type.startsWith( "A" ) || type.startsWith( "OA" ) ) {
				return A;
			} else if ( type.startsWith( "B" ) || type.startsWith( "OB" ) ) {
				return B;
			} else {
				return O;
			}
		}
	}

	private static enum ABOCombo {
		AA( BloodType.A ), AB( BloodType.AB ), AO( BloodType.A ), BB( BloodType.B ), BO( BloodType.B ), OO( BloodType.O );

		public static void getComboForType( BloodType type, List<ABOCombo> aboList ) {
			switch ( type ) {
				case A :
					aboList.add( AA );
					aboList.add( AO );
					break;
				case B :
					aboList.add( BB );
					aboList.add( BO );
					break;
				case AB :
					aboList.add( AB );
					break;
				case O :
					aboList.add( OO );
					break;
			}
		}

		public BloodType getBloodType() {
			return bloodType;
		}

		private BloodType bloodType;

		private ABOCombo( BloodType type ) {
			this.bloodType = type;
		}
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
