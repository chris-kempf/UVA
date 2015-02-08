package com.kempf.uva126;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );
			String expressionOne = data.nextToken();

			if ( expressionOne.equals( "#" ) ) {
				break;
			}

			input = Main.readln( 255 );
			data = new StringTokenizer( input );

			String expressionTwo = data.nextToken();
			multiply( expressionOne, expressionTwo );
		}
	}

	private void multiply( String expressionOne, String expressionTwo ) {
		Expression one = Expression.parse( expressionOne );
		Expression two = Expression.parse( expressionTwo );

		Expression result = one.multiply( two );
		Expression simplifiedResult = result.simplify();

		for ( String line : simplifiedResult.getPrettyPrint() ) {
			System.out.println( line );
		}
	}

	private static class Expression {
		private LinkedList<Term> terms = new LinkedList<Term>();

		public static Expression parse( String exString ) {
			Expression expression = new Expression();
			StringBuilder buffer = new StringBuilder( 128 );
			char[] excs = exString.toCharArray();

			for ( int i = 0; i < excs.length; ++i ) {
				if ( excs[i] == '+' || excs[i] == '-' ) {
					expression.addTerm( new Term( buffer.toString() ) );
					buffer.setLength( 0 );
				}

				buffer.append( excs[i] );
			}

			expression.addTerm( new Term( buffer.toString() ) );
			return expression;
		}

		public void orderTerms() {
			LinkedList<Term> ordered = new LinkedList<Term>();
			List<Term> termProcessed = new ArrayList<Term>();

			for ( int i = 201; i > -201; --i ) {
				for ( Term term : terms ) {
					if ( i > 0 ) {
						if ( term.xExp == i ) {
							termProcessed.add( term );
						}
					} else if ( i <= 0 ) {
						if ( term.yExp == -i ) {
							termProcessed.add( term );
						}
					}
				}

				if ( termProcessed.size() > 0 ) {
					Collections.sort( termProcessed );

					for ( Term term : termProcessed ) {
						ordered.add( term );
					}

					terms.removeAll( termProcessed );
					termProcessed.clear();
				}
			}

			this.terms = ordered;
		}

		public List<String> getPrettyPrint() {
			orderTerms();

			StringBuilder exponentBuffer = new StringBuilder( 128 );
			StringBuilder termBuffer = new StringBuilder( 128 );

			boolean firstTerm = true;
			for ( Term term : this.terms ) {
				if ( term.constant == 0 ) {
					continue;
				}

				if ( firstTerm ) {
					if ( term.constant < 0 ) {
						appendTerms( termBuffer, exponentBuffer, "-" );
					}

					if ( Math.abs( term.constant ) > 1 ) {
						appendTerms( termBuffer, exponentBuffer, String.valueOf( Math.abs( term.constant ) ) );
					}

					if ( Math.abs( term.constant ) == 1 && term.xExp == 0 && term.yExp == 0 ) {
						appendTerms( termBuffer, exponentBuffer, String.valueOf( Math.abs( term.constant ) ) );
					}
					firstTerm = false;
				} else {
					String signString = term.constant < 0 ? " - " : " + ";

					if ( term.constant < 0 ) {
						term.constant = -term.constant;
					}

					appendTerms( termBuffer, exponentBuffer, signString );
					if ( term.constant > 1 || ( term.xExp == 0 && term.yExp == 0 ) ) {
						appendTerms( termBuffer, exponentBuffer, String.valueOf( term.constant ) );
						firstTerm = false;
					}
				}

				if ( term.xExp > 0 ) {
					addVariable( "x", term.xExp, exponentBuffer, termBuffer );
				}

				if ( term.yExp > 0 ) {
					addVariable( "y", term.yExp, exponentBuffer, termBuffer );
				}
			}

			List<String> print = new ArrayList<String>();
			print.add( exponentBuffer.toString() );
			print.add( termBuffer.toString() );
			return print;
		}

		private void addVariable( String expVariable, int value, StringBuilder expBuffer, StringBuilder termBuffer ) {
			termBuffer.append( expVariable );
			expBuffer.append( " " );

			if ( value > 1 ) {
				String exp = String.valueOf( value );
				expBuffer.append( exp );

				for ( int i = 0; i < exp.length(); ++i ) {
					termBuffer.append( " " );
				}
			}
		}

		private void appendTerms( StringBuilder termBuffer, StringBuilder spaceBuffer, String term ) {
			termBuffer.append( term );

			for ( int i = 0; i < term.length(); ++i ) {
				spaceBuffer.append( " " );
			}
		}

		public Expression simplify() {
			Expression simplified = new Expression();

			while ( !terms.isEmpty() ) {
				Term term = terms.removeFirst();

				Set<Term> likeTerms = likeTerms( term );
				for ( Term likeTerm : likeTerms ) {
					term = term.add( likeTerm );
				}

				simplified.addTerm( term );
				terms.removeAll( likeTerms );
			}

			simplified.orderTerms();
			return simplified;
		}

		private Set<Term> likeTerms( Term target ) {
			Set<Term> terms = new HashSet<Term>();

			for ( Term term : this.terms ) {
				if ( term.xExp == target.xExp && term.yExp == target.yExp ) {
					terms.add( term );
				}
			}

			return terms;
		}

		public Expression multiply( Expression other ) {
			Expression exp = new Expression();

			for ( Term thisTerm : this.terms ) {
				for ( Term otherTerm : other.terms ) {
					exp.addTerm( thisTerm.multiply( otherTerm ) );
				}
			}

			return exp;
		}

		public void addTerm( Term term ) {
			terms.add( term );
		}

		@Override
		public String toString() {
			StringBuilder buffer = new StringBuilder( 128 );

			for ( Term term : terms ) {
				buffer.append( term.toString() );
			}

			return buffer.toString();
		}

	}

	private static class Term implements Comparable<Term> {
		private static final int DEFAULT_EXP = 0;
		private static final int DEFAULT_CONSTANT = 1;

		private int constant = DEFAULT_CONSTANT;
		private int xExp = DEFAULT_EXP;
		private int yExp = DEFAULT_EXP;

		public Term( String term ) {
			parse( term );
		}

		public Term( int constant, int xExp, int yExp ) {
			this.constant = constant;
			this.xExp = xExp;
			this.yExp = yExp;
		}

		public Term add( Term other ) {
			return new Term( this.constant + other.constant, this.xExp, this.yExp );
		}

		public Term multiply( Term other ) {
			int constant = this.constant * other.constant;
			int xExp = this.xExp + other.xExp;
			int yExp = this.yExp + other.yExp;

			return new Term( constant, xExp, yExp );
		}

		@Override
		public String toString() {
			StringBuilder buffer = new StringBuilder( 256 );

			if ( constant > 0 ) {
				buffer.append( " + " );
			} else {
				buffer.append( " - " );
			}

			if ( constant < 0 ) {
				buffer.append( -constant );
			} else {
				buffer.append( constant );
			}

			if ( xExp != 0 ) {
				buffer.append( "x" );
			}

			if ( xExp > 1 ) {
				buffer.append( "^" ).append( xExp );
			}

			if ( yExp != 0 ) {
				buffer.append( "y" );
			}

			if ( yExp > 1 ) {
				buffer.append( "^" ).append( yExp );
			}

			return buffer.toString();
		}

		@Override
		public int compareTo( Term other ) {
			int diff = other.xExp - xExp;

			if ( diff == 0 ) {
				return yExp - other.yExp;
			}

			return 0;
		}

		private void parse( String term ) {
			if ( term.isEmpty() ) {
				this.constant = 0;
				return;
			}

			this.constant = parseNumber( term, 0, false );
			int xIdx = term.indexOf( "x" );

			if ( xIdx != -1 ) {
				xExp = parseNumber( term, xIdx + 1, true );
			}

			int yIdx = term.indexOf( "y" );
			if ( yIdx != -1 ) {
				yExp = parseNumber( term, yIdx + 1, true );
			}
		}

		private int parseNumber( String term, int idx, boolean exp ) {
			StringBuilder buffer = new StringBuilder( 16 );

			while ( idx < term.length() && ( term.charAt( idx ) == '-' || term.charAt( idx ) == '+' || Character.isDigit( term.charAt( idx ) ) ) ) {
				buffer.append( term.charAt( idx ) );
				++idx;
			}

			if ( !buffer.toString().isEmpty() ) {
				String constantStr = buffer.toString();

				if ( constantStr.length() == 1 && constantStr.charAt( 0 ) == '-' ) {
					return -1;
				} else if ( constantStr.length() == 1 && constantStr.charAt( 0 ) == '+' ) {
					return 1;
				}

				return Integer.parseInt( constantStr );
			}

			return 1;
		}
	}

	static String readln( int maxLg ) {
		byte lin[] = new byte[ maxLg ];
		int lg = 0, car = -1;

		try {
			while ( lg < maxLg ) {
				car = System.in.read();
				if ( ( car < 0 ) || ( car == '\n' ) )
					break;
				lin[lg++] += car;
			}
		} catch ( IOException e ) {
			return ( null );
		}

		if ( ( car < 0 ) && ( lg == 0 ) )
			return ( null );
		return ( new String( lin, 0, lg ) );
	}

	public static void main( String args[] ) {
		Main myWork = new Main();
		myWork.solve();
	}

}
