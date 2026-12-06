package defpackage;

import java.util.Arrays;
import org.mozilla.classfile.ClassFileWriter;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hl0 {
    public final byte[] a;

    public hl0(ClassFileWriter classFileWriter, jl0 jl0Var, Object... objArr) {
        int iD;
        byte[] bArr = new byte[(objArr.length * 2) + 4];
        this.a = bArr;
        ClassFileWriter.putInt16(classFileWriter.itsConstantPool.g(jl0Var), bArr, 0);
        ClassFileWriter.putInt16(objArr.length, bArr, 2);
        for (int i = 0; i < objArr.length; i++) {
            wv0 wv0Var = classFileWriter.itsConstantPool;
            Object obj = objArr[i];
            wv0Var.getClass();
            if ((obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short)) {
                iD = wv0Var.d(((Number) obj).intValue());
            } else if (obj instanceof Character) {
                iD = wv0Var.d(((Character) obj).charValue());
            } else if (obj instanceof Boolean) {
                iD = wv0Var.d(((Boolean) obj).booleanValue() ? 1 : 0);
            } else if (obj instanceof Float) {
                iD = wv0Var.c(((Float) obj).floatValue());
            } else if (obj instanceof Long) {
                iD = wv0Var.e(((Long) obj).longValue());
            } else if (obj instanceof Double) {
                iD = wv0Var.b(((Double) obj).doubleValue());
            } else if (obj instanceof String) {
                iD = wv0Var.f((String) obj);
            } else {
                if (!(obj instanceof jl0)) {
                    ed0.j("value ".concat(String.valueOf(obj)));
                    throw null;
                }
                iD = wv0Var.g((jl0) obj);
            }
            ClassFileWriter.putInt16(iD, this.a, (i * 2) + 4);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hl0) {
            return Arrays.equals(this.a, ((hl0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return ~Arrays.hashCode(this.a);
    }
}
