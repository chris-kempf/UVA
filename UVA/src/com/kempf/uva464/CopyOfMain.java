package com.kempf.uva464;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class CopyOfMain {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		ProductionManager manager = new ProductionManager();
		String token;
		StringBuilder buffer = new StringBuilder( 1024 );

		while ( ( token = reader.next() ) != null ) {
			buffer.setLength( 0 );
			ProductionType type = ProductionType.parse( token );
			Production production = manager.get( type );

			production.produce( buffer, manager );
			System.out.println( buffer );
		}
	}

	private static class Sentence extends Production {
		private ProductionRule[] prods;

		public Sentence() {
			init();
		}

		@Override
		public void produce( StringBuilder productionBuffer, ProductionManager pm ) {
			++k;
			produce( prods[( k - 1 ) % 2].types, productionBuffer, pm );
		}

		private void init() {
			prods = new ProductionRule[ 2 ];
			prods[0] = new ProductionRule( new ProductionType[] { ProductionType.TransSentence } );
			prods[1] = new ProductionRule( new ProductionType[] { ProductionType.InTransSentence } );
		}
	}

	private static class TransSentence extends Production {
		private ProductionType[] prods = new ProductionType[] { ProductionType.Subject, ProductionType.VerbPhrase, ProductionType.Object,
				ProductionType.PrepPhrase };

		@Override
		public void produce( StringBuilder productionBuffer, ProductionManager pm ) {
			produce( prods, productionBuffer, pm );
		}

	}

	private static class InTransSentence extends Production {
		private ProductionType[] prods = new ProductionType[] { ProductionType.Subject, ProductionType.InTransVerbPhrase, ProductionType.PrepPhrase };

		@Override
		public void produce( StringBuilder productionBuffer, ProductionManager pm ) {
			produce( prods, productionBuffer, pm );
		}

	}

	private static class Subject extends Production {
		private ProductionType[] prods = new ProductionType[] { ProductionType.NounPhrase };

		@Override
		public void produce( StringBuilder productionBuffer, ProductionManager pm ) {
			produce( prods, productionBuffer, pm );
		}

	}

	private static class Object extends Production {
		private ProductionType[] prods = new ProductionType[] { ProductionType.NounPhrase };

		@Override
		public void produce( StringBuilder productionBuffer, ProductionManager pm ) {
			produce( prods, productionBuffer, pm );
		}

	}

	private static class NounPhrase extends Production {
		private ProductionType[] prods = new ProductionType[] { ProductionType.Article, ProductionType.ModifiedNoun };

		@Override
		public void produce( StringBuilder productionBuffer, ProductionManager pm ) {
			produce( prods, productionBuffer, pm );
		}

	}

	private static class ModifiedNoun extends Production {
		private ProductionRule[] prods;

		public ModifiedNoun() {
			init();
		}

		@Override
		public void produce( StringBuilder productionBuffer, ProductionManager pm ) {
			++k;
			produce( prods[( k - 1 ) % 2].types, productionBuffer, pm );
		}

		private void init() {
			prods = new ProductionRule[ 2 ];
			prods[0] = new ProductionRule( new ProductionType[] { ProductionType.Noun } );
			prods[1] = new ProductionRule( new ProductionType[] { ProductionType.Modifier, ProductionType.Noun } );
		}
	}

	private static class Modifier extends Production {
		private ProductionRule[] prods;

		public Modifier() {
			init();
		}

		@Override
		public void produce( StringBuilder productionBuffer, ProductionManager pm ) {
			++k;
			produce( prods[( k - 1 ) % 2].types, productionBuffer, pm );
		}

		private void init() {
			prods = new ProductionRule[ 2 ];
			prods[0] = new ProductionRule( new ProductionType[] { ProductionType.Adjective } );
			prods[1] = new ProductionRule( new ProductionType[] { ProductionType.Adverb, ProductionType.Adjective } );
		}

	}

	private static class VerbPhrase extends Production {
		private ProductionRule[] prods;

		public VerbPhrase() {
			init();
		}

		@Override
		public void produce( StringBuilder productionBuffer, ProductionManager pm ) {
			++k;
			produce( prods[( k - 1 ) % 2].types, productionBuffer, pm );
		}

		private void init() {
			prods = new ProductionRule[ 2 ];
			prods[0] = new ProductionRule( new ProductionType[] { ProductionType.TransVerb } );
			prods[1] = new ProductionRule( new ProductionType[] { ProductionType.Adverb, ProductionType.TransVerb } );
		}

	}

	private static class InTransVerbPhrase extends Production {
		private ProductionRule[] prods;

		public InTransVerbPhrase() {
			init();
		}

		@Override
		public void produce( StringBuilder productionBuffer, ProductionManager pm ) {
			++k;
			produce( prods[( k - 1 ) % 2].types, productionBuffer, pm );
		}

		private void init() {
			prods = new ProductionRule[ 2 ];
			prods[0] = new ProductionRule( new ProductionType[] { ProductionType.InTransVerb } );
			prods[1] = new ProductionRule( new ProductionType[] { ProductionType.Adverb, ProductionType.InTransVerb } );
		}

	}

	private static class PrepPhrase extends Production {
		private ProductionRule[] prods;

		public PrepPhrase() {
			init();
		}

		@Override
		public void produce( StringBuilder productionBuffer, ProductionManager pm ) {
			++k;
			produce( prods[( k - 1 ) % 2].types, productionBuffer, pm );
		}

		private void init() {
			prods = new ProductionRule[ 2 ];
			prods[0] = new ProductionRule( new ProductionType[] { ProductionType.Preposition, ProductionType.NounPhrase } );
			prods[1] = new ProductionRule( new ProductionType[] { ProductionType.Empty } );
		}

	}

	private static class Terminal extends Production {
		private String[] terms;
		private int mod;

		public Terminal( String[] terms ) {
			this.terms = terms;
			this.mod = terms.length;
		}

		@Override
		public void produce( StringBuilder productionBuffer, ProductionManager pm ) {
			int len = productionBuffer.length();

			if ( len > 0 && productionBuffer.charAt( len - 1 ) != ' ' ) {
				productionBuffer.append( ' ' );
			}

//			++k;
			productionBuffer.append( terms[k % mod] );
		}

	}

	private static class Empty extends Production {

		@Override
		public void produce( StringBuilder productionBuffer, ProductionManager pm ) {

		}

	}

	private static abstract class Production {
		protected static int k = 0;

		public abstract void produce( StringBuilder productionBuffer, ProductionManager pm );

		protected void produce( ProductionType[] types, StringBuilder productionBuffer, ProductionManager pm ) {
			for ( int i = 0; i < types.length; ++i ) {
				Production production = pm.get( types[i] );
				production.produce( productionBuffer, pm );
			}
		}

	}

	private static class ProductionManager {
		private Map<ProductionType, Production> typeToProd = new HashMap<ProductionType, Production>();

		public ProductionManager() {
			init();
		}

		public Production get( ProductionType type ) {
			return typeToProd.get( type );
		}

		private void init() {
			typeToProd.put( ProductionType.Sentence, new Sentence() );
			typeToProd.put( ProductionType.TransSentence, new TransSentence() );
			typeToProd.put( ProductionType.InTransSentence, new InTransSentence() );

			typeToProd.put( ProductionType.Subject, new Subject() );
			typeToProd.put( ProductionType.Object, new Object() );
			typeToProd.put( ProductionType.NounPhrase, new NounPhrase() );

			typeToProd.put( ProductionType.ModifiedNoun, new ModifiedNoun() );
			typeToProd.put( ProductionType.Modifier, new Modifier() );

			typeToProd.put( ProductionType.VerbPhrase, new VerbPhrase() );
			typeToProd.put( ProductionType.InTransVerbPhrase, new InTransVerbPhrase() );
			typeToProd.put( ProductionType.PrepPhrase, new PrepPhrase() );

			typeToProd.put( ProductionType.Noun, new Terminal( new String[] { "man", "dog", "fish", "computer", "waves" } ) );
			typeToProd.put( ProductionType.TransVerb, new Terminal( new String[] { "struck", "saw", "bit", "took" } ) );
			typeToProd.put( ProductionType.InTransVerb, new Terminal( new String[] { "slept", "jumped", "walked", "swam" } ) );
			typeToProd.put( ProductionType.Article, new Terminal( new String[] { "the", "a" } ) );
			typeToProd.put( ProductionType.Adjective, new Terminal( new String[] { "green", "small", "rabid", "quick" } ) );
			typeToProd.put( ProductionType.Adverb, new Terminal( new String[] { "nearly", "suddenly", "restlessly" } ) );
			typeToProd.put( ProductionType.Preposition, new Terminal( new String[] { "on", "over", "through" } ) );

			typeToProd.put( ProductionType.Empty, new Empty() );
		}

	}

	private static class ProductionRule {
		private ProductionType[] types;

		public ProductionRule( ProductionType[] types ) {
			this.types = types;
		}

		public ProductionType[] getTypes() {
			return types;
		}

	}

	private static enum ProductionType {
		Sentence,
		TransSentence,
		InTransSentence,
		Subject,
		Object,
		NounPhrase,
		ModifiedNoun,
		Modifier,
		VerbPhrase,
		InTransVerbPhrase,
		PrepPhrase,
		Noun,
		TransVerb,
		InTransVerb,
		Article,
		Adjective,
		Adverb,
		Preposition,
		Empty;

		public static ProductionType parse( String type ) {
			if ( "sentence".equals( type ) ) {
				return Sentence;
			} else if ( "trans-sentence".equals( type ) ) {
				return TransSentence;
			} else if ( "intrans-sentence".equals( type ) ) {
				return InTransSentence;
			} else if ( "subject".equals( type ) ) {
				return Subject;
			} else if ( "object".equals( type ) ) {
				return Object;
			} else if ( "noun-phrase".equals( type ) ) {
				return NounPhrase;
			} else if ( "modified-noun".equals( type ) ) {
				return ModifiedNoun;
			} else if ( "modifier".equals( type ) ) {
				return Modifier;
			} else if ( "verb-phrase".equals( type ) ) {
				return VerbPhrase;
			} else if ( "intrans-verb-phrase".equals( type ) ) {
				return InTransVerbPhrase;
			} else if ( "prep-phrase".equals( type ) ) {
				return PrepPhrase;
			} else if ( "noun".equals( type ) ) {
				return Noun;
			} else if ( "trans-verb".equals( type ) ) {
				return TransVerb;
			} else if ( "intrans-verb".equals( type ) ) {
				return InTransVerb;
			} else if ( "article".equals( type ) ) {
				return Article;
			} else if ( "adjective".equals( type ) ) {
				return Adjective;
			} else if ( "adverb".equals( type ) ) {
				return Adverb;
			} else if ( "preposition".equals( type ) ) {
				return Preposition;
			} else {
				return Empty;
			}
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
