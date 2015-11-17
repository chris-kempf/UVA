package com.kempf.uva872;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private StringBuilder aux = new StringBuilder( 16384 );

	void solve() throws IOException {
		String variables;
		String constraints;
		int cases = Integer.parseInt( Main.readln().trim() );
		Main.readln();

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				buffer.append( '\n' );
			}

			variables = Main.readln();
			constraints = Main.readln();
			processInputs( variables, constraints );
			Main.readln();
		}

		System.out.print( buffer );
	}

	private void processInputs( String variables, String constraints ) {
		VariableManager varManager = getVariableManager( variables );
		ConstraintManager conManager = getConstraintManager( constraints );
		List<String> validOrderings = new ArrayList<String>();

		backtrackButNotReallyBacktracking( varManager, conManager, new Ordering(), validOrderings );

		Collections.sort( validOrderings );
		if ( validOrderings.isEmpty() ) {
			buffer.append( "NO\n" );
		} else {
			for ( String ordering : validOrderings ) {
				buffer.append( ordering ).append( '\n' );
			}
		}
	}

	private void backtrackButNotReallyBacktracking( VariableManager varManager, ConstraintManager conManager, Ordering ordering,
			List<String> validOrderings ) {

		if ( ordering.isValid( conManager ) ) {
			Set<Character> unused = varManager.getUnusedVariables( ordering );

			if ( unused.isEmpty() ) {
				validOrderings.add( ordering.getOrdering() );
			} else {
				for ( char var : unused ) {
					Ordering copy = new Ordering( ordering );
					copy.addVariable( var );
					backtrackButNotReallyBacktracking( varManager, conManager, copy, validOrderings );
				}
			}
		}
	}

	private ConstraintManager getConstraintManager( String constraints ) {
		ConstraintManager conManager = new ConstraintManager();
		StringTokenizer tokenizer = new StringTokenizer( constraints );

		while ( tokenizer.hasMoreElements() ) {
			String cons = tokenizer.nextToken();
			conManager.addConstraint( new Constraint( cons.charAt( 0 ), cons.charAt( 2 ) ) );
		}

		return conManager;
	}

	private VariableManager getVariableManager( String variables ) {
		VariableManager manager = new VariableManager();
		StringTokenizer tokenizer = new StringTokenizer( variables );

		while ( tokenizer.hasMoreElements() ) {
			manager.addVariable( tokenizer.nextToken().charAt( 0 ) );
		}

		return manager;
	}

	private static class VariableManager {
		private Set<Character> variables = new HashSet<Character>();

		public void addVariable( char var ) {
			variables.add( var );
		}

		public Set<Character> getUnusedVariables( Ordering ordering ) {
			return getSetDifference( ordering.charToIdx.keySet() );
		}

		private Set<Character> getSetDifference( Collection<Character> used ) {
			Set<Character> universe = new HashSet<Character>( variables );
			universe.removeAll( used );
			return universe;
		}
	}

	private class Ordering {
		private int nextIdx;
		private Map<Character, Integer> charToIdx = new HashMap<Character, Integer>();

		public Ordering() {

		}

		public Ordering( Ordering original ) {
			this.nextIdx = original.nextIdx;
			this.charToIdx = new HashMap<Character, Integer>( original.charToIdx );
		}

		public String getOrdering() {
			aux.setLength( 0 );
			boolean appendedOne = false;

			for ( char c : getOrderingArr() ) {
				if ( appendedOne ) {
					aux.append( ' ' );
				}

				aux.append( c );
				appendedOne = true;
			}

			return aux.toString();
		}

		private char[] getOrderingArr() {
			char[] ord = new char[ charToIdx.size() ];

			for ( Entry<Character, Integer> entry : charToIdx.entrySet() ) {
				ord[entry.getValue()] = entry.getKey();
			}

			return ord;
		}

		public boolean isValid( ConstraintManager constraintManager ) {
			for ( Constraint constraint : constraintManager.constraints ) {
				if ( charToIdx.containsKey( constraint.beforeVar ) ) {
					if ( charToIdx.containsKey( constraint.afterVar ) && charToIdx.get( constraint.beforeVar ) > charToIdx.get( constraint.afterVar ) ) {
						return false;
					}
				}

				if ( charToIdx.containsKey( constraint.afterVar ) && !charToIdx.containsKey( constraint.beforeVar ) ) {
					return false;
				}
			}

			return true;
		}

		public void addVariable( char var ) {
			charToIdx.put( var, nextIdx++ );
		}
	}

	public static class ConstraintManager {
		private List<Constraint> constraints = new ArrayList<Constraint>();

		public void addConstraint( Constraint constraint ) {
			constraints.add( constraint );
		}
	}

	private static class Constraint {
		private char beforeVar;
		private char afterVar;

		public Constraint( char beforeVar, char afterVar ) {
			this.beforeVar = beforeVar;
			this.afterVar = afterVar;
		}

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
