package defpackage;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ci2 extends uy6 implements gg2 {
    public final /* synthetic */ dj2 A;
    public final /* synthetic */ int B;
    public u27 i;
    public Set m;
    public Set n;
    public Set o;
    public Map p;
    public Object q;
    public Object r;
    public Object s;
    public String t;
    public List u;
    public boolean v;
    public boolean w;
    public byte x;
    public /* synthetic */ Object y;
    public final /* synthetic */ mj2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci2(mj2 mj2Var, dj2 dj2Var, int i, cy0 cy0Var) {
        super(2, cy0Var);
        this.z = mj2Var;
        this.A = dj2Var;
        this.B = i;
    }

    public static final boolean k(Set set, Set set2, Set set3, Map map, nk2 nk2Var) {
        String string = wv6.I0(nk2Var.a).toString();
        String string2 = wv6.I0(nk2Var.b).toString();
        if (wv6.f0(string) || wv6.f0(string2)) {
            return false;
        }
        String lowerCase = nk2Var.b().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (set.contains(lowerCase)) {
            return false;
        }
        String strH = qk2.h(nk2Var);
        if (strH != null && set2.contains(strH)) {
            return false;
        }
        String strE = x67.e(string2);
        String strE2 = x67.e(string);
        String strE3 = x67.e(x67.a(string));
        if (set3.contains(strE2 + "|" + strE)) {
            return false;
        }
        if (set3.contains(strE3 + "|" + strE)) {
            return false;
        }
        Set set4 = (Set) map.get(strE);
        Set set5 = set4;
        if (set5 == null || set5.isEmpty()) {
            return true;
        }
        if (set4.contains(strE3)) {
            return false;
        }
        Iterator it = set4.iterator();
        while (it.hasNext()) {
            if (x67.f(strE3, (String) it.next()) >= 80) {
                return false;
            }
        }
        return true;
    }

    public static final void l(Set set, Set set2, Set set3, Map map, String str, String str2, String str3, String str4) {
        String string = wv6.I0(str).toString();
        String string2 = wv6.I0(str2).toString();
        if (wv6.f0(string) && wv6.f0(string2)) {
            return;
        }
        if (str4 != null) {
            String lowerCase = str4.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            set.add(lowerCase);
        } else {
            String lowerCase2 = g21.o(string, "|", string2).toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            set.add(lowerCase2);
        }
        if (str3 != null && !wv6.f0(str3)) {
            set2.add(str3);
        }
        String strE = x67.e(string2);
        String strE2 = x67.e(string);
        String strE3 = x67.e(x67.a(string));
        if (!wv6.f0(strE2) && !wv6.f0(strE)) {
            set3.add(strE2 + "|" + strE);
        }
        if (wv6.f0(strE3) || wv6.f0(strE)) {
            return;
        }
        set3.add(strE3 + "|" + strE);
        Object linkedHashSet = map.get(strE);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet();
            map.put(strE, linkedHashSet);
        }
        ((Set) linkedHashSet).add(strE3);
    }

    @Override // defpackage.s20
    public final cy0 create(Object obj, cy0 cy0Var) {
        ci2 ci2Var = new ci2(this.z, this.A, this.B, cy0Var);
        ci2Var.y = obj;
        return ci2Var;
    }

    @Override // defpackage.gg2
    public final Object invoke(Object obj, Object obj2) {
        return ((ci2) create((uz0) obj, (cy0) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0489 A[LOOP:17: B:100:0x0483->B:102:0x0489, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x04b6 A[LOOP:18: B:104:0x04b0->B:106:0x04b6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:110:0x04d9 A[LOOP:19: B:108:0x04d3->B:110:0x04d9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x0507 A[LOOP:20: B:112:0x0501->B:114:0x0507, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:118:0x0531 A[LOOP:21: B:116:0x052b->B:118:0x0531, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:122:0x055b A[LOOP:22: B:120:0x0555->B:122:0x055b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:126:0x0585 A[LOOP:23: B:124:0x057f->B:126:0x0585, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:129:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:135:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:149:0x0613  */
    /* JADX WARN: Code duplicated, block: B:153:0x0621 A[LOOP:16: B:151:0x061b->B:153:0x0621, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:157:0x0660  */
    /* JADX WARN: Code duplicated, block: B:168:0x0680  */
    /* JADX WARN: Code duplicated, block: B:172:0x068e  */
    /* JADX WARN: Code duplicated, block: B:175:0x06a0 A[LOOP:15: B:173:0x069a->B:175:0x06a0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:180:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:191:0x0704  */
    /* JADX WARN: Code duplicated, block: B:195:0x0712 A[LOOP:13: B:193:0x070c->B:195:0x0712, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:199:0x074e  */
    /* JADX WARN: Code duplicated, block: B:209:0x076b  */
    /* JADX WARN: Code duplicated, block: B:213:0x0779 A[LOOP:12: B:211:0x0773->B:213:0x0779, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:216:0x0795  */
    /* JADX WARN: Code duplicated, block: B:220:0x07d0  */
    /* JADX WARN: Code duplicated, block: B:224:0x081f  */
    /* JADX WARN: Code duplicated, block: B:227:0x0834 A[Catch: Exception -> 0x083f, TryCatch #24 {Exception -> 0x083f, blocks: (B:225:0x0828, B:227:0x0834, B:231:0x0848, B:232:0x0850, B:234:0x0856), top: B:521:0x0828 }] */
    /* JADX WARN: Code duplicated, block: B:230:0x0847  */
    /* JADX WARN: Code duplicated, block: B:234:0x0856 A[Catch: Exception -> 0x083f, LOOP:11: B:232:0x0850->B:234:0x0856, LOOP_END, TRY_LEAVE, TryCatch #24 {Exception -> 0x083f, blocks: (B:225:0x0828, B:227:0x0834, B:231:0x0848, B:232:0x0850, B:234:0x0856), top: B:521:0x0828 }] */
    /* JADX WARN: Code duplicated, block: B:246:0x08d0  */
    /* JADX WARN: Code duplicated, block: B:250:0x0920  */
    /* JADX WARN: Code duplicated, block: B:253:0x0934 A[Catch: Exception -> 0x093f, TryCatch #25 {Exception -> 0x093f, blocks: (B:251:0x0928, B:253:0x0934, B:257:0x094a, B:258:0x0952, B:260:0x0958), top: B:523:0x0928 }] */
    /* JADX WARN: Code duplicated, block: B:256:0x0949  */
    /* JADX WARN: Code duplicated, block: B:260:0x0958 A[Catch: Exception -> 0x093f, LOOP:7: B:258:0x0952->B:260:0x0958, LOOP_END, TRY_LEAVE, TryCatch #25 {Exception -> 0x093f, blocks: (B:251:0x0928, B:253:0x0934, B:257:0x094a, B:258:0x0952, B:260:0x0958), top: B:523:0x0928 }] */
    /* JADX WARN: Code duplicated, block: B:268:0x099d  */
    /* JADX WARN: Code duplicated, block: B:271:0x09b5  */
    /* JADX WARN: Code duplicated, block: B:272:0x09b8  */
    /* JADX WARN: Code duplicated, block: B:274:0x09bb  */
    /* JADX WARN: Code duplicated, block: B:277:0x09c2  */
    /* JADX WARN: Code duplicated, block: B:278:0x09c5  */
    /* JADX WARN: Code duplicated, block: B:280:0x09c8  */
    /* JADX WARN: Code duplicated, block: B:283:0x09d1  */
    /* JADX WARN: Code duplicated, block: B:284:0x09d4  */
    /* JADX WARN: Code duplicated, block: B:286:0x09d7  */
    /* JADX WARN: Code duplicated, block: B:290:0x09f4  */
    /* JADX WARN: Code duplicated, block: B:295:0x0a0f  */
    /* JADX WARN: Code duplicated, block: B:296:0x0a12  */
    /* JADX WARN: Code duplicated, block: B:298:0x0a15  */
    /* JADX WARN: Code duplicated, block: B:301:0x0a1c  */
    /* JADX WARN: Code duplicated, block: B:302:0x0a1f  */
    /* JADX WARN: Code duplicated, block: B:304:0x0a22  */
    /* JADX WARN: Code duplicated, block: B:307:0x0a29  */
    /* JADX WARN: Code duplicated, block: B:308:0x0a2c  */
    /* JADX WARN: Code duplicated, block: B:310:0x0a2f  */
    /* JADX WARN: Code duplicated, block: B:313:0x0a36  */
    /* JADX WARN: Code duplicated, block: B:314:0x0a39  */
    /* JADX WARN: Code duplicated, block: B:316:0x0a3c  */
    /* JADX WARN: Code duplicated, block: B:319:0x0a43  */
    /* JADX WARN: Code duplicated, block: B:320:0x0a46  */
    /* JADX WARN: Code duplicated, block: B:322:0x0a49  */
    /* JADX WARN: Code duplicated, block: B:326:0x0a64  */
    /* JADX WARN: Code duplicated, block: B:328:0x0a75  */
    /* JADX WARN: Code duplicated, block: B:335:0x0a97  */
    /* JADX WARN: Code duplicated, block: B:337:0x0aab  */
    /* JADX WARN: Code duplicated, block: B:349:0x0b09  */
    /* JADX WARN: Code duplicated, block: B:362:0x0b39  */
    /* JADX WARN: Code duplicated, block: B:365:0x0b48  */
    /* JADX WARN: Code duplicated, block: B:368:0x0b68 A[LOOP:6: B:366:0x0b62->B:368:0x0b68, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:372:0x0bba  */
    /* JADX WARN: Code duplicated, block: B:375:0x0bca  */
    /* JADX WARN: Code duplicated, block: B:378:0x0bd7  */
    /* JADX WARN: Code duplicated, block: B:381:0x0bf7 A[LOOP:5: B:379:0x0bf1->B:381:0x0bf7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:385:0x0c4f  */
    /* JADX WARN: Code duplicated, block: B:388:0x0c64  */
    /* JADX WARN: Code duplicated, block: B:390:0x0c6f  */
    /* JADX WARN: Code duplicated, block: B:391:0x0c72  */
    /* JADX WARN: Code duplicated, block: B:393:0x0c75  */
    /* JADX WARN: Code duplicated, block: B:396:0x0c83  */
    /* JADX WARN: Code duplicated, block: B:423:0x0cfd  */
    /* JADX WARN: Code duplicated, block: B:429:0x0d3b  */
    /* JADX WARN: Code duplicated, block: B:432:0x0d48  */
    /* JADX WARN: Code duplicated, block: B:445:0x0dd3  */
    /* JADX WARN: Code duplicated, block: B:453:0x0df9  */
    /* JADX WARN: Code duplicated, block: B:463:0x0e4e A[PHI: r0 r2 r8 r9 r15
      0x0e4e: PHI (r0v227 boolean) = (r0v225 boolean), (r0v230 boolean) binds: [B:452:0x0df7, B:462:0x0e4a] A[DONT_GENERATE, DONT_INLINE]
      0x0e4e: PHI (r2v15 java.util.List) = (r2v9 java.util.List), (r2v19 java.util.List) binds: [B:452:0x0df7, B:462:0x0e4a] A[DONT_GENERATE, DONT_INLINE]
      0x0e4e: PHI (r8v88 int) = (r8v86 int), (r8v89 int) binds: [B:452:0x0df7, B:462:0x0e4a] A[DONT_GENERATE, DONT_INLINE]
      0x0e4e: PHI (r9v7 dj2) = (r9v5 dj2), (r9v8 dj2) binds: [B:452:0x0df7, B:462:0x0e4a] A[DONT_GENERATE, DONT_INLINE]
      0x0e4e: PHI (r15v80 ??) = (r15v107 ??), (r15v108 ??) binds: [B:452:0x0df7, B:462:0x0e4a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:466:0x0e62  */
    /* JADX WARN: Code duplicated, block: B:506:0x0abe A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:547:0x0e73 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:549:0x0e5c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:552:0x0de0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:554:0x0dcd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:558:0x0d0a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:560:0x0cf7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:565:0x0a05 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:566:0x0a01 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:568:0x09eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:570:0x0a83 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:572:0x0a80 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:576:0x0aae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0436  */
    /* JADX WARN: Code duplicated, block: B:90:0x044a  */
    /* JADX WARN: Code duplicated, block: B:91:0x044c A[Catch: all -> 0x0403, PHI: r0 r8
      0x044c: PHI (r0v60 java.lang.Object) = (r0v8 java.lang.Object), (r0v244 java.lang.Object) binds: [B:89:0x0448, B:69:0x0400] A[DONT_GENERATE, DONT_INLINE]
      0x044c: PHI (r8v10 u27) = (r8v3 u27), (r8v93 u27) binds: [B:89:0x0448, B:69:0x0400] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #19 {all -> 0x0403, blocks: (B:68:0x03fd, B:91:0x044c, B:88:0x043a), top: B:512:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x045e  */
    /* JADX WARN: Code duplicated, block: B:99:0x047b  */
    /* JADX WARN: Code restructure failed: missing block: B:454:0x0e24, code lost:
    
        if (r7 == r14) goto L471;
     */
    /* JADX WARN: Code restructure failed: missing block: B:470:0x0e9e, code lost:
    
        if (r0 == r14) goto L471;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v127 */
    /* JADX WARN: Type inference failed for: r0v140 */
    /* JADX WARN: Type inference failed for: r0v299 */
    /* JADX WARN: Type inference failed for: r15v101 */
    /* JADX WARN: Type inference failed for: r15v102 */
    /* JADX WARN: Type inference failed for: r15v103 */
    /* JADX WARN: Type inference failed for: r15v106 */
    /* JADX WARN: Type inference failed for: r15v107 */
    /* JADX WARN: Type inference failed for: r15v108 */
    /* JADX WARN: Type inference failed for: r15v109 */
    /* JADX WARN: Type inference failed for: r15v110 */
    /* JADX WARN: Type inference failed for: r15v111 */
    /* JADX WARN: Type inference failed for: r15v112 */
    /* JADX WARN: Type inference failed for: r15v113 */
    /* JADX WARN: Type inference failed for: r15v114 */
    /* JADX WARN: Type inference failed for: r15v67 */
    /* JADX WARN: Type inference failed for: r15v75, types: [java.lang.Object, java.lang.String, java.util.List, u27] */
    /* JADX WARN: Type inference failed for: r15v77, types: [cy0, java.lang.Object, java.lang.String, u27] */
    /* JADX WARN: Type inference failed for: r15v78, types: [java.lang.Object, java.lang.String, u27] */
    /* JADX WARN: Type inference failed for: r15v79 */
    /* JADX WARN: Type inference failed for: r15v80, types: [java.lang.Object, java.lang.String, java.util.List, java.util.Map, java.util.Set, u27] */
    /* JADX WARN: Type inference failed for: r15v81 */
    /* JADX WARN: Type inference failed for: r24v10 */
    /* JADX WARN: Type inference failed for: r24v11 */
    /* JADX WARN: Type inference failed for: r24v24 */
    @Override // defpackage.s20
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r45) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 3794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
