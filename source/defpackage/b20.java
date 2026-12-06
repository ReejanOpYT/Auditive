package defpackage;

import com.auditive.app.data.backup.BackupFile;
import com.auditive.app.data.local.db.RecommendationExclusionDao;
import com.auditive.app.data.local.db.SavedPlaylistDao;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class b20 {
    private static final x10 Companion = new x10();
    public static final List f = o90.E("lw_apikey", "lw_apisecret", "lw_sessionkey", "lw_username");
    public final z31 a;
    public final SavedPlaylistDao b;
    public final RecommendationExclusionDao c;
    public final ue5 d;
    public final rd3 e;

    public b20(z31 z31Var, SavedPlaylistDao savedPlaylistDao, RecommendationExclusionDao recommendationExclusionDao, ue5 ue5Var) {
        z31Var.getClass();
        savedPlaylistDao.getClass();
        recommendationExclusionDao.getClass();
        ue5Var.getClass();
        this.a = z31Var;
        this.b = savedPlaylistDao;
        this.c = recommendationExclusionDao;
        this.d = ue5Var;
        this.e = y81.m(new eq((byte) 18));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:109:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:110:0x01f4 A[Catch: Exception -> 0x01fb, PHI: r0 r3 r12 r13 r14
      0x01f4: PHI (r0v52 java.lang.Object) = (r0v49 java.lang.Object), (r0v1 java.lang.Object) binds: [B:108:0x01f0, B:49:0x00de] A[DONT_GENERATE, DONT_INLINE]
      0x01f4: PHI (r3v38 ??) = (r3v70 ??), (r3v71 ??) binds: [B:108:0x01f0, B:49:0x00de] A[DONT_GENERATE, DONT_INLINE]
      0x01f4: PHI (r12v34 java.lang.String) = (r12v30 java.lang.String), (r12v36 java.lang.String) binds: [B:108:0x01f0, B:49:0x00de] A[DONT_GENERATE, DONT_INLINE]
      0x01f4: PHI (r13v26 java.util.Map) = (r13v22 java.util.Map), (r13v28 java.util.Map) binds: [B:108:0x01f0, B:49:0x00de] A[DONT_GENERATE, DONT_INLINE]
      0x01f4: PHI (r14v13 com.auditive.app.data.backup.BackupFile) = (r14v11 com.auditive.app.data.backup.BackupFile), (r14v15 com.auditive.app.data.backup.BackupFile) binds: [B:108:0x01f0, B:49:0x00de] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #8 {Exception -> 0x01fb, blocks: (B:49:0x00de, B:110:0x01f4, B:107:0x01e1), top: B:184:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0212  */
    /* JADX WARN: Code duplicated, block: B:116:0x0214 A[Catch: Exception -> 0x0217, PHI: r0 r3 r12 r13 r14 r15
      0x0214: PHI (r0v14 java.lang.Object) = (r0v9 java.lang.Object), (r0v1 java.lang.Object) binds: [B:114:0x0210, B:46:0x00d1] A[DONT_GENERATE, DONT_INLINE]
      0x0214: PHI (r3v8 ??) = (r3v68 ??), (r3v69 ??) binds: [B:114:0x0210, B:46:0x00d1] A[DONT_GENERATE, DONT_INLINE]
      0x0214: PHI (r12v7 java.util.List) = (r12v4 java.util.List), (r12v37 java.util.List) binds: [B:114:0x0210, B:46:0x00d1] A[DONT_GENERATE, DONT_INLINE]
      0x0214: PHI (r13v6 java.lang.String) = (r12v34 java.lang.String), (r13v29 java.lang.String) binds: [B:114:0x0210, B:46:0x00d1] A[DONT_GENERATE, DONT_INLINE]
      0x0214: PHI (r14v5 java.util.Map) = (r13v26 java.util.Map), (r14v16 java.util.Map) binds: [B:114:0x0210, B:46:0x00d1] A[DONT_GENERATE, DONT_INLINE]
      0x0214: PHI (r15v4 com.auditive.app.data.backup.BackupFile) = (r14v13 com.auditive.app.data.backup.BackupFile), (r15v9 com.auditive.app.data.backup.BackupFile) binds: [B:114:0x0210, B:46:0x00d1] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #9 {Exception -> 0x0217, blocks: (B:46:0x00d1, B:116:0x0214, B:113:0x01ff), top: B:184:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0234  */
    /* JADX WARN: Code duplicated, block: B:126:0x024f A[Catch: Exception -> 0x0080, LOOP:1: B:124:0x0249->B:126:0x024f, LOOP_END, TryCatch #0 {Exception -> 0x0080, blocks: (B:26:0x0077, B:146:0x0325, B:31:0x008d, B:143:0x030b, B:135:0x02b8, B:136:0x02cb, B:138:0x02d1, B:139:0x02f2, B:130:0x029b, B:132:0x02a2, B:123:0x0236, B:124:0x0249, B:126:0x024f, B:127:0x0284), top: B:184:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0299  */
    /* JADX WARN: Code duplicated, block: B:130:0x029b A[Catch: Exception -> 0x0080, PHI: r3 r4 r5 r6 r13
      0x029b: PHI (r3v10 ??) = (r3v64 ??), (r3v65 ??) binds: [B:128:0x0297, B:41:0x00b4] A[DONT_GENERATE, DONT_INLINE]
      0x029b: PHI (r4v6 java.util.List) = (r4v5 java.util.List), (r4v15 java.util.List) binds: [B:128:0x0297, B:41:0x00b4] A[DONT_GENERATE, DONT_INLINE]
      0x029b: PHI (r5v6 java.util.List) = (r5v30 java.util.List), (r5v31 java.util.List) binds: [B:128:0x0297, B:41:0x00b4] A[DONT_GENERATE, DONT_INLINE]
      0x029b: PHI (r6v6 ??) = (r6v36 ??), (r6v26 ??) binds: [B:128:0x0297, B:41:0x00b4] A[DONT_GENERATE, DONT_INLINE]
      0x029b: PHI (r13v8 com.auditive.app.data.backup.BackupFile) = (r13v7 com.auditive.app.data.backup.BackupFile), (r13v31 com.auditive.app.data.backup.BackupFile) binds: [B:128:0x0297, B:41:0x00b4] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0080, blocks: (B:26:0x0077, B:146:0x0325, B:31:0x008d, B:143:0x030b, B:135:0x02b8, B:136:0x02cb, B:138:0x02d1, B:139:0x02f2, B:130:0x029b, B:132:0x02a2, B:123:0x0236, B:124:0x0249, B:126:0x024f, B:127:0x0284), top: B:184:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:132:0x02a2 A[Catch: Exception -> 0x0080, TryCatch #0 {Exception -> 0x0080, blocks: (B:26:0x0077, B:146:0x0325, B:31:0x008d, B:143:0x030b, B:135:0x02b8, B:136:0x02cb, B:138:0x02d1, B:139:0x02f2, B:130:0x029b, B:132:0x02a2, B:123:0x0236, B:124:0x0249, B:126:0x024f, B:127:0x0284), top: B:184:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:134:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:138:0x02d1 A[Catch: Exception -> 0x0080, LOOP:0: B:136:0x02cb->B:138:0x02d1, LOOP_END, TryCatch #0 {Exception -> 0x0080, blocks: (B:26:0x0077, B:146:0x0325, B:31:0x008d, B:143:0x030b, B:135:0x02b8, B:136:0x02cb, B:138:0x02d1, B:139:0x02f2, B:130:0x029b, B:132:0x02a2, B:123:0x0236, B:124:0x0249, B:126:0x024f, B:127:0x0284), top: B:184:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0308  */
    /* JADX WARN: Code duplicated, block: B:142:0x030a  */
    /* JADX WARN: Code duplicated, block: B:143:0x030b A[Catch: Exception -> 0x0080, PHI: r3 r4 r5 r6 r12
      0x030b: PHI (r3v12 ??) = (r3v59 ??), (r3v60 ??), (r3v61 ??) binds: [B:142:0x030a, B:140:0x0306, B:31:0x008d] A[DONT_GENERATE, DONT_INLINE]
      0x030b: PHI (r4v8 java.util.List) = (r4v6 java.util.List), (r4v7 java.util.List), (r4v17 java.util.List) binds: [B:142:0x030a, B:140:0x0306, B:31:0x008d] A[DONT_GENERATE, DONT_INLINE]
      0x030b: PHI (r5v8 java.util.List) = (r5v25 java.util.List), (r5v26 java.util.List), (r5v27 java.util.List) binds: [B:142:0x030a, B:140:0x0306, B:31:0x008d] A[DONT_GENERATE, DONT_INLINE]
      0x030b: PHI (r6v8 ??) = (r6v32 ??), (r6v33 ??), (r6v34 ??) binds: [B:142:0x030a, B:140:0x0306, B:31:0x008d] A[DONT_GENERATE, DONT_INLINE]
      0x030b: PHI (r12v15 com.auditive.app.data.backup.BackupFile) = 
      (r12v13 com.auditive.app.data.backup.BackupFile)
      (r12v14 com.auditive.app.data.backup.BackupFile)
      (r12v41 com.auditive.app.data.backup.BackupFile)
     binds: [B:142:0x030a, B:140:0x0306, B:31:0x008d] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0080, blocks: (B:26:0x0077, B:146:0x0325, B:31:0x008d, B:143:0x030b, B:135:0x02b8, B:136:0x02cb, B:138:0x02d1, B:139:0x02f2, B:130:0x029b, B:132:0x02a2, B:123:0x0236, B:124:0x0249, B:126:0x024f, B:127:0x0284), top: B:184:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0323  */
    /* JADX WARN: Code duplicated, block: B:154:0x0359  */
    /* JADX WARN: Code duplicated, block: B:157:0x0363  */
    /* JADX WARN: Code duplicated, block: B:160:0x037c  */
    /* JADX WARN: Code duplicated, block: B:161:0x037d A[Catch: Exception -> 0x03af, PHI: r1 r3 r4
      0x037d: PHI (r1v10 java.lang.Exception) = (r1v23 java.lang.Exception), (r1v18 java.lang.Exception) binds: [B:159:0x037a, B:21:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x037d: PHI (r3v17 ??) = (r3v55 ??), (r3v48 ??) binds: [B:159:0x037a, B:21:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x037d: PHI (r4v12 java.util.List) = (r4v10 java.util.List), (r4v20 java.util.List) binds: [B:159:0x037a, B:21:0x0059] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x03af, blocks: (B:13:0x0038, B:164:0x0396, B:161:0x037d, B:158:0x0364), top: B:184:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0395  */
    /* JADX WARN: Code duplicated, block: B:164:0x0396 A[Catch: Exception -> 0x03af, PHI: r1 r3 r4
      0x0396: PHI (r1v11 ??) = (r1v22 ??), (r1v20 ??) binds: [B:162:0x0393, B:17:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x0396: PHI (r3v18 ??) = (r3v54 ??), (r3v50 ??) binds: [B:162:0x0393, B:17:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x0396: PHI (r4v13 java.util.List) = (r4v12 java.util.List), (r4v21 java.util.List) binds: [B:162:0x0393, B:17:0x0046] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {Exception -> 0x03af, blocks: (B:13:0x0038, B:164:0x0396, B:161:0x037d, B:158:0x0364), top: B:184:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:197:0x0340 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x01aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a0 A[PHI: r3 r4 r5 r6 r13
      0x00a0: PHI (r3v11 ??) = (r3v62 ??), (r3v63 ??) binds: [B:133:0x02b4, B:35:0x009f] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r4v7 java.util.List) = (r4v6 java.util.List), (r4v16 java.util.List) binds: [B:133:0x02b4, B:35:0x009f] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r5v7 java.util.List) = (r5v28 java.util.List), (r5v29 java.util.List) binds: [B:133:0x02b4, B:35:0x009f] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r6v7 ??) = (r6v35 ??), (r6v27 ??) binds: [B:133:0x02b4, B:35:0x009f] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r13v9 com.auditive.app.data.backup.BackupFile) = (r13v8 com.auditive.app.data.backup.BackupFile), (r13v32 com.auditive.app.data.backup.BackupFile) binds: [B:133:0x02b4, B:35:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x013f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0150  */
    /* JADX WARN: Code duplicated, block: B:78:0x016d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:85:0x018f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0194  */
    /* JADX WARN: Code duplicated, block: B:89:0x0199  */
    /* JADX WARN: Code duplicated, block: B:92:0x019e  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b2  */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x03ac, code lost:
    
        if (r9.d(r4, r2) == r11) goto L166;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x00a4: MOVE (r6 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]) (LINE:165), block:B:38:0x00a4 */
    /* JADX WARN: Type inference failed for: r1v0, types: [b20] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r3v62 */
    /* JADX WARN: Type inference failed for: r3v63 */
    /* JADX WARN: Type inference failed for: r3v64 */
    /* JADX WARN: Type inference failed for: r3v65 */
    /* JADX WARN: Type inference failed for: r3v66 */
    /* JADX WARN: Type inference failed for: r3v67 */
    /* JADX WARN: Type inference failed for: r3v68 */
    /* JADX WARN: Type inference failed for: r3v69 */
    /* JADX WARN: Type inference failed for: r3v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v70 */
    /* JADX WARN: Type inference failed for: r3v71 */
    /* JADX WARN: Type inference failed for: r3v72 */
    /* JADX WARN: Type inference failed for: r3v73 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v0, types: [z31] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.auditive.app.data.local.db.SavedPlaylistDao] */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r31, boolean r32, defpackage.dy0 r33) {
        /*
            Method dump skipped, instruction units count: 1008
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b20.a(java.lang.String, boolean, dy0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, dy0 dy0Var) {
        a20 a20Var;
        if (dy0Var instanceof a20) {
            a20Var = (a20) dy0Var;
            int i = a20Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                a20Var.n = i - Integer.MIN_VALUE;
            } else {
                a20Var = new a20(this, dy0Var);
            }
        } else {
            a20Var = new a20(this, dy0Var);
        }
        Object obj = a20Var.i;
        int i2 = a20Var.n;
        cy0 cy0Var = null;
        if (i2 == 0) {
            mt.R(obj);
            vp vpVar = new vp((BackupFile) this.e.b(BackupFile.Companion.serializer(), str), cy0Var, (byte) 2);
            a20Var.n = 1;
            Object objP = ob1.p(this.a, vpVar, a20Var);
            vz0 vz0Var = vz0.i;
            if (objP == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(obj);
        }
        return Unit.a;
    }
}
