package org.jsoup.parser;

import java.io.Reader;
import java.io.StringReader;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.schabi.newpipe.extractor.stream.VideoStream;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class Parser implements Cloneable {
    public static final String NamespaceHtml = "http://www.w3.org/1999/xhtml";
    public static final String NamespaceMathml = "http://www.w3.org/1998/Math/MathML";
    public static final String NamespaceSvg = "http://www.w3.org/2000/svg";
    public static final String NamespaceXml = "http://www.w3.org/XML/1998/namespace";
    private ParseErrorList errors;
    private final ReentrantLock lock;
    private int maxDepth;
    private ParseSettings settings;
    private TagSet tagSet;
    private boolean trackPosition;
    private final TreeBuilder treeBuilder;

    private Parser(Parser parser) {
        this.trackPosition = false;
        this.lock = new ReentrantLock();
        this.treeBuilder = parser.treeBuilder.newInstance();
        this.errors = new ParseErrorList(parser.errors);
        this.settings = new ParseSettings(parser.settings);
        this.trackPosition = parser.trackPosition;
        this.maxDepth = parser.maxDepth;
        this.tagSet = new TagSet(parser.tagSet());
    }

    public static Parser htmlParser() {
        return new Parser(new HtmlTreeBuilder());
    }

    public static Document parse(String str, String str2) {
        HtmlTreeBuilder htmlTreeBuilder = new HtmlTreeBuilder();
        return htmlTreeBuilder.parse(new StringReader(str), str2, new Parser(htmlTreeBuilder));
    }

    public static Document parseBodyFragment(String str, String str2) {
        Document documentCreateShell = Document.createShell(str2);
        Element elementBody = documentCreateShell.body();
        elementBody.appendChildren(parseFragment(str, elementBody, str2));
        return documentCreateShell;
    }

    public static List<Node> parseFragment(String str, Element element, String str2, ParseErrorList parseErrorList) {
        HtmlTreeBuilder htmlTreeBuilder = new HtmlTreeBuilder();
        Parser parser = new Parser(htmlTreeBuilder);
        parser.errors = parseErrorList;
        return htmlTreeBuilder.parseFragment(new StringReader(str), element, str2, parser);
    }

    public static List<Node> parseXmlFragment(String str, String str2) {
        XmlTreeBuilder xmlTreeBuilder = new XmlTreeBuilder();
        return xmlTreeBuilder.parseFragment(new StringReader(str), null, str2, new Parser(xmlTreeBuilder));
    }

    public static String unescapeEntities(String str, boolean z) {
        Validate.notNull(str);
        return str.indexOf(38) < 0 ? str : htmlParser().unescape(str, z);
    }

    public static Parser xmlParser() {
        return new Parser(new XmlTreeBuilder()).setMaxDepth(ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE);
    }

    public Parser clone() {
        return new Parser(this);
    }

    public String defaultNamespace() {
        return getTreeBuilder().defaultNamespace();
    }

    public ParseErrorList getErrors() {
        return this.errors;
    }

    public int getMaxDepth() {
        return this.maxDepth;
    }

    public TreeBuilder getTreeBuilder() {
        return this.treeBuilder;
    }

    public boolean isTrackErrors() {
        return this.errors.getMaxSize() > 0;
    }

    public boolean isTrackPosition() {
        return this.trackPosition;
    }

    public Parser newInstance() {
        return new Parser(this);
    }

    public List<Node> parseFragmentInput(Reader reader, Element element, String str) {
        try {
            this.lock.lock();
            return this.treeBuilder.parseFragment(reader, element, str, this);
        } finally {
            this.lock.unlock();
        }
    }

    public Document parseInput(Reader reader, String str) {
        try {
            this.lock.lock();
            return this.treeBuilder.parse(reader, str, this);
        } finally {
            this.lock.unlock();
        }
    }

    public Parser setMaxDepth(int i) {
        Validate.isTrue(i >= 1, "maxDepth must be >= 1");
        this.maxDepth = i;
        return this;
    }

    public Parser setTrackErrors(int i) {
        this.errors = i > 0 ? ParseErrorList.tracking(i) : ParseErrorList.noTracking();
        return this;
    }

    public Parser setTrackPosition(boolean z) {
        this.trackPosition = z;
        return this;
    }

    public Parser settings(ParseSettings parseSettings) {
        this.settings = parseSettings;
        return this;
    }

    public TagSet tagSet() {
        TagSet tagSet = this.tagSet;
        if (tagSet != null) {
            return tagSet;
        }
        TagSet tagSetDefaultTagSet = this.treeBuilder.defaultTagSet();
        this.tagSet = tagSetDefaultTagSet;
        return tagSetDefaultTagSet;
    }

    public String unescape(String str, boolean z) {
        Validate.notNull(str);
        if (str.indexOf(38) < 0) {
            return str;
        }
        this.treeBuilder.initialiseParse(new StringReader(str), VideoStream.RESOLUTION_UNKNOWN, this);
        return new Tokeniser(this.treeBuilder).unescapeEntities(z);
    }

    public ParseSettings settings() {
        return this.settings;
    }

    public Parser tagSet(TagSet tagSet) {
        Validate.notNull(tagSet);
        this.tagSet = new TagSet(tagSet);
        return this;
    }

    public static List<Node> parseFragment(String str, Element element, String str2) {
        HtmlTreeBuilder htmlTreeBuilder = new HtmlTreeBuilder();
        return htmlTreeBuilder.parseFragment(new StringReader(str), element, str2, new Parser(htmlTreeBuilder));
    }

    public List<Node> parseFragmentInput(String str, Element element, String str2) {
        return parseFragmentInput(new StringReader(str), element, str2);
    }

    public Document parseInput(String str, String str2) {
        return parseInput(new StringReader(str), str2);
    }

    public Parser(TreeBuilder treeBuilder) {
        this.trackPosition = false;
        this.lock = new ReentrantLock();
        this.treeBuilder = treeBuilder;
        this.settings = treeBuilder.defaultSettings();
        this.errors = ParseErrorList.noTracking();
        this.maxDepth = treeBuilder.defaultMaxDepth();
    }
}
