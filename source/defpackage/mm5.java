package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.mozilla.javascript.ES6Iterator;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mm5 implements av4 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final u42 f;
    public static final u42 g;
    public static final dd3 h;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final nm5 d = new nm5(this);

    static {
        dw dwVar = new dw(1);
        HashMap map = new HashMap();
        map.put(hm5.class, dwVar);
        f = new u42("key", Collections.unmodifiableMap(new HashMap(map)));
        dw dwVar2 = new dw(2);
        HashMap map2 = new HashMap();
        map2.put(hm5.class, dwVar2);
        g = new u42(ES6Iterator.VALUE_PROPERTY, Collections.unmodifiableMap(new HashMap(map2)));
        h = new dd3((byte) 1);
    }

    public mm5(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2) {
        this.a = byteArrayOutputStream;
        this.b = map;
        this.c = map2;
    }

    public static int g(u42 u42Var) {
        hm5 hm5Var = (hm5) ((Annotation) u42Var.b.get(hm5.class));
        if (hm5Var != null) {
            return hm5Var.tag();
        }
        throw new cu1("Field has no @Protobuf config");
    }

    @Override // defpackage.av4
    public final av4 a(u42 u42Var, Object obj) {
        e(u42Var, obj, true);
        return this;
    }

    public final void b(u42 u42Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        hm5 hm5Var = (hm5) ((Annotation) u42Var.b.get(hm5.class));
        if (hm5Var == null) {
            throw new cu1("Field has no @Protobuf config");
        }
        int iOrdinal = hm5Var.intEncoding().ordinal();
        if (iOrdinal == 0) {
            h(hm5Var.tag() << 3);
            h(i);
        } else if (iOrdinal == 1) {
            h(hm5Var.tag() << 3);
            h((i << 1) ^ (i >> 31));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            h((hm5Var.tag() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    public final void c(u42 u42Var, long j, boolean z) throws IOException {
        if (z && j == 0) {
            return;
        }
        hm5 hm5Var = (hm5) ((Annotation) u42Var.b.get(hm5.class));
        if (hm5Var == null) {
            throw new cu1("Field has no @Protobuf config");
        }
        int iOrdinal = hm5Var.intEncoding().ordinal();
        if (iOrdinal == 0) {
            h(hm5Var.tag() << 3);
            i(j);
        } else if (iOrdinal == 1) {
            h(hm5Var.tag() << 3);
            i((j >> 63) ^ (j << 1));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            h((hm5Var.tag() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    @Override // defpackage.av4
    public final av4 d(u42 u42Var, long j) throws IOException {
        c(u42Var, j, true);
        return this;
    }

    public final void e(u42 u42Var, Object obj, boolean z) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z && charSequence.length() == 0) {
                return;
            }
            h((g(u42Var) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(e);
            h(bytes.length);
            this.a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                e(u42Var, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                f(h, u42Var, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (z && dDoubleValue == 0.0d) {
                return;
            }
            h((g(u42Var) << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(dDoubleValue).array());
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z && fFloatValue == 0.0f) {
                return;
            }
            h((g(u42Var) << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            c(u42Var, ((Number) obj).longValue(), z);
            return;
        }
        if (obj instanceof Boolean) {
            b(u42Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z && bArr.length == 0) {
                return;
            }
            h((g(u42Var) << 3) | 2);
            h(bArr.length);
            this.a.write(bArr);
            return;
        }
        zu4 zu4Var = (zu4) this.b.get(obj.getClass());
        if (zu4Var != null) {
            f(zu4Var, u42Var, obj, z);
            return;
        }
        xl7 xl7Var = (xl7) this.c.get(obj.getClass());
        if (xl7Var != null) {
            nm5 nm5Var = this.d;
            nm5Var.a = false;
            nm5Var.c = u42Var;
            nm5Var.b = z;
            xl7Var.a(obj, nm5Var);
            return;
        }
        if (obj instanceof ct3) {
            b(u42Var, ((ct3) obj).i, true);
        } else if (obj instanceof Enum) {
            b(u42Var, ((Enum) obj).ordinal(), true);
        } else {
            f(e58.J, u42Var, obj, z);
        }
    }

    public final void f(zu4 zu4Var, u42 u42Var, Object obj, boolean z) throws IOException {
        jm3 jm3Var = new jm3();
        jm3Var.i = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = jm3Var;
            try {
                zu4Var.a(obj, this);
                this.a = outputStream;
                long j = jm3Var.i;
                jm3Var.close();
                if (z && j == 0) {
                    return;
                }
                h((g(u42Var) << 3) | 2);
                i(j);
                zu4Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                jm3Var.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void h(int i) throws IOException {
        while (true) {
            long j = i & (-128);
            OutputStream outputStream = this.a;
            if (j == 0) {
                outputStream.write(i & Token.SWITCH);
                return;
            } else {
                outputStream.write((i & Token.SWITCH) | Token.CASE);
                i >>>= 7;
            }
        }
    }

    public final void i(long j) throws IOException {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(((int) j) & Token.SWITCH);
                return;
            } else {
                outputStream.write((((int) j) & Token.SWITCH) | Token.CASE);
                j >>>= 7;
            }
        }
    }
}
