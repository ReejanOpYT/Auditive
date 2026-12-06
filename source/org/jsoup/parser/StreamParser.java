package org.jsoup.parser;

import defpackage.hs6;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.UncheckedIOException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Spliterators;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.select.Evaluator;
import org.jsoup.select.NodeVisitor;
import org.jsoup.select.Selector;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class StreamParser implements Closeable {
    private Document document;
    private final ElementIterator it;
    private final Parser parser;
    private boolean stopped;
    private final TreeBuilder treeBuilder;

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public final class ElementIterator implements Iterator<Element>, NodeVisitor {
        private Element current;
        private final Queue<Element> emitQueue = new LinkedList();
        private Element next;
        private Element tail;

        public ElementIterator() {
        }

        private void maybeFindNext() {
            if (StreamParser.this.stopped || this.next != null) {
                return;
            }
            if (!this.emitQueue.isEmpty()) {
                this.next = this.emitQueue.remove();
                return;
            }
            while (StreamParser.this.treeBuilder.stepParser()) {
                if (!this.emitQueue.isEmpty()) {
                    this.next = this.emitQueue.remove();
                    return;
                }
            }
            StreamParser.this.stop();
            StreamParser.this.close();
            Element element = this.tail;
            if (element != null) {
                this.next = element;
                this.tail = null;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            maybeFindNext();
            return this.next != null;
        }

        @Override // org.jsoup.select.NodeVisitor
        public void head(Node node, int i) {
            Element elementPreviousElementSibling;
            if (!(node instanceof Element) || (elementPreviousElementSibling = node.previousElementSibling()) == null) {
                return;
            }
            this.emitQueue.add(elementPreviousElementSibling);
        }

        @Override // java.util.Iterator
        public Element next() {
            maybeFindNext();
            Element element = this.next;
            if (element == null) {
                hs6.l();
                return null;
            }
            this.current = element;
            this.next = null;
            return element;
        }

        @Override // java.util.Iterator
        public void remove() {
            Element element = this.current;
            if (element != null) {
                element.remove();
            } else {
                hs6.l();
            }
        }

        public void reset() {
            this.emitQueue.clear();
            this.tail = null;
            this.next = null;
            this.current = null;
            StreamParser.this.stopped = false;
        }

        @Override // org.jsoup.select.NodeVisitor
        public void tail(Node node, int i) {
            if (node instanceof Element) {
                Element element = (Element) node;
                this.tail = element;
                Element elementLastElementChild = element.lastElementChild();
                if (elementLastElementChild != null) {
                    this.emitQueue.add(elementLastElementChild);
                }
            }
        }
    }

    public StreamParser(Parser parser) {
        ElementIterator elementIterator = new ElementIterator();
        this.it = elementIterator;
        this.stopped = false;
        this.parser = parser;
        TreeBuilder treeBuilder = parser.getTreeBuilder();
        this.treeBuilder = treeBuilder;
        treeBuilder.nodeListener(elementIterator);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.treeBuilder.completeParse();
    }

    public Document complete() {
        Document document = document();
        this.treeBuilder.runParser();
        return document;
    }

    public List<Node> completeFragment() {
        this.treeBuilder.runParser();
        return this.treeBuilder.completeParseFragment();
    }

    public Document document() {
        Document document = this.treeBuilder.doc;
        this.document = document;
        Validate.notNull(document, "Must run parse() before calling.");
        return this.document;
    }

    public Element expectFirst(String str) {
        return (Element) Validate.expectNotNull(selectFirst(str), "No elements matched the query '%s' in the document.", str);
    }

    public Element expectNext(String str) {
        return (Element) Validate.expectNotNull(selectNext(str), "No elements matched the query '%s' in the document.", str);
    }

    public Iterator<Element> iterator() {
        return this.it;
    }

    public StreamParser parse(Reader reader, String str) {
        close();
        this.it.reset();
        this.treeBuilder.initialiseParse(reader, str, this.parser);
        this.document = this.treeBuilder.doc;
        return this;
    }

    public StreamParser parseFragment(String str, Element element, String str2) {
        return parseFragment(new StringReader(str), element, str2);
    }

    public Element selectFirst(Evaluator evaluator) {
        Element elementSelectFirst = document().selectFirst(evaluator);
        return elementSelectFirst != null ? elementSelectFirst : selectNext(evaluator);
    }

    public Element selectNext(Evaluator evaluator) throws IOException {
        try {
            return stream().filter(evaluator.asPredicate(document())).findFirst().orElse(null);
        } catch (UncheckedIOException e) {
            throw e.getCause();
        }
    }

    public StreamParser stop() {
        this.stopped = true;
        return this;
    }

    public Stream<Element> stream() {
        return StreamSupport.stream(Spliterators.spliteratorUnknownSize(this.it, 273), false);
    }

    public StreamParser parseFragment(Reader reader, Element element, String str) {
        parse(reader, str);
        this.treeBuilder.initialiseParseFragment(element);
        return this;
    }

    public Element selectFirst(String str) {
        return selectFirst(Selector.evaluatorOf(str));
    }

    public StreamParser parse(String str, String str2) {
        return parse(new StringReader(str), str2);
    }

    public Element selectNext(String str) {
        return selectNext(Selector.evaluatorOf(str));
    }
}
