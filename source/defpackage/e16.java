package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class e16 implements d16 {
    public final sf2 i;
    public final jm4 m;
    public jm4 n;

    public e16(Map map, sf2 sf2Var) {
        jm4 jm4Var;
        this.i = sf2Var;
        if (map == null || map.isEmpty()) {
            jm4Var = null;
        } else {
            jm4Var = new jm4(map.size());
            for (Map.Entry entry : map.entrySet()) {
                jm4Var.m(entry.getKey(), entry.getValue());
            }
        }
        this.m = jm4Var;
    }

    @Override // defpackage.d16
    public final c16 a(String str, qf2 qf2Var) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!kh7.C(str.charAt(i))) {
                jm4 jm4Var = this.n;
                if (jm4Var == null) {
                    long[] jArr = p26.a;
                    jm4Var = new jm4();
                    this.n = jm4Var;
                }
                Object objG = jm4Var.g(str);
                if (objG == null) {
                    objG = new ArrayList();
                    jm4Var.m(str, objG);
                }
                ((List) objG).add(qf2Var);
                return new q84((Object) jm4Var, (Object) str, (Object) qf2Var, (byte) 20);
            }
        }
        ed0.j("Registered key is empty or blank");
        return null;
    }

    @Override // defpackage.d16
    public final boolean c(Object obj) {
        return ((Boolean) this.i.invoke(obj)).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    @Override // defpackage.d16
    public final Map d() {
        char c;
        long j;
        long j2;
        long j3;
        long[] jArr;
        int i;
        long[] jArr2;
        int i2;
        jm4 jm4Var = this.m;
        if (jm4Var == null && this.n == null) {
            return qt1.i;
        }
        int i3 = 0;
        int i4 = jm4Var != null ? jm4Var.e : 0;
        jm4 jm4Var2 = this.n;
        HashMap map = new HashMap(i4 + (jm4Var2 != null ? jm4Var2.e : 0));
        char c2 = 7;
        long j4 = -9187201950435737472L;
        int i5 = 8;
        if (jm4Var != null) {
            Object[] objArr = jm4Var.b;
            Object[] objArr2 = jm4Var.c;
            long[] jArr3 = jm4Var.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i6 = 0;
                j2 = 128;
                while (true) {
                    long j5 = jArr3[i6];
                    j3 = 255;
                    if ((((~j5) << c2) & j5 & j4) != j4) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j5 & 255) < 128) {
                                int i9 = (i6 << 3) + i8;
                                map.put((String) objArr[i9], (List) objArr2[i9]);
                            }
                            j5 >>= 8;
                            i8++;
                            c2 = c2;
                            j4 = j4;
                        }
                        c = c2;
                        j = j4;
                        if (i7 != 8) {
                            break;
                        }
                    } else {
                        c = c2;
                        j = j4;
                    }
                    if (i6 == length) {
                        break;
                    }
                    i6++;
                    c2 = c;
                    j4 = j;
                }
            } else {
                c = 7;
                j = -9187201950435737472L;
                j2 = 128;
                j3 = 255;
            }
        } else {
            c = 7;
            j = -9187201950435737472L;
            j2 = 128;
            j3 = 255;
        }
        jm4 jm4Var3 = this.n;
        if (jm4Var3 != null) {
            Object[] objArr3 = jm4Var3.b;
            Object[] objArr4 = jm4Var3.c;
            long[] jArr4 = jm4Var3.a;
            int length2 = jArr4.length - 2;
            if (length2 >= 0) {
                int i10 = 0;
                while (true) {
                    long j6 = jArr4[i10];
                    if ((((~j6) << c) & j6 & j) != j) {
                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                        int i12 = i3;
                        while (i12 < i11) {
                            if ((j6 & j3) < j2) {
                                int i13 = (i10 << 3) + i12;
                                Object obj = objArr3[i13];
                                List list = (List) objArr4[i13];
                                String str = (String) obj;
                                i2 = i5;
                                if (list.size() == 1) {
                                    Object objB = ((qf2) list.get(i3)).b();
                                    if (objB != null) {
                                        if (!c(objB)) {
                                            hs6.f(bc1.s(objB));
                                            return null;
                                        }
                                        map.put(str, o90.g(objB));
                                    }
                                    jArr2 = jArr4;
                                } else {
                                    int size = list.size();
                                    ArrayList arrayList = new ArrayList(size);
                                    while (i3 < size) {
                                        long[] jArr5 = jArr4;
                                        Object objB2 = ((qf2) list.get(i3)).b();
                                        if (objB2 != null && !c(objB2)) {
                                            hs6.f(bc1.s(objB2));
                                            return null;
                                        }
                                        arrayList.add(objB2);
                                        i3++;
                                        jArr4 = jArr5;
                                    }
                                    jArr2 = jArr4;
                                    map.put(str, arrayList);
                                }
                            } else {
                                jArr2 = jArr4;
                                i2 = i5;
                            }
                            j6 >>= i2;
                            i12++;
                            i5 = i2;
                            jArr4 = jArr2;
                            i3 = 0;
                        }
                        jArr = jArr4;
                        i = i5;
                        if (i11 != i) {
                            break;
                        }
                    } else {
                        jArr = jArr4;
                        i = i5;
                    }
                    if (i10 == length2) {
                        break;
                    }
                    i10++;
                    i5 = i;
                    jArr4 = jArr;
                    i3 = 0;
                }
            }
        }
        return map;
    }

    @Override // defpackage.d16
    public final Object e(String str) {
        jm4 jm4Var = this.m;
        List list = jm4Var != null ? (List) jm4Var.k(str) : null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1 && jm4Var != null) {
            List listSubList = list.subList(1, list.size());
            int iF = jm4Var.f(str);
            if (iF < 0) {
                iF = ~iF;
            }
            Object[] objArr = jm4Var.c;
            Object obj = objArr[iF];
            jm4Var.b[iF] = str;
            objArr[iF] = listSubList;
        }
        return list.get(0);
    }
}
