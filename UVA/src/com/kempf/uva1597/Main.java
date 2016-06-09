package com.kempf.uva1597;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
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

			if ( qstr.length == 1 ) {
				index.processSingleTerm( qstr[0], buffer );
			}

			buffer.append( "==========\n" );
		}
		System.out.print( buffer );
	}

	private class InvertedIndexManager {
		private StringBuilder buffer = new StringBuilder( 128 );
		private Map<String, InvertedIndex> wordToIndex = new HashMap<String, InvertedIndex>();

		public void processSingleTerm( String word, StringBuilder searchBuf ) {
			InvertedIndex inv = getIndex( word );

			for ( int docId : inv.getIndices() ) {
				Index index = inv.getIndex( docId );
				Document doc = docManager.getDoc( docId );

				for ( int lineNo : index.getLines() ) {
					searchBuf.append( doc.getLine( lineNo ) ).append( '\n' );
				}

				searchBuf.append( "----------\n" );
			}
		}

		public void indexDocument( int idx, Document doc ) {
			for ( int line = 0, lim = doc.lineCount(); line < lim; ++line ) {
				indexLine( idx, line, doc.getLine( line ) );
			}
		}

		private void indexLine( int docIdx, int lineNo, String line ) {
			buffer.setLength( 0 );
			char[] cs = line.toLowerCase().toCharArray();

			for ( int i = 0, lim = cs.length; i < lim; ++i ) {
				if ( cs[i] >= 'a' && cs[i] <= 'z' ) {
					buffer.append( cs[i] );
				} else if ( buffer.length() > 0 ) {
					String word = buffer.toString();
					buffer.setLength( 0 );
					getIndex( word ).getIndex( docIdx ).addLineNo( lineNo );
				}
			}

			if ( buffer.length() > 0 ) {
				getIndex( buffer.toString() ).getIndex( docIdx ).addLineNo( lineNo );
			}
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
		private Map<Integer, Index> docToIdx = new HashMap<Integer, Index>();

		public Collection<Integer> getIndices() {
			return docToIdx.keySet();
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
