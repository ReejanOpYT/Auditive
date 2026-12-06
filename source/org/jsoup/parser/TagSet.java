package org.jsoup.parser;

import defpackage.f34;
import defpackage.lp2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import org.jsoup.helper.Validate;
import org.jsoup.internal.SharedConstants;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class TagSet {
    static final TagSet HtmlTagSet = initHtmlDefault();
    private ArrayList<Consumer<Tag>> customizers;
    private final TagSet source;
    private final Map<String, Map<String, Tag>> tags;

    public TagSet(TagSet tagSet) {
        this(tagSet.source, copyCustomizers(tagSet));
        if (tagSet.tags.isEmpty()) {
            return;
        }
        for (Map.Entry<String, Map<String, Tag>> entry : tagSet.tags.entrySet()) {
            HashMap map = new HashMap(entry.getValue().size());
            for (Map.Entry<String, Tag> entry2 : entry.getValue().entrySet()) {
                map.put(entry2.getKey(), entry2.getValue().clone());
            }
            this.tags.put(entry.getKey(), map);
        }
    }

    public static TagSet Html() {
        return new TagSet(HtmlTagSet, null);
    }

    private static ArrayList<Consumer<Tag>> copyCustomizers(TagSet tagSet) {
        if (tagSet.customizers == null) {
            return null;
        }
        return new ArrayList<>(tagSet.customizers);
    }

    private void doAdd(Tag tag) {
        ArrayList<Consumer<Tag>> arrayList = this.customizers;
        if (arrayList != null) {
            Iterator<Consumer<Tag>> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().accept(tag);
            }
        }
        this.tags.computeIfAbsent(tag.namespace, new f34((byte) 19)).put(tag.tagName, tag);
    }

    public static TagSet initHtmlDefault() {
        return new TagSet().setupTags(Parser.NamespaceHtml, new String[]{"html", "head", "body", "frameset", "script", "noscript", "style", "meta", "link", "title", "frame", "noframes", "section", "nav", "aside", "hgroup", "header", "footer", "p", "h1", "h2", "h3", "h4", "h5", "h6", "dialog", "search", "ul", "ol", "pre", "div", "blockquote", "hr", "address", "figure", "figcaption", "form", "fieldset", "dl", "dt", "dd", "li", "table", "caption", "thead", "tfoot", "tbody", "colgroup", "col", "tr", "th", "td", "details", "menu", "plaintext", "template", "article", "main", "center", "dir", "applet", "marquee", "listing", "#root"}, new lp2((byte) 6)).setupTags(Parser.NamespaceHtml, new String[]{"object", "base", "font", "tt", "i", "b", "u", "big", "small", "em", "strong", "dfn", "code", "samp", "kbd", "var", "cite", "abbr", "time", "acronym", "mark", "ruby", "rt", "rp", "rtc", "a", "img", "wbr", "map", "q", "sub", "sup", "bdo", "iframe", "embed", "span", "input", "select", "textarea", "label", "audio", "video", "canvas", "optgroup", "option", "legend", "datalist", "keygen", "output", "progress", "meter", "area", "param", "source", "track", "summary", "command", "device", "basefont", "bgsound", "menuitem", "data", "bdi", "s", "strike", "nobr", "ins", "del", "button", "picture", "slot", "rb"}, new lp2((byte) 11)).setupTags(Parser.NamespaceHtml, new String[]{"title", "p", "h1", "h2", "h3", "h4", "h5", "h6", "pre", "address", "li", "th", "td", "script", "style"}, new lp2((byte) 12)).setupTags(Parser.NamespaceHtml, new String[]{"meta", "link", "base", "frame", "img", "br", "wbr", "embed", "hr", "input", "keygen", "col", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track"}, new lp2((byte) 13)).setupTags(Parser.NamespaceHtml, new String[]{"pre", "plaintext", "title", "textarea", "script"}, new lp2((byte) 14)).setupTags(Parser.NamespaceHtml, new String[]{"title", "textarea"}, new lp2((byte) 1)).setupTags(Parser.NamespaceHtml, new String[]{"iframe", "noembed", "noframes", "script", "style", "xmp"}, new lp2((byte) 2)).setupTags(Parser.NamespaceHtml, SharedConstants.FormSubmitTags, new lp2((byte) 3)).setupTags(Parser.NamespaceHtml, new String[]{"button", "input", "select", "textarea", "option", "output", "progress", "meter", "img", "picture", "audio", "video", "canvas", "object", "embed", "iframe"}, new lp2((byte) 4)).setupTags(Parser.NamespaceMathml, new String[]{"math"}, new lp2((byte) 5)).setupTags(Parser.NamespaceMathml, new String[]{"mi", "mo", "msup", "mn", "mtext"}, new lp2((byte) 7)).setupTags(Parser.NamespaceSvg, new String[]{"svg", "femerge", "femergenode"}, new lp2((byte) 8)).setupTags(Parser.NamespaceSvg, new String[]{"text"}, new lp2((byte) 9)).setupTags(Parser.NamespaceSvg, new String[]{"script"}, new lp2((byte) 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map lambda$doAdd$0(String str) {
        return new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initHtmlDefault$1(Tag tag) {
        tag.set(Tag.Block);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initHtmlDefault$10(Tag tag) {
        tag.set(Tag.Block);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initHtmlDefault$12(Tag tag) {
        tag.set(Tag.Block);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initHtmlDefault$14(Tag tag) {
        tag.set(Tag.Data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initHtmlDefault$3(Tag tag) {
        tag.set(Tag.InlineContainer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initHtmlDefault$4(Tag tag) {
        tag.set(Tag.Void);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initHtmlDefault$5(Tag tag) {
        tag.set(Tag.PreserveWhitespace);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initHtmlDefault$6(Tag tag) {
        tag.set(Tag.RcData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initHtmlDefault$7(Tag tag) {
        tag.set(Tag.Data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initHtmlDefault$8(Tag tag) {
        tag.set(Tag.FormSubmittable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initHtmlDefault$9(Tag tag) {
        tag.set(Tag.TextBoundary);
    }

    private TagSet setupTags(String str, String[] strArr, Consumer<Tag> consumer) {
        for (String str2 : strArr) {
            Tag tag = get(str2, str);
            if (tag == null) {
                tag = new Tag(str2, str2, str);
                tag.options = 0;
                add(tag);
            }
            consumer.accept(tag);
        }
        return this;
    }

    public TagSet add(Tag tag) {
        tag.set(Tag.Known);
        doAdd(tag);
        return this;
    }

    public boolean equals(Object obj) {
        if (obj instanceof TagSet) {
            return Objects.equals(this.tags, ((TagSet) obj).tags);
        }
        return false;
    }

    public Tag get(String str, String str2) {
        Tag tag;
        Tag tag2;
        Validate.notNull(str);
        Validate.notNull(str2);
        Map<String, Tag> map = this.tags.get(str2);
        if (map != null && (tag2 = map.get(str)) != null) {
            return tag2;
        }
        TagSet tagSet = this.source;
        if (tagSet == null || (tag = tagSet.get(str, str2)) == null) {
            return null;
        }
        Tag tagM193clone = tag.clone();
        doAdd(tagM193clone);
        return tagM193clone;
    }

    public int hashCode() {
        return Objects.hashCode(this.tags);
    }

    public TagSet onNewTag(Consumer<Tag> consumer) {
        Validate.notNull(consumer);
        ArrayList<Consumer<Tag>> arrayList = this.customizers;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.customizers = arrayList;
        }
        arrayList.add(consumer);
        return this;
    }

    public Tag valueOf(String str, String str2, String str3, boolean z) {
        Validate.notNull(str);
        Validate.notNull(str3);
        String strTrim = str.trim();
        Validate.notEmpty(strTrim);
        Tag tag = get(strTrim, str3);
        if (tag != null) {
            return tag;
        }
        if (str2 == null) {
            str2 = ParseSettings.normalName(strTrim);
        }
        if (!z) {
            strTrim = str2;
        }
        Tag tag2 = get(str2, str3);
        if (tag2 == null) {
            Tag tag3 = new Tag(strTrim, str2, str3);
            doAdd(tag3);
            return tag3;
        }
        if (!z || strTrim.equals(str2)) {
            return tag2;
        }
        Tag tagM193clone = tag2.clone();
        tagM193clone.tagName = strTrim;
        doAdd(tagM193clone);
        return tagM193clone;
    }

    public Tag valueOf(String str, String str2, ParseSettings parseSettings) {
        return valueOf(str, null, str2, parseSettings.preserveTagCase());
    }

    public Tag valueOf(String str, String str2) {
        return valueOf(str, str2, ParseSettings.preserveCase);
    }

    public TagSet() {
        this(null, null);
    }

    private TagSet(TagSet tagSet, ArrayList<Consumer<Tag>> arrayList) {
        this.tags = new HashMap();
        this.source = tagSet;
        this.customizers = arrayList;
    }
}
