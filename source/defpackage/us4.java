package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class us4 {
    public final o63 a;
    public final l22 b;
    public final cn4 c;
    public final ArrayDeque d;
    public final LinkedHashSet e;
    public final LinkedHashSet f;
    public final LinkedHashSet g;
    public String h;
    public String i;
    public int j;
    public boolean k;

    public us4(o63 o63Var, l22 l22Var) {
        o63Var.getClass();
        l22Var.getClass();
        this.a = o63Var;
        this.b = l22Var;
        this.c = new cn4();
        this.d = new ArrayDeque();
        this.e = new LinkedHashSet();
        this.f = new LinkedHashSet();
        this.g = new LinkedHashSet();
    }

    public final void a(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ex7 ex7Var = (ex7) obj;
            if (!wv6.f0(ex7Var.a) && this.e.add(ex7Var.a)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.d.addLast((ex7) it.next());
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e1 A[Catch: all -> 0x0099, TryCatch #1 {all -> 0x0099, blocks: (B:73:0x0113, B:76:0x0118, B:78:0x011c, B:79:0x012b, B:72:0x010e, B:55:0x00d3, B:59:0x00d9, B:61:0x00e1, B:62:0x00e4, B:54:0x00ce, B:35:0x0076, B:37:0x0096, B:43:0x00a3, B:45:0x00a9), top: B:90:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0105  */
    /* JADX WARN: Code duplicated, block: B:75:0x0117  */
    /* JADX WARN: Code duplicated, block: B:78:0x011c A[Catch: all -> 0x0099, TryCatch #1 {all -> 0x0099, blocks: (B:73:0x0113, B:76:0x0118, B:78:0x011c, B:79:0x012b, B:72:0x010e, B:55:0x00d3, B:59:0x00d9, B:61:0x00e1, B:62:0x00e4, B:54:0x00ce, B:35:0x0076, B:37:0x0096, B:43:0x00a3, B:45:0x00a9), top: B:90:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:79:0x012b A[Catch: all -> 0x0099, PHI: r15
      0x012b: PHI (r15v20 ??) = (r15v33 ??), (r15v34 ??), (r15v35 ??) binds: [B:64:0x00ea, B:77:0x011a, B:78:0x011c] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {all -> 0x0099, blocks: (B:73:0x0113, B:76:0x0118, B:78:0x011c, B:79:0x012b, B:72:0x010e, B:55:0x00d3, B:59:0x00d9, B:61:0x00e1, B:62:0x00e4, B:54:0x00ce, B:35:0x0076, B:37:0x0096, B:43:0x00a3, B:45:0x00a9), top: B:90:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:82:0x0136  */
    /* JADX WARN: Code duplicated, block: B:98:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r14v0, types: [us4] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [an4] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [an4] */
    /* JADX WARN: Type inference failed for: r14v9, types: [an4] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v20, types: [an4] */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r15v30 */
    /* JADX WARN: Type inference failed for: r15v31 */
    /* JADX WARN: Type inference failed for: r15v33 */
    /* JADX WARN: Type inference failed for: r15v34 */
    /* JADX WARN: Type inference failed for: r15v35 */
    /* JADX WARN: Type inference failed for: r15v36 */
    /* JADX WARN: Type inference failed for: r15v7 */
    public final Object b(dy0 dy0Var) throws Throwable {
        rs4 rs4Var;
        Throwable th;
        ?? r14;
        an4 an4Var;
        an4 an4Var2;
        ?? r15;
        an4 an4Var3;
        Object objX0;
        an4 an4Var4;
        ?? r16;
        an4 an4Var5;
        Object dx5Var;
        Object obj;
        List list;
        Object objF;
        ?? r17;
        an4 an4Var6;
        Object dx5Var2;
        boolean z;
        Object obj2;
        Pair pair;
        if (dy0Var instanceof rs4) {
            rs4Var = (rs4) dy0Var;
            int i = rs4Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                rs4Var.o = i - Integer.MIN_VALUE;
            } else {
                rs4Var = new rs4(this, dy0Var);
            }
        } else {
            rs4Var = new rs4(this, dy0Var);
        }
        ?? r18 = rs4Var.m;
        int i2 = rs4Var.o;
        byte b = 0;
        o63 o63Var = this.a;
        pt1 pt1Var = pt1.i;
        ArrayDeque arrayDeque = this.d;
        byte b2 = 3;
        String str = null;
        boolean z2 = false;
        boolean z3 = false;
        vz0 vz0Var = vz0.i;
        try {
            if (i2 == 0) {
                mt.R(r18);
                cn4 cn4Var = this.c;
                rs4Var.i = cn4Var;
                rs4Var.o = 1;
                Object objC = cn4Var.c(rs4Var);
                an4Var = cn4Var;
                if (objC != vz0Var) {
                }
                return vz0Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            ed0.l("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        r14 = rs4Var.i;
                        try {
                            mt.R(r18);
                            r14 = r14;
                            r17 = r18;
                            List list2 = (List) r17;
                            r14.e(null);
                            return list2;
                        } catch (Throwable th2) {
                            th = th2;
                            r14.e(null);
                            throw th;
                        }
                    }
                    an4Var4 = rs4Var.i;
                    try {
                        mt.R(r18);
                        an4Var4 = an4Var4;
                        r16 = r18;
                        dx5Var2 = (Pair) r16;
                        an4Var6 = an4Var4;
                    } catch (Throwable th3) {
                        an4 an4Var7 = an4Var4;
                        th = th3;
                        an4Var3 = an4Var7;
                        dx5Var2 = new dx5(th);
                        an4Var6 = an4Var3;
                    }
                    z = dx5Var2 instanceof dx5;
                    obj2 = dx5Var2;
                    if (z) {
                        obj2 = null;
                    }
                    pair = (Pair) obj2;
                    r18 = an4Var6;
                    if (pair != null) {
                        this.k = true;
                        this.i = (String) pair.m;
                        a((List) pair.i);
                        r18 = an4Var6;
                    }
                    rs4Var.i = r18;
                    rs4Var.o = 4;
                    objF = f(rs4Var);
                    if (objF != vz0Var) {
                        ?? r13 = r18;
                        r17 = objF;
                        r14 = r13;
                        List list3 = (List) r17;
                        r14.e(null);
                        return list3;
                    }
                    return vz0Var;
                }
                an4Var2 = rs4Var.i;
                try {
                    mt.R(r18);
                    an4Var2 = an4Var2;
                    r15 = r18;
                    dx5Var = (List) r15;
                    an4Var5 = an4Var2;
                } catch (Throwable th4) {
                    an4 an4Var8 = an4Var2;
                    th = th4;
                    an4Var = an4Var8;
                    dx5Var = new dx5(th);
                    an4Var5 = an4Var;
                }
                if (dx5Var instanceof dx5) {
                    obj = pt1Var;
                } else {
                    obj = dx5Var;
                }
                list = (List) obj;
                an4Var3 = an4Var5;
                if (!list.isEmpty()) {
                    a(list);
                    an4Var3 = an4Var5;
                }
                r18 = an4Var3;
                if (arrayDeque.size() < 15) {
                    try {
                        rs4Var.i = an4Var3;
                        rs4Var.o = 3;
                        Set set = o63.s;
                        o63Var.getClass();
                        n91 n91Var = wg1.a;
                        objX0 = ua3.x0(e81.n, new h53(o63Var, str, z3 ? 1 : 0, b), rs4Var);
                        if (objX0 != vz0Var) {
                            an4Var4 = an4Var3;
                            r16 = objX0;
                            dx5Var2 = (Pair) r16;
                            an4Var6 = an4Var4;
                            z = dx5Var2 instanceof dx5;
                            obj2 = dx5Var2;
                            if (z) {
                                obj2 = null;
                            }
                            pair = (Pair) obj2;
                            r18 = an4Var6;
                            if (pair != null) {
                                this.k = true;
                                this.i = (String) pair.m;
                                a((List) pair.i);
                                r18 = an4Var6;
                            }
                            rs4Var.i = r18;
                            rs4Var.o = 4;
                            objF = f(rs4Var);
                            if (objF != vz0Var) {
                                ?? r19 = r18;
                                r17 = objF;
                                r14 = r19;
                                List list4 = (List) r17;
                                r14.e(null);
                                return list4;
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        dx5Var2 = new dx5(th);
                        an4Var6 = an4Var3;
                    }
                } else {
                    rs4Var.i = r18;
                    rs4Var.o = 4;
                    objF = f(rs4Var);
                    if (objF != vz0Var) {
                        ?? r110 = r18;
                        r17 = objF;
                        r14 = r110;
                        List list5 = (List) r17;
                        r14.e(null);
                        return list5;
                    }
                }
                return vz0Var;
            }
            an4 an4Var9 = rs4Var.i;
            mt.R(r18);
            an4Var = an4Var9;
            arrayDeque.clear();
            this.e.clear();
            this.f.clear();
            this.g.clear();
            this.h = null;
            this.i = null;
            this.j = 0;
            this.k = false;
            c12 c12Var = this.b.g;
            List list6 = c12Var != null ? c12Var.l : null;
            if (list6 == null) {
                list6 = pt1Var;
            }
            if (list6.isEmpty()) {
                try {
                    rs4Var.i = an4Var;
                    rs4Var.o = 2;
                    o63Var.getClass();
                    n91 n91Var2 = wg1.a;
                    Object objX1 = ua3.x0(e81.n, new e53(o63Var, z2 ? 1 : 0, b2), rs4Var);
                    if (objX1 != vz0Var) {
                        an4Var2 = an4Var;
                        r15 = objX1;
                        dx5Var = (List) r15;
                        an4Var5 = an4Var2;
                        if (dx5Var instanceof dx5) {
                            obj = pt1Var;
                        } else {
                            obj = dx5Var;
                        }
                        list = (List) obj;
                        an4Var3 = an4Var5;
                        if (!list.isEmpty()) {
                            a(list);
                            an4Var3 = an4Var5;
                        }
                        r18 = an4Var3;
                        if (arrayDeque.size() < 15) {
                            rs4Var.i = an4Var3;
                            rs4Var.o = 3;
                            Set set2 = o63.s;
                            o63Var.getClass();
                            n91 n91Var3 = wg1.a;
                            objX0 = ua3.x0(e81.n, new h53(o63Var, str, z3 ? 1 : 0, b), rs4Var);
                            if (objX0 != vz0Var) {
                                an4Var4 = an4Var3;
                                r16 = objX0;
                                dx5Var2 = (Pair) r16;
                                an4Var6 = an4Var4;
                                z = dx5Var2 instanceof dx5;
                                obj2 = dx5Var2;
                                if (z) {
                                    obj2 = null;
                                }
                                pair = (Pair) obj2;
                                r18 = an4Var6;
                                if (pair != null) {
                                    this.k = true;
                                    this.i = (String) pair.m;
                                    a((List) pair.i);
                                    r18 = an4Var6;
                                }
                                rs4Var.i = r18;
                                rs4Var.o = 4;
                                objF = f(rs4Var);
                                if (objF != vz0Var) {
                                    ?? r111 = r18;
                                    r17 = objF;
                                    r14 = r111;
                                    List list7 = (List) r17;
                                    r14.e(null);
                                    return list7;
                                }
                            }
                        } else {
                            rs4Var.i = r18;
                            rs4Var.o = 4;
                            objF = f(rs4Var);
                            if (objF != vz0Var) {
                                ?? r112 = r18;
                                r17 = objF;
                                r14 = r112;
                                List list8 = (List) r17;
                                r14.e(null);
                                return list8;
                            }
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    dx5Var = new dx5(th);
                    an4Var5 = an4Var;
                }
            } else {
                a(list6);
                an4Var3 = an4Var;
                r18 = an4Var3;
                if (arrayDeque.size() < 15) {
                    rs4Var.i = an4Var3;
                    rs4Var.o = 3;
                    Set set3 = o63.s;
                    o63Var.getClass();
                    n91 n91Var4 = wg1.a;
                    objX0 = ua3.x0(e81.n, new h53(o63Var, str, z3 ? 1 : 0, b), rs4Var);
                    if (objX0 != vz0Var) {
                        an4Var4 = an4Var3;
                        r16 = objX0;
                        dx5Var2 = (Pair) r16;
                        an4Var6 = an4Var4;
                        z = dx5Var2 instanceof dx5;
                        obj2 = dx5Var2;
                        if (z) {
                            obj2 = null;
                        }
                        pair = (Pair) obj2;
                        r18 = an4Var6;
                        if (pair != null) {
                            this.k = true;
                            this.i = (String) pair.m;
                            a((List) pair.i);
                            r18 = an4Var6;
                        }
                        rs4Var.i = r18;
                        rs4Var.o = 4;
                        objF = f(rs4Var);
                        if (objF != vz0Var) {
                            ?? r113 = r18;
                            r17 = objF;
                            r14 = r113;
                            List list9 = (List) r17;
                            r14.e(null);
                            return list9;
                        }
                    }
                } else {
                    rs4Var.i = r18;
                    rs4Var.o = 4;
                    objF = f(rs4Var);
                    if (objF != vz0Var) {
                        ?? r114 = r18;
                        r17 = objF;
                        r14 = r114;
                        List list10 = (List) r17;
                        r14.e(null);
                        return list10;
                    }
                }
            }
            return vz0Var;
        } catch (Throwable th7) {
            ?? r115 = r18;
            th = th7;
            r14 = r115;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(dy0 dy0Var) throws Throwable {
        ss4 ss4Var;
        an4 an4Var;
        Throwable th;
        an4 an4Var2;
        if (dy0Var instanceof ss4) {
            ss4Var = (ss4) dy0Var;
            int i = ss4Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                ss4Var.o = i - Integer.MIN_VALUE;
            } else {
                ss4Var = new ss4(this, dy0Var);
            }
        } else {
            ss4Var = new ss4(this, dy0Var);
        }
        Object obj = ss4Var.m;
        int i2 = ss4Var.o;
        Object obj2 = vz0.i;
        try {
            if (i2 == 0) {
                mt.R(obj);
                an4Var = this.c;
                ss4Var.i = an4Var;
                ss4Var.o = 1;
                if (an4Var.c(ss4Var) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                an4Var2 = ss4Var.i;
                try {
                    mt.R(obj);
                    List list = (List) obj;
                    an4Var2.e(null);
                    return list;
                } catch (Throwable th2) {
                    th = th2;
                    an4Var2.e(null);
                    throw th;
                }
            }
            an4 an4Var3 = ss4Var.i;
            mt.R(obj);
            an4Var = an4Var3;
            ss4Var.i = an4Var;
            ss4Var.o = 2;
            Object objF = f(ss4Var);
            if (objF != obj2) {
                an4 an4Var4 = an4Var;
                obj = objF;
                an4Var2 = an4Var4;
                List list2 = (List) obj;
                an4Var2.e(null);
                return list2;
            }
            return obj2;
        } catch (Throwable th3) {
            an4 an4Var5 = an4Var;
            th = th3;
            an4Var2 = an4Var5;
            an4Var2.e(null);
            throw th;
        }
    }

    public final boolean d() {
        return (this.k && this.d.isEmpty() && this.h == null && this.i == null && this.j >= e().size()) ? false : true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final List e() {
        int i = Calendar.getInstance().get(1);
        String str = (String) this.a.G().i;
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String strC0 = wv6.C0(lowerCase, '-');
        switch (strC0.hashCode()) {
            case 3121:
                if (strC0.equals("ar")) {
                    return o90.E(gn4.l(i, "أغاني جديدة "), gn4.l(i, "جديد الموسيقى "), gn4.l(i, "أحدث الأغاني "));
                }
                break;
            case 3201:
                if (strC0.equals("de")) {
                    return o90.E(gn4.l(i, "neue musik "), gn4.l(i, "neue lieder "), gn4.l(i, "aktuelle hits "), gn4.l(i, "neuerscheinungen "));
                }
                break;
            case 3246:
                if (strC0.equals("es")) {
                    return o90.E(gn4.l(i, "música nueva "), gn4.l(i, "canciones nuevas "), gn4.l(i, "nuevos lanzamientos "), gn4.l(i, "éxitos "));
                }
                break;
            case 3276:
                if (strC0.equals("fr")) {
                    return o90.E(gn4.l(i, "nouvelle musique "), gn4.l(i, "nouveautés "), gn4.l(i, "nouvelles chansons "), gn4.l(i, "hits français "));
                }
                break;
            case 3329:
                if (strC0.equals("hi")) {
                    return o90.E(gn4.l(i, "नए गाने "), gn4.l(i, "new hindi songs "), gn4.l(i, "latest bollywood "));
                }
                break;
            case 3355:
                if (strC0.equals("id")) {
                    return o90.E(gn4.l(i, "lagu baru "), gn4.l(i, "musik terbaru "), gn4.l(i, "rilisan terbaru "));
                }
                break;
            case 3383:
                if (strC0.equals("ja")) {
                    return o90.E(gn4.l(i, "新曲 "), gn4.l(i, "最新音楽 "), gn4.l(i, "最新リリース "), gn4.l(i, "J-POP 新曲 "));
                }
                break;
            case 3428:
                if (strC0.equals("ko")) {
                    return o90.E(gn4.l(i, "신곡 "), gn4.l(i, "최신 음악 "), gn4.l(i, "최신 가요 "), gn4.l(i, "K-POP 신곡 "));
                }
                break;
            case 3588:
                if (strC0.equals("pt")) {
                    return o90.E(gn4.l(i, "músicas novas "), gn4.l(i, "lançamentos "), gn4.l(i, "novas músicas "), gn4.l(i, "hits brasil "));
                }
                break;
            case 3651:
                if (strC0.equals("ru")) {
                    return o90.E(gn4.l(i, "новинки музыки "), gn4.l(i, "новые песни "), gn4.l(i, "свежая музыка "), gn4.l(i, "русские хиты "));
                }
                break;
            case 3710:
                if (strC0.equals("tr")) {
                    return o90.E(gn4.l(i, "yeni çıkanlar "), gn4.l(i, "yeni şarkılar "), gn4.l(i, "türkçe yeni müzik "), gn4.l(i, "yeni albümler "));
                }
                break;
            case 3886:
                if (strC0.equals("zh")) {
                    return o90.E(gn4.l(i, "最新歌曲 "), gn4.l(i, "新歌推荐 "), gn4.l(i, "华语新歌 "));
                }
                break;
        }
        return o90.E(gn4.l(i, "new music "), gn4.l(i, "new songs "), "new music friday", gn4.l(i, "latest releases "));
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x008f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0099  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:51:0x0103  */
    /* JADX WARN: Code duplicated, block: B:52:0x0106  */
    /* JADX WARN: Code duplicated, block: B:55:0x010b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0125  */
    /* JADX WARN: Code duplicated, block: B:61:0x0139 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:107:0x0223 -> B:108:0x0224). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x013a -> B:25:0x0089). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object f(defpackage.dy0 r25) {
        /*
            Method dump skipped, instruction units count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.us4.f(dy0):java.lang.Object");
    }

    public final ArrayList g(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            kw7 kw7Var = (kw7) obj;
            if (!wv6.f0(kw7Var.a) && this.f.add(kw7Var.a)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
