package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zd3 {
    public static final char[] g = {'n', 'u', 'l', 'l'};
    public static final char[] h = {'t', 'r', 'u', 'e'};
    public static final char[] i = {'f', 'a', 'l', 's', 'e'};
    public static final char[] j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final char[] k = {'\\', 'u', '0', '0'};
    public static final char[] l = {'\\', 'u'};
    public final StringBuilder a;
    public final StringBuilder b;
    public final BitSet c;
    public int d;
    public boolean e;
    public boolean f;

    public zd3() {
        StringBuilder sb = new StringBuilder();
        this.c = new BitSet();
        this.d = 0;
        this.e = true;
        this.a = sb;
        this.b = new StringBuilder(10240);
    }

    public final zd3 a(Collection collection, String str) {
        if (str == null) {
            k();
            int i2 = this.d;
            this.d = i2 + 1;
            this.c.set(i2, this.f);
            this.f = false;
            this.e = true;
            m('[');
        } else {
            b(str);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            p(it.next());
        }
        e();
        return this;
    }

    public final void b(String str) {
        l(str);
        int i2 = this.d;
        this.d = i2 + 1;
        this.c.set(i2, this.f);
        this.f = false;
        this.e = true;
        m('[');
    }

    public final String c() {
        if (this.d > 0) {
            throw new dq0("Unclosed JSON objects and/or arrays when closing writer");
        }
        if (this.e) {
            throw new dq0("Nothing was written to the JSON writer");
        }
        f();
        return this.a.toString();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0090  */
    public final void d(String str) {
        String str2;
        char c;
        m('\"');
        int i2 = 0;
        char c2 = 0;
        while (i2 < str.length()) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\f') {
                str2 = "\\f";
            } else if (cCharAt != '\r') {
                if (cCharAt == '\"') {
                    m('\\');
                    m(cCharAt);
                } else if (cCharAt != '/') {
                    if (cCharAt != '\\') {
                        switch (cCharAt) {
                            case '\b':
                                str2 = "\\b";
                                break;
                            case '\t':
                                str2 = "\\t";
                                break;
                            case '\n':
                                str2 = "\\n";
                                break;
                            default:
                                if (cCharAt < ' ' || ((cCharAt >= 128 && cCharAt < 160) || (cCharAt >= 8192 && cCharAt < 8448))) {
                                    char[] cArr = j;
                                    if (cCharAt < 256) {
                                        o(k);
                                        m(cArr[(cCharAt >> 4) & 15]);
                                        c = cArr[cCharAt & 15];
                                    } else {
                                        o(l);
                                        m(cArr[(cCharAt >> '\f') & 15]);
                                        m(cArr[(cCharAt >> '\b') & 15]);
                                        m(cArr[(cCharAt >> 4) & 15]);
                                        c = cArr[cCharAt & 15];
                                    }
                                    m(c);
                                }
                                break;
                        }
                    } else {
                        m('\\');
                    }
                    m(cCharAt);
                } else {
                    if (c2 == '<') {
                        m('\\');
                    }
                    m(cCharAt);
                }
                i2++;
                c2 = cCharAt;
            } else {
                str2 = "\\r";
            }
            n(str2);
            i2++;
            c2 = cCharAt;
        }
        m('\"');
    }

    public final void e() {
        if (this.d == 0) {
            throw new dq0("Invalid call to end()");
        }
        m(this.f ? '}' : ']');
        this.e = false;
        int i2 = this.d - 1;
        this.d = i2;
        this.f = this.c.get(i2);
    }

    public final void f() {
        StringBuilder sb = this.b;
        try {
            this.a.append((CharSequence) sb.toString());
            sb.setLength(0);
        } catch (IOException e) {
            throw new dq0(e);
        }
    }

    public final zd3 g(String str, Map map) {
        if (str == null) {
            h();
        } else {
            i(str);
        }
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (!(entry.getKey() instanceof String)) {
                StringBuilder sb = new StringBuilder("Invalid key type for map: ");
                sb.append(entry.getKey() == null ? "null" : entry.getKey().getClass());
                throw new dq0(sb.toString());
            }
            String str2 = (String) entry.getKey();
            if (value == null) {
                l(str2);
                o(g);
            } else if (value instanceof String) {
                q(str2, (String) value);
            } else if (value instanceof Number) {
                l(str2);
                n(((Number) value).toString());
            } else if (value instanceof Boolean) {
                r(str2, ((Boolean) value).booleanValue());
            } else if (value instanceof Collection) {
                a((Collection) value, str2);
            } else if (value instanceof Map) {
                g(str2, (Map) value);
            } else {
                if (!value.getClass().isArray()) {
                    throw new dq0("Unable to handle type: " + value.getClass());
                }
                int length = Array.getLength(value);
                b(str2);
                for (int i2 = 0; i2 < length; i2++) {
                    p(Array.get(value, i2));
                }
                e();
            }
        }
        e();
        return this;
    }

    public final void h() {
        k();
        int i2 = this.d;
        this.d = i2 + 1;
        this.c.set(i2, this.f);
        this.f = true;
        this.e = true;
        m('{');
    }

    public final void i(String str) {
        l(str);
        int i2 = this.d;
        this.d = i2 + 1;
        this.c.set(i2, this.f);
        this.f = true;
        this.e = true;
        m('{');
    }

    public final void j() {
        if (this.e) {
            this.e = false;
        } else {
            if (this.d == 0) {
                throw new dq0("Invalid call to emit a value in a finished JSON writer");
            }
            m(',');
        }
    }

    public final void k() {
        if (this.f) {
            throw new dq0("Invalid call to emit a keyless value while writing an object");
        }
        j();
    }

    public final void l(String str) {
        if (!this.f) {
            throw new dq0("Invalid call to emit a key value while not writing an object");
        }
        j();
        d(str);
        m(':');
    }

    public final void m(char c) {
        StringBuilder sb = this.b;
        sb.append(c);
        if (sb.length() > 10240) {
            f();
        }
    }

    public final void n(String str) {
        StringBuilder sb = this.b;
        sb.append(str);
        if (sb.length() > 10240) {
            f();
        }
    }

    public final void o(char[] cArr) {
        StringBuilder sb = this.b;
        sb.append(cArr);
        if (sb.length() > 10240) {
            f();
        }
    }

    public final zd3 p(Object obj) {
        if (obj == null) {
            k();
            o(g);
            return this;
        }
        if (obj instanceof String) {
            k();
            d((String) obj);
            return this;
        }
        if (obj instanceof Number) {
            k();
            n(((Number) obj).toString());
            return this;
        }
        if (obj instanceof Boolean) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            k();
            o(zBooleanValue ? h : i);
            return this;
        }
        if (obj instanceof Collection) {
            a((Collection) obj, null);
            return this;
        }
        if (obj instanceof Map) {
            g(null, (Map) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            throw new dq0("Unable to handle type: " + obj.getClass());
        }
        int length = Array.getLength(obj);
        k();
        int i2 = this.d;
        this.d = i2 + 1;
        this.c.set(i2, this.f);
        this.f = false;
        this.e = true;
        m('[');
        for (int i3 = 0; i3 < length; i3++) {
            p(Array.get(obj, i3));
        }
        e();
        return this;
    }

    public final void q(String str, String str2) {
        if (str2 == null) {
            l(str);
            o(g);
        } else {
            l(str);
            d(str2);
        }
    }

    public final void r(String str, boolean z) {
        l(str);
        o(z ? h : i);
    }
}
