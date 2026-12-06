package org.jsoup.nodes;

import defpackage.ds1;
import defpackage.ed0;
import defpackage.gn4;
import defpackage.i0;
import defpackage.m60;
import defpackage.s5;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.jsoup.helper.Regex;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.QuietAppendable;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.parser.ParseSettings;
import org.jsoup.parser.Parser;
import org.jsoup.parser.Tag;
import org.jsoup.parser.TokenQueue;
import org.jsoup.select.Collector;
import org.jsoup.select.Elements;
import org.jsoup.select.Evaluator;
import org.jsoup.select.NodeFilter;
import org.jsoup.select.NodeVisitor;
import org.jsoup.select.Nodes;
import org.jsoup.select.Selector;
import org.mozilla.javascript.ES6Iterator;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class Element extends Node implements Iterable<Element> {
    private static final String childElsKey = "jsoup.childEls";
    private static final String childElsMod = "jsoup.childElsMod";
    Attributes attributes;
    NodeList childNodes;
    Tag tag;
    private static final List<Element> EmptyChildren = Collections.EMPTY_LIST;
    private static final NodeList EmptyNodeList = new NodeList(0);
    private static final Pattern ClassSplit = Pattern.compile("\\s+");
    static final String BaseUriKey = Attributes.internalKey("baseUri");

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class NodeList extends ArrayList<Node> {
        boolean validChildren;

        public NodeList(int i) {
            super(i);
            this.validChildren = true;
        }

        public void incrementMod() {
            ((ArrayList) this).modCount++;
        }

        public int modCount() {
            return ((ArrayList) this).modCount;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static class TextAccumulator implements NodeVisitor {
        private final StringBuilder accum;

        public TextAccumulator(StringBuilder sb) {
            this.accum = sb;
        }

        private static boolean hasBlockChild(Element element) {
            for (int i = 0; i < element.childNodeSize(); i++) {
                Node nodeChildNode = element.childNode(i);
                if ((nodeChildNode instanceof Element) && ((Element) nodeChildNode).isBlock()) {
                    return true;
                }
            }
            return false;
        }

        private static boolean needsLeadingTextSeparator(Element element) {
            if (element.isBlock() || element.nameIs("br")) {
                return true;
            }
            return element.tag.is(Tag.TextBoundary) && element.childNodeSize() > 0 && element.hasText();
        }

        private static boolean needsTrailingTextSeparator(Element element) {
            return element.tag.is(Tag.TextBoundary) || !element.tag.isInline() || hasBlockChild(element);
        }

        @Override // org.jsoup.select.NodeVisitor
        public void head(Node node, int i) {
            if (node instanceof TextNode) {
                Element.appendNormalisedText(this.accum, (TextNode) node);
            } else if (node instanceof Element) {
                Element element = (Element) node;
                if (this.accum.length() <= 0 || !needsLeadingTextSeparator(element) || TextNode.lastCharIsWhitespace(this.accum)) {
                    return;
                }
                this.accum.append(' ');
            }
        }

        @Override // org.jsoup.select.NodeVisitor
        public void tail(Node node, int i) {
            if (node instanceof Element) {
                Element element = (Element) node;
                Node nodeNextSibling = node.nextSibling();
                if (needsTrailingTextSeparator(element)) {
                    if (((nodeNextSibling instanceof TextNode) || ((nodeNextSibling instanceof Element) && ((Element) nodeNextSibling).tag.isInline())) && !TextNode.lastCharIsWhitespace(this.accum)) {
                        this.accum.append(' ');
                    }
                }
            }
        }
    }

    public Element(Tag tag, String str, Attributes attributes) {
        Validate.notNull(tag);
        this.childNodes = EmptyNodeList;
        this.attributes = attributes;
        this.tag = tag;
        if (StringUtil.isBlank(str)) {
            return;
        }
        setBaseUri(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void appendNormalisedText(StringBuilder sb, TextNode textNode) {
        String wholeText = textNode.getWholeText();
        if (preserveWhitespace(textNode.parentNode) || (textNode instanceof CDataNode)) {
            sb.append(wholeText);
        } else {
            StringUtil.appendNormalisedWhitespace(sb, wholeText, TextNode.lastCharIsWhitespace(sb));
        }
    }

    private String cssSelectorComponent() {
        String strReplace = TokenQueue.escapeCssIdentifier(tagName()).replace("\\:", "|");
        StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
        sbBorrowBuilder.append(strReplace);
        String str = (String) classNames().stream().map(new i0((byte) 16)).collect(StringUtil.joining("."));
        if (!str.isEmpty()) {
            sbBorrowBuilder.append('.');
            sbBorrowBuilder.append(str);
        }
        if (parent() == null || (parent() instanceof Document)) {
            return StringUtil.releaseBuilder(sbBorrowBuilder);
        }
        sbBorrowBuilder.insert(0, " > ");
        if (parent().select(sbBorrowBuilder.toString()).size() > 1) {
            sbBorrowBuilder.append(String.format(":nth-child(%d)", Integer.valueOf(elementSiblingIndex() + 1)));
        }
        return StringUtil.releaseBuilder(sbBorrowBuilder);
    }

    private <T> List<T> filterNodes(Class<T> cls) {
        Stream<Node> stream = this.childNodes.stream();
        Objects.requireNonNull(cls);
        return (List) stream.filter(new ds1(cls, (byte) 0)).map(new m60(cls, (byte) 2)).collect(Collectors.collectingAndThen(Collectors.toList(), new i0((byte) 14)));
    }

    private static <E extends Element> int indexInList(Element element, List<E> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i) == element) {
                return i;
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$data$2(StringBuilder sb, Node node, int i) {
        if (node instanceof DataNode) {
            sb.append(((DataNode) node).getWholeData());
        } else if (node instanceof Comment) {
            sb.append(((Comment) node).getData());
        } else if (node instanceof CDataNode) {
            sb.append(((CDataNode) node).getWholeText());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ NodeFilter.FilterResult lambda$hasText$1(AtomicBoolean atomicBoolean, Node node, int i) {
        if (!(node instanceof TextNode) || ((TextNode) node).isBlank()) {
            return NodeFilter.FilterResult.CONTINUE;
        }
        atomicBoolean.set(true);
        return NodeFilter.FilterResult.STOP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$wholeTextOf$0(Node node) {
        if (node instanceof TextNode) {
            return ((TextNode) node).getWholeText();
        }
        return node.nameIs("br") ? "\n" : VideoStream.RESOLUTION_UNKNOWN;
    }

    private Elements nextElementSiblings(boolean z) {
        Elements elements = new Elements();
        if (this.parentNode == null) {
            return elements;
        }
        elements.add(this);
        return z ? elements.nextAll() : elements.prevAll();
    }

    private void ownText(StringBuilder sb) {
        for (int i = 0; i < childNodeSize(); i++) {
            Node node = this.childNodes.get(i);
            if (node instanceof TextNode) {
                appendNormalisedText(sb, (TextNode) node);
            } else if (node.nameIs("br") && !TextNode.lastCharIsWhitespace(sb)) {
                sb.append(org.schabi.newpipe.extractor.stream.Stream.ID_UNKNOWN);
            }
        }
    }

    public static boolean preserveWhitespace(Node node) {
        if (node instanceof Element) {
            Element elementParent = (Element) node;
            int i = 0;
            while (!elementParent.tag.preserveWhitespace()) {
                elementParent = elementParent.parent();
                i++;
                if (i >= 6 || elementParent == null) {
                }
            }
            return true;
        }
        return false;
    }

    private String safeTagName(Document.OutputSettings.Syntax syntax) {
        Document.OutputSettings.Syntax syntax2 = Document.OutputSettings.Syntax.xml;
        String strTagName = tagName();
        return syntax == syntax2 ? Normalizer.xmlSafeTagName(strTagName) : strTagName;
    }

    public static String searchUpForAttribute(Element element, String str) {
        while (element != null) {
            Attributes attributes = element.attributes;
            if (attributes != null && attributes.hasKey(str)) {
                return element.attributes.get(str);
            }
            element = element.parent();
        }
        return null;
    }

    private void stashChildren(List<Element> list) {
        Map<String, Object> mapUserData = attributes().userData();
        mapUserData.put(childElsKey, new WeakReference(list));
        mapUserData.put(childElsMod, Integer.valueOf(this.childNodes.modCount()));
    }

    private String uniqueIdSelector(Document document) {
        String strId = id();
        if (strId.isEmpty()) {
            return VideoStream.RESOLUTION_UNKNOWN;
        }
        String str = "#" + TokenQueue.escapeCssIdentifier(strId);
        if (document != null) {
            Elements elementsSelect = document.select(str);
            if (elementsSelect.size() != 1 || elementsSelect.get(0) != this) {
                return VideoStream.RESOLUTION_UNKNOWN;
            }
        }
        return str;
    }

    private static String wholeTextOf(Stream<Node> stream) {
        return (String) stream.map(new i0((byte) 15)).collect(StringUtil.joining(VideoStream.RESOLUTION_UNKNOWN));
    }

    public Element addClass(String str) {
        Validate.notNull(str);
        Set<String> setClassNames = classNames();
        setClassNames.add(str);
        classNames(setClassNames);
        return this;
    }

    @Override // org.jsoup.nodes.Node
    public Element after(String str) {
        return (Element) super.after(str);
    }

    public Element append(String str) {
        Validate.notNull(str);
        addChildren((Node[]) NodeUtils.parser(this).parseFragmentInput(str, this, baseUri()).toArray(new Node[0]));
        return this;
    }

    public Element appendChild(Node node) {
        Validate.notNull(node);
        reparentChild(node);
        ensureChildNodes();
        this.childNodes.add(node);
        node.setSiblingIndex(this.childNodes.size() - 1);
        return this;
    }

    public Element appendChildren(Collection<? extends Node> collection) {
        insertChildren(-1, collection);
        return this;
    }

    public Element appendElement(String str, String str2) {
        Parser rVar = NodeUtils.parser(this);
        Element element = new Element(rVar.tagSet().valueOf(str, str2, rVar.settings()), baseUri());
        appendChild(element);
        return element;
    }

    public Element appendText(String str) {
        Validate.notNull(str);
        appendChild(new TextNode(str));
        return this;
    }

    public Element appendTo(Element element) {
        Validate.notNull(element);
        element.appendChild(this);
        return this;
    }

    public Element attr(String str, boolean z) {
        attributes().put(str, z);
        return this;
    }

    public Attribute attribute(String str) {
        if (hasAttributes()) {
            return attributes().attribute(str);
        }
        return null;
    }

    @Override // org.jsoup.nodes.Node
    public Attributes attributes() {
        Attributes attributes = this.attributes;
        if (attributes != null) {
            return attributes;
        }
        Attributes attributes2 = new Attributes();
        this.attributes = attributes2;
        return attributes2;
    }

    @Override // org.jsoup.nodes.Node
    public String baseUri() {
        String strSearchUpForAttribute = searchUpForAttribute(this, BaseUriKey);
        return strSearchUpForAttribute != null ? strSearchUpForAttribute : VideoStream.RESOLUTION_UNKNOWN;
    }

    @Override // org.jsoup.nodes.Node
    public Element before(String str) {
        return (Element) super.before(str);
    }

    public List<Element> cachedChildren() {
        List<Element> list;
        Integer num;
        Attributes attributes = this.attributes;
        if (attributes != null && attributes.hasUserData()) {
            Map<String, Object> mapUserData = this.attributes.userData();
            WeakReference weakReference = (WeakReference) mapUserData.get(childElsKey);
            if (weakReference != null && (list = (List) weakReference.get()) != null && (num = (Integer) mapUserData.get(childElsMod)) != null && num.intValue() == this.childNodes.modCount()) {
                return list;
            }
        }
        return null;
    }

    public Element child(int i) {
        Validate.isTrue(i >= 0, "Index must be >= 0");
        List<Element> listCachedChildren = cachedChildren();
        if (listCachedChildren != null) {
            return listCachedChildren.get(i);
        }
        int size = this.childNodes.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Node node = this.childNodes.get(i3);
            if (node instanceof Element) {
                int i4 = i2 + 1;
                if (i2 == i) {
                    return (Element) node;
                }
                i2 = i4;
            }
        }
        ed0.k(gn4.l(i, "No child at index: "));
        return null;
    }

    public List<Element> childElementsList() {
        List<Element> listCachedChildren;
        if (childNodeSize() == 0) {
            return EmptyChildren;
        }
        synchronized (this.childNodes) {
            try {
                listCachedChildren = cachedChildren();
                if (listCachedChildren == null) {
                    listCachedChildren = filterNodes(Element.class);
                    stashChildren(listCachedChildren);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return listCachedChildren;
    }

    @Override // org.jsoup.nodes.Node
    public int childNodeSize() {
        return this.childNodes.size();
    }

    public Elements children() {
        return new Elements(childElementsList());
    }

    public int childrenSize() {
        if (childNodeSize() == 0) {
            return 0;
        }
        return childElementsList().size();
    }

    public String className() {
        return attr("class").trim();
    }

    public Element classNames(Set<String> set) {
        Validate.notNull(set);
        if (set.isEmpty()) {
            attributes().remove("class");
            return this;
        }
        attributes().put("class", StringUtil.join(set, org.schabi.newpipe.extractor.stream.Stream.ID_UNKNOWN));
        return this;
    }

    @Override // org.jsoup.nodes.Node
    public Element clearAttributes() {
        if (this.attributes != null) {
            super.clearAttributes();
            if (this.attributes.size == 0) {
                this.attributes = null;
            }
        }
        return this;
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Element mo190clone() {
        return (Element) super.mo190clone();
    }

    public Element closest(Evaluator evaluator) {
        Validate.notNull(evaluator);
        Element elementRoot = root();
        while (!evaluator.lambda$asPredicate$0(elementRoot, this)) {
            this = this.parent();
            if (this == null) {
                return null;
            }
        }
        return this;
    }

    public String cssSelector() {
        Document documentOwnerDocument = ownerDocument();
        String strUniqueIdSelector = uniqueIdSelector(documentOwnerDocument);
        if (!strUniqueIdSelector.isEmpty()) {
            return strUniqueIdSelector;
        }
        StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
        while (this != null && !(this instanceof Document)) {
            String strUniqueIdSelector2 = this.uniqueIdSelector(documentOwnerDocument);
            if (!strUniqueIdSelector2.isEmpty()) {
                sbBorrowBuilder.insert(0, strUniqueIdSelector2);
                break;
            }
            sbBorrowBuilder.insert(0, this.cssSelectorComponent());
            this = this.parent();
        }
        return StringUtil.releaseBuilder(sbBorrowBuilder);
    }

    public String data() {
        StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
        traverse((NodeVisitor) new s5((Object) sbBorrowBuilder, (byte) 8));
        return StringUtil.releaseBuilder(sbBorrowBuilder);
    }

    public List<DataNode> dataNodes() {
        return filterNodes(DataNode.class);
    }

    public Map<String, String> dataset() {
        return attributes().dataset();
    }

    @Override // org.jsoup.nodes.Node
    public Element doClone(Node node) {
        Element element = (Element) super.doClone(node);
        NodeList nodeList = new NodeList(this.childNodes.size());
        element.childNodes = nodeList;
        nodeList.addAll(this.childNodes);
        Attributes attributes = this.attributes;
        if (attributes != null) {
            Attributes attributesM189clone = attributes.clone();
            element.attributes = attributesM189clone;
            attributesM189clone.userData(childElsKey, null);
        }
        return element;
    }

    @Override // org.jsoup.nodes.Node
    public void doSetBaseUri(String str) {
        attributes().put(BaseUriKey, str);
    }

    public boolean elementIs(String str, String str2) {
        return this.tag.normalName().equals(str) && this.tag.namespace().equals(str2);
    }

    public int elementSiblingIndex() {
        if (parent() == null) {
            return 0;
        }
        return indexInList(this, parent().childElementsList());
    }

    @Override // org.jsoup.nodes.Node
    public Element empty() {
        int size = this.childNodes.size();
        int i = 0;
        while (true) {
            NodeList nodeList = this.childNodes;
            if (i >= size) {
                nodeList.clear();
                return this;
            }
            nodeList.get(i).parentNode = null;
            i++;
        }
    }

    public Range endSourceRange() {
        return Range.of(this, false);
    }

    @Override // org.jsoup.nodes.Node
    public List<Node> ensureChildNodes() {
        NodeList nodeList = this.childNodes;
        if (nodeList != EmptyNodeList) {
            return nodeList;
        }
        NodeList nodeList2 = new NodeList(4);
        this.childNodes = nodeList2;
        return nodeList2;
    }

    public Element expectFirst(String str) {
        return (Element) Validate.expectNotNull(Selector.selectFirst(str, this), parent() != null ? "No elements matched the query '%s' on element '%s'." : "No elements matched the query '%s' in the document.", str, tagName());
    }

    public <T extends Node> T expectFirstNode(String str, Class<T> cls) {
        return (T) Validate.expectNotNull(selectFirstNode(str, cls), parent() != null ? "No nodes matched the query '%s' on element '%s'." : "No nodes matched the query '%s' in the document.", str, tagName());
    }

    @Override // org.jsoup.nodes.Node
    public Element filter(NodeFilter nodeFilter) {
        return (Element) super.filter(nodeFilter);
    }

    public Element firstElementChild() {
        int size = this.childNodes.size();
        for (int i = 0; i < size; i++) {
            Node node = this.childNodes.get(i);
            if (node instanceof Element) {
                return (Element) node;
            }
        }
        return null;
    }

    public Element firstElementSibling() {
        return parent() != null ? parent().firstElementChild() : this;
    }

    @Override // java.lang.Iterable
    public void forEach(Consumer<? super Element> consumer) {
        stream().forEach(consumer);
    }

    @Override // org.jsoup.nodes.Node
    public Element forEachNode(Consumer<? super Node> consumer) {
        return (Element) super.forEachNode(consumer);
    }

    public Elements getAllElements() {
        return Collector.collect(new Evaluator.AllElements(), this);
    }

    public Element getElementById(String str) {
        Validate.notEmpty(str);
        return Collector.findFirst(new Evaluator.Id(str), this);
    }

    public Elements getElementsByAttribute(String str) {
        Validate.notEmpty(str);
        return Collector.collect(new Evaluator.Attribute(str.trim()), this);
    }

    public Elements getElementsByAttributeStarting(String str) {
        Validate.notEmpty(str);
        return Collector.collect(new Evaluator.AttributeStarting(str.trim()), this);
    }

    public Elements getElementsByAttributeValue(String str, String str2) {
        return Collector.collect(new Evaluator.AttributeWithValue(str, str2), this);
    }

    public Elements getElementsByAttributeValueContaining(String str, String str2) {
        return Collector.collect(new Evaluator.AttributeWithValueContaining(str, str2), this);
    }

    public Elements getElementsByAttributeValueEnding(String str, String str2) {
        return Collector.collect(new Evaluator.AttributeWithValueEnding(str, str2), this);
    }

    public Elements getElementsByAttributeValueMatching(String str, String str2) {
        try {
            return Collector.collect(new Evaluator.AttributeWithValueMatching(str, Regex.compile(str2)), this);
        } catch (PatternSyntaxException e) {
            throw new IllegalArgumentException(gn4.p("Pattern syntax error: ", str2), e);
        }
    }

    public Elements getElementsByAttributeValueNot(String str, String str2) {
        return Collector.collect(new Evaluator.AttributeWithValueNot(str, str2), this);
    }

    public Elements getElementsByAttributeValueStarting(String str, String str2) {
        return Collector.collect(new Evaluator.AttributeWithValueStarting(str, str2), this);
    }

    public Elements getElementsByClass(String str) {
        Validate.notEmpty(str);
        return Collector.collect(new Evaluator.Class(str), this);
    }

    public Elements getElementsByIndexEquals(int i) {
        return Collector.collect(new Evaluator.IndexEquals(i), this);
    }

    public Elements getElementsByIndexGreaterThan(int i) {
        return Collector.collect(new Evaluator.IndexGreaterThan(i), this);
    }

    public Elements getElementsByIndexLessThan(int i) {
        return Collector.collect(new Evaluator.IndexLessThan(i), this);
    }

    public Elements getElementsByTag(String str) {
        Validate.notEmpty(str);
        return Collector.collect(new Evaluator.Tag(Normalizer.normalize(str)), this);
    }

    public Elements getElementsContainingOwnText(String str) {
        return Collector.collect(new Evaluator.ContainsOwnText(str), this);
    }

    public Elements getElementsContainingText(String str) {
        return Collector.collect(new Evaluator.ContainsText(str), this);
    }

    public Elements getElementsMatchingOwnText(String str) {
        try {
            return Collector.collect(new Evaluator.MatchesOwn(Regex.compile(str)), this);
        } catch (PatternSyntaxException e) {
            throw new IllegalArgumentException(gn4.p("Pattern syntax error: ", str), e);
        }
    }

    public Elements getElementsMatchingText(String str) {
        try {
            return Collector.collect(new Evaluator.Matches(Regex.compile(str)), this);
        } catch (PatternSyntaxException e) {
            throw new IllegalArgumentException(gn4.p("Pattern syntax error: ", str), e);
        }
    }

    @Override // org.jsoup.nodes.Node
    public boolean hasAttributes() {
        return this.attributes != null;
    }

    public boolean hasChildNodes() {
        return this.childNodes != EmptyNodeList;
    }

    public boolean hasClass(String str) {
        String str2;
        Attributes attributes = this.attributes;
        if (attributes == null) {
            return false;
        }
        String ignoreCase = attributes.getIgnoreCase("class");
        int length = ignoreCase.length();
        int length2 = str.length();
        if (length != 0 && length >= length2) {
            if (length == length2) {
                return str.equalsIgnoreCase(ignoreCase);
            }
            int i = 0;
            boolean z = false;
            int i2 = 0;
            while (i < length) {
                if (!Character.isWhitespace(ignoreCase.charAt(i))) {
                    str2 = str;
                    if (!z) {
                        i2 = i;
                        z = true;
                    }
                } else if (z) {
                    if (i - i2 == length2) {
                        str2 = str;
                        if (ignoreCase.regionMatches(true, i2, str2, 0, length2)) {
                            return true;
                        }
                    } else {
                        str2 = str;
                    }
                    z = false;
                } else {
                    str2 = str;
                }
                i++;
                str = str2;
            }
            String str3 = str;
            if (z && length - i2 == length2) {
                return ignoreCase.regionMatches(true, i2, str3, 0, length2);
            }
        }
        return false;
    }

    public boolean hasText() {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        filter(new NodeFilter() { // from class: es1
            @Override // org.jsoup.select.NodeFilter
            public final NodeFilter.FilterResult head(Node node, int i) {
                return Element.lambda$hasText$1(atomicBoolean, node, i);
            }
        });
        return atomicBoolean.get();
    }

    public boolean hasValidChildren() {
        return this.childNodes.validChildren;
    }

    public String html() {
        StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
        html(sbBorrowBuilder);
        String strReleaseBuilder = StringUtil.releaseBuilder(sbBorrowBuilder);
        return NodeUtils.outputSettings(this).prettyPrint() ? strReleaseBuilder.trim() : strReleaseBuilder;
    }

    public String id() {
        Attributes attributes = this.attributes;
        return attributes != null ? attributes.getIgnoreCase("id") : VideoStream.RESOLUTION_UNKNOWN;
    }

    public Element insertChildren(int i, Collection<? extends Node> collection) {
        Validate.notNull(collection, "Children collection to be inserted must not be null.");
        int iChildNodeSize = childNodeSize();
        if (i < 0) {
            i += iChildNodeSize + 1;
        }
        Validate.isTrue(i >= 0 && i <= iChildNodeSize, "Insert position out of bounds.");
        addChildren(i, (Node[]) collection.toArray(new Node[0]));
        return this;
    }

    public void invalidateChildren() {
        this.childNodes.validChildren = false;
    }

    public boolean is(String str) {
        return is(Selector.evaluatorOf(str));
    }

    public boolean isBlock() {
        return this.tag.isBlock();
    }

    @Override // java.lang.Iterable
    public Iterator<Element> iterator() {
        return new NodeIterator(this, Element.class);
    }

    public Element lastElementChild() {
        for (int size = this.childNodes.size() - 1; size >= 0; size--) {
            Node node = this.childNodes.get(size);
            if (node instanceof Element) {
                return (Element) node;
            }
        }
        return null;
    }

    public Element lastElementSibling() {
        return parent() != null ? parent().lastElementChild() : this;
    }

    @Override // org.jsoup.nodes.Node
    public String nodeName() {
        return this.tag.getName();
    }

    @Override // org.jsoup.nodes.Node
    public String nodeValue() {
        return wholeOwnText();
    }

    @Override // org.jsoup.nodes.Node
    public String normalName() {
        return this.tag.normalName();
    }

    @Override // org.jsoup.nodes.Node
    public void outerHtmlHead(QuietAppendable quietAppendable, Document.OutputSettings outputSettings) {
        String strSafeTagName = safeTagName(outputSettings.syntax());
        quietAppendable.append('<').append(strSafeTagName);
        Attributes attributes = this.attributes;
        if (attributes != null) {
            attributes.html(quietAppendable, outputSettings);
        }
        if (!this.childNodes.isEmpty()) {
            quietAppendable.append('>');
            return;
        }
        boolean z = outputSettings.syntax() == Document.OutputSettings.Syntax.xml || !this.tag.namespace().equals(Parser.NamespaceHtml);
        if (z && (this.tag.is(Tag.SeenSelfClose) || (this.tag.isKnownTag() && (this.tag.isEmpty() || this.tag.isSelfClosing())))) {
            quietAppendable.append(" />");
        } else if (z || !this.tag.isEmpty()) {
            quietAppendable.append("></").append(strSafeTagName).append('>');
        } else {
            quietAppendable.append('>');
        }
    }

    @Override // org.jsoup.nodes.Node
    public void outerHtmlTail(QuietAppendable quietAppendable, Document.OutputSettings outputSettings) {
        if (this.childNodes.isEmpty()) {
            return;
        }
        quietAppendable.append("</").append(safeTagName(outputSettings.syntax())).append('>');
    }

    public Elements parents() {
        Elements elements = new Elements();
        for (Element elementParent = parent(); elementParent != null && !elementParent.nameIs("#root"); elementParent = elementParent.parent()) {
            elements.add(elementParent);
        }
        return elements;
    }

    public Element prepend(String str) {
        Validate.notNull(str);
        addChildren(0, (Node[]) NodeUtils.parser(this).parseFragmentInput(str, this, baseUri()).toArray(new Node[0]));
        return this;
    }

    public Element prependChild(Node node) {
        Validate.notNull(node);
        addChildren(0, node);
        return this;
    }

    public Element prependChildren(Collection<? extends Node> collection) {
        insertChildren(0, collection);
        return this;
    }

    public Element prependElement(String str, String str2) {
        Parser rVar = NodeUtils.parser(this);
        Element element = new Element(rVar.tagSet().valueOf(str, str2, rVar.settings()), baseUri());
        prependChild(element);
        return element;
    }

    public Element prependText(String str) {
        Validate.notNull(str);
        prependChild(new TextNode(str));
        return this;
    }

    public Elements previousElementSiblings() {
        return nextElementSiblings(false);
    }

    public void reindexChildren() {
        int size = this.childNodes.size();
        int i = 0;
        while (true) {
            NodeList nodeList = this.childNodes;
            if (i >= size) {
                nodeList.validChildren = true;
                return;
            } else {
                nodeList.get(i).setSiblingIndex(i);
                i++;
            }
        }
    }

    @Override // org.jsoup.nodes.Node
    public Element removeAttr(String str) {
        return (Element) super.removeAttr(str);
    }

    public Element removeClass(String str) {
        Validate.notNull(str);
        Set<String> setClassNames = classNames();
        setClassNames.remove(str);
        classNames(setClassNames);
        return this;
    }

    @Override // org.jsoup.nodes.Node
    public Element root() {
        return (Element) super.root();
    }

    public Elements select(String str) {
        return Selector.select(str, this);
    }

    public Element selectFirst(String str) {
        return Selector.selectFirst(str, this);
    }

    public <T extends Node> T selectFirstNode(String str, Class<T> cls) {
        return (T) selectFirstNode(Selector.evaluatorOf(str), cls);
    }

    public <T extends Node> Nodes<T> selectNodes(String str, Class<T> cls) {
        Validate.notEmpty(str);
        return selectNodes(Selector.evaluatorOf(str), cls);
    }

    public Stream<Element> selectStream(String str) {
        return Selector.selectStream(str, this);
    }

    public Elements selectXpath(String str) {
        return new Elements((List<Element>) NodeUtils.selectXpath(str, this, Element.class));
    }

    @Override // org.jsoup.nodes.Node
    public Element shallowClone() {
        String strBaseUri = baseUri();
        if (strBaseUri.isEmpty()) {
            strBaseUri = null;
        }
        Tag tag = this.tag;
        Attributes attributes = this.attributes;
        return new Element(tag, strBaseUri, attributes != null ? attributes.clone() : null);
    }

    public Elements siblingElements() {
        if (this.parentNode == null) {
            return new Elements(0);
        }
        List<Element> listChildElementsList = parent().childElementsList();
        Elements elements = new Elements(listChildElementsList.size() - 1);
        for (Element element : listChildElementsList) {
            if (element != this) {
                elements.add(element);
            }
        }
        return elements;
    }

    public Stream<Element> stream() {
        return NodeUtils.stream(this, Element.class);
    }

    public Element tag(Tag tag) {
        Validate.notNull(tag);
        this.tag = tag;
        return this;
    }

    public Element tagName(String str, String str2) {
        Validate.notEmptyParam(str, "tagName");
        Validate.notEmptyParam(str2, "namespace");
        Parser rVar = NodeUtils.parser(this);
        this.tag = rVar.tagSet().valueOf(str, str2, rVar.settings());
        return this;
    }

    public Element text(String str) {
        Validate.notNull(str);
        empty();
        if (tag().is(Tag.Data)) {
            appendChild(new DataNode(str));
            return this;
        }
        appendChild(new TextNode(str));
        return this;
    }

    public List<TextNode> textNodes() {
        return filterNodes(TextNode.class);
    }

    public Element toggleClass(String str) {
        Validate.notNull(str);
        Set<String> setClassNames = classNames();
        if (setClassNames.contains(str)) {
            setClassNames.remove(str);
        } else {
            setClassNames.add(str);
        }
        classNames(setClassNames);
        return this;
    }

    @Override // org.jsoup.nodes.Node
    public Element traverse(NodeVisitor nodeVisitor) {
        return (Element) super.traverse(nodeVisitor);
    }

    public String val() {
        return elementIs("textarea", Parser.NamespaceHtml) ? text() : attr(ES6Iterator.VALUE_PROPERTY);
    }

    public String wholeOwnText() {
        return wholeTextOf(this.childNodes.stream());
    }

    public String wholeText() {
        return wholeTextOf(nodeStream());
    }

    @Override // org.jsoup.nodes.Node
    public Element wrap(String str) {
        return (Element) super.wrap(str);
    }

    @Override // org.jsoup.nodes.Node
    public final Element parent() {
        return this.parentNode;
    }

    public Elements select(Evaluator evaluator) {
        return Selector.select(evaluator, this);
    }

    public Element selectFirst(Evaluator evaluator) {
        return Collector.findFirst(evaluator, this);
    }

    public Stream<Element> selectStream(Evaluator evaluator) {
        return Selector.selectStream(evaluator, this);
    }

    public Tag tag() {
        return this.tag;
    }

    @Override // org.jsoup.nodes.Node
    public /* bridge */ /* synthetic */ Node forEachNode(Consumer consumer) {
        return forEachNode((Consumer<? super Node>) consumer);
    }

    @Override // org.jsoup.nodes.Node
    public Element attr(String str, String str2) {
        super.attr(str, str2);
        return this;
    }

    @Override // org.jsoup.nodes.Node
    public Element after(Node node) {
        return (Element) super.after(node);
    }

    @Override // org.jsoup.nodes.Node
    public Element before(Node node) {
        return (Element) super.before(node);
    }

    public boolean is(Evaluator evaluator) {
        return evaluator.lambda$asPredicate$0(root(), this);
    }

    public <T extends Node> T selectFirstNode(Evaluator evaluator, Class<T> cls) {
        return (T) Collector.findFirstNode(evaluator, this, cls);
    }

    public Nodes<Node> selectNodes(String str) {
        return selectNodes(str, Node.class);
    }

    public <T extends Node> List<T> selectXpath(String str, Class<T> cls) {
        return NodeUtils.selectXpath(str, this, cls);
    }

    public <T extends Node> Nodes<T> selectNodes(Evaluator evaluator, Class<T> cls) {
        Validate.notNull(evaluator);
        return Collector.collectNodes(evaluator, this, cls);
    }

    public Element id(String str) {
        Validate.notNull(str);
        attr("id", str);
        return this;
    }

    public Nodes<Node> selectNodes(Evaluator evaluator) {
        return selectNodes(evaluator, Node.class);
    }

    public Element closest(String str) {
        return closest(Selector.evaluatorOf(str));
    }

    public Element val(String str) {
        if (elementIs("textarea", Parser.NamespaceHtml)) {
            text(str);
            return this;
        }
        attr(ES6Iterator.VALUE_PROPERTY, str);
        return this;
    }

    public Element(String str) {
        this(str, Parser.NamespaceHtml);
    }

    public Element(String str, String str2) {
        this(Tag.valueOf(str, str2, ParseSettings.preserveCase), (String) null);
    }

    public Elements nextElementSiblings() {
        return nextElementSiblings(true);
    }

    public Element(Tag tag, String str) {
        this(tag, str, null);
    }

    public Elements getElementsByAttributeValueMatching(String str, Pattern pattern) {
        return Collector.collect(new Evaluator.AttributeWithValueMatching(str, pattern), this);
    }

    public Elements getElementsMatchingOwnText(Pattern pattern) {
        return Collector.collect(new Evaluator.MatchesOwn(pattern), this);
    }

    public Elements getElementsMatchingText(Pattern pattern) {
        return Collector.collect(new Evaluator.Matches(pattern), this);
    }

    @Override // org.jsoup.nodes.Node
    public <T extends Appendable> T html(T t) {
        Node nodeFirstChild = firstChild();
        if (nodeFirstChild != null) {
            Printer printerPrinterFor = Printer.printerFor(nodeFirstChild, QuietAppendable.wrap(t));
            while (nodeFirstChild != null) {
                printerPrinterFor.traverse(nodeFirstChild);
                nodeFirstChild = nodeFirstChild.nextSibling();
            }
        }
        return t;
    }

    public Element appendElement(String str) {
        return appendElement(str, this.tag.namespace());
    }

    public Element prependElement(String str) {
        return prependElement(str, this.tag.namespace());
    }

    public Element tagName(String str) {
        return tagName(str, this.tag.namespace());
    }

    public String tagName() {
        return this.tag.getName();
    }

    public Element html(String str) {
        empty();
        append(str);
        return this;
    }

    public Set<String> classNames() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(ClassSplit.split(className())));
        linkedHashSet.remove(VideoStream.RESOLUTION_UNKNOWN);
        return linkedHashSet;
    }

    public String text() {
        StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
        new TextAccumulator(sbBorrowBuilder).traverse(this);
        return StringUtil.releaseBuilder(sbBorrowBuilder).trim();
    }

    public Element insertChildren(int i, Node... nodeArr) {
        Validate.notNull(nodeArr, "Children collection to be inserted must not be null.");
        int iChildNodeSize = childNodeSize();
        if (i < 0) {
            i += iChildNodeSize + 1;
        }
        Validate.isTrue(i >= 0 && i <= iChildNodeSize, "Insert position out of bounds.");
        addChildren(i, nodeArr);
        return this;
    }

    public String ownText() {
        StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
        ownText(sbBorrowBuilder);
        return StringUtil.releaseBuilder(sbBorrowBuilder).trim();
    }
}
