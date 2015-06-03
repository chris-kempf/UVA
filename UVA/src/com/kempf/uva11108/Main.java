package com.kempf.uva11108;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private int idx;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String wff;

		while ( ( wff = reader.next() ) != null ) {
			wff = wff.trim();

			if ( "0".equals( wff ) ) {
				break;
			}

			process( wff );
		}
	}

	private void process( String wff ) {
		WFF[] exp = parse( wff );
		boolean[] truthValues = new boolean[] { true, false, true, false };
		boolean taut = true;

		for ( boolean p : truthValues ) {
			for ( boolean q : truthValues ) {
				for ( boolean r : truthValues ) {
					for ( boolean s : truthValues ) {
						for ( boolean t : truthValues ) {
							idx = 0;
							if ( !evaluate( exp, p, q, r, s, t ) ) {
								taut = false;
								break;
							}
						}
					}
				}
			}
		}

		if ( taut ) {
			System.out.println( "tautology" );
		} else {
			System.out.println( "not" );
		}
	}

	private boolean evaluate( WFF[] exp, boolean p, boolean q, boolean r, boolean s, boolean t ) {
		WFF next = exp[idx];

		if ( next.isVar() ) {
			Variable var = (Variable) next;

			switch ( var ) {
				case p :
					return p;
				case q :
					return q;
				case r :
					return r;
				case s :
					return s;
				case t :
					return t;
				default:
					return false;
			}
		} else {
			Relation rel = (Relation) next;

			if ( rel == Relation.N ) {
				++idx;
				return next.evaluate( evaluate( exp, p, q, r, s, t ) );
			} else {
				++idx;
				boolean a = evaluate( exp, p, q, r, s, t );
				++idx;
				return next.evaluate( a, evaluate( exp, p, q, r, s, t ) );
			}
		}
	}

	private WFF[] parse( String wff ) {
		int idx = 0;
		WFF[] exp = new WFF[ 100 ];

		for ( char c : wff.toCharArray() ) {
			Variable var = Variable.fromChar( c );

			if ( var != null ) {
				exp[idx++] = var;
				continue;
			}

			Relation rel = Relation.fromChar( c );
			if ( rel != null ) {
				exp[idx++] = rel;
			}
		}

		WFF[] evaluableExp = new WFF[ idx ];
		System.arraycopy( exp, 0, evaluableExp, 0, idx );
		return evaluableExp;
	}

	private static interface WFF {

		public boolean evaluate( boolean a, boolean b );

		public boolean evaluate( boolean a );

		public boolean isVar();

		public boolean isRel();

	}

	private static enum Variable
			implements
			WFF {
		p,
		q,
		r,
		s,
		t;

		public static Variable fromChar( char c ) {
			switch ( c ) {
				case 'p' :
					return p;
				case 'q' :
					return q;
				case 'r' :
					return r;
				case 's' :
					return s;
				case 't' :
					return t;
				default:
					return null;
			}
		}

		@Override
		public boolean evaluate( boolean a ) {
			return a;
		}

		@Override
		public boolean evaluate( boolean a, boolean b ) {
			return false;
		}

		@Override
		public boolean isVar() {
			return true;
		}

		@Override
		public boolean isRel() {
			return false;
		}

	}

	private static enum Relation
			implements
			WFF {
		K(
				new boolean[] { true, false, false, false } ),
		A(
				new boolean[] { true, true, true, false } ),
		N(
				new boolean[] { false, false, true, true } ),
		C(
				new boolean[] { true, false, true, true } ),
		E(
				new boolean[] { true, false, false, true } );

		public static Relation fromChar( char c ) {
			switch ( c ) {
				case 'K' :
					return K;
				case 'A' :
					return A;
				case 'N' :
					return N;
				case 'C' :
					return C;
				case 'E' :
					return E;
				default:
					return null;
			}
		}

		@Override
		public boolean evaluate( boolean a ) {
			return !a;
		}

		public boolean evaluate( boolean a, boolean b ) {
			if ( a && b ) {
				return truthTable[0];
			} else if ( a && !b ) {
				return truthTable[1];
			} else if ( !a && b ) {
				return truthTable[2];
			} else {
				return truthTable[3];
			}
		}

		private boolean[] truthTable;

		private Relation( boolean[] truthTable ) {
			this.truthTable = truthTable;
		}

		@Override
		public boolean isVar() {
			return false;
		}

		@Override
		public boolean isRel() {
			return true;
		}

	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
