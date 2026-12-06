package org.jsoup.parser;

import defpackage.oj5;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.Range;
import org.schabi.newpipe.extractor.stream.Stream;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
abstract class Token {
    static final int UnsetPos = -1;
    int endPos;
    int startPos;
    final TokenType type;

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class CData extends Character {
        public CData(String str) {
            data(str);
        }

        @Override // org.jsoup.parser.Token.Character
        public String toString() {
            return oj5.o(new StringBuilder("<![CDATA["), getData(), "]]>");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Doctype extends Token {
        boolean forceQuirks;
        final TokenData internalSubset;
        final TokenData name;
        String pubSysKey;
        final TokenData publicIdentifier;
        boolean sawInternalSubset;
        final TokenData systemIdentifier;

        public Doctype() {
            super(TokenType.Doctype);
            this.name = new TokenData();
            this.pubSysKey = null;
            this.publicIdentifier = new TokenData();
            this.systemIdentifier = new TokenData();
            this.internalSubset = new TokenData();
            this.sawInternalSubset = false;
            this.forceQuirks = false;
        }

        public String getInternalSubset() {
            return this.internalSubset.value();
        }

        public String getName() {
            return this.name.value();
        }

        public String getPubSysKey() {
            return this.pubSysKey;
        }

        public String getPublicIdentifier() {
            return this.publicIdentifier.value();
        }

        public String getSystemIdentifier() {
            return this.systemIdentifier.value();
        }

        public boolean hasInternalSubset() {
            return this.sawInternalSubset;
        }

        public boolean isForceQuirks() {
            return this.forceQuirks;
        }

        @Override // org.jsoup.parser.Token
        public Token reset() {
            super.reset();
            this.name.reset();
            this.pubSysKey = null;
            this.publicIdentifier.reset();
            this.systemIdentifier.reset();
            this.internalSubset.reset();
            this.sawInternalSubset = false;
            this.forceQuirks = false;
            return this;
        }

        public String toString() {
            return oj5.o(new StringBuilder("<!doctype "), getName(), ">");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class EOF extends Token {
        public EOF() {
            super(TokenType.EOF);
        }

        @Override // org.jsoup.parser.Token
        public Token reset() {
            super.reset();
            return this;
        }

        public String toString() {
            return VideoStream.RESOLUTION_UNKNOWN;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class EndTag extends Tag {
        public EndTag(TreeBuilder treeBuilder) {
            super(TokenType.EndTag, treeBuilder);
        }

        @Override // org.jsoup.parser.Token.Tag
        public String toString() {
            return oj5.o(new StringBuilder("</"), toStringName(), ">");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class StartTag extends Tag {
        public StartTag(TreeBuilder treeBuilder) {
            super(TokenType.StartTag, treeBuilder);
        }

        public StartTag nameAttr(String str, Attributes attributes) {
            this.tagName.set(str);
            this.attributes = attributes;
            this.normalName = ParseSettings.normalName(str);
            return this;
        }

        @Override // org.jsoup.parser.Token.Tag, org.jsoup.parser.Token
        public Tag reset() {
            super.reset();
            this.attributes = null;
            return this;
        }

        @Override // org.jsoup.parser.Token.Tag
        public String toString() {
            String str = isSelfClosing() ? "/>" : ">";
            if (!hasAttributes() || this.attributes.size() <= 0) {
                return oj5.o(new StringBuilder("<"), toStringName(), str);
            }
            return "<" + toStringName() + Stream.ID_UNKNOWN + this.attributes.toString() + str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public enum TokenType {
        Doctype,
        StartTag,
        EndTag,
        Comment,
        Character,
        XmlDecl,
        EOF
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class XmlDecl extends Tag {
        boolean isDeclaration;

        public XmlDecl(TreeBuilder treeBuilder) {
            super(TokenType.XmlDecl, treeBuilder);
            this.isDeclaration = true;
        }

        @Override // org.jsoup.parser.Token.Tag, org.jsoup.parser.Token
        public XmlDecl reset() {
            super.reset();
            this.isDeclaration = true;
            return this;
        }

        @Override // org.jsoup.parser.Token.Tag
        public String toString() {
            boolean z = this.isDeclaration;
            String str = z ? "<!" : "<?";
            String str2 = z ? ">" : "?>";
            if (!hasAttributes() || this.attributes.size() <= 0) {
                return oj5.o(new StringBuilder(str), toStringName(), str2);
            }
            return str + toStringName() + Stream.ID_UNKNOWN + this.attributes.toString() + str2;
        }
    }

    private Token(TokenType tokenType) {
        this.endPos = -1;
        this.type = tokenType;
    }

    public final Character asCharacter() {
        return (Character) this;
    }

    public final Comment asComment() {
        return (Comment) this;
    }

    public final Doctype asDoctype() {
        return (Doctype) this;
    }

    public final EndTag asEndTag() {
        return (EndTag) this;
    }

    public final StartTag asStartTag() {
        return (StartTag) this;
    }

    public final XmlDecl asXmlDecl() {
        return (XmlDecl) this;
    }

    public int endPos() {
        return this.endPos;
    }

    public final boolean isCData() {
        return this instanceof CData;
    }

    public final boolean isCharacter() {
        return this.type == TokenType.Character;
    }

    public final boolean isComment() {
        return this.type == TokenType.Comment;
    }

    public final boolean isDoctype() {
        return this.type == TokenType.Doctype;
    }

    public final boolean isEOF() {
        return this.type == TokenType.EOF;
    }

    public final boolean isEndTag() {
        return this.type == TokenType.EndTag;
    }

    public final boolean isStartTag() {
        return this.type == TokenType.StartTag;
    }

    public Token reset() {
        this.startPos = -1;
        this.endPos = -1;
        return this;
    }

    public int startPos() {
        return this.startPos;
    }

    public String tokenType() {
        return getClass().getSimpleName();
    }

    public void endPos(int i) {
        this.endPos = i;
    }

    public void startPos(int i) {
        this.startPos = i;
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Comment extends Token {
        boolean bogus;
        private final TokenData data;

        public Comment() {
            super(TokenType.Comment);
            this.data = new TokenData();
            this.bogus = false;
        }

        public Comment append(String str) {
            this.data.append(str);
            return this;
        }

        public String getData() {
            return this.data.value();
        }

        @Override // org.jsoup.parser.Token
        public Token reset() {
            super.reset();
            this.data.reset();
            this.bogus = false;
            return this;
        }

        public String toString() {
            return oj5.o(new StringBuilder("<!--"), getData(), "-->");
        }

        public Comment append(char c) {
            this.data.append(c);
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static abstract class Tag extends Token {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final int MaxAttributes = 512;
        private final TokenData attrName;
        int attrNameEnd;
        int attrNameStart;
        int attrValEnd;
        int attrValStart;
        private final TokenData attrValue;
        Attributes attributes;
        private boolean hasEmptyAttrValue;
        protected String normalName;
        boolean selfClosing;
        protected TokenData tagName;
        final boolean trackSource;
        final TreeBuilder treeBuilder;

        public Tag(TokenType tokenType, TreeBuilder treeBuilder) {
            super(tokenType);
            this.tagName = new TokenData();
            this.selfClosing = $assertionsDisabled;
            this.attrName = new TokenData();
            this.attrValue = new TokenData();
            this.hasEmptyAttrValue = $assertionsDisabled;
            this.treeBuilder = treeBuilder;
            this.trackSource = treeBuilder.trackSourceRange;
        }

        private void attrNamePos(int i, int i2) {
            if (this.trackSource) {
                int i3 = this.attrNameStart;
                if (i3 > -1) {
                    i = i3;
                }
                this.attrNameStart = i;
                this.attrNameEnd = i2;
            }
        }

        private void attrValPos(int i, int i2) {
            if (this.trackSource) {
                int i3 = this.attrValStart;
                if (i3 > -1) {
                    i = i3;
                }
                this.attrValStart = i;
                this.attrValEnd = i2;
            }
        }

        private void resetPendingAttr() {
            this.attrName.reset();
            this.attrValue.reset();
            this.hasEmptyAttrValue = $assertionsDisabled;
            if (this.trackSource) {
                this.attrValEnd = -1;
                this.attrValStart = -1;
                this.attrNameEnd = -1;
                this.attrNameStart = -1;
            }
        }

        private void trackAttributeRange(String str) {
            if (this.trackSource && isStartTag()) {
                TreeBuilder treeBuilder = asStartTag().treeBuilder;
                CharacterReader characterReader = treeBuilder.reader;
                if (!treeBuilder.settings.preserveAttributeCase()) {
                    str = Normalizer.lowerCase(str);
                }
                if (this.attributes.sourceRange(str).nameRange().isTracked()) {
                    return;
                }
                if (!this.attrValue.hasData()) {
                    int i = this.attrNameEnd;
                    this.attrValEnd = i;
                    this.attrValStart = i;
                }
                int i2 = this.attrNameStart;
                Range.Position position = new Range.Position(i2, characterReader.lineNumber(i2), characterReader.columnNumber(this.attrNameStart));
                int i3 = this.attrNameEnd;
                Range range = new Range(position, new Range.Position(i3, characterReader.lineNumber(i3), characterReader.columnNumber(this.attrNameEnd)));
                int i4 = this.attrValStart;
                Range.Position position2 = new Range.Position(i4, characterReader.lineNumber(i4), characterReader.columnNumber(this.attrValStart));
                int i5 = this.attrValEnd;
                this.attributes.sourceRange(str, new Range.AttributeRange(range, new Range(position2, new Range.Position(i5, characterReader.lineNumber(i5), characterReader.columnNumber(this.attrValEnd)))));
            }
        }

        public final void appendAttributeName(String str, int i, int i2) {
            this.attrName.append(str.replace((char) 0, (char) 65533));
            attrNamePos(i, i2);
        }

        public final void appendAttributeValue(int[] iArr, int i, int i2) {
            for (int i3 : iArr) {
                this.attrValue.appendCodePoint(i3);
            }
            attrValPos(i, i2);
        }

        public final void appendTagName(String str) {
            this.tagName.append(str.replace((char) 0, (char) 65533));
            this.normalName = ParseSettings.normalName(this.tagName.value());
        }

        public final void finaliseTag() {
            if (this.attrName.hasData()) {
                newAttribute();
            }
        }

        public final boolean hasAttributeIgnoreCase(String str) {
            Attributes attributes = this.attributes;
            if (attributes == null || !attributes.hasKeyIgnoreCase(str)) {
                return $assertionsDisabled;
            }
            return true;
        }

        public final boolean hasAttributes() {
            if (this.attributes != null) {
                return true;
            }
            return $assertionsDisabled;
        }

        public final boolean isSelfClosing() {
            return this.selfClosing;
        }

        public final Tag name(String str) {
            this.tagName.set(str);
            this.normalName = ParseSettings.normalName(this.tagName.value());
            return this;
        }

        public final void newAttribute() {
            String strValue;
            if (this.attributes == null) {
                this.attributes = new Attributes();
            }
            if (this.attrName.hasData() && this.attributes.size() < MaxAttributes) {
                String strTrim = this.attrName.value().trim();
                if (!strTrim.isEmpty()) {
                    if (this.attrValue.hasData()) {
                        strValue = this.attrValue.value();
                    } else {
                        strValue = this.hasEmptyAttrValue ? VideoStream.RESOLUTION_UNKNOWN : null;
                    }
                    this.attributes.add(strTrim, strValue);
                    trackAttributeRange(strTrim);
                }
            }
            resetPendingAttr();
        }

        public final String normalName() {
            String str = this.normalName;
            Validate.isFalse((str == null || str.isEmpty()) ? true : $assertionsDisabled);
            return this.normalName;
        }

        @Override // org.jsoup.parser.Token
        public Tag reset() {
            super.reset();
            this.tagName.reset();
            this.normalName = null;
            this.selfClosing = $assertionsDisabled;
            this.attributes = null;
            resetPendingAttr();
            return this;
        }

        public final void setEmptyAttributeValue() {
            this.hasEmptyAttrValue = true;
        }

        public abstract String toString();

        public final String toStringName() {
            String strValue = this.tagName.value();
            return strValue.isEmpty() ? "[unset]" : strValue;
        }

        public final void appendAttributeName(char c, int i, int i2) {
            this.attrName.append(c);
            attrNamePos(i, i2);
        }

        public final void appendAttributeValue(char c, int i, int i2) {
            this.attrValue.append(c);
            attrValPos(i, i2);
        }

        public final String name() {
            return this.tagName.value();
        }

        public final void appendAttributeValue(String str, int i, int i2) {
            this.attrValue.append(str);
            attrValPos(i, i2);
        }

        public final void appendTagName(char c) {
            appendTagName(String.valueOf(c));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static class Character extends Token {
        private static final String nullString = String.valueOf((char) 0);
        final TokenData data;

        public Character(Character character) {
            super(TokenType.Character);
            TokenData tokenData = new TokenData();
            this.data = tokenData;
            this.startPos = character.startPos;
            this.endPos = character.endPos;
            tokenData.set(character.data.value());
        }

        public Character append(String str) {
            this.data.append(str);
            return this;
        }

        public Character data(String str) {
            this.data.set(str);
            return this;
        }

        public String getData() {
            return this.data.value();
        }

        public void normalizeNulls(boolean z) {
            String strValue = this.data.value();
            if (strValue.indexOf(0) == -1) {
                return;
            }
            this.data.set(z ? strValue.replace((char) 0, (char) 65533) : strValue.replace(nullString, VideoStream.RESOLUTION_UNKNOWN));
        }

        @Override // org.jsoup.parser.Token
        public Token reset() {
            super.reset();
            this.data.reset();
            return this;
        }

        public String toString() {
            return getData();
        }

        public Character() {
            super(TokenType.Character);
            this.data = new TokenData();
        }
    }
}
