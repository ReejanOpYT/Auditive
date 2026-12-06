package org.jsoup.parser;

import defpackage.gc2;
import java.util.Objects;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class Tag implements Cloneable {
    public static int Block = 4;
    public static int Data = 256;
    public static int FormSubmittable = 512;
    public static int InlineContainer = 8;
    public static int Known = 1;
    public static int PreserveWhitespace = 64;
    public static int RcData = 128;
    public static int SeenSelfClose = 32;
    public static int SelfClose = 16;
    public static int TextBoundary = 1024;
    public static int Void = 2;
    String namespace;
    String normalName;
    int options;
    String tagName;

    public Tag(String str, String str2, String str3) {
        this.options = 0;
        this.tagName = str;
        this.normalName = str2;
        this.namespace = str3;
    }

    public static boolean isKnownTag(String str) {
        return TagSet.HtmlTagSet.get(str, Parser.NamespaceHtml) != null;
    }

    public static Tag valueOf(String str, String str2, ParseSettings parseSettings) {
        return TagSet.Html().valueOf(str, null, str2, parseSettings.preserveTagCase());
    }

    public Tag clear(int i) {
        int i2 = this.options & (~i);
        this.options = i2;
        int i3 = Known;
        if (i != i3) {
            this.options = i2 | i3;
        }
        return this;
    }

    public Tag clone() {
        try {
            return (Tag) super.clone();
        } catch (CloneNotSupportedException e) {
            gc2.m(e);
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Tag)) {
            return false;
        }
        Tag tag = (Tag) obj;
        return Objects.equals(this.tagName, tag.tagName) && Objects.equals(this.namespace, tag.namespace) && Objects.equals(this.normalName, tag.normalName) && this.options == tag.options;
    }

    @Deprecated
    public boolean formatAsBlock() {
        return (this.options & InlineContainer) != 0;
    }

    public String getName() {
        return this.tagName;
    }

    public int hashCode() {
        return Objects.hash(this.tagName, this.namespace);
    }

    public boolean is(int i) {
        return (this.options & i) != 0;
    }

    public boolean isBlock() {
        return (this.options & Block) != 0;
    }

    public boolean isEmpty() {
        return (this.options & Void) != 0;
    }

    public boolean isFormSubmittable() {
        return (this.options & FormSubmittable) != 0;
    }

    public boolean isInline() {
        return (this.options & Block) == 0;
    }

    public boolean isSelfClosing() {
        int i = this.options;
        return ((SelfClose & i) == 0 && (i & Void) == 0) ? false : true;
    }

    public String localName() {
        int iIndexOf = this.tagName.indexOf(58);
        String str = this.tagName;
        return iIndexOf == -1 ? str : str.substring(iIndexOf + 1);
    }

    public Tag name(String str) {
        this.tagName = str;
        this.normalName = ParseSettings.normalName(str);
        return this;
    }

    public String namespace() {
        return this.namespace;
    }

    public String normalName() {
        return this.normalName;
    }

    public String prefix() {
        int iIndexOf = this.tagName.indexOf(58);
        return iIndexOf == -1 ? VideoStream.RESOLUTION_UNKNOWN : this.tagName.substring(0, iIndexOf);
    }

    public boolean preserveWhitespace() {
        return (this.options & PreserveWhitespace) != 0;
    }

    public Tag set(int i) {
        this.options = i | this.options | Known;
        return this;
    }

    public void setSeenSelfClose() {
        this.options |= SeenSelfClose;
    }

    public TokeniserState textState() {
        if (is(RcData)) {
            return TokeniserState.Rcdata;
        }
        if (is(Data)) {
            return TokeniserState.Rawtext;
        }
        return null;
    }

    public String toString() {
        return this.tagName;
    }

    public Tag namespace(String str) {
        this.namespace = str;
        return this;
    }

    public String name() {
        return this.tagName;
    }

    public Tag(String str) {
        this(str, ParseSettings.normalName(str), Parser.NamespaceHtml);
    }

    public Tag(String str, String str2) {
        this(str, ParseSettings.normalName(str), str2);
    }

    public static Tag valueOf(String str) {
        return valueOf(str, Parser.NamespaceHtml, ParseSettings.preserveCase);
    }

    public boolean isKnownTag() {
        return (this.options & Known) != 0;
    }

    public static Tag valueOf(String str, ParseSettings parseSettings) {
        return valueOf(str, Parser.NamespaceHtml, parseSettings);
    }
}
