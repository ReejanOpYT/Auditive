package defpackage;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class if1 {
    public final dj2 a;
    public final b37 b;
    public final o63 c;
    public final gy7 d;
    public final cn4 e;
    public ArrayList f;
    public final LinkedHashSet g;
    public final ArrayDeque h;
    public final iu6 i;
    public final rp5 j;

    public if1(dj2 dj2Var, b37 b37Var, o63 o63Var, gy7 gy7Var) {
        dj2Var.getClass();
        b37Var.getClass();
        o63Var.getClass();
        gy7Var.getClass();
        this.a = dj2Var;
        this.b = b37Var;
        this.c = o63Var;
        this.d = gy7Var;
        this.e = new cn4();
        this.f = new ArrayList();
        this.g = new LinkedHashSet();
        this.h = new ArrayDeque();
        iu6 iu6VarF = ua3.f(pt1.i);
        this.i = iu6VarF;
        this.j = vf1.l(iu6VarF);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0076 A[Catch: all -> 0x002f, TRY_LEAVE, TryCatch #1 {all -> 0x002f, blocks: (B:13:0x002b, B:27:0x0064, B:29:0x0076), top: B:38:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(dy0 dy0Var) throws Throwable {
        bf1 bf1Var;
        an4 an4Var;
        Throwable th;
        an4 an4Var2;
        List list;
        if (dy0Var instanceof bf1) {
            bf1Var = (bf1) dy0Var;
            int i = bf1Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                bf1Var.o = i - Integer.MIN_VALUE;
            } else {
                bf1Var = new bf1(this, dy0Var);
            }
        } else {
            bf1Var = new bf1(this, dy0Var);
        }
        Object obj = bf1Var.m;
        int i2 = bf1Var.o;
        iu6 iu6Var = this.i;
        vz0 vz0Var = vz0.i;
        try {
            if (i2 == 0) {
                mt.R(obj);
                an4Var = this.e;
                bf1Var.i = an4Var;
                bf1Var.o = 1;
                if (an4Var.c(bf1Var) != vz0Var) {
                }
                return vz0Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                an4Var2 = bf1Var.i;
                try {
                    mt.R(obj);
                    list = (List) obj;
                    if (list.size() != ((List) iu6Var.getValue()).size()) {
                        iu6Var.j(null, list);
                    }
                    an4Var2.e(null);
                    return list;
                } catch (Throwable th2) {
                    th = th2;
                    an4Var2.e(null);
                    throw th;
                }
            }
            an4 an4Var3 = bf1Var.i;
            mt.R(obj);
            an4Var = an4Var3;
            dj2 dj2Var = this.a;
            List list2 = (List) iu6Var.getValue();
            bf1Var.i = an4Var;
            bf1Var.o = 2;
            Serializable serializableO = dj2Var.o(list2, bf1Var);
            if (serializableO != vz0Var) {
                an4 an4Var4 = an4Var;
                obj = serializableO;
                an4Var2 = an4Var4;
                list = (List) obj;
                if (list.size() != ((List) iu6Var.getValue()).size()) {
                    iu6Var.j(null, list);
                }
                an4Var2.e(null);
                return list;
            }
            return vz0Var;
        } catch (Throwable th3) {
            an4 an4Var5 = an4Var;
            th = th3;
            an4Var2 = an4Var5;
            an4Var2.e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(dy0 dy0Var) {
        cf1 cf1Var;
        if (dy0Var instanceof cf1) {
            cf1Var = (cf1) dy0Var;
            int i = cf1Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                cf1Var.n = i - Integer.MIN_VALUE;
            } else {
                cf1Var = new cf1(this, dy0Var);
            }
        } else {
            cf1Var = new cf1(this, dy0Var);
        }
        Object obj = cf1Var.i;
        int i2 = cf1Var.n;
        Object obj2 = vz0.i;
        if (i2 == 0) {
            mt.R(obj);
            cf1Var.n = 1;
            if (this.a.c(cf1Var) != obj2) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                mt.R(obj);
                return obj;
            }
            ed0.l("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mt.R(obj);
        cf1Var.n = 2;
        Object objF = f(cf1Var);
        return objF == obj2 ? obj2 : objF;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0089, code lost:
    
        if (r8.c(r1) == r6) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.lang.String r8, java.lang.String r9, defpackage.dy0 r10) {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.if1.c(java.lang.String, java.lang.String, dy0):java.lang.Object");
    }

    public final Serializable d(ArrayList arrayList, gj4 gj4Var) {
        return this.a.o(arrayList, gj4Var);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x014f A[Catch: all -> 0x0048, Exception -> 0x016f, TryCatch #0 {Exception -> 0x016f, blocks: (B:69:0x013e, B:70:0x0149, B:72:0x014f, B:74:0x0160, B:77:0x016b, B:79:0x0174), top: B:115:0x013e }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:86:0x019b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x007a: MOVE (r2 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]) (LINE:123), block:B:31:0x007a */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11, types: [an4] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v8, types: [an4] */
    /* JADX WARN: Type inference failed for: r13v9, types: [an4] */
    /* JADX WARN: Type inference failed for: r1v2, types: [an4, cn4] */
    /* JADX WARN: Type inference failed for: r2v10, types: [an4] */
    /* JADX WARN: Type inference failed for: r2v11, types: [dy0, ef1] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v2, types: [cy0, dy0, ef1] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [an4] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [dj2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v6, types: [an4] */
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
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:46:0x00d3
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final java.lang.Object e(int r18, defpackage.dy0 r19) {
        /*
            Method dump skipped, instruction units count: 589
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.if1.e(int, dy0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(dy0 dy0Var) {
        hf1 hf1Var;
        cn4 cn4Var;
        if (dy0Var instanceof hf1) {
            hf1Var = (hf1) dy0Var;
            int i = hf1Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                hf1Var.o = i - Integer.MIN_VALUE;
            } else {
                hf1Var = new hf1(this, dy0Var);
            }
        } else {
            hf1Var = new hf1(this, dy0Var);
        }
        Object obj = hf1Var.m;
        int i2 = hf1Var.o;
        if (i2 == 0) {
            mt.R(obj);
            cn4 cn4Var2 = this.e;
            hf1Var.i = cn4Var2;
            hf1Var.o = 1;
            Object objC = cn4Var2.c(hf1Var);
            vz0 vz0Var = vz0.i;
            if (objC == vz0Var) {
                return vz0Var;
            }
            cn4Var = cn4Var2;
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cn4Var = hf1Var.i;
            mt.R(obj);
        }
        try {
            this.f = new ArrayList();
            this.g.clear();
            this.h.clear();
            this.i.j(null, pt1.i);
            return Unit.a;
        } finally {
            cn4Var.e(null);
        }
    }
}
