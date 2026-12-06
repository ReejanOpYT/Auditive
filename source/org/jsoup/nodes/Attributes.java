package org.jsoup.nodes;

import defpackage.gc2;
import defpackage.gn4;
import defpackage.hs6;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.QuietAppendable;
import org.jsoup.internal.SharedConstants;
import org.jsoup.internal.StringUtil;
import org.jsoup.parser.ParseSettings;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class Attributes implements Iterable<Attribute>, Cloneable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String EmptyString = "";
    private static final int GrowthFactor = 2;
    private static final int InitialCapacity = 3;
    static final char InternalPrefix = '/';
    static final int NotFound = -1;
    protected static final String dataPrefix = "data-";
    int size = 0;
    String[] keys = new String[3];
    Object[] vals = new Object[3];

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static class Dataset extends AbstractMap<String, String> {
        private final Attributes attributes;

        /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
        public class DatasetIterator implements Iterator<Map.Entry<String, String>> {
            private Attribute attr;
            private final Iterator<Attribute> attrIter;

            private DatasetIterator() {
                this.attrIter = Dataset.this.attributes.iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                while (this.attrIter.hasNext()) {
                    Attribute next = this.attrIter.next();
                    this.attr = next;
                    if (next.isDataAttribute()) {
                        return true;
                    }
                }
                return Attributes.$assertionsDisabled;
            }

            @Override // java.util.Iterator
            public Map.Entry<String, String> next() {
                return new Attribute(this.attr.getKey().substring(5), this.attr.getValue());
            }

            @Override // java.util.Iterator
            public void remove() {
                Dataset.this.attributes.remove(this.attr.getKey());
            }
        }

        /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
        public class EntrySet extends AbstractSet<Map.Entry<String, String>> {
            private EntrySet() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<String, String>> iterator() {
                return new DatasetIterator();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                DatasetIterator datasetIterator = new DatasetIterator();
                int i = 0;
                while (datasetIterator.hasNext()) {
                    i++;
                }
                return i;
            }
        }

        private Dataset(Attributes attributes) {
            this.attributes = attributes;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<String, String>> entrySet() {
            return new EntrySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public String put(String str, String str2) {
            String strDataKey = Attributes.dataKey(str);
            String str3 = this.attributes.hasKey(strDataKey) ? this.attributes.get(strDataKey) : null;
            this.attributes.put(strDataKey, str2);
            return str3;
        }
    }

    private void addObject(String str, Object obj) {
        checkCapacity(this.size + 1);
        String[] strArr = this.keys;
        int i = this.size;
        strArr[i] = str;
        this.vals[i] = obj;
        this.size = i + 1;
    }

    private void checkCapacity(int i) {
        Validate.isTrue(i >= this.size ? true : $assertionsDisabled);
        String[] strArr = this.keys;
        int length = strArr.length;
        if (length >= i) {
            return;
        }
        int i2 = length >= 3 ? this.size * 2 : 3;
        if (i <= i2) {
            i = i2;
        }
        this.keys = (String[]) Arrays.copyOf(strArr, i);
        this.vals = Arrays.copyOf(this.vals, i);
    }

    public static String checkNotNull(Object obj) {
        return obj == null ? "" : (String) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String dataKey(String str) {
        return gn4.p(dataPrefix, str);
    }

    private int indexOfKeyIgnoreCase(String str) {
        Validate.notNull(str);
        for (int i = 0; i < this.size; i++) {
            if (str.equalsIgnoreCase(this.keys[i])) {
                return i;
            }
        }
        return -1;
    }

    public static String internalKey(String str) {
        return gn4.p("/", str);
    }

    public static boolean isInternalKey(String str) {
        if (str.length() <= 1 || str.charAt(0) != '/') {
            return $assertionsDisabled;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void remove(int i) {
        Validate.isFalse(i >= this.size ? true : $assertionsDisabled);
        int i2 = (this.size - i) - 1;
        if (i2 > 0) {
            String[] strArr = this.keys;
            int i3 = i + 1;
            System.arraycopy(strArr, i3, strArr, i, i2);
            Object[] objArr = this.vals;
            System.arraycopy(objArr, i3, objArr, i, i2);
        }
        int i4 = this.size - 1;
        this.size = i4;
        this.keys[i4] = null;
        this.vals[i4] = null;
    }

    public Attributes add(String str, String str2) {
        addObject(str, str2);
        return this;
    }

    public void addAll(Attributes attributes) {
        int size = attributes.size();
        if (size == 0) {
            return;
        }
        checkCapacity(this.size + size);
        boolean z = this.size != 0 ? true : $assertionsDisabled;
        for (Attribute attribute : attributes) {
            if (z) {
                put(attribute);
            } else {
                addObject(attribute.getKey(), attribute.getValue());
            }
        }
    }

    public List<Attribute> asList() {
        ArrayList arrayList = new ArrayList(this.size);
        for (int i = 0; i < this.size; i++) {
            String str = this.keys[i];
            if (!isInternalKey(str)) {
                arrayList.add(new Attribute(str, (String) this.vals[i], this));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public Attribute attribute(String str) {
        int iIndexOfKey = indexOfKey(str);
        if (iIndexOfKey == -1) {
            return null;
        }
        return new Attribute(str, checkNotNull(this.vals[iIndexOfKey]), this);
    }

    public Attributes clone() {
        try {
            Attributes attributes = (Attributes) super.clone();
            attributes.size = this.size;
            attributes.keys = (String[]) Arrays.copyOf(this.keys, this.size);
            attributes.vals = Arrays.copyOf(this.vals, this.size);
            int iIndexOfKey = indexOfKey(SharedConstants.UserDataKey);
            if (iIndexOfKey != -1) {
                this.vals[iIndexOfKey] = new HashMap((Map) this.vals[iIndexOfKey]);
            }
            return attributes;
        } catch (CloneNotSupportedException e) {
            gc2.m(e);
            return null;
        }
    }

    public Map<String, String> dataset() {
        return new Dataset();
    }

    public int deduplicate(ParseSettings parseSettings) {
        int i = 0;
        if (this.size == 0) {
            return 0;
        }
        boolean zPreserveAttributeCase = parseSettings.preserveAttributeCase();
        int i2 = 0;
        while (i < this.size) {
            String str = this.keys[i];
            i++;
            int i3 = i;
            while (i3 < this.size) {
                if ((zPreserveAttributeCase && str.equals(this.keys[i3])) || (!zPreserveAttributeCase && str.equalsIgnoreCase(this.keys[i3]))) {
                    i2++;
                    remove(i3);
                    i3--;
                }
                i3++;
            }
        }
        return i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return $assertionsDisabled;
        }
        Attributes attributes = (Attributes) obj;
        if (this.size != attributes.size) {
            return $assertionsDisabled;
        }
        for (int i = 0; i < this.size; i++) {
            int iIndexOfKey = attributes.indexOfKey(this.keys[i]);
            if (iIndexOfKey == -1 || !Objects.equals(this.vals[i], attributes.vals[iIndexOfKey])) {
                return $assertionsDisabled;
            }
        }
        return true;
    }

    public String get(String str) {
        int iIndexOfKey = indexOfKey(str);
        return iIndexOfKey == -1 ? "" : checkNotNull(this.vals[iIndexOfKey]);
    }

    public String getIgnoreCase(String str) {
        int iIndexOfKeyIgnoreCase = indexOfKeyIgnoreCase(str);
        return iIndexOfKeyIgnoreCase == -1 ? "" : checkNotNull(this.vals[iIndexOfKeyIgnoreCase]);
    }

    public Map<String, Range.AttributeRange> getRanges() {
        return (Map) userData(SharedConstants.AttrRangeKey);
    }

    public boolean hasDeclaredValueForKey(String str) {
        int iIndexOfKey = indexOfKey(str);
        if (iIndexOfKey == -1 || this.vals[iIndexOfKey] == null) {
            return $assertionsDisabled;
        }
        return true;
    }

    public boolean hasDeclaredValueForKeyIgnoreCase(String str) {
        int iIndexOfKeyIgnoreCase = indexOfKeyIgnoreCase(str);
        if (iIndexOfKeyIgnoreCase == -1 || this.vals[iIndexOfKeyIgnoreCase] == null) {
            return $assertionsDisabled;
        }
        return true;
    }

    public boolean hasKey(String str) {
        if (indexOfKey(str) != -1) {
            return true;
        }
        return $assertionsDisabled;
    }

    public boolean hasKeyIgnoreCase(String str) {
        if (indexOfKeyIgnoreCase(str) != -1) {
            return true;
        }
        return $assertionsDisabled;
    }

    public boolean hasUserData() {
        return hasKey(SharedConstants.UserDataKey);
    }

    public int hashCode() {
        return Arrays.hashCode(this.vals) + (((this.size * 31) + Arrays.hashCode(this.keys)) * 31);
    }

    public final void html(QuietAppendable quietAppendable, Document.OutputSettings outputSettings) {
        String validKey;
        int i = this.size;
        for (int i2 = 0; i2 < i; i2++) {
            String str = this.keys[i2];
            if (!isInternalKey(str) && (validKey = Attribute.getValidKey(str, outputSettings.syntax())) != null) {
                Attribute.htmlNoValidate(validKey, (String) this.vals[i2], quietAppendable.append(' '), outputSettings);
            }
        }
    }

    public int indexOfKey(String str) {
        Validate.notNull(str);
        for (int i = 0; i < this.size; i++) {
            if (str.equals(this.keys[i])) {
                return i;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return $assertionsDisabled;
    }

    @Override // java.lang.Iterable
    public Iterator<Attribute> iterator() {
        return new Iterator<Attribute>() { // from class: org.jsoup.nodes.Attributes.1
            static final /* synthetic */ boolean $assertionsDisabled = false;
            int expectedSize;
            int i = 0;

            {
                this.expectedSize = Attributes.this.size;
            }

            private void checkModified() {
                if (Attributes.this.size != this.expectedSize) {
                    throw new ConcurrentModificationException("Use Iterator#remove() instead to remove attributes while iterating.");
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                checkModified();
                while (true) {
                    int i = this.i;
                    Attributes attributes = Attributes.this;
                    if (i >= attributes.size || !Attributes.isInternalKey(attributes.keys[i])) {
                        break;
                    }
                    this.i++;
                }
                if (this.i < Attributes.this.size) {
                    return true;
                }
                return Attributes.$assertionsDisabled;
            }

            @Override // java.util.Iterator
            public Attribute next() {
                checkModified();
                int i = this.i;
                Attributes attributes = Attributes.this;
                if (i >= attributes.size) {
                    hs6.l();
                    return null;
                }
                String str = attributes.keys[i];
                Attributes attributes2 = Attributes.this;
                Attribute attribute = new Attribute(str, (String) attributes2.vals[this.i], attributes2);
                this.i++;
                return attribute;
            }

            @Override // java.util.Iterator
            public void remove() {
                Attributes attributes = Attributes.this;
                int i = this.i - 1;
                this.i = i;
                attributes.remove(i);
                this.expectedSize--;
            }
        };
    }

    public void normalize() {
        for (int i = 0; i < this.size; i++) {
            String str = this.keys[i];
            if (!isInternalKey(str)) {
                this.keys[i] = Normalizer.lowerCase(str);
            }
        }
    }

    public Attributes put(String str, String str2) {
        Validate.notNull(str);
        int iIndexOfKey = indexOfKey(str);
        if (iIndexOfKey != -1) {
            this.vals[iIndexOfKey] = str2;
            return this;
        }
        addObject(str, str2);
        return this;
    }

    public void putIgnoreCase(String str, String str2) {
        int iIndexOfKeyIgnoreCase = indexOfKeyIgnoreCase(str);
        if (iIndexOfKeyIgnoreCase == -1) {
            addObject(str, str2);
            return;
        }
        this.vals[iIndexOfKeyIgnoreCase] = str2;
        if (this.keys[iIndexOfKeyIgnoreCase].equals(str)) {
            return;
        }
        this.keys[iIndexOfKeyIgnoreCase] = str;
    }

    public void removeIgnoreCase(String str) {
        int iIndexOfKeyIgnoreCase = indexOfKeyIgnoreCase(str);
        if (iIndexOfKeyIgnoreCase != -1) {
            remove(iIndexOfKeyIgnoreCase);
        }
    }

    public int size() {
        if (this.size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.size; i2++) {
            if (!isInternalKey(this.keys[i2])) {
                i++;
            }
        }
        return i;
    }

    public Range.AttributeRange sourceRange(String str) {
        if (!hasKey(str)) {
            return Range.AttributeRange.UntrackedAttr;
        }
        Map<String, Range.AttributeRange> ranges = getRanges();
        if (ranges == null) {
            return Range.AttributeRange.UntrackedAttr;
        }
        Range.AttributeRange attributeRange = ranges.get(str);
        return attributeRange != null ? attributeRange : Range.AttributeRange.UntrackedAttr;
    }

    public String toString() {
        return html();
    }

    public Attributes userData(String str, Object obj) {
        Validate.notNull(str);
        if (obj == null && !hasKey(SharedConstants.UserDataKey)) {
            return this;
        }
        Map<String, Object> mapUserData = userData();
        if (obj == null) {
            mapUserData.remove(str);
            return this;
        }
        mapUserData.put(str, obj);
        return this;
    }

    public Attributes put(String str, boolean z) {
        if (z) {
            putIgnoreCase(str, null);
            return this;
        }
        remove(str);
        return this;
    }

    public Attributes put(Attribute attribute) {
        Validate.notNull(attribute);
        put(attribute.getKey(), attribute.getValue());
        attribute.parent = this;
        return this;
    }

    public Object userData(String str) {
        Validate.notNull(str);
        if (hasUserData()) {
            return userData().get(str);
        }
        return null;
    }

    public Attributes sourceRange(String str, Range.AttributeRange attributeRange) {
        Validate.notNull(str);
        Validate.notNull(attributeRange);
        Map<String, Range.AttributeRange> ranges = getRanges();
        if (ranges == null) {
            ranges = new HashMap<>();
            userData(SharedConstants.AttrRangeKey, ranges);
        }
        ranges.put(str, attributeRange);
        return this;
    }

    public Map<String, Object> userData() {
        int iIndexOfKey = indexOfKey(SharedConstants.UserDataKey);
        if (iIndexOfKey == -1) {
            HashMap map = new HashMap();
            addObject(SharedConstants.UserDataKey, map);
            return map;
        }
        return (Map) this.vals[iIndexOfKey];
    }

    public void remove(String str) {
        int iIndexOfKey = indexOfKey(str);
        if (iIndexOfKey != -1) {
            remove(iIndexOfKey);
        }
    }

    public String html() {
        StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
        html(QuietAppendable.wrap(sbBorrowBuilder), new Document.OutputSettings());
        return StringUtil.releaseBuilder(sbBorrowBuilder);
    }
}
