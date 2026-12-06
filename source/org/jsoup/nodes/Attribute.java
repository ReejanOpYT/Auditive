package org.jsoup.nodes;

import defpackage.gc2;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.QuietAppendable;
import org.jsoup.internal.SharedConstants;
import org.jsoup.internal.StringUtil;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class Attribute implements Map.Entry<String, String>, Cloneable {
    private String key;
    Attributes parent;
    private String val;
    private static final String[] booleanAttributes = {"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", "disabled", "formnovalidate", "hidden", "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", "open", "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};
    private static final Pattern xmlKeyReplace = Pattern.compile("[^-a-zA-Z0-9_:.]+");
    private static final Pattern htmlKeyReplace = Pattern.compile("[\\x00-\\x1f\\x7f-\\x9f \"'/=]+");

    public Attribute(String str, String str2, Attributes attributes) {
        Validate.notNull(str);
        String strTrim = str.trim();
        Validate.notEmpty(strTrim);
        this.key = strTrim;
        this.val = str2;
        this.parent = attributes;
    }

    public static Attribute createFromEncoded(String str, String str2) {
        return new Attribute(str, Entities.unescape(str2, true), null);
    }

    public static String getValidKey(String str, Document.OutputSettings.Syntax syntax) {
        if (syntax == Document.OutputSettings.Syntax.xml && !isValidXmlKey(str)) {
            String strReplaceAll = xmlKeyReplace.matcher(str).replaceAll("_");
            if (isValidXmlKey(strReplaceAll)) {
                return strReplaceAll;
            }
            return null;
        }
        if (syntax != Document.OutputSettings.Syntax.html || isValidHtmlKey(str)) {
            return str;
        }
        String strReplaceAll2 = htmlKeyReplace.matcher(str).replaceAll("_");
        if (isValidHtmlKey(strReplaceAll2)) {
            return strReplaceAll2;
        }
        return null;
    }

    public static void htmlNoValidate(String str, String str2, QuietAppendable quietAppendable, Document.OutputSettings outputSettings) {
        quietAppendable.append(str);
        if (shouldCollapseAttribute(str, str2, outputSettings)) {
            return;
        }
        quietAppendable.append("=\"");
        Entities.escape(quietAppendable, Attributes.checkNotNull(str2), outputSettings, 2);
        quietAppendable.append('\"');
    }

    public static boolean isBooleanAttribute(String str) {
        return Arrays.binarySearch(booleanAttributes, Normalizer.lowerCase(str)) >= 0;
    }

    public static boolean isDataAttribute(String str) {
        return str.startsWith("data-") && str.length() > 5;
    }

    private static boolean isValidHtmlKey(String str) {
        int length = str.length();
        if (length == 0) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 31 || ((cCharAt >= 127 && cCharAt <= 159) || cCharAt == ' ' || cCharAt == '\"' || cCharAt == '\'' || cCharAt == '/' || cCharAt == '=')) {
                return false;
            }
        }
        return true;
    }

    private static boolean isValidXmlKey(String str) {
        int length = str.length();
        if (length == 0) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if ((cCharAt < 'a' || cCharAt > 'z') && !((cCharAt >= 'A' && cCharAt <= 'Z') || cCharAt == '_' || cCharAt == ':')) {
            return false;
        }
        for (int i = 1; i < length; i++) {
            char cCharAt2 = str.charAt(i);
            if ((cCharAt2 < 'a' || cCharAt2 > 'z') && ((cCharAt2 < 'A' || cCharAt2 > 'Z') && !((cCharAt2 >= '0' && cCharAt2 <= '9') || cCharAt2 == '-' || cCharAt2 == '_' || cCharAt2 == ':' || cCharAt2 == '.'))) {
                return false;
            }
        }
        return true;
    }

    public static boolean shouldCollapseAttribute(String str, String str2, Document.OutputSettings outputSettings) {
        if (outputSettings.syntax() != Document.OutputSettings.Syntax.html) {
            return false;
        }
        if (str2 != null) {
            return (str2.isEmpty() || str2.equalsIgnoreCase(str)) && isBooleanAttribute(str);
        }
        return true;
    }

    public Attribute clone() {
        try {
            return (Attribute) super.clone();
        } catch (CloneNotSupportedException e) {
            gc2.m(e);
            return null;
        }
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Attribute attribute = (Attribute) obj;
            if (Objects.equals(this.key, attribute.key) && Objects.equals(this.val, attribute.val)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public String getValue() {
        return Attributes.checkNotNull(this.val);
    }

    public boolean hasDeclaredValue() {
        return this.val != null;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return Objects.hash(this.key, this.val);
    }

    public String html() {
        StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
        html(QuietAppendable.wrap(sbBorrowBuilder), new Document.OutputSettings());
        return StringUtil.releaseBuilder(sbBorrowBuilder);
    }

    public String localName() {
        int iIndexOf = this.key.indexOf(58);
        String str = this.key;
        return iIndexOf == -1 ? str : str.substring(iIndexOf + 1);
    }

    public String namespace() {
        Attributes attributes = this.parent;
        if (attributes == null) {
            return VideoStream.RESOLUTION_UNKNOWN;
        }
        String str = (String) attributes.userData(SharedConstants.XmlnsAttr + prefix());
        return str != null ? str : VideoStream.RESOLUTION_UNKNOWN;
    }

    public String prefix() {
        int iIndexOf = this.key.indexOf(58);
        return iIndexOf == -1 ? VideoStream.RESOLUTION_UNKNOWN : this.key.substring(0, iIndexOf);
    }

    public void setKey(String str) {
        int iIndexOfKey;
        Validate.notNull(str);
        String strTrim = str.trim();
        Validate.notEmpty(strTrim);
        Attributes attributes = this.parent;
        if (attributes != null && (iIndexOfKey = attributes.indexOfKey(this.key)) != -1) {
            Attributes attributes2 = this.parent;
            String[] strArr = attributes2.keys;
            String str2 = strArr[iIndexOfKey];
            strArr[iIndexOfKey] = strTrim;
            Map<String, Range.AttributeRange> ranges = attributes2.getRanges();
            if (ranges != null) {
                ranges.put(strTrim, ranges.remove(str2));
            }
        }
        this.key = strTrim;
    }

    @Override // java.util.Map.Entry
    public String setValue(String str) {
        int iIndexOfKey;
        String str2 = this.val;
        Attributes attributes = this.parent;
        if (attributes != null && (iIndexOfKey = attributes.indexOfKey(this.key)) != -1) {
            str2 = this.parent.get(this.key);
            this.parent.vals[iIndexOfKey] = str;
        }
        this.val = str;
        return Attributes.checkNotNull(str2);
    }

    public Range.AttributeRange sourceRange() {
        Attributes attributes = this.parent;
        return attributes == null ? Range.AttributeRange.UntrackedAttr : attributes.sourceRange(this.key);
    }

    public String toString() {
        return html();
    }

    @Override // java.util.Map.Entry
    public String getKey() {
        return this.key;
    }

    public boolean isDataAttribute() {
        return isDataAttribute(this.key);
    }

    public Attribute(String str, String str2) {
        this(str, str2, null);
    }

    public void html(QuietAppendable quietAppendable, Document.OutputSettings outputSettings) {
        html(this.key, this.val, quietAppendable, outputSettings);
    }

    public static void html(String str, String str2, QuietAppendable quietAppendable, Document.OutputSettings outputSettings) {
        String validKey = getValidKey(str, outputSettings.syntax());
        if (validKey == null) {
            return;
        }
        htmlNoValidate(validKey, str2, quietAppendable, outputSettings);
    }

    @Deprecated
    public void html(Appendable appendable, Document.OutputSettings outputSettings) {
        html(this.key, this.val, appendable, outputSettings);
    }

    @Deprecated
    public static void html(String str, String str2, Appendable appendable, Document.OutputSettings outputSettings) {
        html(str, str2, QuietAppendable.wrap(appendable), outputSettings);
    }

    @Deprecated
    public final boolean shouldCollapseAttribute(Document.OutputSettings outputSettings) {
        return shouldCollapseAttribute(this.key, this.val, outputSettings);
    }
}
