package com.auditive.app.data.local.db;

import defpackage.dy0;
import defpackage.ed0;
import defpackage.k16;
import defpackage.l16;
import defpackage.mt;
import defpackage.qf5;
import defpackage.rf5;
import defpackage.vz0;
import defpackage.z10;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface SavedPlaylistDao {
    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    /* JADX WARN: Code duplicated, block: B:30:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[LOOP:0: B:22:0x0062->B:32:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004c, code lost:
    
        if (r9 == r4) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v4, types: [byte] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [byte, int] */
    /* JADX WARN: Type inference failed for: r8v1, types: [int] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static java.lang.Object j(com.auditive.app.data.local.db.SavedPlaylistDao r7, int r8, defpackage.dy0 r9) {
        /*
            boolean r0 = r9 instanceof defpackage.l16
            if (r0 == 0) goto L13
            r0 = r9
            l16 r0 = (defpackage.l16) r0
            int r1 = r0.q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.q = r1
            goto L18
        L13:
            l16 r0 = new l16
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.o
            int r1 = r0.q
            r2 = 2
            r3 = 1
            vz0 r4 = defpackage.vz0.i
            if (r1 == 0) goto L3f
            if (r1 == r3) goto L37
            if (r1 != r2) goto L30
            byte r7 = r0.n
            java.util.Iterator r8 = r0.m
            com.auditive.app.data.local.db.SavedPlaylistDao r1 = r0.i
            defpackage.mt.R(r9)
            goto L62
        L30:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ed0.l(r7)
            r7 = 0
            return r7
        L37:
            byte r8 = r0.n
            com.auditive.app.data.local.db.SavedPlaylistDao r7 = r0.i
            defpackage.mt.R(r9)
            goto L4f
        L3f:
            defpackage.mt.R(r9)
            r0.i = r7
            r0.n = r8
            r0.q = r3
            java.lang.Object r9 = r7.e(r0)
            if (r9 != r4) goto L4f
            goto L80
        L4f:
            java.util.List r9 = (java.util.List) r9
            int r1 = r9.size()
            if (r1 <= r8) goto L81
            java.util.List r9 = defpackage.on0.f0(r9, r8)
            java.util.Iterator r9 = r9.iterator()
            r1 = r7
            r7 = r8
            r8 = r9
        L62:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L81
            java.lang.Object r9 = r8.next()
            java.lang.Number r9 = (java.lang.Number) r9
            long r5 = r9.longValue()
            r0.i = r1
            r0.m = r8
            r0.n = r7
            r0.q = r2
            java.lang.Object r9 = r1.d(r5, r0)
            if (r9 != r4) goto L62
        L80:
            return r4
        L81:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.auditive.app.data.local.db.SavedPlaylistDao.j(com.auditive.app.data.local.db.SavedPlaylistDao, int, dy0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static Object l(SavedPlaylistDao savedPlaylistDao, List list, dy0 dy0Var) {
        k16 k16Var;
        if (dy0Var instanceof k16) {
            k16Var = (k16) dy0Var;
            int i = k16Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                k16Var.p = i - Integer.MIN_VALUE;
            } else {
                k16Var = new k16(savedPlaylistDao, dy0Var);
            }
        } else {
            k16Var = new k16(savedPlaylistDao, dy0Var);
        }
        Object obj = k16Var.n;
        int i2 = k16Var.p;
        vz0 vz0Var = vz0.i;
        if (i2 == 0) {
            mt.R(obj);
            k16Var.i = savedPlaylistDao;
            k16Var.m = list;
            k16Var.p = 1;
            if (savedPlaylistDao.b(k16Var) != vz0Var) {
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
        list = k16Var.m;
        savedPlaylistDao = k16Var.i;
        mt.R(obj);
        k16Var.i = null;
        k16Var.m = null;
        k16Var.p = 2;
        Object objH = savedPlaylistDao.h(list, k16Var);
        return objH == vz0Var ? vz0Var : objH;
    }

    Object a(dy0 dy0Var);

    Object b(dy0 dy0Var);

    Object c(long j, dy0 dy0Var);

    Object d(long j, dy0 dy0Var);

    Object e(l16 l16Var);

    default Object f(rf5 rf5Var) {
        return j(this, 20, rf5Var);
    }

    Object g(SavedPlaylistEntity savedPlaylistEntity, dy0 dy0Var);

    Object h(List list, dy0 dy0Var);

    default Object i(List list, z10 z10Var) {
        return l(this, list, z10Var);
    }

    Object k(long j, String str, String str2, qf5 qf5Var);
}
