package defpackage;

import com.auditive.app.data.local.db.RelatedGraphDao;
import com.auditive.app.data.local.db.RelatedGraphEdgeEntity;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fu5 {
    private static final au5 Companion = new au5();
    public final o63 a;
    public final RelatedGraphDao b;
    public final uz0 c;
    public final ConcurrentHashMap d;
    public final cn4 e;
    public final AtomicBoolean f;

    public fu5(o63 o63Var, RelatedGraphDao relatedGraphDao, uz0 uz0Var) {
        o63Var.getClass();
        relatedGraphDao.getClass();
        uz0Var.getClass();
        this.a = o63Var;
        this.b = relatedGraphDao;
        this.c = uz0Var;
        this.d = new ConcurrentHashMap();
        this.e = new cn4();
        this.f = new AtomicBoolean(true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(int i, dy0 dy0Var, String str) {
        bu5 bu5Var;
        if (dy0Var instanceof bu5) {
            bu5Var = (bu5) dy0Var;
            int i2 = bu5Var.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bu5Var.q = i2 - Integer.MIN_VALUE;
            } else {
                bu5Var = new bu5(this, dy0Var);
            }
        } else {
            bu5Var = new bu5(this, dy0Var);
        }
        Object objX0 = bu5Var.o;
        int i3 = bu5Var.q;
        Object obj = vz0.i;
        try {
            if (i3 == 0) {
                mt.R(objX0);
                o63 o63Var = this.a;
                bu5Var.i = str;
                bu5Var.n = i;
                bu5Var.q = 1;
                o63Var.getClass();
                n91 n91Var = wg1.a;
                objX0 = ua3.x0(e81.n, new zf1(str, i, o63Var, (cy0) null), bu5Var);
                if (objX0 == obj) {
                }
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                List list = bu5Var.m;
                mt.R(objX0);
                return list;
            }
            i = bu5Var.n;
            str = bu5Var.i;
            mt.R(objX0);
            List list2 = (List) objX0;
            bu5Var.i = null;
            bu5Var.m = list2;
            bu5Var.n = i;
            bu5Var.q = 2;
            return c(str, list2, bu5Var) == obj ? obj : list2;
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b2 A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #1 {all -> 0x004c, blocks: (B:22:0x0047, B:42:0x00aa, B:44:0x00b2, B:27:0x0056), top: B:53:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [fu5] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2, types: [an4] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [an4] */
    /* JADX WARN: Type inference failed for: r2v7, types: [an4] */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final Object b(long j, int i, dy0 dy0Var) throws Throwable {
        cu5 cu5Var;
        an4 an4Var;
        long j2;
        int i2;
        long j3;
        Object objB;
        int i3;
        long j4;
        ?? r14;
        ?? r2;
        if (dy0Var instanceof cu5) {
            cu5Var = (cu5) dy0Var;
            int i4 = cu5Var.q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                cu5Var.q = i4 - Integer.MIN_VALUE;
            } else {
                cu5Var = new cu5(this, dy0Var);
            }
        } else {
            cu5Var = new cu5(this, dy0Var);
        }
        Object obj = cu5Var.o;
        ?? r3 = cu5Var.q;
        RelatedGraphDao relatedGraphDao = this.b;
        vz0 vz0Var = vz0.i;
        try {
            try {
                if (r3 == 0) {
                    mt.R(obj);
                    an4Var = this.e;
                    cu5Var.n = an4Var;
                    j2 = j;
                    cu5Var.i = j2;
                    i2 = i;
                    cu5Var.m = i2;
                    cu5Var.q = 1;
                    if (an4Var.c(cu5Var) != vz0Var) {
                    }
                    return vz0Var;
                }
                if (r3 == 1) {
                    int i5 = cu5Var.m;
                    j2 = cu5Var.i;
                    an4 an4Var2 = cu5Var.n;
                    mt.R(obj);
                    i2 = i5;
                    an4Var = an4Var2;
                } else {
                    if (r3 == 2) {
                        int i6 = cu5Var.m;
                        j3 = cu5Var.i;
                        an4 an4Var3 = cu5Var.n;
                        mt.R(obj);
                        i2 = i6;
                        an4Var = an4Var3;
                        cu5Var.n = an4Var;
                        cu5Var.i = j3;
                        cu5Var.m = i2;
                        cu5Var.q = 3;
                        objB = relatedGraphDao.b(cu5Var);
                        if (objB != vz0Var) {
                            r3 = an4Var;
                            i3 = i2;
                            obj = objB;
                            j4 = j3;
                            r2 = r3;
                            if (((Number) obj).intValue() > i3) {
                                cu5Var.n = r3;
                                cu5Var.i = j4;
                                cu5Var.m = i3;
                                cu5Var.q = 4;
                                if (relatedGraphDao.f(i3, cu5Var) != vz0Var) {
                                    r14 = r3;
                                }
                            }
                            r2.e(null);
                            return Unit.a;
                        }
                        return vz0Var;
                    }
                    if (r3 == 3) {
                        i3 = cu5Var.m;
                        j4 = cu5Var.i;
                        an4 an4Var4 = cu5Var.n;
                        mt.R(obj);
                        r3 = an4Var4;
                        r2 = r3;
                        if (((Number) obj).intValue() > i3) {
                            cu5Var.n = r3;
                            cu5Var.i = j4;
                            cu5Var.m = i3;
                            cu5Var.q = 4;
                            if (relatedGraphDao.f(i3, cu5Var) != vz0Var) {
                                r14 = r3;
                            }
                            return vz0Var;
                        }
                        r2.e(null);
                        return Unit.a;
                    }
                    if (r3 != 4) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    an4 an4Var5 = cu5Var.n;
                    mt.R(obj);
                    r14 = an4Var5;
                }
                r2 = r14;
                r2.e(null);
                return Unit.a;
                long j5 = j2 - 7776000000L;
                cu5Var.n = an4Var;
                cu5Var.i = j2;
                cu5Var.m = i2;
                cu5Var.q = 2;
                if (relatedGraphDao.d(j5, cu5Var) != vz0Var) {
                    j3 = j2;
                    cu5Var.n = an4Var;
                    cu5Var.i = j3;
                    cu5Var.m = i2;
                    cu5Var.q = 3;
                    objB = relatedGraphDao.b(cu5Var);
                    if (objB != vz0Var) {
                        r3 = an4Var;
                        i3 = i2;
                        obj = objB;
                        j4 = j3;
                        r2 = r3;
                        if (((Number) obj).intValue() > i3) {
                            cu5Var.n = r3;
                            cu5Var.i = j4;
                            cu5Var.m = i3;
                            cu5Var.q = 4;
                            if (relatedGraphDao.f(i3, cu5Var) != vz0Var) {
                                r14 = r3;
                                r2 = r14;
                            }
                        }
                        r2.e(null);
                        return Unit.a;
                    }
                }
                return vz0Var;
            } catch (Throwable th) {
                th = th;
                this.e(null);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            this = r3;
            this.e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x014a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.String, java.util.List] */
    public final Object c(String str, List list, dy0 dy0Var) throws Throwable {
        du5 du5Var;
        long jCurrentTimeMillis;
        String str2;
        List<kw7> list2;
        ?? r1;
        long j;
        Object objB;
        if (dy0Var instanceof du5) {
            du5Var = (du5) dy0Var;
            int i = du5Var.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                du5Var.q = i - Integer.MIN_VALUE;
            } else {
                du5Var = new du5(this, dy0Var);
            }
        } else {
            du5Var = new du5(this, dy0Var);
        }
        Object obj = du5Var.o;
        int i2 = du5Var.q;
        RelatedGraphDao relatedGraphDao = this.b;
        boolean z = true;
        Object obj2 = vz0.i;
        if (i2 == 0) {
            mt.R(obj);
            if (!list.isEmpty()) {
                jCurrentTimeMillis = System.currentTimeMillis();
                du5Var.i = str;
                du5Var.m = list;
                du5Var.n = jCurrentTimeMillis;
                du5Var.q = 1;
                Object objA = relatedGraphDao.a(ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE, du5Var, str);
                if (objA != obj2) {
                    str2 = str;
                    list2 = list;
                    obj = objA;
                }
                return obj2;
            }
            return Unit.a;
        }
        if (i2 == 1) {
            jCurrentTimeMillis = du5Var.n;
            list2 = du5Var.m;
            String str3 = du5Var.i;
            mt.R(obj);
            str2 = str3;
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    mt.R(obj);
                    return obj;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = du5Var.n;
            mt.R(obj);
            r1 = 0;
        }
        du5Var.i = r1;
        du5Var.m = r1;
        du5Var.n = j;
        du5Var.q = 3;
        objB = b(j, 100000, du5Var);
        if (objB != obj2) {
            return obj2;
        }
        return objB;
        long j2 = jCurrentTimeMillis;
        List list3 = (List) obj;
        list3.getClass();
        list2.getClass();
        str2.getClass();
        int iJ = r04.J(pn0.S(list3, 10));
        if (iJ < 16) {
            iJ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ);
        for (Object obj3 : list3) {
            linkedHashMap.put(((RelatedGraphEdgeEntity) obj3).getRelatedVideoId(), obj3);
        }
        ArrayList arrayList = new ArrayList(pn0.S(list2, 10));
        for (kw7 kw7Var : list2) {
            RelatedGraphEdgeEntity relatedGraphEdgeEntity = (RelatedGraphEdgeEntity) linkedHashMap.get(kw7Var.a);
            boolean z2 = z;
            arrayList.add(new RelatedGraphEdgeEntity(str2, kw7Var.a, kw7Var.b, kw7Var.c, kw7Var.d, kw7Var.e, kw7Var.f, (relatedGraphEdgeEntity != null ? relatedGraphEdgeEntity.getSeenCount() : 0) + 1, relatedGraphEdgeEntity != null ? relatedGraphEdgeEntity.getFirstSeenAtMillis() : j2, j2));
            z = z2;
        }
        if (!arrayList.isEmpty()) {
            r1 = 0;
            du5Var.i = null;
            du5Var.m = null;
            du5Var.n = j2;
            du5Var.q = 2;
            if (relatedGraphDao.c(arrayList, du5Var) != obj2) {
                j = j2;
                du5Var.i = r1;
                du5Var.m = r1;
                du5Var.n = j;
                du5Var.q = 3;
                objB = b(j, 100000, du5Var);
                if (objB != obj2) {
                    return objB;
                }
            }
            return obj2;
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d0 A[LOOP:0: B:38:0x00ca->B:40:0x00d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:45:0x010a  */
    /* JADX WARN: Code duplicated, block: B:48:0x010f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0110 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0111  */
    /* JADX WARN: Code duplicated, block: B:52:0x0117  */
    /* JADX WARN: Code duplicated, block: B:59:0x012e  */
    /* JADX WARN: Code duplicated, block: B:62:0x013f  */
    /* JADX WARN: Code duplicated, block: B:65:0x014a  */
    /* JADX WARN: Code duplicated, block: B:66:0x014f  */
    /* JADX WARN: Code duplicated, block: B:69:0x015d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0125, code lost:
    
        if (r2 == r12) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(java.lang.String r24, int r25, boolean r26, defpackage.dy0 r27) {
        /*
            Method dump skipped, instruction units count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu5.d(java.lang.String, int, boolean, dy0):java.lang.Object");
    }
}
