package com.kempf.uva537;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 8096 );

		for ( int i = 1; i <= cases; ++i ) {
			buffer.append( "Problem #" ).append( i ).append( '\n' );
			solve( reader.readln(), buffer );
			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private void solve( String prob, StringBuilder buffer ) {
		Quantity q = loadEq( prob ).solve();
		buffer.append( q.concept ).append( '=' ).append( String.format( "%.2f", q.scalar ) ).append( q.unit ).append( '\n' );
	}

	private Eq loadEq( String prob ) {
		String[] ps = prob.split( "=" );
		return new Eq( extractQuantity( ps[0], ps[1] ), extractQuantity( ps[1], ps[2] ) );
	}

	private Quantity extractQuantity( String left, String right ) {
		Concept concept = Concept.valueOf( String.valueOf( left.charAt( left.length() - 1 ) ) );

		String num = "";
		int idx = 0;
		while ( Character.isDigit( right.charAt( idx ) ) || right.charAt( idx ) == '.' ) {
			num += right.charAt( idx );
			++idx;
		}

		double scalar = Double.parseDouble( num );
		char posPref = right.charAt( idx );
		Prefix prefix = Prefix.None;

		if ( Prefix.havePrefix( posPref ) ) {
			prefix = Prefix.valueOf( String.valueOf( posPref ) );
			++idx;
		}

		return new Quantity( scalar, prefix, Unit.valueOf( String.valueOf( right.charAt( idx ) ) ), concept );
	}

	private static class Eq {
		private Quantity a;
		private Quantity b;

		public Eq( Quantity a, Quantity b ) {
			this.a = a;
			this.b = b;
		}

		public Quantity solve() {
			boolean[] haveConcept = new boolean[ 3 ];
			haveConcept[a.concept.ordinal()] = true;
			haveConcept[b.concept.ordinal()] = true;

			Concept solveFor = null;
			for ( int i = 0; i < haveConcept.length; ++i ) {
				if ( !haveConcept[i] ) {
					solveFor = Concept.values()[i];
				}
			}

			if ( solveFor == Concept.P ) {
				return new Quantity( a.getScalarInBaseUnit() * b.getScalarInBaseUnit(), Unit.W, solveFor );
			} else if ( solveFor == Concept.U ) {
				return new Quantity( get( Concept.P ).getScalarInBaseUnit() / get( Concept.I ).getScalarInBaseUnit(), Unit.V, solveFor );
			} else {
				return new Quantity( get( Concept.P ).getScalarInBaseUnit() / get( Concept.U ).getScalarInBaseUnit(), Unit.A, solveFor );
			}
		}

		private Quantity get( Concept c ) {
			if ( a.concept == c ) {
				return a;
			} else {
				return b;
			}
		}
	}

	private static class Quantity {
		private double scalar;
		private Prefix prefix;
		private Unit unit;
		private Concept concept;

		public Quantity( double scalar, Unit unit, Concept concept ) {
			this( scalar, Prefix.None, unit, concept );
		}

		public Quantity( double scalar, Prefix prefix, Unit unit, Concept concept ) {
			this.scalar = scalar;
			this.prefix = prefix;
			this.unit = unit;
			this.concept = concept;
		}

		public double getScalarInBaseUnit() {
			return Prefix.normalize( prefix, scalar );
		}
	}

	private static enum Prefix {
		None,
		m,
		k,
		M;

		public static boolean havePrefix( char c ) {
			return PREFS.indexOf( c ) != -1;
		}

		public static double normalize( Prefix pref, double scalar ) {
			switch ( pref ) {
				case m :
					return scalar / 1000.0;
				case k :
					return scalar * 1000.0;
				case M :
					return scalar * 1e6;
				default:
					return scalar;
			}
		}

		private static final String PREFS = "mkM";
	}

	private static enum Concept {
		P,
		U,
		I;
	}

	private static enum Unit {
		W,
		V,
		A;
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
