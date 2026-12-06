package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pn3 {
    private static final hn3 Companion = new hn3();
    public final Context a;
    public final wf5 b;
    public final uz0 c;
    public final cn4 d;
    public final iu6 e;
    public final rp5 f;
    public volatile boolean g;

    public pn3(Context context, wf5 wf5Var, uz0 uz0Var) {
        wf5Var.getClass();
        uz0Var.getClass();
        this.a = context;
        this.b = wf5Var;
        this.c = uz0Var;
        this.d = new cn4();
        iu6 iu6VarF = ua3.f(wt1.i);
        this.e = iu6VarF;
        this.f = vf1.l(iu6VarF);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(dy0 dy0Var) throws Throwable {
        in3 in3Var;
        SharedPreferences sharedPreferences;
        long j;
        if (dy0Var instanceof in3) {
            in3Var = (in3) dy0Var;
            int i = in3Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                in3Var.p = i - Integer.MIN_VALUE;
            } else {
                in3Var = new in3(this, dy0Var);
            }
        } else {
            in3Var = new in3(this, dy0Var);
        }
        Object obj = in3Var.n;
        int i2 = in3Var.p;
        Unit unit = Unit.a;
        try {
            if (i2 == 0) {
                mt.R(obj);
                Context context = this.a;
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("liked_songs_bootstrap", 0);
                long longVersionCode = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).getLongVersionCode();
                if (sharedPreferences2.getLong("bootstrapped_version_code", Long.MIN_VALUE) != longVersionCode) {
                    wf5 wf5Var = this.b;
                    in3Var.i = sharedPreferences2;
                    in3Var.m = longVersionCode;
                    in3Var.p = 1;
                    Object objF = wf5Var.f(in3Var);
                    vz0 vz0Var = vz0.i;
                    if (objF == vz0Var) {
                        return vz0Var;
                    }
                    sharedPreferences = sharedPreferences2;
                    j = longVersionCode;
                }
                return unit;
            }
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = in3Var.m;
            sharedPreferences = in3Var.i;
            mt.R(obj);
            sharedPreferences.edit().putLong("bootstrapped_version_code", j).apply();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return unit;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:? A[LOOP:0: B:85:0x0164->B:113:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ac A[Catch: all -> 0x0042, Exception -> 0x0071, CancellationException -> 0x0074, TryCatch #3 {CancellationException -> 0x0074, blocks: (B:34:0x006d, B:48:0x009b, B:49:0x00a6, B:51:0x00ac, B:53:0x00bd, B:45:0x008f), top: B:104:0x002d, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c9 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:17:0x003d, B:94:0x0194, B:98:0x01a6, B:34:0x006d, B:48:0x009b, B:49:0x00a6, B:51:0x00ac, B:53:0x00bd, B:55:0x00c1, B:58:0x00c9, B:60:0x00d3, B:69:0x00fe, B:70:0x0109, B:72:0x010f, B:74:0x011e, B:76:0x0124, B:77:0x012f, B:79:0x0135, B:80:0x0141, B:63:0x00de, B:64:0x00e7, B:67:0x00f8, B:95:0x0199, B:96:0x019e, B:97:0x019f, B:101:0x01af, B:45:0x008f), top: B:104:0x002d, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00d3 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:17:0x003d, B:94:0x0194, B:98:0x01a6, B:34:0x006d, B:48:0x009b, B:49:0x00a6, B:51:0x00ac, B:53:0x00bd, B:55:0x00c1, B:58:0x00c9, B:60:0x00d3, B:69:0x00fe, B:70:0x0109, B:72:0x010f, B:74:0x011e, B:76:0x0124, B:77:0x012f, B:79:0x0135, B:80:0x0141, B:63:0x00de, B:64:0x00e7, B:67:0x00f8, B:95:0x0199, B:96:0x019e, B:97:0x019f, B:101:0x01af, B:45:0x008f), top: B:104:0x002d, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00de A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:17:0x003d, B:94:0x0194, B:98:0x01a6, B:34:0x006d, B:48:0x009b, B:49:0x00a6, B:51:0x00ac, B:53:0x00bd, B:55:0x00c1, B:58:0x00c9, B:60:0x00d3, B:69:0x00fe, B:70:0x0109, B:72:0x010f, B:74:0x011e, B:76:0x0124, B:77:0x012f, B:79:0x0135, B:80:0x0141, B:63:0x00de, B:64:0x00e7, B:67:0x00f8, B:95:0x0199, B:96:0x019e, B:97:0x019f, B:101:0x01af, B:45:0x008f), top: B:104:0x002d, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:72:0x010f A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:17:0x003d, B:94:0x0194, B:98:0x01a6, B:34:0x006d, B:48:0x009b, B:49:0x00a6, B:51:0x00ac, B:53:0x00bd, B:55:0x00c1, B:58:0x00c9, B:60:0x00d3, B:69:0x00fe, B:70:0x0109, B:72:0x010f, B:74:0x011e, B:76:0x0124, B:77:0x012f, B:79:0x0135, B:80:0x0141, B:63:0x00de, B:64:0x00e7, B:67:0x00f8, B:95:0x0199, B:96:0x019e, B:97:0x019f, B:101:0x01af, B:45:0x008f), top: B:104:0x002d, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x011e A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:17:0x003d, B:94:0x0194, B:98:0x01a6, B:34:0x006d, B:48:0x009b, B:49:0x00a6, B:51:0x00ac, B:53:0x00bd, B:55:0x00c1, B:58:0x00c9, B:60:0x00d3, B:69:0x00fe, B:70:0x0109, B:72:0x010f, B:74:0x011e, B:76:0x0124, B:77:0x012f, B:79:0x0135, B:80:0x0141, B:63:0x00de, B:64:0x00e7, B:67:0x00f8, B:95:0x0199, B:96:0x019e, B:97:0x019f, B:101:0x01af, B:45:0x008f), top: B:104:0x002d, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0135 A[Catch: all -> 0x0042, LOOP:3: B:77:0x012f->B:79:0x0135, LOOP_END, TryCatch #0 {all -> 0x0042, blocks: (B:17:0x003d, B:94:0x0194, B:98:0x01a6, B:34:0x006d, B:48:0x009b, B:49:0x00a6, B:51:0x00ac, B:53:0x00bd, B:55:0x00c1, B:58:0x00c9, B:60:0x00d3, B:69:0x00fe, B:70:0x0109, B:72:0x010f, B:74:0x011e, B:76:0x0124, B:77:0x012f, B:79:0x0135, B:80:0x0141, B:63:0x00de, B:64:0x00e7, B:67:0x00f8, B:95:0x0199, B:96:0x019e, B:97:0x019f, B:101:0x01af, B:45:0x008f), top: B:104:0x002d, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x015e  */
    /* JADX WARN: Code duplicated, block: B:87:0x016a A[Catch: all -> 0x0067, TryCatch #1 {all -> 0x0067, blocks: (B:85:0x0164, B:87:0x016a, B:90:0x0182, B:29:0x0062, B:84:0x0160), top: B:105:0x0062 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:93:0x0192  */
    /* JADX WARN: Code duplicated, block: B:95:0x0199 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:17:0x003d, B:94:0x0194, B:98:0x01a6, B:34:0x006d, B:48:0x009b, B:49:0x00a6, B:51:0x00ac, B:53:0x00bd, B:55:0x00c1, B:58:0x00c9, B:60:0x00d3, B:69:0x00fe, B:70:0x0109, B:72:0x010f, B:74:0x011e, B:76:0x0124, B:77:0x012f, B:79:0x0135, B:80:0x0141, B:63:0x00de, B:64:0x00e7, B:67:0x00f8, B:95:0x0199, B:96:0x019e, B:97:0x019f, B:101:0x01af, B:45:0x008f), top: B:104:0x002d, inners: #3, #4 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [pn3] */
    /* JADX WARN: Type inference failed for: r2v11, types: [an4] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [an4] */
    /* JADX WARN: Type inference failed for: r2v7, types: [an4] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [an4] */
    /* JADX WARN: Type inference failed for: r3v16, types: [an4] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    public final Object b(dy0 dy0Var) throws Throwable {
        jn3 jn3Var;
        ?? r2;
        an4 an4Var;
        ArrayList arrayList;
        Iterator it;
        Object next;
        int size;
        Object next2;
        int size2;
        j16 j16Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Iterator it2;
        List listA;
        wf5 wf5Var;
        long j;
        List list;
        ?? r3;
        List list2;
        Iterator it3;
        ?? r4;
        List list3;
        ?? r5;
        long j2;
        if (dy0Var instanceof jn3) {
            jn3Var = (jn3) dy0Var;
            int i = jn3Var.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                jn3Var.q = i - Integer.MIN_VALUE;
            } else {
                jn3Var = new jn3(this, dy0Var);
            }
        } else {
            jn3Var = new jn3(this, dy0Var);
        }
        jn3 jn3Var2 = jn3Var;
        Object objJ = jn3Var2.o;
        ?? r6 = jn3Var2.q;
        int size3 = 0;
        wf5 wf5Var2 = this.b;
        vz0 vz0Var = vz0.i;
        try {
            try {
                try {
                    if (r6 == 0) {
                        mt.R(objJ);
                        cn4 cn4Var = this.d;
                        jn3Var2.i = cn4Var;
                        jn3Var2.q = 1;
                        if (cn4Var.c(jn3Var2) != vz0Var) {
                            an4Var = cn4Var;
                        }
                        return vz0Var;
                    }
                    if (r6 != 1) {
                        if (r6 == 2) {
                            an4 an4Var2 = jn3Var2.i;
                            mt.R(objJ);
                            r6 = an4Var2;
                            arrayList = new ArrayList();
                            for (Object obj : (Iterable) objJ) {
                                if (ua3.m(((j16) obj).d, "liked")) {
                                    arrayList.add(obj);
                                }
                            }
                            if (arrayList.size() > 1) {
                                it = arrayList.iterator();
                                if (it.hasNext()) {
                                    throw new NoSuchElementException();
                                }
                                next = it.next();
                                if (!it.hasNext()) {
                                    size = ((j16) next).e.size();
                                    do {
                                        next2 = it.next();
                                        size2 = ((j16) next2).e.size();
                                        if (size < size2) {
                                            next = next2;
                                            size = size2;
                                        }
                                    } while (it.hasNext());
                                }
                                j16Var = (j16) next;
                                arrayList2 = new ArrayList();
                                for (Object obj2 : arrayList) {
                                    if (((j16) obj2).a != j16Var.a) {
                                        arrayList2.add(obj2);
                                    }
                                }
                                List list4 = j16Var.e;
                                arrayList3 = new ArrayList();
                                it2 = arrayList2.iterator();
                                while (it2.hasNext()) {
                                    tn0.W(((j16) it2.next()).e, arrayList3);
                                }
                                listA = qk2.a(on0.B0(arrayList3, list4));
                                wf5Var = this.b;
                                j = j16Var.a;
                                list = j16Var.e;
                                jn3Var2.i = r6;
                                jn3Var2.m = arrayList2;
                                jn3Var2.q = 3;
                                if (wf5Var.t(j, listA, list, jn3Var2) != vz0Var) {
                                    r3 = r6;
                                    list2 = arrayList2;
                                    it3 = list2.iterator();
                                    r4 = r3;
                                    while (it3.hasNext()) {
                                        j2 = ((j16) it3.next()).a;
                                        jn3Var2.i = r4;
                                        jn3Var2.m = list2;
                                        jn3Var2.n = it3;
                                        jn3Var2.q = 4;
                                        if (wf5Var2.e(j2, jn3Var2) == vz0Var) {
                                        }
                                    }
                                    jn3Var2.i = r4;
                                    jn3Var2.m = list2;
                                    jn3Var2.n = null;
                                    jn3Var2.q = 5;
                                    if (f(jn3Var2) != vz0Var) {
                                        list3 = list2;
                                        r5 = r4;
                                        size3 = list3.size();
                                        r2 = r5;
                                    }
                                }
                                return vz0Var;
                            }
                            r2 = r6;
                            Integer num = new Integer(size3);
                            r2.e(null);
                            return num;
                        }
                        if (r6 == 3) {
                            list2 = jn3Var2.m;
                            r4 = jn3Var2.i;
                            try {
                                mt.R(objJ);
                                r3 = r4;
                                it3 = list2.iterator();
                                r4 = r3;
                                while (it3.hasNext()) {
                                    j2 = ((j16) it3.next()).a;
                                    jn3Var2.i = r4;
                                    jn3Var2.m = list2;
                                    jn3Var2.n = it3;
                                    jn3Var2.q = 4;
                                    if (wf5Var2.e(j2, jn3Var2) == vz0Var) {
                                        return vz0Var;
                                    }
                                }
                                jn3Var2.i = r4;
                                jn3Var2.m = list2;
                                jn3Var2.n = null;
                                jn3Var2.q = 5;
                                if (f(jn3Var2) != vz0Var) {
                                    list3 = list2;
                                    r5 = r4;
                                    size3 = list3.size();
                                    r2 = r5;
                                    Integer num2 = new Integer(size3);
                                    r2.e(null);
                                    return num2;
                                }
                                return vz0Var;
                            } catch (Throwable th) {
                                th = th;
                                r6 = r4;
                                r6.e(null);
                                throw th;
                            }
                        }
                        if (r6 == 4) {
                            Iterator it4 = jn3Var2.n;
                            List list5 = jn3Var2.m;
                            an4 an4Var3 = jn3Var2.i;
                            try {
                                mt.R(objJ);
                                it3 = it4;
                                list2 = list5;
                                r4 = an4Var3;
                                while (it3.hasNext()) {
                                    j2 = ((j16) it3.next()).a;
                                    jn3Var2.i = r4;
                                    jn3Var2.m = list2;
                                    jn3Var2.n = it3;
                                    jn3Var2.q = 4;
                                    if (wf5Var2.e(j2, jn3Var2) == vz0Var) {
                                        return vz0Var;
                                    }
                                }
                                jn3Var2.i = r4;
                                jn3Var2.m = list2;
                                jn3Var2.n = null;
                                jn3Var2.q = 5;
                                if (f(jn3Var2) != vz0Var) {
                                    list3 = list2;
                                    r5 = r4;
                                }
                                return vz0Var;
                            } catch (Throwable th2) {
                                th = th2;
                                r6 = an4Var3;
                                r6.e(null);
                                throw th;
                            }
                        }
                        if (r6 != 5) {
                            ed0.l("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        list3 = jn3Var2.m;
                        an4 an4Var4 = jn3Var2.i;
                        mt.R(objJ);
                        r5 = an4Var4;
                        size3 = list3.size();
                        r2 = r5;
                        Integer num3 = new Integer(size3);
                        r2.e(null);
                        return num3;
                    }
                    an4 an4Var5 = jn3Var2.i;
                    mt.R(objJ);
                    an4Var = an4Var5;
                    jn3Var2.i = an4Var;
                    jn3Var2.q = 2;
                    objJ = wf5Var2.j(jn3Var2);
                    r6 = an4Var;
                    if (objJ != vz0Var) {
                        arrayList = new ArrayList();
                        while (r1.hasNext()) {
                            if (ua3.m(((j16) obj).d, "liked")) {
                                arrayList.add(obj);
                            }
                        }
                        if (arrayList.size() > 1) {
                            r2 = r6;
                        } else {
                            it = arrayList.iterator();
                            if (it.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            next = it.next();
                            if (!it.hasNext()) {
                                size = ((j16) next).e.size();
                                do {
                                    next2 = it.next();
                                    size2 = ((j16) next2).e.size();
                                    if (size < size2) {
                                        next = next2;
                                        size = size2;
                                    }
                                } while (it.hasNext());
                            }
                            j16Var = (j16) next;
                            arrayList2 = new ArrayList();
                            while (r5.hasNext()) {
                                if (((j16) obj2).a != j16Var.a) {
                                    arrayList2.add(obj2);
                                }
                            }
                            List list6 = j16Var.e;
                            arrayList3 = new ArrayList();
                            it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                tn0.W(((j16) it2.next()).e, arrayList3);
                            }
                            listA = qk2.a(on0.B0(arrayList3, list6));
                            wf5Var = this.b;
                            j = j16Var.a;
                            list = j16Var.e;
                            jn3Var2.i = r6;
                            jn3Var2.m = arrayList2;
                            jn3Var2.q = 3;
                            if (wf5Var.t(j, listA, list, jn3Var2) != vz0Var) {
                                r3 = r6;
                                list2 = arrayList2;
                                it3 = list2.iterator();
                                r4 = r3;
                                while (it3.hasNext()) {
                                    j2 = ((j16) it3.next()).a;
                                    jn3Var2.i = r4;
                                    jn3Var2.m = list2;
                                    jn3Var2.n = it3;
                                    jn3Var2.q = 4;
                                    if (wf5Var2.e(j2, jn3Var2) == vz0Var) {
                                    }
                                }
                                jn3Var2.i = r4;
                                jn3Var2.m = list2;
                                jn3Var2.n = null;
                                jn3Var2.q = 5;
                                if (f(jn3Var2) != vz0Var) {
                                    list3 = list2;
                                    r5 = r4;
                                    size3 = list3.size();
                                    r2 = r5;
                                }
                            }
                        }
                        Integer num4 = new Integer(size3);
                        r2.e(null);
                        return num4;
                    }
                    return vz0Var;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (CancellationException e) {
                throw e;
            }
        } catch (Exception e2) {
            Log.w("LikedSongsManager", "Duplicate liked-row heal skipped", e2);
            r2 = r6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x008c A[Catch: all -> 0x00e3, TRY_LEAVE, TryCatch #0 {all -> 0x00e3, blocks: (B:40:0x0086, B:43:0x008c), top: B:75:0x0086 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x009f  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cc A[Catch: all -> 0x003a, TryCatch #4 {all -> 0x003a, blocks: (B:16:0x0034, B:66:0x00da, B:57:0x00c3, B:60:0x00c8, B:62:0x00cc, B:56:0x00bd), top: B:83:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [pn3] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v15, types: [an4] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2, types: [an4] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public final Object c(dy0 dy0Var) throws Throwable {
        kn3 kn3Var;
        Throwable th;
        ?? r1;
        an4 an4Var;
        an4 an4Var2;
        j16 j16Var;
        List listA;
        int size;
        Throwable th2;
        an4 an4Var3;
        an4 an4Var4;
        int i;
        Object dx5Var;
        an4 an4Var5;
        if (dy0Var instanceof kn3) {
            kn3Var = (kn3) dy0Var;
            int i2 = kn3Var.p;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kn3Var.p = i2 - Integer.MIN_VALUE;
            } else {
                kn3Var = new kn3(this, dy0Var);
            }
        } else {
            kn3Var = new kn3(this, dy0Var);
        }
        kn3 kn3Var2 = kn3Var;
        Object objT = kn3Var2.n;
        int i3 = kn3Var2.p;
        ?? r2 = 3;
        int i4 = 0;
        vz0 vz0Var = vz0.i;
        try {
            try {
                if (i3 == 0) {
                    mt.R(objT);
                    an4Var = this.d;
                    kn3Var2.i = an4Var;
                    kn3Var2.p = 1;
                    if (an4Var.c(kn3Var2) != vz0Var) {
                    }
                    return vz0Var;
                }
                if (i3 != 1) {
                    if (i3 == 2) {
                        an4 an4Var6 = kn3Var2.i;
                        try {
                            mt.R(objT);
                            an4Var2 = an4Var6;
                            try {
                                j16Var = (j16) objT;
                                if (j16Var != null) {
                                    List list = j16Var.e;
                                    listA = qk2.a(list);
                                    size = list.size() - listA.size();
                                    if (size <= 0) {
                                        try {
                                            wf5 wf5Var = this.b;
                                            long j = j16Var.a;
                                            List list2 = j16Var.e;
                                            kn3Var2.i = an4Var2;
                                            kn3Var2.m = size;
                                            kn3Var2.p = 3;
                                            objT = wf5Var.t(j, listA, list2, kn3Var2);
                                            if (objT != vz0Var) {
                                                an4Var4 = an4Var2;
                                                i = size;
                                                dx5Var = (j16) objT;
                                                size = i;
                                                an4Var5 = an4Var4;
                                                if (dx5Var instanceof dx5) {
                                                    dx5Var = null;
                                                }
                                                r2 = an4Var5;
                                                if (((j16) dx5Var) != null) {
                                                    kn3Var2.i = an4Var5;
                                                    kn3Var2.m = size;
                                                    kn3Var2.p = 4;
                                                    if (f(kn3Var2) != vz0Var) {
                                                        i4 = size;
                                                        r2 = an4Var5;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            th2 = th3;
                                            an4Var3 = an4Var2;
                                            dx5Var = new dx5(th2);
                                            an4Var5 = an4Var3;
                                        }
                                        return vz0Var;
                                    }
                                }
                                r2 = an4Var2;
                            } catch (Throwable th4) {
                                th = th4;
                                r1 = an4Var2;
                                r1.e(null);
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            r1 = an4Var6;
                            r1.e(null);
                            throw th;
                        }
                    } else if (i3 == 3) {
                        i = kn3Var2.m;
                        an4Var4 = kn3Var2.i;
                        try {
                            mt.R(objT);
                            dx5Var = (j16) objT;
                            size = i;
                            an4Var5 = an4Var4;
                        } catch (Throwable th6) {
                            th2 = th6;
                            size = i;
                            an4Var3 = an4Var4;
                            dx5Var = new dx5(th2);
                            an4Var5 = an4Var3;
                        }
                        if (dx5Var instanceof dx5) {
                            dx5Var = null;
                        }
                        r2 = an4Var5;
                        if (((j16) dx5Var) != null) {
                            kn3Var2.i = an4Var5;
                            kn3Var2.m = size;
                            kn3Var2.p = 4;
                            if (f(kn3Var2) != vz0Var) {
                                i4 = size;
                                r2 = an4Var5;
                            }
                            return vz0Var;
                        }
                    } else {
                        if (i3 != 4) {
                            ed0.l("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        int i5 = kn3Var2.m;
                        an4 an4Var7 = kn3Var2.i;
                        mt.R(objT);
                        i4 = i5;
                        r2 = an4Var7;
                    }
                    Integer num = new Integer(i4);
                    r2.e(null);
                    return num;
                }
                an4 an4Var8 = kn3Var2.i;
                mt.R(objT);
                an4Var = an4Var8;
                wf5 wf5Var2 = this.b;
                kn3Var2.i = an4Var;
                kn3Var2.p = 2;
                Object objL = wf5Var2.l(kn3Var2);
                if (objL != vz0Var) {
                    an4Var2 = an4Var;
                    objT = objL;
                    j16Var = (j16) objT;
                    if (j16Var != null) {
                        List list3 = j16Var.e;
                        listA = qk2.a(list3);
                        size = list3.size() - listA.size();
                        if (size <= 0) {
                            wf5 wf5Var3 = this.b;
                            long j2 = j16Var.a;
                            List list4 = j16Var.e;
                            kn3Var2.i = an4Var2;
                            kn3Var2.m = size;
                            kn3Var2.p = 3;
                            objT = wf5Var3.t(j2, listA, list4, kn3Var2);
                            if (objT != vz0Var) {
                                an4Var4 = an4Var2;
                                i = size;
                                dx5Var = (j16) objT;
                                size = i;
                                an4Var5 = an4Var4;
                                if (dx5Var instanceof dx5) {
                                    dx5Var = null;
                                }
                                r2 = an4Var5;
                                if (((j16) dx5Var) != null) {
                                    kn3Var2.i = an4Var5;
                                    kn3Var2.m = size;
                                    kn3Var2.p = 4;
                                    if (f(kn3Var2) != vz0Var) {
                                        i4 = size;
                                        r2 = an4Var5;
                                    }
                                }
                            }
                        }
                        Integer num2 = new Integer(i4);
                        r2.e(null);
                        return num2;
                    }
                    r2 = an4Var2;
                    Integer num3 = new Integer(i4);
                    r2.e(null);
                    return num3;
                }
                return vz0Var;
            } catch (Throwable th7) {
                th = th7;
                r1 = an4Var;
                r1.e(null);
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            r1 = r2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00a7 A[Catch: all -> 0x004c, TryCatch #1 {all -> 0x004c, blocks: (B:24:0x0047, B:63:0x00e4, B:29:0x0057, B:59:0x00c4, B:60:0x00c6, B:32:0x0060, B:42:0x008e, B:44:0x0092, B:46:0x0096, B:49:0x009d, B:50:0x00a1, B:52:0x00a7, B:56:0x00b7, B:39:0x0081), top: B:73:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b7 A[Catch: all -> 0x004c, TryCatch #1 {all -> 0x004c, blocks: (B:24:0x0047, B:63:0x00e4, B:29:0x0057, B:59:0x00c4, B:60:0x00c6, B:32:0x0060, B:42:0x008e, B:44:0x0092, B:46:0x0096, B:49:0x009d, B:50:0x00a1, B:52:0x00a7, B:56:0x00b7, B:39:0x0081), top: B:73:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c4 A[Catch: all -> 0x004c, PHI: r0 r12 r13
      0x00c4: PHI (r0v10 ??) = (r0v17 ??), (r0v18 ??) binds: [B:57:0x00c1, B:29:0x0057] A[DONT_GENERATE, DONT_INLINE]
      0x00c4: PHI (r12v8 ??) = (r12v19 ??), (r12v20 ??) binds: [B:57:0x00c1, B:29:0x0057] A[DONT_GENERATE, DONT_INLINE]
      0x00c4: PHI (r13v12 java.lang.Object) = (r13v6 java.lang.Object), (r13v1 java.lang.Object) binds: [B:57:0x00c1, B:29:0x0057] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x004c, blocks: (B:24:0x0047, B:63:0x00e4, B:29:0x0057, B:59:0x00c4, B:60:0x00c6, B:32:0x0060, B:42:0x008e, B:44:0x0092, B:46:0x0096, B:49:0x009d, B:50:0x00a1, B:52:0x00a7, B:56:0x00b7, B:39:0x0081), top: B:73:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00c6 A[Catch: all -> 0x004c, PHI: r0 r12 r13
      0x00c6: PHI (r0v9 ??) = (r0v8 ??), (r0v10 ??) binds: [B:55:0x00b5, B:59:0x00c4] A[DONT_GENERATE, DONT_INLINE]
      0x00c6: PHI (r12v7 ??) = (r12v6 ??), (r12v8 ??) binds: [B:55:0x00b5, B:59:0x00c4] A[DONT_GENERATE, DONT_INLINE]
      0x00c6: PHI (r13v7 j16) = (r13v5 j16), (r13v13 j16) binds: [B:55:0x00b5, B:59:0x00c4] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x004c, blocks: (B:24:0x0047, B:63:0x00e4, B:29:0x0057, B:59:0x00c4, B:60:0x00c6, B:32:0x0060, B:42:0x008e, B:44:0x0092, B:46:0x0096, B:49:0x009d, B:50:0x00a1, B:52:0x00a7, B:56:0x00b7, B:39:0x0081), top: B:73:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e4 A[Catch: all -> 0x004c, PHI: r12
      0x00e4: PHI (r12v10 ??) = (r12v17 ??), (r12v18 ??) binds: [B:61:0x00e1, B:24:0x0047] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {all -> 0x004c, blocks: (B:24:0x0047, B:63:0x00e4, B:29:0x0057, B:59:0x00c4, B:60:0x00c6, B:32:0x0060, B:42:0x008e, B:44:0x0092, B:46:0x0096, B:49:0x009d, B:50:0x00a1, B:52:0x00a7, B:56:0x00b7, B:39:0x0081), top: B:73:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:? A[LOOP:0: B:50:0x00a1->B:77:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ee, code lost:
    
        if (f(r6) == r9) goto L65;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [nk2] */
    /* JADX WARN: Type inference failed for: r0v8, types: [nk2] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r11v0, types: [pn3] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [an4] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [an4] */
    /* JADX WARN: Type inference failed for: r11v9, types: [an4] */
    /* JADX WARN: Type inference failed for: r12v0, types: [nk2] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10, types: [an4] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v6, types: [an4] */
    /* JADX WARN: Type inference failed for: r12v7, types: [an4] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.nk2 r12, defpackage.dy0 r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pn3.d(nk2, dy0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a4 A[Catch: all -> 0x003f, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x003f, blocks: (B:18:0x003a, B:68:0x014b, B:23:0x0047, B:56:0x0103, B:59:0x0113, B:44:0x00a4, B:60:0x0117, B:38:0x0095), top: B:76:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00da A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x0030, B:71:0x0159, B:64:0x012a, B:48:0x00c0, B:51:0x00da), top: B:76:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:56:0x0103 A[Catch: all -> 0x003f, TRY_ENTER, TryCatch #2 {all -> 0x003f, blocks: (B:18:0x003a, B:68:0x014b, B:23:0x0047, B:56:0x0103, B:59:0x0113, B:44:0x00a4, B:60:0x0117, B:38:0x0095), top: B:76:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0112  */
    /* JADX WARN: Code duplicated, block: B:59:0x0113 A[Catch: all -> 0x003f, TryCatch #2 {all -> 0x003f, blocks: (B:18:0x003a, B:68:0x014b, B:23:0x0047, B:56:0x0103, B:59:0x0113, B:44:0x00a4, B:60:0x0117, B:38:0x0095), top: B:76:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0061: MOVE (r2 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]) (LINE:98), block:B:29:0x0061 */
    /* JADX WARN: Type inference failed for: r10v4, types: [wf5] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [dy0, mn3] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [dy0, mn3] */
    /* JADX WARN: Type inference failed for: r17v0, types: [pn3] */
    /* JADX WARN: Type inference failed for: r2v10, types: [dy0, mn3] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [cy0, mn3] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [an4] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [cy0, mn3] */
    /* JADX WARN: Type inference failed for: r2v18, types: [an4] */
    /* JADX WARN: Type inference failed for: r2v2, types: [cy0, mn3] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [an4] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [an4] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1, types: [an4, cn4] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16, types: [an4] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [an4] */
    /* JADX WARN: Type inference failed for: r3v9, types: [an4] */
    /* JADX WARN: Type inference failed for: r8v16, types: [wf5] */
    /* JADX WARN: Type inference failed for: r9v6, types: [wf5] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x00fb -> B:55:0x0101). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(java.util.List r18, defpackage.dy0 r19) {
        /*
            Method dump skipped, instruction units count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pn3.e(java.util.List, dy0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object f(cy0 cy0Var) {
        nn3 nn3Var;
        Collection linkedHashSet;
        List list;
        if (cy0Var instanceof nn3) {
            nn3Var = (nn3) cy0Var;
            int i = nn3Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                nn3Var.n = i - Integer.MIN_VALUE;
            } else {
                nn3Var = new nn3(this, cy0Var);
            }
        } else {
            nn3Var = new nn3(this, cy0Var);
        }
        Object objL = nn3Var.i;
        int i2 = nn3Var.n;
        Unit unit = Unit.a;
        try {
            if (i2 == 0) {
                mt.R(objL);
                wf5 wf5Var = this.b;
                nn3Var.n = 1;
                objL = wf5Var.l(nn3Var);
                vz0 vz0Var = vz0.i;
                if (objL == vz0Var) {
                    return vz0Var;
                }
            } else {
                if (i2 != 1) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mt.R(objL);
            }
            j16 j16Var = (j16) objL;
            if (j16Var == null || (list = j16Var.e) == null) {
                linkedHashSet = null;
            } else {
                linkedHashSet = new LinkedHashSet();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(((nk2) it.next()).b());
                }
            }
            if (linkedHashSet == null) {
                linkedHashSet = wt1.i;
            }
            this.e.j(null, linkedHashSet);
            return unit;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Log.w("LikedSongsManager", "Liked Songs refresh failed", e2);
            return unit;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a3 A[Catch: all -> 0x0070, PHI: r0 r14 r15
      0x00a3: PHI (r0v11 nk2) = (r0v9 nk2), (r0v12 nk2) binds: [B:43:0x009f, B:33:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x00a3: PHI (r14v8 an4) = (r14v6 an4), (r14v9 an4) binds: [B:43:0x009f, B:33:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x00a3: PHI (r15v5 java.lang.Object) = (r15v4 java.lang.Object), (r15v1 java.lang.Object) binds: [B:43:0x009f, B:33:0x006c] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0070, blocks: (B:81:0x014c, B:77:0x012b, B:78:0x012d, B:69:0x0107, B:33:0x006c, B:45:0x00a3, B:47:0x00a7, B:49:0x00ab, B:52:0x00b2, B:53:0x00b6, B:55:0x00bc, B:60:0x00cd, B:61:0x00df, B:63:0x00e5, B:65:0x00f2, B:66:0x00f6, B:74:0x011b, B:42:0x0094), top: B:91:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:81:0x014c, B:77:0x012b, B:78:0x012d, B:69:0x0107, B:33:0x006c, B:45:0x00a3, B:47:0x00a7, B:49:0x00ab, B:52:0x00b2, B:53:0x00b6, B:55:0x00bc, B:60:0x00cd, B:61:0x00df, B:63:0x00e5, B:65:0x00f2, B:66:0x00f6, B:74:0x011b, B:42:0x0094), top: B:91:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cd A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:81:0x014c, B:77:0x012b, B:78:0x012d, B:69:0x0107, B:33:0x006c, B:45:0x00a3, B:47:0x00a7, B:49:0x00ab, B:52:0x00b2, B:53:0x00b6, B:55:0x00bc, B:60:0x00cd, B:61:0x00df, B:63:0x00e5, B:65:0x00f2, B:66:0x00f6, B:74:0x011b, B:42:0x0094), top: B:91:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00e5 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:81:0x014c, B:77:0x012b, B:78:0x012d, B:69:0x0107, B:33:0x006c, B:45:0x00a3, B:47:0x00a7, B:49:0x00ab, B:52:0x00b2, B:53:0x00b6, B:55:0x00bc, B:60:0x00cd, B:61:0x00df, B:63:0x00e5, B:65:0x00f2, B:66:0x00f6, B:74:0x011b, B:42:0x0094), top: B:91:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0106  */
    /* JADX WARN: Code duplicated, block: B:69:0x0107 A[Catch: all -> 0x0070, PHI: r11 r14
      0x0107: PHI (r11v3 int) = (r11v1 int), (r11v4 int) binds: [B:67:0x0104, B:31:0x0064] A[DONT_GENERATE, DONT_INLINE]
      0x0107: PHI (r14v10 an4) = (r14v8 an4), (r14v12 an4) binds: [B:67:0x0104, B:31:0x0064] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0070, blocks: (B:81:0x014c, B:77:0x012b, B:78:0x012d, B:69:0x0107, B:33:0x006c, B:45:0x00a3, B:47:0x00a7, B:49:0x00ab, B:52:0x00b2, B:53:0x00b6, B:55:0x00bc, B:60:0x00cd, B:61:0x00df, B:63:0x00e5, B:65:0x00f2, B:66:0x00f6, B:74:0x011b, B:42:0x0094), top: B:91:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0116  */
    /* JADX WARN: Code duplicated, block: B:72:0x0117  */
    /* JADX WARN: Code duplicated, block: B:73:0x0119 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x011b A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:81:0x014c, B:77:0x012b, B:78:0x012d, B:69:0x0107, B:33:0x006c, B:45:0x00a3, B:47:0x00a7, B:49:0x00ab, B:52:0x00b2, B:53:0x00b6, B:55:0x00bc, B:60:0x00cd, B:61:0x00df, B:63:0x00e5, B:65:0x00f2, B:66:0x00f6, B:74:0x011b, B:42:0x0094), top: B:91:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x012a  */
    /* JADX WARN: Code duplicated, block: B:77:0x012b A[Catch: all -> 0x0070, PHI: r0 r11 r14 r15
      0x012b: PHI (r0v14 nk2) = (r0v11 nk2), (r0v15 nk2) binds: [B:75:0x0128, B:25:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x012b: PHI (r11v6 int) = (r11v1 int), (r11v7 int) binds: [B:75:0x0128, B:25:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x012b: PHI (r14v14 an4) = (r14v8 an4), (r14v16 an4) binds: [B:75:0x0128, B:25:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x012b: PHI (r15v19 java.lang.Object) = (r15v8 java.lang.Object), (r15v1 java.lang.Object) binds: [B:75:0x0128, B:25:0x0052] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0070, blocks: (B:81:0x014c, B:77:0x012b, B:78:0x012d, B:69:0x0107, B:33:0x006c, B:45:0x00a3, B:47:0x00a7, B:49:0x00ab, B:52:0x00b2, B:53:0x00b6, B:55:0x00bc, B:60:0x00cd, B:61:0x00df, B:63:0x00e5, B:65:0x00f2, B:66:0x00f6, B:74:0x011b, B:42:0x0094), top: B:91:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x012d A[Catch: all -> 0x0070, PHI: r0 r11 r14 r15
      0x012d: PHI (r0v13 nk2) = (r0v11 nk2), (r0v14 nk2) binds: [B:73:0x0119, B:77:0x012b] A[DONT_GENERATE, DONT_INLINE]
      0x012d: PHI (r11v5 int) = (r11v1 int), (r11v6 int) binds: [B:73:0x0119, B:77:0x012b] A[DONT_GENERATE, DONT_INLINE]
      0x012d: PHI (r14v13 an4) = (r14v8 an4), (r14v14 an4) binds: [B:73:0x0119, B:77:0x012b] A[DONT_GENERATE, DONT_INLINE]
      0x012d: PHI (r15v14 j16) = (r15v6 j16), (r15v20 j16) binds: [B:73:0x0119, B:77:0x012b] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0070, blocks: (B:81:0x014c, B:77:0x012b, B:78:0x012d, B:69:0x0107, B:33:0x006c, B:45:0x00a3, B:47:0x00a7, B:49:0x00ab, B:52:0x00b2, B:53:0x00b6, B:55:0x00bc, B:60:0x00cd, B:61:0x00df, B:63:0x00e5, B:65:0x00f2, B:66:0x00f6, B:74:0x011b, B:42:0x0094), top: B:91:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x014b  */
    /* JADX WARN: Code duplicated, block: B:81:0x014c A[Catch: all -> 0x0070, PHI: r11 r14
      0x014c: PHI (r11v8 int) = (r11v5 int), (r11v9 int) binds: [B:79:0x0149, B:20:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x014c: PHI (r14v17 an4) = (r14v13 an4), (r14v19 an4) binds: [B:79:0x0149, B:20:0x0040] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0070, blocks: (B:81:0x014c, B:77:0x012b, B:78:0x012d, B:69:0x0107, B:33:0x006c, B:45:0x00a3, B:47:0x00a7, B:49:0x00ab, B:52:0x00b2, B:53:0x00b6, B:55:0x00bc, B:60:0x00cd, B:61:0x00df, B:63:0x00e5, B:65:0x00f2, B:66:0x00f6, B:74:0x011b, B:42:0x0094), top: B:91:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x015c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code duplicated, block: B:96:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x00df A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [pn3] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v11, types: [an4] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [an4] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object g(nk2 nk2Var, dy0 dy0Var) throws Throwable {
        on3 on3Var;
        Throwable th;
        ?? r13;
        nk2 nk2Var2;
        an4 an4Var;
        j16 j16Var;
        int i;
        wf5 wf5Var;
        long j;
        ArrayList arrayList;
        List list;
        wf5 wf5Var2;
        long j2;
        List listA;
        an4 an4Var2;
        if (dy0Var instanceof on3) {
            on3Var = (on3) dy0Var;
            int i2 = on3Var.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                on3Var.q = i2 - Integer.MIN_VALUE;
            } else {
                on3Var = new on3(this, dy0Var);
            }
        } else {
            on3Var = new on3(this, dy0Var);
        }
        on3 on3Var2 = on3Var;
        Object objL = on3Var2.o;
        int i3 = on3Var2.q;
        wf5 wf5Var3 = this.b;
        boolean z = false;
        vz0 vz0Var = vz0.i;
        try {
            try {
                try {
                    switch (i3) {
                        case 0:
                            mt.R(objL);
                            on3Var2.i = nk2Var;
                            cn4 cn4Var = this.d;
                            on3Var2.m = cn4Var;
                            on3Var2.q = 1;
                            if (cn4Var.c(on3Var2) != vz0Var) {
                                nk2Var2 = nk2Var;
                                an4Var = cn4Var;
                                on3Var2.i = nk2Var2;
                                on3Var2.m = an4Var;
                                on3Var2.q = 2;
                                objL = wf5Var3.l(on3Var2);
                                if (objL == vz0Var) {
                                    j16Var = (j16) objL;
                                    if (j16Var != null || (list = j16Var.e) == null || list.isEmpty()) {
                                        i = 0;
                                    } else {
                                        Iterator it = list.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                i = 0;
                                            } else if (qk2.e((nk2) it.next(), nk2Var2)) {
                                                i = 1;
                                            }
                                        }
                                    }
                                    if (i != 0) {
                                        wf5Var = this.b;
                                        j16Var.getClass();
                                        j = j16Var.a;
                                        List list2 = j16Var.e;
                                        arrayList = new ArrayList();
                                        for (Object obj : list2) {
                                            if (!qk2.e((nk2) obj, nk2Var2)) {
                                                arrayList.add(obj);
                                            }
                                        }
                                        on3Var2.i = null;
                                        on3Var2.m = an4Var;
                                        on3Var2.n = i;
                                        on3Var2.q = 3;
                                        if (wf5Var.t(j, arrayList, null, on3Var2) != vz0Var) {
                                            on3Var2.i = null;
                                            on3Var2.m = an4Var;
                                            on3Var2.n = i;
                                            on3Var2.q = 4;
                                            if (f(on3Var2) != vz0Var) {
                                                this = an4Var;
                                                Boolean boolValueOf = Boolean.valueOf(z);
                                                this.e(null);
                                                return boolValueOf;
                                            }
                                        }
                                    } else if (j16Var == null) {
                                        on3Var2.i = nk2Var2;
                                        on3Var2.m = an4Var;
                                        on3Var2.n = i;
                                        on3Var2.q = 5;
                                        objL = wf5Var3.f(on3Var2);
                                        if (objL != vz0Var) {
                                            j16Var = (j16) objL;
                                            wf5Var2 = this.b;
                                            j2 = j16Var.a;
                                            listA = qk2.a(on0.C0(j16Var.e, nk2Var2));
                                            on3Var2.i = null;
                                            on3Var2.m = an4Var;
                                            on3Var2.n = i;
                                            on3Var2.q = 6;
                                            if (wf5Var2.t(j2, listA, null, on3Var2) != vz0Var) {
                                                on3Var2.i = null;
                                                on3Var2.m = an4Var;
                                                on3Var2.n = i;
                                                on3Var2.q = 7;
                                                if (f(on3Var2) != vz0Var) {
                                                    an4Var2 = an4Var;
                                                    z = true;
                                                    this = an4Var2;
                                                    Boolean boolValueOf2 = Boolean.valueOf(z);
                                                    this.e(null);
                                                    return boolValueOf2;
                                                }
                                            }
                                        }
                                    } else {
                                        wf5Var2 = this.b;
                                        j2 = j16Var.a;
                                        listA = qk2.a(on0.C0(j16Var.e, nk2Var2));
                                        on3Var2.i = null;
                                        on3Var2.m = an4Var;
                                        on3Var2.n = i;
                                        on3Var2.q = 6;
                                        if (wf5Var2.t(j2, listA, null, on3Var2) != vz0Var) {
                                            on3Var2.i = null;
                                            on3Var2.m = an4Var;
                                            on3Var2.n = i;
                                            on3Var2.q = 7;
                                            if (f(on3Var2) != vz0Var) {
                                                an4Var2 = an4Var;
                                                z = true;
                                                this = an4Var2;
                                                Boolean boolValueOf3 = Boolean.valueOf(z);
                                                this.e(null);
                                                return boolValueOf3;
                                            }
                                        }
                                    }
                                }
                            }
                            return vz0Var;
                        case 1:
                            an4Var = on3Var2.m;
                            nk2Var2 = on3Var2.i;
                            mt.R(objL);
                            on3Var2.i = nk2Var2;
                            on3Var2.m = an4Var;
                            on3Var2.q = 2;
                            objL = wf5Var3.l(on3Var2);
                            if (objL == vz0Var) {
                                j16Var = (j16) objL;
                                if (j16Var != null) {
                                    i = 0;
                                } else {
                                    i = 0;
                                }
                                if (i != 0) {
                                    wf5Var = this.b;
                                    j16Var.getClass();
                                    j = j16Var.a;
                                    List list3 = j16Var.e;
                                    arrayList = new ArrayList();
                                    while (r15.hasNext()) {
                                        if (!qk2.e((nk2) obj, nk2Var2)) {
                                            arrayList.add(obj);
                                        }
                                    }
                                    on3Var2.i = null;
                                    on3Var2.m = an4Var;
                                    on3Var2.n = i;
                                    on3Var2.q = 3;
                                    if (wf5Var.t(j, arrayList, null, on3Var2) != vz0Var) {
                                        on3Var2.i = null;
                                        on3Var2.m = an4Var;
                                        on3Var2.n = i;
                                        on3Var2.q = 4;
                                        if (f(on3Var2) != vz0Var) {
                                            this = an4Var;
                                            Boolean boolValueOf4 = Boolean.valueOf(z);
                                            this.e(null);
                                            return boolValueOf4;
                                        }
                                    }
                                } else if (j16Var == null) {
                                    on3Var2.i = nk2Var2;
                                    on3Var2.m = an4Var;
                                    on3Var2.n = i;
                                    on3Var2.q = 5;
                                    objL = wf5Var3.f(on3Var2);
                                    if (objL != vz0Var) {
                                        j16Var = (j16) objL;
                                        wf5Var2 = this.b;
                                        j2 = j16Var.a;
                                        listA = qk2.a(on0.C0(j16Var.e, nk2Var2));
                                        on3Var2.i = null;
                                        on3Var2.m = an4Var;
                                        on3Var2.n = i;
                                        on3Var2.q = 6;
                                        if (wf5Var2.t(j2, listA, null, on3Var2) != vz0Var) {
                                            on3Var2.i = null;
                                            on3Var2.m = an4Var;
                                            on3Var2.n = i;
                                            on3Var2.q = 7;
                                            if (f(on3Var2) != vz0Var) {
                                                an4Var2 = an4Var;
                                                z = true;
                                                this = an4Var2;
                                                Boolean boolValueOf5 = Boolean.valueOf(z);
                                                this.e(null);
                                                return boolValueOf5;
                                            }
                                        }
                                    }
                                } else {
                                    wf5Var2 = this.b;
                                    j2 = j16Var.a;
                                    listA = qk2.a(on0.C0(j16Var.e, nk2Var2));
                                    on3Var2.i = null;
                                    on3Var2.m = an4Var;
                                    on3Var2.n = i;
                                    on3Var2.q = 6;
                                    if (wf5Var2.t(j2, listA, null, on3Var2) != vz0Var) {
                                        on3Var2.i = null;
                                        on3Var2.m = an4Var;
                                        on3Var2.n = i;
                                        on3Var2.q = 7;
                                        if (f(on3Var2) != vz0Var) {
                                            an4Var2 = an4Var;
                                            z = true;
                                            this = an4Var2;
                                            Boolean boolValueOf6 = Boolean.valueOf(z);
                                            this.e(null);
                                            return boolValueOf6;
                                        }
                                    }
                                }
                            }
                            return vz0Var;
                        case 2:
                            an4Var = on3Var2.m;
                            nk2Var2 = on3Var2.i;
                            mt.R(objL);
                            j16Var = (j16) objL;
                            if (j16Var != null) {
                                i = 0;
                            } else {
                                i = 0;
                            }
                            if (i != 0) {
                                wf5Var = this.b;
                                j16Var.getClass();
                                j = j16Var.a;
                                List list4 = j16Var.e;
                                arrayList = new ArrayList();
                                while (r15.hasNext()) {
                                    if (!qk2.e((nk2) obj, nk2Var2)) {
                                        arrayList.add(obj);
                                    }
                                }
                                on3Var2.i = null;
                                on3Var2.m = an4Var;
                                on3Var2.n = i;
                                on3Var2.q = 3;
                                if (wf5Var.t(j, arrayList, null, on3Var2) != vz0Var) {
                                    on3Var2.i = null;
                                    on3Var2.m = an4Var;
                                    on3Var2.n = i;
                                    on3Var2.q = 4;
                                    if (f(on3Var2) != vz0Var) {
                                        this = an4Var;
                                        Boolean boolValueOf7 = Boolean.valueOf(z);
                                        this.e(null);
                                        return boolValueOf7;
                                    }
                                }
                            } else if (j16Var == null) {
                                on3Var2.i = nk2Var2;
                                on3Var2.m = an4Var;
                                on3Var2.n = i;
                                on3Var2.q = 5;
                                objL = wf5Var3.f(on3Var2);
                                if (objL != vz0Var) {
                                    j16Var = (j16) objL;
                                    wf5Var2 = this.b;
                                    j2 = j16Var.a;
                                    listA = qk2.a(on0.C0(j16Var.e, nk2Var2));
                                    on3Var2.i = null;
                                    on3Var2.m = an4Var;
                                    on3Var2.n = i;
                                    on3Var2.q = 6;
                                    if (wf5Var2.t(j2, listA, null, on3Var2) != vz0Var) {
                                        on3Var2.i = null;
                                        on3Var2.m = an4Var;
                                        on3Var2.n = i;
                                        on3Var2.q = 7;
                                        if (f(on3Var2) != vz0Var) {
                                            an4Var2 = an4Var;
                                            z = true;
                                            this = an4Var2;
                                            Boolean boolValueOf8 = Boolean.valueOf(z);
                                            this.e(null);
                                            return boolValueOf8;
                                        }
                                    }
                                }
                            } else {
                                wf5Var2 = this.b;
                                j2 = j16Var.a;
                                listA = qk2.a(on0.C0(j16Var.e, nk2Var2));
                                on3Var2.i = null;
                                on3Var2.m = an4Var;
                                on3Var2.n = i;
                                on3Var2.q = 6;
                                if (wf5Var2.t(j2, listA, null, on3Var2) != vz0Var) {
                                    on3Var2.i = null;
                                    on3Var2.m = an4Var;
                                    on3Var2.n = i;
                                    on3Var2.q = 7;
                                    if (f(on3Var2) != vz0Var) {
                                        an4Var2 = an4Var;
                                        z = true;
                                        this = an4Var2;
                                        Boolean boolValueOf9 = Boolean.valueOf(z);
                                        this.e(null);
                                        return boolValueOf9;
                                    }
                                }
                            }
                            return vz0Var;
                        case 3:
                            int i4 = on3Var2.n;
                            an4 an4Var3 = on3Var2.m;
                            mt.R(objL);
                            i = i4;
                            an4Var = an4Var3;
                            on3Var2.i = null;
                            on3Var2.m = an4Var;
                            on3Var2.n = i;
                            on3Var2.q = 4;
                            if (f(on3Var2) != vz0Var) {
                                return vz0Var;
                            }
                            this = an4Var;
                            Boolean boolValueOf10 = Boolean.valueOf(z);
                            this.e(null);
                            return boolValueOf10;
                        case 4:
                            an4 an4Var4 = on3Var2.m;
                            mt.R(objL);
                            this = an4Var4;
                            Boolean boolValueOf11 = Boolean.valueOf(z);
                            this.e(null);
                            return boolValueOf11;
                        case 5:
                            int i5 = on3Var2.n;
                            an4 an4Var5 = on3Var2.m;
                            nk2Var2 = on3Var2.i;
                            mt.R(objL);
                            i = i5;
                            an4Var = an4Var5;
                            j16Var = (j16) objL;
                            wf5Var2 = this.b;
                            j2 = j16Var.a;
                            listA = qk2.a(on0.C0(j16Var.e, nk2Var2));
                            on3Var2.i = null;
                            on3Var2.m = an4Var;
                            on3Var2.n = i;
                            on3Var2.q = 6;
                            if (wf5Var2.t(j2, listA, null, on3Var2) != vz0Var) {
                                on3Var2.i = null;
                                on3Var2.m = an4Var;
                                on3Var2.n = i;
                                on3Var2.q = 7;
                                if (f(on3Var2) != vz0Var) {
                                    an4Var2 = an4Var;
                                    z = true;
                                    this = an4Var2;
                                    Boolean boolValueOf12 = Boolean.valueOf(z);
                                    this.e(null);
                                    return boolValueOf12;
                                }
                            }
                            return vz0Var;
                        case 6:
                            int i6 = on3Var2.n;
                            an4 an4Var6 = on3Var2.m;
                            mt.R(objL);
                            i = i6;
                            an4Var = an4Var6;
                            on3Var2.i = null;
                            on3Var2.m = an4Var;
                            on3Var2.n = i;
                            on3Var2.q = 7;
                            if (f(on3Var2) != vz0Var) {
                                an4Var2 = an4Var;
                                z = true;
                                this = an4Var2;
                                Boolean boolValueOf13 = Boolean.valueOf(z);
                                this.e(null);
                                return boolValueOf13;
                            }
                            return vz0Var;
                        case 7:
                            an4 an4Var7 = on3Var2.m;
                            mt.R(objL);
                            an4Var2 = an4Var7;
                            z = true;
                            this = an4Var2;
                            Boolean boolValueOf14 = Boolean.valueOf(z);
                            this.e(null);
                            return boolValueOf14;
                        default:
                            ed0.l("call to 'resume' before 'invoke' with coroutine");
                            return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r13 = nk2Var;
                    r13.e(null);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                r13 = wf5Var3;
                r13.e(null);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            r13 = this;
            r13.e(null);
            throw th;
        }
    }
}
