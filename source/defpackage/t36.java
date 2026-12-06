package defpackage;

import android.os.SystemClock;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Pair;
import kotlin.Unit;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class t36 {
    private static final j36 Companion = new j36();
    public final lg3 a;
    public final vb6 b;
    public final qg3 c;
    public final rd3 d;
    public final cn4 e;
    public long f;
    public volatile String g;
    public final uk6 h;
    public final pp5 i;
    public final ConcurrentLinkedQueue j;

    public t36(lg3 lg3Var, vb6 vb6Var, qg3 qg3Var) {
        lg3Var.getClass();
        vb6Var.getClass();
        qg3Var.getClass();
        this.a = lg3Var;
        this.b = vb6Var;
        this.c = qg3Var;
        this.d = y81.m(new b26((byte) 21));
        this.e = new cn4();
        uk6 uk6VarE = m35.e(1, 5, null);
        this.h = uk6VarE;
        this.i = new pp5(uk6VarE, null);
        this.j = new ConcurrentLinkedQueue();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005d  */
    /* JADX WARN: Code duplicated, block: B:34:0x008a  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00a0 -> B:41:0x00a3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(defpackage.dy0 r12) {
        /*
            r11 = this;
            kotlin.Unit r0 = kotlin.Unit.a
            java.util.concurrent.ConcurrentLinkedQueue r1 = r11.j
            boolean r2 = r12 instanceof defpackage.p36
            if (r2 == 0) goto L17
            r2 = r12
            p36 r2 = (defpackage.p36) r2
            int r3 = r2.n
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.n = r3
            goto L1c
        L17:
            p36 r2 = new p36
            r2.<init>(r11, r12)
        L1c:
            java.lang.Object r12 = r2.i
            vz0 r3 = defpackage.vz0.i
            int r4 = r2.n
            r5 = 1
            if (r4 == 0) goto L33
            if (r4 != r5) goto L2c
            defpackage.mt.R(r12)
            goto La3
        L2c:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ed0.l(r11)
            r11 = 0
            return r11
        L33:
            defpackage.mt.R(r12)
            boolean r12 = r1.isEmpty()
            if (r12 == 0) goto L3e
            goto Lb2
        L3e:
            qg3 r12 = r11.c
            java.lang.Object r4 = r12.a
            monitor-enter(r4)
            long r6 = r12.b     // Catch: java.lang.Throwable -> Lb3
            long r8 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> Lb3
            long r6 = r6 - r8
            r8 = 0
            int r12 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r12 >= 0) goto L51
            r6 = r8
        L51:
            monitor-exit(r4)
            int r12 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r12 <= 0) goto L57
            goto Lb2
        L57:
            boolean r12 = r1.isEmpty()
            if (r12 != 0) goto Lb2
            java.lang.Object r12 = r1.peek()
            k36 r12 = (defpackage.k36) r12
            if (r12 != 0) goto L66
            goto Lb2
        L66:
            java.lang.String r4 = r12.c
            java.lang.String r6 = "track.scrobble"
            a04 r7 = new a04
            r7.<init>()
            java.lang.String r8 = "artist"
            java.lang.String r9 = r12.a
            r7.put(r8, r9)
            java.lang.String r8 = "track"
            java.lang.String r9 = r12.b
            r7.put(r8, r9)
            java.lang.String r8 = "timestamp"
            long r9 = r12.d
            java.lang.String r12 = java.lang.String.valueOf(r9)
            r7.put(r8, r12)
            if (r4 == 0) goto L96
            boolean r12 = defpackage.wv6.f0(r4)
            if (r12 == 0) goto L91
            goto L96
        L91:
            java.lang.String r12 = "album"
            r7.put(r12, r4)
        L96:
            a04 r12 = r7.b()
            r2.n = r5
            java.lang.Object r12 = r11.c(r6, r12, r2)
            if (r12 != r3) goto La3
            return r3
        La3:
            o36 r12 = (defpackage.o36) r12
            boolean r12 = r12 instanceof defpackage.n36
            if (r12 == 0) goto Lb2
            r1.poll()
            uk6 r12 = r11.h
            r12.f(r0)
            goto L57
        Lb2:
            return r0
        Lb3:
            r11 = move-exception
            monitor-exit(r4)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t36.a(dy0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d9 A[LOOP:0: B:39:0x00d1->B:41:0x00d9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object b(String str, String str2, String str3, long j, dy0 dy0Var) throws Throwable {
        q36 q36Var;
        String str4;
        String str5;
        long j2;
        String str6;
        String str7;
        String str8;
        String str9;
        long j3;
        o36 o36Var;
        ConcurrentLinkedQueue concurrentLinkedQueue;
        if (dy0Var instanceof q36) {
            q36Var = (q36) dy0Var;
            int i = q36Var.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                q36Var.r = i - Integer.MIN_VALUE;
            } else {
                q36Var = new q36(this, dy0Var);
            }
        } else {
            q36Var = new q36(this, dy0Var);
        }
        Object objC = q36Var.p;
        int i2 = q36Var.r;
        Object obj = vz0.i;
        if (i2 == 0) {
            mt.R(objC);
            q36Var.i = str;
            q36Var.m = str2;
            q36Var.n = str3;
            q36Var.o = j;
            q36Var.r = 1;
            if (a(q36Var) != obj) {
                str4 = str2;
                str5 = str3;
                j2 = j;
                str6 = str;
            }
            return obj;
        }
        if (i2 == 1) {
            long j4 = q36Var.o;
            String str10 = q36Var.n;
            String str11 = q36Var.m;
            str6 = q36Var.i;
            mt.R(objC);
            j2 = j4;
            str5 = str10;
            str4 = str11;
        } else {
            if (i2 != 2) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j3 = q36Var.o;
            str8 = q36Var.n;
            str7 = q36Var.m;
            str9 = q36Var.i;
            mt.R(objC);
        }
        o36Var = (o36) objC;
        if (o36Var instanceof n36) {
            this.h.f(Unit.a);
            return o36Var;
        }
        if ((o36Var instanceof l36) && ((l36) o36Var).b) {
            String str12 = str7;
            k36 k36Var = new k36(str9, str12, str8, j3);
            concurrentLinkedQueue = this.j;
            concurrentLinkedQueue.add(k36Var);
            while (concurrentLinkedQueue.size() > 200) {
                concurrentLinkedQueue.poll();
            }
        }
        return o36Var;
        a04 a04Var = new a04();
        a04Var.put("artist", str6);
        a04Var.put("track", str4);
        a04Var.put("timestamp", String.valueOf(j2));
        if (str5 != null && !wv6.f0(str5)) {
            a04Var.put("album", str5);
        }
        Map mapB = a04Var.b();
        q36Var.i = str6;
        q36Var.m = str4;
        q36Var.n = str5;
        q36Var.o = j2;
        q36Var.r = 2;
        objC = c("track.scrobble", mapB, q36Var);
        if (objC != obj) {
            str7 = str4;
            str8 = str5;
            str9 = str6;
            j3 = j2;
            o36Var = (o36) objC;
            if (o36Var instanceof n36) {
                this.h.f(Unit.a);
                return o36Var;
            }
            if (o36Var instanceof l36) {
                String str13 = str7;
                k36 k36Var2 = new k36(str9, str13, str8, j3);
                concurrentLinkedQueue = this.j;
                concurrentLinkedQueue.add(k36Var2);
                while (concurrentLinkedQueue.size() > 200) {
                    concurrentLinkedQueue.poll();
                }
            }
            return o36Var;
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ee A[Catch: Exception -> 0x0045, IOException -> 0x0048, CancellationException -> 0x004b, all -> 0x01cd, TryCatch #5 {all -> 0x01cd, blocks: (B:89:0x01ad, B:91:0x01bd, B:96:0x01d0, B:98:0x01d6, B:100:0x01ee, B:103:0x01f4, B:106:0x01fc, B:108:0x0204, B:111:0x0214, B:112:0x0226, B:113:0x0228, B:116:0x022d, B:117:0x022e, B:120:0x0233, B:121:0x0234, B:122:0x0235, B:133:0x024e, B:137:0x0258, B:138:0x025c, B:142:0x0268, B:146:0x0270), top: B:160:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:101:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:103:0x01f4 A[Catch: Exception -> 0x0045, IOException -> 0x0048, CancellationException -> 0x004b, all -> 0x01cd, TryCatch #5 {all -> 0x01cd, blocks: (B:89:0x01ad, B:91:0x01bd, B:96:0x01d0, B:98:0x01d6, B:100:0x01ee, B:103:0x01f4, B:106:0x01fc, B:108:0x0204, B:111:0x0214, B:112:0x0226, B:113:0x0228, B:116:0x022d, B:117:0x022e, B:120:0x0233, B:121:0x0234, B:122:0x0235, B:133:0x024e, B:137:0x0258, B:138:0x025c, B:142:0x0268, B:146:0x0270), top: B:160:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:104:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:106:0x01fc A[Catch: Exception -> 0x0045, IOException -> 0x0048, CancellationException -> 0x004b, all -> 0x01cd, TryCatch #5 {all -> 0x01cd, blocks: (B:89:0x01ad, B:91:0x01bd, B:96:0x01d0, B:98:0x01d6, B:100:0x01ee, B:103:0x01f4, B:106:0x01fc, B:108:0x0204, B:111:0x0214, B:112:0x0226, B:113:0x0228, B:116:0x022d, B:117:0x022e, B:120:0x0233, B:121:0x0234, B:122:0x0235, B:133:0x024e, B:137:0x0258, B:138:0x025c, B:142:0x0268, B:146:0x0270), top: B:160:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0204 A[Catch: Exception -> 0x0045, IOException -> 0x0048, CancellationException -> 0x004b, all -> 0x01cd, TRY_LEAVE, TryCatch #5 {all -> 0x01cd, blocks: (B:89:0x01ad, B:91:0x01bd, B:96:0x01d0, B:98:0x01d6, B:100:0x01ee, B:103:0x01f4, B:106:0x01fc, B:108:0x0204, B:111:0x0214, B:112:0x0226, B:113:0x0228, B:116:0x022d, B:117:0x022e, B:120:0x0233, B:121:0x0234, B:122:0x0235, B:133:0x024e, B:137:0x0258, B:138:0x025c, B:142:0x0268, B:146:0x0270), top: B:160:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0214 A[Catch: Exception -> 0x0045, IOException -> 0x0048, CancellationException -> 0x004b, all -> 0x01cd, TRY_ENTER, TryCatch #5 {all -> 0x01cd, blocks: (B:89:0x01ad, B:91:0x01bd, B:96:0x01d0, B:98:0x01d6, B:100:0x01ee, B:103:0x01f4, B:106:0x01fc, B:108:0x0204, B:111:0x0214, B:112:0x0226, B:113:0x0228, B:116:0x022d, B:117:0x022e, B:120:0x0233, B:121:0x0234, B:122:0x0235, B:133:0x024e, B:137:0x0258, B:138:0x025c, B:142:0x0268, B:146:0x0270), top: B:160:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0226 A[Catch: Exception -> 0x0045, IOException -> 0x0048, CancellationException -> 0x004b, all -> 0x01cd, TryCatch #5 {all -> 0x01cd, blocks: (B:89:0x01ad, B:91:0x01bd, B:96:0x01d0, B:98:0x01d6, B:100:0x01ee, B:103:0x01f4, B:106:0x01fc, B:108:0x0204, B:111:0x0214, B:112:0x0226, B:113:0x0228, B:116:0x022d, B:117:0x022e, B:120:0x0233, B:121:0x0234, B:122:0x0235, B:133:0x024e, B:137:0x0258, B:138:0x025c, B:142:0x0268, B:146:0x0270), top: B:160:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0229  */
    /* JADX WARN: Code duplicated, block: B:122:0x0235 A[Catch: Exception -> 0x0045, IOException -> 0x0048, CancellationException -> 0x004b, all -> 0x01cd, TRY_LEAVE, TryCatch #5 {all -> 0x01cd, blocks: (B:89:0x01ad, B:91:0x01bd, B:96:0x01d0, B:98:0x01d6, B:100:0x01ee, B:103:0x01f4, B:106:0x01fc, B:108:0x0204, B:111:0x0214, B:112:0x0226, B:113:0x0228, B:116:0x022d, B:117:0x022e, B:120:0x0233, B:121:0x0234, B:122:0x0235, B:133:0x024e, B:137:0x0258, B:138:0x025c, B:142:0x0268, B:146:0x0270), top: B:160:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0256  */
    /* JADX WARN: Code duplicated, block: B:136:0x0257  */
    /* JADX WARN: Code duplicated, block: B:141:0x0266  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e2 A[Catch: all -> 0x0085, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x0085, blocks: (B:69:0x0109, B:40:0x0081, B:60:0x00e2), top: B:159:0x0081 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00e8 A[Catch: all -> 0x0142, TRY_ENTER, TryCatch #2 {all -> 0x0142, blocks: (B:67:0x0101, B:72:0x0114, B:76:0x0128, B:53:0x00c6, B:55:0x00d0, B:58:0x00da, B:63:0x00e8, B:147:0x0271), top: B:156:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:69:0x0109 A[Catch: all -> 0x0085, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x0085, blocks: (B:69:0x0109, B:40:0x0081, B:60:0x00e2), top: B:159:0x0081 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0114 A[Catch: all -> 0x0142, TRY_ENTER, TryCatch #2 {all -> 0x0142, blocks: (B:67:0x0101, B:72:0x0114, B:76:0x0128, B:53:0x00c6, B:55:0x00d0, B:58:0x00da, B:63:0x00e8, B:147:0x0271), top: B:156:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0122  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:91:0x01bd A[Catch: Exception -> 0x0045, IOException -> 0x0048, CancellationException -> 0x004b, all -> 0x01cd, TRY_LEAVE, TryCatch #5 {all -> 0x01cd, blocks: (B:89:0x01ad, B:91:0x01bd, B:96:0x01d0, B:98:0x01d6, B:100:0x01ee, B:103:0x01f4, B:106:0x01fc, B:108:0x0204, B:111:0x0214, B:112:0x0226, B:113:0x0228, B:116:0x022d, B:117:0x022e, B:120:0x0233, B:121:0x0234, B:122:0x0235, B:133:0x024e, B:137:0x0258, B:138:0x025c, B:142:0x0268, B:146:0x0270), top: B:160:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01d0 A[Catch: Exception -> 0x0045, IOException -> 0x0048, CancellationException -> 0x004b, all -> 0x01cd, TRY_ENTER, TryCatch #5 {all -> 0x01cd, blocks: (B:89:0x01ad, B:91:0x01bd, B:96:0x01d0, B:98:0x01d6, B:100:0x01ee, B:103:0x01f4, B:106:0x01fc, B:108:0x0204, B:111:0x0214, B:112:0x0226, B:113:0x0228, B:116:0x022d, B:117:0x022e, B:120:0x0233, B:121:0x0234, B:122:0x0235, B:133:0x024e, B:137:0x0258, B:138:0x025c, B:142:0x0268, B:146:0x0270), top: B:160:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01d6 A[Catch: Exception -> 0x0045, IOException -> 0x0048, CancellationException -> 0x004b, all -> 0x01cd, TryCatch #5 {all -> 0x01cd, blocks: (B:89:0x01ad, B:91:0x01bd, B:96:0x01d0, B:98:0x01d6, B:100:0x01ee, B:103:0x01f4, B:106:0x01fc, B:108:0x0204, B:111:0x0214, B:112:0x0226, B:113:0x0228, B:116:0x022d, B:117:0x022e, B:120:0x0233, B:121:0x0234, B:122:0x0235, B:133:0x024e, B:137:0x0258, B:138:0x025c, B:142:0x0268, B:146:0x0270), top: B:160:0x002e }] */
    /* JADX WARN: Instruction removed from duplicated block: B:111:0x0214, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [an4, cn4] */
    /* JADX WARN: Type inference failed for: r1v20, types: [an4] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v3, types: [an4] */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r3v0, types: [qg3] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14, types: [an4] */
    /* JADX WARN: Type inference failed for: r5v15, types: [an4] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2, types: [cy0, dy0, r36] */
    /* JADX WARN: Type inference failed for: r5v20, types: [an4] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v4, types: [an4] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [an4] */
    /* JADX WARN: Type inference failed for: r7v7, types: [an4] */
    /* JADX WARN: Type inference failed for: r8v11, types: [lg3] */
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
    public final Object c(String str, Map map, dy0 dy0Var) throws Throwable {
        ?? r36Var;
        Object obj;
        ?? r5;
        Map map2;
        String str2;
        ?? r1;
        ?? r7;
        Map map3;
        String str3;
        za6 za6Var;
        Object objB;
        za6 za6Var2;
        ?? r8;
        String str4;
        Map map4;
        long jElapsedRealtime;
        ?? r2;
        za6 za6Var3;
        ?? r6;
        Object objB2;
        ?? r9;
        Object l36Var;
        String message;
        ?? r10;
        sw5 sw5Var;
        vw5 vw5Var;
        Object obj2;
        JsonPrimitive jsonPrimitive;
        Integer numF;
        String str5 = "Could not reach Last.fm";
        ?? r3 = this.c;
        if (dy0Var instanceof r36) {
            r36 r36Var2 = (r36) dy0Var;
            int i = r36Var2.s;
            if ((i & Integer.MIN_VALUE) != 0) {
                r36Var2.s = i - Integer.MIN_VALUE;
                r36Var = r36Var2;
            } else {
                r36Var = new r36(this, dy0Var);
            }
        } else {
            r36Var = new r36(this, dy0Var);
        }
        Object obj3 = r36Var.q;
        vz0 vz0Var = vz0.i;
        int i2 = r36Var.s;
        try {
            try {
                if (i2 == 0) {
                    mt.R(obj3);
                    ?? r4 = this.e;
                    r36Var.i = str;
                    map2 = map;
                    r36Var.m = map2;
                    r36Var.n = r4;
                    r36Var.s = 1;
                    if (r4.c(r36Var) != vz0Var) {
                        str2 = str;
                        r1 = r4;
                    }
                    return vz0Var;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        an4 an4Var = r36Var.n;
                        map3 = r36Var.m;
                        str3 = r36Var.i;
                        try {
                            mt.R(obj3);
                            r7 = an4Var;
                            try {
                                za6Var = (za6) obj3;
                                if (!wv6.f0(za6Var.a) && !wv6.f0(za6Var.b)) {
                                    if (wv6.f0(za6Var.c)) {
                                        m36 m36Var = m36.a;
                                        r7.e(null);
                                        return m36Var;
                                    }
                                    r36Var.i = str3;
                                    r36Var.m = map3;
                                    r36Var.n = r7;
                                    r36Var.o = za6Var;
                                    r36Var.s = 3;
                                    objB = r3.b(25000L, r36Var);
                                    if (objB == vz0Var) {
                                        za6Var2 = za6Var;
                                        obj3 = objB;
                                        r8 = r7;
                                        str4 = str3;
                                        map4 = map3;
                                        if (!((Boolean) obj3).booleanValue()) {
                                            l36 l36Var2 = new l36("Rate limit cooldown active — queued for retry", true);
                                            r8.e(null);
                                            return l36Var2;
                                        }
                                        jElapsedRealtime = SystemClock.elapsedRealtime() - this.f;
                                        if (1 <= jElapsedRealtime) {
                                        }
                                        r1 = r8;
                                        LinkedHashMap linkedHashMapP = r04.P(map4, r04.L(new Pair("method", str4), new Pair("sk", za6Var2.c), new Pair("api_key", za6Var2.a)));
                                        gt5 gt5Var = sg3.a;
                                        LinkedHashMap linkedHashMapP2 = r04.P(linkedHashMapP, r04.L(new Pair("api_sig", sg3.a(za6Var2.b, linkedHashMapP)), new Pair("format", "json")));
                                        ?? r11 = this.a;
                                        r36Var.i = null;
                                        r36Var.m = null;
                                        r36Var.n = r1;
                                        r36Var.o = null;
                                        r36Var.p = jElapsedRealtime;
                                        r36Var.s = 5;
                                        objB2 = r11.b(linkedHashMapP2, r36Var);
                                        if (objB2 != vz0Var) {
                                            r9 = r1;
                                            obj3 = objB2;
                                            sw5Var = (sw5) obj3;
                                            this.f = SystemClock.elapsedRealtime();
                                            if (sw5Var.a.o == 429) {
                                                r3.a();
                                                l36 l36Var3 = new l36("Last.fm rate limited (429)", true);
                                                r9.e(null);
                                                return l36Var3;
                                            }
                                            vw5Var = (vw5) sw5Var.b;
                                            if (vw5Var != null) {
                                                l36 l36Var4 = new l36("Empty response from Last.fm");
                                                r9.e(null);
                                                return l36Var4;
                                            }
                                            obj2 = kd3.h(this.d.d(vw5Var.n())).get((Object) "error");
                                            if (obj2 instanceof JsonPrimitive) {
                                                jsonPrimitive = (JsonPrimitive) obj2;
                                            } else {
                                                jsonPrimitive = null;
                                            }
                                            if (jsonPrimitive != null) {
                                                numF = kd3.f(jsonPrimitive);
                                            } else {
                                                numF = null;
                                            }
                                            if (numF != null) {
                                                synchronized (r3.a) {
                                                    r3.b = 0L;
                                                    l36Var = n36.a;
                                                    r10 = r9;
                                                }
                                            } else {
                                                if (numF.intValue() == 29) {
                                                    r3.a();
                                                    l36 l36Var5 = new l36("Last.fm rate limited (error 29)", true);
                                                    r9.e(null);
                                                    return l36Var5;
                                                }
                                                l36Var = new l36("Last.fm error " + numF);
                                                r10 = r9;
                                            }
                                            r10.e(null);
                                            return l36Var;
                                        }
                                    }
                                    return vz0Var;
                                }
                                l36 l36Var6 = new l36("API credentials missing");
                                r7.e(null);
                                return l36Var6;
                            } catch (Throwable th) {
                                th = th;
                                r36Var = r7;
                                obj = null;
                                r5 = r36Var;
                                r5.e(obj);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r6 = an4Var;
                        }
                    } else if (i2 == 3) {
                        za6 za6Var4 = r36Var.o;
                        an4 an4Var2 = r36Var.n;
                        map3 = r36Var.m;
                        str3 = r36Var.i;
                        try {
                            mt.R(obj3);
                            za6Var2 = za6Var4;
                            r8 = an4Var2;
                            str4 = str3;
                            map4 = map3;
                            if (!((Boolean) obj3).booleanValue()) {
                                l36 l36Var7 = new l36("Rate limit cooldown active — queued for retry", true);
                                r8.e(null);
                                return l36Var7;
                            }
                            jElapsedRealtime = SystemClock.elapsedRealtime() - this.f;
                            if (1 <= jElapsedRealtime || jElapsedRealtime >= 700) {
                                r1 = r8;
                                LinkedHashMap linkedHashMapP3 = r04.P(map4, r04.L(new Pair("method", str4), new Pair("sk", za6Var2.c), new Pair("api_key", za6Var2.a)));
                                gt5 gt5Var2 = sg3.a;
                                LinkedHashMap linkedHashMapP4 = r04.P(linkedHashMapP3, r04.L(new Pair("api_sig", sg3.a(za6Var2.b, linkedHashMapP3)), new Pair("format", "json")));
                                ?? r12 = this.a;
                                r36Var.i = null;
                                r36Var.m = null;
                                r36Var.n = r1;
                                r36Var.o = null;
                                r36Var.p = jElapsedRealtime;
                                r36Var.s = 5;
                                objB2 = r12.b(linkedHashMapP4, r36Var);
                                if (objB2 != vz0Var) {
                                    r9 = r1;
                                    obj3 = objB2;
                                    sw5Var = (sw5) obj3;
                                    this.f = SystemClock.elapsedRealtime();
                                    if (sw5Var.a.o == 429) {
                                        r3.a();
                                        l36 l36Var8 = new l36("Last.fm rate limited (429)", true);
                                        r9.e(null);
                                        return l36Var8;
                                    }
                                    vw5Var = (vw5) sw5Var.b;
                                    if (vw5Var != null) {
                                        l36 l36Var9 = new l36("Empty response from Last.fm");
                                        r9.e(null);
                                        return l36Var9;
                                    }
                                    obj2 = kd3.h(this.d.d(vw5Var.n())).get((Object) "error");
                                    if (obj2 instanceof JsonPrimitive) {
                                        jsonPrimitive = (JsonPrimitive) obj2;
                                    } else {
                                        jsonPrimitive = null;
                                    }
                                    if (jsonPrimitive != null) {
                                        numF = kd3.f(jsonPrimitive);
                                    } else {
                                        numF = null;
                                    }
                                    if (numF != null) {
                                        synchronized (r3.a) {
                                            r3.b = 0L;
                                            l36Var = n36.a;
                                            r10 = r9;
                                        }
                                    } else {
                                        if (numF.intValue() == 29) {
                                            r3.a();
                                            l36 l36Var10 = new l36("Last.fm rate limited (error 29)", true);
                                            r9.e(null);
                                            return l36Var10;
                                        }
                                        l36Var = new l36("Last.fm error " + numF);
                                        r10 = r9;
                                    }
                                    r10.e(null);
                                    return l36Var;
                                }
                            } else {
                                r36Var.i = str4;
                                r36Var.m = map4;
                                r36Var.n = r8;
                                r36Var.o = za6Var2;
                                r36Var.p = jElapsedRealtime;
                                r36Var.s = 4;
                                if (jb1.r(700 - jElapsedRealtime, r36Var) != vz0Var) {
                                    r2 = r8;
                                    za6Var3 = za6Var2;
                                    za6Var2 = za6Var3;
                                    r1 = r2;
                                    LinkedHashMap linkedHashMapP5 = r04.P(map4, r04.L(new Pair("method", str4), new Pair("sk", za6Var2.c), new Pair("api_key", za6Var2.a)));
                                    gt5 gt5Var3 = sg3.a;
                                    LinkedHashMap linkedHashMapP6 = r04.P(linkedHashMapP5, r04.L(new Pair("api_sig", sg3.a(za6Var2.b, linkedHashMapP5)), new Pair("format", "json")));
                                    ?? r13 = this.a;
                                    r36Var.i = null;
                                    r36Var.m = null;
                                    r36Var.n = r1;
                                    r36Var.o = null;
                                    r36Var.p = jElapsedRealtime;
                                    r36Var.s = 5;
                                    objB2 = r13.b(linkedHashMapP6, r36Var);
                                    if (objB2 != vz0Var) {
                                        r9 = r1;
                                        obj3 = objB2;
                                        sw5Var = (sw5) obj3;
                                        this.f = SystemClock.elapsedRealtime();
                                        if (sw5Var.a.o == 429) {
                                            r3.a();
                                            l36 l36Var11 = new l36("Last.fm rate limited (429)", true);
                                            r9.e(null);
                                            return l36Var11;
                                        }
                                        vw5Var = (vw5) sw5Var.b;
                                        if (vw5Var != null) {
                                            l36 l36Var12 = new l36("Empty response from Last.fm");
                                            r9.e(null);
                                            return l36Var12;
                                        }
                                        obj2 = kd3.h(this.d.d(vw5Var.n())).get((Object) "error");
                                        if (obj2 instanceof JsonPrimitive) {
                                            jsonPrimitive = (JsonPrimitive) obj2;
                                        } else {
                                            jsonPrimitive = null;
                                        }
                                        if (jsonPrimitive != null) {
                                            numF = kd3.f(jsonPrimitive);
                                        } else {
                                            numF = null;
                                        }
                                        if (numF != null) {
                                            synchronized (r3.a) {
                                                r3.b = 0L;
                                                l36Var = n36.a;
                                                r10 = r9;
                                            }
                                        } else {
                                            if (numF.intValue() == 29) {
                                                r3.a();
                                                l36 l36Var13 = new l36("Last.fm rate limited (error 29)", true);
                                                r9.e(null);
                                                return l36Var13;
                                            }
                                            l36Var = new l36("Last.fm error " + numF);
                                            r10 = r9;
                                        }
                                        r10.e(null);
                                        return l36Var;
                                    }
                                }
                            }
                            return vz0Var;
                        } catch (Throwable th3) {
                            th = th3;
                            r6 = an4Var2;
                        }
                    } else if (i2 == 4) {
                        jElapsedRealtime = r36Var.p;
                        za6Var3 = r36Var.o;
                        an4 an4Var3 = r36Var.n;
                        map4 = r36Var.m;
                        str4 = r36Var.i;
                        try {
                            mt.R(obj3);
                            r2 = an4Var3;
                            za6Var2 = za6Var3;
                            r1 = r2;
                            try {
                                LinkedHashMap linkedHashMapP7 = r04.P(map4, r04.L(new Pair("method", str4), new Pair("sk", za6Var2.c), new Pair("api_key", za6Var2.a)));
                                gt5 gt5Var4 = sg3.a;
                                LinkedHashMap linkedHashMapP8 = r04.P(linkedHashMapP7, r04.L(new Pair("api_sig", sg3.a(za6Var2.b, linkedHashMapP7)), new Pair("format", "json")));
                                ?? r14 = this.a;
                                r36Var.i = null;
                                r36Var.m = null;
                                r36Var.n = r1;
                                r36Var.o = null;
                                r36Var.p = jElapsedRealtime;
                                r36Var.s = 5;
                                objB2 = r14.b(linkedHashMapP8, r36Var);
                                if (objB2 != vz0Var) {
                                    r9 = r1;
                                    obj3 = objB2;
                                    sw5Var = (sw5) obj3;
                                    this.f = SystemClock.elapsedRealtime();
                                    if (sw5Var.a.o == 429) {
                                        r3.a();
                                        l36 l36Var14 = new l36("Last.fm rate limited (429)", true);
                                        r9.e(null);
                                        return l36Var14;
                                    }
                                    vw5Var = (vw5) sw5Var.b;
                                    if (vw5Var != null) {
                                        l36 l36Var15 = new l36("Empty response from Last.fm");
                                        r9.e(null);
                                        return l36Var15;
                                    }
                                    obj2 = kd3.h(this.d.d(vw5Var.n())).get((Object) "error");
                                    if (obj2 instanceof JsonPrimitive) {
                                        jsonPrimitive = (JsonPrimitive) obj2;
                                    } else {
                                        jsonPrimitive = null;
                                    }
                                    if (jsonPrimitive != null) {
                                        numF = kd3.f(jsonPrimitive);
                                    } else {
                                        numF = null;
                                    }
                                    if (numF != null) {
                                        synchronized (r3.a) {
                                            r3.b = 0L;
                                            l36Var = n36.a;
                                            r10 = r9;
                                        }
                                    } else {
                                        if (numF.intValue() == 29) {
                                            r3.a();
                                            l36 l36Var16 = new l36("Last.fm rate limited (error 29)", true);
                                            r9.e(null);
                                            return l36Var16;
                                        }
                                        l36Var = new l36("Last.fm error " + numF);
                                        r10 = r9;
                                    }
                                    r10.e(null);
                                    return l36Var;
                                }
                                return vz0Var;
                            } catch (IOException e) {
                                e = e;
                                r6 = r1;
                                String message2 = e.getMessage();
                                l36Var = new l36(message2 != null ? message2 : "Could not reach Last.fm", true);
                                r10 = r6;
                            } catch (CancellationException e2) {
                                throw e2;
                            } catch (Exception e3) {
                                e = e3;
                                r6 = r1;
                                message = e.getMessage();
                                if (message == null) {
                                    str5 = message;
                                }
                                l36Var = new l36(str5);
                                r10 = r6;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            r6 = an4Var3;
                        }
                    } else {
                        if (i2 != 5) {
                            ed0.l("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        r6 = r36Var.n;
                        try {
                            try {
                                mt.R(obj3);
                                r9 = r6;
                                sw5Var = (sw5) obj3;
                                this.f = SystemClock.elapsedRealtime();
                                if (sw5Var.a.o == 429) {
                                    r3.a();
                                    l36 l36Var17 = new l36("Last.fm rate limited (429)", true);
                                    r9.e(null);
                                    return l36Var17;
                                }
                                vw5Var = (vw5) sw5Var.b;
                                if (vw5Var != null) {
                                    l36 l36Var18 = new l36("Empty response from Last.fm");
                                    r9.e(null);
                                    return l36Var18;
                                }
                                obj2 = kd3.h(this.d.d(vw5Var.n())).get((Object) "error");
                                if (obj2 instanceof JsonPrimitive) {
                                    jsonPrimitive = (JsonPrimitive) obj2;
                                } else {
                                    jsonPrimitive = null;
                                }
                                if (jsonPrimitive != null) {
                                    numF = kd3.f(jsonPrimitive);
                                } else {
                                    numF = null;
                                }
                                if (numF != null) {
                                    synchronized (r3.a) {
                                        r3.b = 0L;
                                    }
                                    l36Var = n36.a;
                                    r10 = r9;
                                } else {
                                    if (numF.intValue() == 29) {
                                        r3.a();
                                        l36 l36Var19 = new l36("Last.fm rate limited (error 29)", true);
                                        r9.e(null);
                                        return l36Var19;
                                    }
                                    l36Var = new l36("Last.fm error " + numF);
                                    r10 = r9;
                                }
                                r10.e(null);
                                return l36Var;
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        } catch (IOException e4) {
                            e = e4;
                            String message3 = e.getMessage();
                            l36Var = new l36(message3 != null ? message3 : "Could not reach Last.fm", true);
                            r10 = r6;
                        } catch (CancellationException e5) {
                            throw e5;
                        } catch (Exception e6) {
                            e = e6;
                            message = e.getMessage();
                            if (message == null) {
                                str5 = message;
                            }
                            l36Var = new l36(str5);
                            r10 = r6;
                        }
                    }
                    obj = null;
                    r5 = r6;
                    r5.e(obj);
                    throw th;
                }
                an4 an4Var4 = r36Var.n;
                map2 = r36Var.m;
                str2 = r36Var.i;
                mt.R(obj3);
                r1 = an4Var4;
                rp5 rp5Var = this.b.b;
                r36Var.i = str2;
                r36Var.m = map2;
                r36Var.n = r1;
                r36Var.s = 2;
                Object objV = be1.V(rp5Var, r36Var);
                if (objV != vz0Var) {
                    r7 = r1;
                    obj3 = objV;
                    map3 = map2;
                    str3 = str2;
                    za6Var = (za6) obj3;
                    if (!wv6.f0(za6Var.a)) {
                        if (wv6.f0(za6Var.c)) {
                            m36 m36Var2 = m36.a;
                            r7.e(null);
                            return m36Var2;
                        }
                        r36Var.i = str3;
                        r36Var.m = map3;
                        r36Var.n = r7;
                        r36Var.o = za6Var;
                        r36Var.s = 3;
                        objB = r3.b(25000L, r36Var);
                        if (objB == vz0Var) {
                            za6Var2 = za6Var;
                            obj3 = objB;
                            r8 = r7;
                            str4 = str3;
                            map4 = map3;
                            if (!((Boolean) obj3).booleanValue()) {
                                l36 l36Var20 = new l36("Rate limit cooldown active — queued for retry", true);
                                r8.e(null);
                                return l36Var20;
                            }
                            jElapsedRealtime = SystemClock.elapsedRealtime() - this.f;
                            if (1 <= jElapsedRealtime) {
                            }
                            r1 = r8;
                            LinkedHashMap linkedHashMapP9 = r04.P(map4, r04.L(new Pair("method", str4), new Pair("sk", za6Var2.c), new Pair("api_key", za6Var2.a)));
                            gt5 gt5Var5 = sg3.a;
                            LinkedHashMap linkedHashMapP10 = r04.P(linkedHashMapP9, r04.L(new Pair("api_sig", sg3.a(za6Var2.b, linkedHashMapP9)), new Pair("format", "json")));
                            ?? r15 = this.a;
                            r36Var.i = null;
                            r36Var.m = null;
                            r36Var.n = r1;
                            r36Var.o = null;
                            r36Var.p = jElapsedRealtime;
                            r36Var.s = 5;
                            objB2 = r15.b(linkedHashMapP10, r36Var);
                            if (objB2 != vz0Var) {
                                r9 = r1;
                                obj3 = objB2;
                                sw5Var = (sw5) obj3;
                                this.f = SystemClock.elapsedRealtime();
                                if (sw5Var.a.o == 429) {
                                    r3.a();
                                    l36 l36Var110 = new l36("Last.fm rate limited (429)", true);
                                    r9.e(null);
                                    return l36Var110;
                                }
                                vw5Var = (vw5) sw5Var.b;
                                if (vw5Var != null) {
                                    l36 l36Var111 = new l36("Empty response from Last.fm");
                                    r9.e(null);
                                    return l36Var111;
                                }
                                obj2 = kd3.h(this.d.d(vw5Var.n())).get((Object) "error");
                                if (obj2 instanceof JsonPrimitive) {
                                    jsonPrimitive = (JsonPrimitive) obj2;
                                } else {
                                    jsonPrimitive = null;
                                }
                                if (jsonPrimitive != null) {
                                    numF = kd3.f(jsonPrimitive);
                                } else {
                                    numF = null;
                                }
                                if (numF != null) {
                                    synchronized (r3.a) {
                                        r3.b = 0L;
                                        l36Var = n36.a;
                                        r10 = r9;
                                    }
                                } else {
                                    if (numF.intValue() == 29) {
                                        r3.a();
                                        l36 l36Var112 = new l36("Last.fm rate limited (error 29)", true);
                                        r9.e(null);
                                        return l36Var112;
                                    }
                                    l36Var = new l36("Last.fm error " + numF);
                                    r10 = r9;
                                }
                                r10.e(null);
                                return l36Var;
                            }
                        }
                    }
                    l36 l36Var21 = new l36("API credentials missing");
                    r7.e(null);
                    return l36Var21;
                }
                return vz0Var;
            } catch (Throwable th6) {
                th = th6;
                r36Var = r1;
                obj = null;
                r5 = r36Var;
                r5.e(obj);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, String str2, String str3, dy0 dy0Var) throws Throwable {
        s36 s36Var;
        String str4;
        if (dy0Var instanceof s36) {
            s36Var = (s36) dy0Var;
            int i = s36Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                s36Var.o = i - Integer.MIN_VALUE;
            } else {
                s36Var = new s36(this, dy0Var);
            }
        } else {
            s36Var = new s36(this, dy0Var);
        }
        Object obj = s36Var.m;
        Object obj2 = vz0.i;
        int i2 = s36Var.o;
        if (i2 == 0) {
            mt.R(obj);
            Locale locale = Locale.ROOT;
            String lowerCase = str.toLowerCase(locale);
            lowerCase.getClass();
            String string = wv6.I0(lowerCase).toString();
            String lowerCase2 = str2.toLowerCase(locale);
            lowerCase2.getClass();
            String strA = g21.A(string, "|", wv6.I0(lowerCase2).toString());
            if (strA.equals(this.g)) {
                return n36.a;
            }
            a04 a04Var = new a04();
            a04Var.put("artist", str);
            a04Var.put("track", str2);
            if (str3 != null && !wv6.f0(str3)) {
                a04Var.put("album", str3);
            }
            Map mapB = a04Var.b();
            s36Var.i = strA;
            s36Var.o = 1;
            Object objC = c("track.updateNowPlaying", mapB, s36Var);
            if (objC == obj2) {
                return obj2;
            }
            obj = objC;
            str4 = strA;
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str4 = s36Var.i;
            mt.R(obj);
        }
        o36 o36Var = (o36) obj;
        if (o36Var instanceof n36) {
            this.g = str4;
        }
        return o36Var;
    }
}
