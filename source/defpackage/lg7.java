package defpackage;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lg7 {
    public static final String[] l = {"INSERT", "UPDATE", "DELETE"};
    public final sy5 a;
    public final HashMap b;
    public final HashMap c;
    public final boolean d;
    public final t e;
    public final String[] g;
    public final eg1 h;
    public final w41 i;
    public final AtomicBoolean j = new AtomicBoolean(false);
    public qf2 k = new w10((byte) 12);
    public final LinkedHashMap f = new LinkedHashMap();

    public lg7(sy5 sy5Var, HashMap map, HashMap map2, String[] strArr, boolean z, t tVar) {
        String lowerCase;
        this.a = sy5Var;
        this.b = map;
        this.c = map2;
        this.d = z;
        this.e = tVar;
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
            this.f.put(lowerCase2, Integer.valueOf(i));
            String str2 = (String) this.b.get(strArr[i]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i] = lowerCase2;
        }
        this.g = strArr2;
        for (Map.Entry entry : this.b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = str3.toLowerCase(locale2);
            lowerCase3.getClass();
            if (this.f.containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                lowerCase4.getClass();
                LinkedHashMap linkedHashMap = this.f;
                linkedHashMap.put(lowerCase4, r04.I(lowerCase3, linkedHashMap));
            }
        }
        this.h = new eg1(this.g.length);
        this.i = new w41(this.g.length);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ai5 ai5Var, dy0 dy0Var) {
        eg7 eg7Var;
        if (dy0Var instanceof eg7) {
            eg7Var = (eg7) dy0Var;
            int i = eg7Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                eg7Var.o = i - Integer.MIN_VALUE;
            } else {
                eg7Var = new eg7(this, dy0Var);
            }
        } else {
            eg7Var = new eg7(this, dy0Var);
        }
        Object objA = eg7Var.m;
        int i2 = eg7Var.o;
        vz0 vz0Var = vz0.i;
        if (i2 == 0) {
            mt.R(objA);
            t67 t67Var = new t67((byte) 7);
            eg7Var.i = ai5Var;
            eg7Var.o = 1;
            objA = ai5Var.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1", t67Var, eg7Var);
            if (objA != vz0Var) {
            }
            return vz0Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Set set = (Set) eg7Var.i;
            mt.R(objA);
            return set;
        }
        ai5Var = (ai5) eg7Var.i;
        mt.R(objA);
        Set set2 = (Set) objA;
        if (!set2.isEmpty()) {
            eg7Var.i = set2;
            eg7Var.o = 2;
            if (yi6.c(ai5Var, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", eg7Var) == vz0Var) {
                return vz0Var;
            }
        }
        return set2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object b(dy0 dy0Var) throws Throwable {
        gg7 gg7Var;
        v63 v63Var;
        Throwable th;
        v63 v63Var2;
        Object value;
        int[] iArr;
        if (dy0Var instanceof gg7) {
            gg7Var = (gg7) dy0Var;
            int i = gg7Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                gg7Var.p = i - Integer.MIN_VALUE;
            } else {
                gg7Var = new gg7(this, dy0Var);
            }
        } else {
            gg7Var = new gg7(this, dy0Var);
        }
        Object objR = gg7Var.n;
        int i2 = gg7Var.p;
        cy0 cy0Var = null;
        byte b = 0;
        if (i2 == 0) {
            mt.R(objR);
            sy5 sy5Var = this.a;
            v63Var = sy5Var.g;
            boolean zH = v63Var.h();
            wt1 wt1Var = wt1.i;
            if (!zH) {
                return wt1Var;
            }
            try {
                if (!this.j.compareAndSet(true, false)) {
                    v63Var.H();
                    return wt1Var;
                }
                if (!((Boolean) this.k.b()).booleanValue()) {
                    v63Var.H();
                    return wt1Var;
                }
                hg7 hg7Var = new hg7(this, cy0Var, b);
                gg7Var.i = this;
                gg7Var.m = v63Var;
                gg7Var.p = 1;
                objR = sy5Var.r(false, hg7Var, gg7Var);
                vz0 vz0Var = vz0.i;
                if (objR == vz0Var) {
                    return vz0Var;
                }
            } catch (Throwable th2) {
                th = th2;
                v63Var2 = v63Var;
                v63Var2.H();
                throw th;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            v63Var2 = gg7Var.m;
            lg7 lg7Var = gg7Var.i;
            try {
                mt.R(objR);
                v63Var = v63Var2;
                this = lg7Var;
            } catch (Throwable th3) {
                th = th3;
                v63Var2.H();
                throw th;
            }
        }
        Set set = (Set) objR;
        if (!set.isEmpty()) {
            w41 w41Var = this.i;
            try {
                set.getClass();
                if (!set.isEmpty()) {
                    iu6 iu6Var = w41Var.a;
                    do {
                        value = iu6Var.getValue();
                        int[] iArr2 = (int[]) value;
                        int length = iArr2.length;
                        iArr = new int[length];
                        for (int i3 = 0; i3 < length; i3++) {
                            iArr[i3] = set.contains(Integer.valueOf(i3)) ? iArr2[i3] + 1 : iArr2[i3];
                        }
                    } while (!iu6Var.c(value, iArr));
                }
                this.e.invoke(set);
            } catch (Throwable th4) {
                th = th4;
                v63Var2 = v63Var;
                v63Var2.H();
                throw th;
            }
        }
        v63Var.H();
        return set;
    }

    public final void c(qf2 qf2Var, qf2 qf2Var2) {
        qf2Var.getClass();
        qf2Var2.getClass();
        if (this.j.compareAndSet(false, true)) {
            qf2Var.b();
            jc0 jc0Var = this.a.a;
            cy0 cy0Var = null;
            if (jc0Var != null) {
                ua3.Y(jc0Var, new qz0("Room Invalidation Tracker Refresh"), null, new tt4(this, qf2Var2, cy0Var, (byte) 29), 2);
            } else {
                ua3.s0("coroutineScope");
                throw null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0093  */
    /* JADX WARN: Code duplicated, block: B:24:0x0096  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007b, code lost:
    
        if (defpackage.yi6.c(r1, r3, r4) == r8) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00db, code lost:
    
        if (defpackage.yi6.c(r10, r3, r4) == r8) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00dd, code lost:
    
        return r8;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00db -> B:28:0x00de). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.se7 r18, int r19, defpackage.dy0 r20) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg7.d(se7, int, dy0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0080 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x007e -> B:19:0x0081). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(defpackage.se7 r8, int r9, defpackage.dy0 r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof defpackage.jg7
            if (r0 == 0) goto L13
            r0 = r10
            jg7 r0 = (defpackage.jg7) r0
            int r1 = r0.s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.s = r1
            goto L18
        L13:
            jg7 r0 = new jg7
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.q
            int r1 = r0.s
            r2 = 1
            if (r1 == 0) goto L38
            if (r1 != r2) goto L31
            int r7 = r0.p
            int r8 = r0.o
            java.lang.String[] r9 = r0.n
            java.lang.String r1 = r0.m
            ai5 r3 = r0.i
            defpackage.mt.R(r10)
            r10 = r9
            r9 = r3
            goto L81
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ed0.l(r7)
            r7 = 0
            return r7
        L38:
            defpackage.mt.R(r10)
            java.lang.String[] r7 = r7.g
            r7 = r7[r9]
            java.lang.String[] r9 = defpackage.lg7.l
            r10 = 0
            r1 = 3
            r6 = r1
            r1 = r7
            r7 = r6
            r6 = r9
            r9 = r8
            r8 = r10
            r10 = r6
        L4a:
            if (r8 >= r7) goto L83
            r3 = r10[r8]
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "room_table_modification_trigger_"
            r4.<init>(r5)
            r4.append(r1)
            r5 = 95
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.String r4 = "DROP TRIGGER IF EXISTS `"
            r5 = 96
            java.lang.String r3 = defpackage.gn4.j(r5, r4, r3)
            r0.i = r9
            r0.m = r1
            r0.n = r10
            r0.o = r8
            r0.p = r7
            r0.s = r2
            java.lang.Object r3 = defpackage.yi6.c(r9, r3, r0)
            vz0 r4 = defpackage.vz0.i
            if (r3 != r4) goto L81
            return r4
        L81:
            int r8 = r8 + r2
            goto L4a
        L83:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg7.e(se7, int, dy0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(dy0 dy0Var) throws Throwable {
        kg7 kg7Var;
        v63 v63Var;
        if (dy0Var instanceof kg7) {
            kg7Var = (kg7) dy0Var;
            int i = kg7Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                kg7Var.o = i - Integer.MIN_VALUE;
            } else {
                kg7Var = new kg7(this, dy0Var);
            }
        } else {
            kg7Var = new kg7(this, dy0Var);
        }
        Object obj = kg7Var.m;
        int i2 = kg7Var.o;
        cy0 cy0Var = null;
        byte b = 1;
        if (i2 == 0) {
            mt.R(obj);
            sy5 sy5Var = this.a;
            v63 v63Var2 = sy5Var.g;
            if (v63Var2.h()) {
                try {
                    hg7 hg7Var = new hg7(this, cy0Var, b);
                    kg7Var.i = v63Var2;
                    kg7Var.o = 1;
                    Object objR = sy5Var.r(false, hg7Var, kg7Var);
                    vz0 vz0Var = vz0.i;
                    if (objR == vz0Var) {
                        return vz0Var;
                    }
                    v63Var = v63Var2;
                    v63Var.H();
                } catch (Throwable th) {
                    th = th;
                    v63Var = v63Var2;
                    v63Var.H();
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            v63Var = kg7Var.i;
            try {
                mt.R(obj);
                v63Var.H();
            } catch (Throwable th2) {
                th = th2;
                v63Var.H();
                throw th;
            }
        }
        return Unit.a;
    }
}
