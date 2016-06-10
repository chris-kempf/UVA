package com.kempf.uva1597;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static final String DOC = "**********";
	private StringBuilder buffer = new StringBuilder( 16384 );
	private DocumentManager docManager;
	private InvertedIndexManager index;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int docs = reader.nextInt();
		String line;
		docManager = new DocumentManager();
		index = new InvertedIndexManager();

		for ( int i = 0; i < docs; ++i ) {
			List<String> lines = new ArrayList<String>();

			while ( ( line = reader.readln() ) != null ) {
				if ( DOC.equals( line ) ) {
					break;
				} else {
					lines.add( line );
				}
			}

			Document doc = new Document( lines );
			docManager.addDocument( doc );
			index.indexDocument( i, doc );
		}

		int Q = reader.nextInt();
		for ( int q = 0; q < Q; ++q ) {
			String[] qstr = reader.readln().toLowerCase().split( "\\s+" );
			boolean appended = false;

			if ( qstr.length == 1 ) {
				appended = index.processSingleTerm( qstr[0], buffer );
			} else if ( qstr.length == 2 ) {
				appended = index.processNotTerm( qstr[1], buffer );
			} else if ( qstr[1].equals( "and" ) ) {
				appended = index.processAndTerm( qstr[0], qstr[2], buffer );
			} else {
				appended = index.processOrTerm( qstr[0], qstr[2], buffer );
			}

			if ( !appended ) {
				buffer.append( "Sorry, I found nothing.\n" );
			}

			buffer.append( "==========\n" );
		}

		PrintWriter writer = new PrintWriter( new OutputStreamWriter( System.out, "ISO-8859-1" ) );
		writer.print( buffer );
		writer.flush();
	}

	private class InvertedIndexManager {
		private StringBuilder buffer = new StringBuilder( 128 );
		private Map<String, InvertedIndex> wordToIndex = new HashMap<String, InvertedIndex>();

		public boolean processOrTerm( String term1, String term2, StringBuilder searchBuf ) {
			if ( term1.equals( term2 ) ) {
				return processSingleTerm( term1, searchBuf );
			}

			InvertedIndex inv1 = getIndex( term1 );
			InvertedIndex inv2 = getIndex( term2 );

			return processIndex( InvertedIndex.or( inv1, inv2 ), searchBuf );
		}

		public boolean processAndTerm( String term1, String term2, StringBuilder searchBuf ) {
			if ( term1.equals( term2 ) ) {
				return processSingleTerm( term1, searchBuf );
			}

			InvertedIndex inv1 = getIndex( term1 );
			InvertedIndex inv2 = getIndex( term2 );

			return processIndex( InvertedIndex.and( inv1, inv2 ), searchBuf );
		}

		public boolean processNotTerm( String term, StringBuilder searchBuf ) {
			Set<Integer> withDocs = new HashSet<Integer>( getIndex( term ).getIndices() );
			boolean appended = false;

			for ( int docId = 0, lim = docManager.numDocs(); docId < lim; ++docId ) {
				if ( !withDocs.contains( docId ) ) {
					if ( appended ) {
						searchBuf.append( "----------\n" );
					}

					Document doc = docManager.getDoc( docId );
					for ( String line : doc.doc ) {
						searchBuf.append( line ).append( '\n' );
					}
					appended = true;
				}
			}

			return appended;
		}

		public boolean processSingleTerm( String term, StringBuilder searchBuf ) {
			return processIndex( getIndex( term ), searchBuf );
		}

		private boolean processIndex( InvertedIndex inv, StringBuilder searchBuf ) {
			boolean appended = false;

			for ( int docId : inv.getIndices() ) {
				if ( appended ) {
					searchBuf.append( "----------\n" );
				}

				Index index = inv.getIndex( docId );
				Document doc = docManager.getDoc( docId );
				for ( int lineNo : index.getLines() ) {
					searchBuf.append( doc.getLine( lineNo ) ).append( '\n' );
				}

				appended = true;
			}

			return appended;
		}

		public void indexDocument( int idx, Document doc ) {
			for ( int line = 0, lim = doc.lineCount(); line < lim; ++line ) {
				indexLine( idx, line, doc.getLine( line ) );
			}
		}

		private void indexLine( int docIdx, int lineNo, String line ) {
			for ( String word : tokenize( line ) ) {
				getIndex( word ).getIndex( docIdx ).addLineNo( lineNo );
			}
		}

		protected List<String> tokenize( String line ) {
			List<String> toks = new ArrayList<String>();
			buffer.setLength( 0 );
			char[] cs = line.toLowerCase().toCharArray();

			for ( int i = 0, lim = cs.length; i < lim; ++i ) {
				if ( cs[i] >= 'a' && cs[i] <= 'z' ) {
					buffer.append( cs[i] );
				} else if ( buffer.length() > 0 ) {
					toks.add( buffer.toString() );
					buffer.setLength( 0 );
				}
			}

			if ( buffer.length() > 0 ) {
				toks.add( buffer.toString() );
			}

			return toks;
		}

		private InvertedIndex getIndex( String word ) {
			InvertedIndex idx = wordToIndex.get( word );

			if ( idx == null ) {
				idx = new InvertedIndex();
				wordToIndex.put( word, idx );
			}

			return idx;
		}
	}

	private static class InvertedIndex {

		public static InvertedIndex and( InvertedIndex inv1, InvertedIndex inv2 ) {
			InvertedIndex and = new InvertedIndex();

			for ( int docId : inv1.getIndices() ) {
				if ( inv2.hasIndex( docId ) ) {
					Set<Integer> lines = new HashSet<Integer>( inv1.getIndex( docId ).lines );
					lines.addAll( inv2.getIndex( docId ).lines );

					Index index = new Index();
					index.addAll( lines );
					and.docToIdx.put( docId, index );
				}
			}

			return and;
		}

		public static InvertedIndex or( InvertedIndex inv1, InvertedIndex inv2 ) {
			InvertedIndex or = new InvertedIndex();
			or.docToIdx.putAll( inv1.docToIdx );

			for ( int docIdx : inv2.getIndices() ) {
				Index idx = inv2.getIndex( docIdx );
				or.getIndex( docIdx ).addAll( idx.lines );
			}

			return or;
		}

		private Map<Integer, Index> docToIdx = new HashMap<Integer, Index>();

		public Collection<Integer> getIndices() {
			List<Integer> d = new ArrayList<Integer>( docToIdx.keySet() );
			Collections.sort( d );
			return d;
		}

		public boolean hasIndex( int docId ) {
			return docToIdx.containsKey( docId );
		}

		public Index getIndex( int docId ) {
			Index idx = docToIdx.get( docId );

			if ( idx == null ) {
				idx = new Index();
				docToIdx.put( docId, idx );
			}

			return idx;
		}
	}

	private static class Index {
		private List<Integer> lineLst;
		private Set<Integer> lines = new HashSet<Integer>();

		public void addLineNo( int line ) {
			lines.add( line );
		}

		public void addAll( Set<Integer> lineSet ) {
			lines.addAll( lineSet );
		}

		public List<Integer> getLines() {
			if ( lineLst == null ) {
				lineLst = new ArrayList<Integer>( lines );
				Collections.sort( lineLst );
			}

			return lineLst;
		}
	}

	private static class DocumentManager {
		private List<Document> docs = new ArrayList<Document>();

		public void addDocument( Document doc ) {
			docs.add( doc );
		}

		public Document getDoc( int idx ) {
			return docs.get( idx );
		}

		public int numDocs() {
			return docs.size();
		}
	}

	private static class Document {
		private List<String> doc;
		private int lineCount;

		public Document( List<String> doc ) {
			this.doc = doc;
			this.lineCount = doc.size();
		}

		public int lineCount() {
			return lineCount;
		}

		public String getLine( int line ) {
			return doc.get( line );
		}
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) throws UnsupportedEncodingException {
			reader = new BufferedReader( new InputStreamReader( stream, "ISO-8859-1" ) );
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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
