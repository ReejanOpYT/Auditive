package defpackage;

import java.util.LinkedHashMap;
import java.util.Locale;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class b37 {
    public final lg3 a;
    public final vb6 b;
    public final o63 c;
    public final gy7 d;
    public final rd3 e;
    public final cn4 f;
    public u27 g;
    public String h;
    public String i;

    public b37(lg3 lg3Var, vb6 vb6Var, o63 o63Var, gy7 gy7Var) {
        lg3Var.getClass();
        vb6Var.getClass();
        o63Var.getClass();
        gy7Var.getClass();
        this.a = lg3Var;
        this.b = vb6Var;
        this.c = o63Var;
        this.d = gy7Var;
        this.e = y81.m(new gk6((byte) 14));
        this.f = new cn4();
    }

    public static /* synthetic */ Object c(b37 b37Var, dy0 dy0Var) {
        return b37Var.b(dy0Var);
    }

    public static final void d(LinkedHashMap linkedHashMap, String str, double d) {
        String lowerCase = wv6.I0(str).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (wv6.f0(lowerCase)) {
            return;
        }
        Double d2 = (Double) linkedHashMap.get(lowerCase);
        linkedHashMap.put(lowerCase, Double.valueOf((d2 != null ? d2.doubleValue() : 0.0d) + d));
    }

    public static final void e(LinkedHashMap linkedHashMap, String str, double d) {
        String lowerCase = wv6.I0(str).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (wv6.f0(lowerCase)) {
            return;
        }
        Double d2 = (Double) linkedHashMap.get(lowerCase);
        linkedHashMap.put(lowerCase, Double.valueOf((d2 != null ? d2.doubleValue() : 0.0d) + d));
    }

    public static nk2 f(kw7 kw7Var) {
        return new nk2(kw7Var.b, kw7Var.c, kw7Var.e, gn4.p("https://music.youtube.com/watch?v=", kw7Var.a), kw7Var.d, Token.ASSIGN_MOD);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0078, code lost:
    
        if (r9 == r5) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.util.Map r8, defpackage.dy0 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.v27
            if (r0 == 0) goto L13
            r0 = r9
            v27 r0 = (defpackage.v27) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            v27 r0 = new v27
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.m
            int r1 = r0.o
            r2 = 2
            r3 = 1
            r4 = 0
            vz0 r5 = defpackage.vz0.i
            if (r1 == 0) goto L39
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.mt.R(r9)     // Catch: java.lang.Exception -> L9b
            goto L7b
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ed0.l(r7)
            return r4
        L31:
            java.lang.Object r8 = r0.i
            java.util.Map r8 = (java.util.Map) r8
            defpackage.mt.R(r9)
            goto L4b
        L39:
            defpackage.mt.R(r9)
            vb6 r9 = r7.b
            rp5 r9 = r9.b
            r0.i = r8
            r0.o = r3
            java.lang.Object r9 = defpackage.be1.V(r9, r0)
            if (r9 != r5) goto L4b
            goto L7a
        L4b:
            za6 r9 = (defpackage.za6) r9
            java.lang.String r9 = r9.a
            boolean r1 = defpackage.wv6.f0(r9)
            if (r1 == 0) goto L56
            goto L9b
        L56:
            lg3 r1 = r7.a     // Catch: java.lang.Exception -> L9b
            java.lang.String r3 = "api_key"
            kotlin.Pair r6 = new kotlin.Pair     // Catch: java.lang.Exception -> L9b
            r6.<init>(r3, r9)     // Catch: java.lang.Exception -> L9b
            java.util.Map r8 = defpackage.r04.Q(r8, r6)     // Catch: java.lang.Exception -> L9b
            java.lang.String r9 = "format"
            java.lang.String r3 = "json"
            kotlin.Pair r6 = new kotlin.Pair     // Catch: java.lang.Exception -> L9b
            r6.<init>(r9, r3)     // Catch: java.lang.Exception -> L9b
            java.util.Map r8 = defpackage.r04.Q(r8, r6)     // Catch: java.lang.Exception -> L9b
            r0.i = r4     // Catch: java.lang.Exception -> L9b
            r0.o = r2     // Catch: java.lang.Exception -> L9b
            java.lang.Object r9 = r1.a(r8, r0)     // Catch: java.lang.Exception -> L9b
            if (r9 != r5) goto L7b
        L7a:
            return r5
        L7b:
            sw5 r9 = (defpackage.sw5) r9     // Catch: java.lang.Exception -> L9b
            java.lang.Object r8 = r9.b     // Catch: java.lang.Exception -> L9b
            vw5 r8 = (defpackage.vw5) r8     // Catch: java.lang.Exception -> L9b
            if (r8 == 0) goto L9b
            java.lang.String r8 = r8.n()     // Catch: java.lang.Exception -> L9b
            rd3 r7 = r7.e     // Catch: java.lang.Exception -> L9b
            kotlinx.serialization.json.JsonElement r7 = r7.d(r8)     // Catch: java.lang.Exception -> L9b
            kotlinx.serialization.json.JsonObject r7 = defpackage.kd3.h(r7)     // Catch: java.lang.Exception -> L9b
            java.lang.String r8 = "error"
            java.lang.Object r8 = r7.get(r8)     // Catch: java.lang.Exception -> L9b
            if (r8 == 0) goto L9a
            goto L9b
        L9a:
            return r7
        L9b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b37.a(java.util.Map, dy0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:105:0x02ac A[Catch: all -> 0x02c7, TryCatch #2 {all -> 0x02c7, blocks: (B:102:0x028d, B:103:0x02a6, B:105:0x02ac, B:107:0x02bf, B:111:0x02cc, B:112:0x02fb, B:114:0x0301, B:115:0x0311, B:116:0x032d, B:118:0x0333, B:120:0x034b, B:122:0x0353, B:123:0x0364, B:125:0x036a, B:126:0x0385, B:127:0x03a7, B:129:0x03ad, B:131:0x03be, B:132:0x03c2, B:133:0x03e0, B:135:0x03e6, B:137:0x03f7, B:138:0x03fb, B:139:0x040e, B:145:0x041e, B:155:0x0446, B:156:0x0450, B:170:0x048e, B:171:0x0497, B:177:0x04ab, B:188:0x04cb, B:189:0x04d5, B:204:0x052b, B:205:0x053a, B:212:0x0561, B:213:0x056b, B:220:0x0594, B:221:0x059e, B:228:0x05c5, B:229:0x05cd, B:233:0x05f1, B:241:0x060e, B:242:0x0625, B:246:0x0654, B:247:0x0667, B:251:0x068a, B:252:0x06a9, B:256:0x06bd, B:257:0x06dc, B:261:0x06f0, B:264:0x0716, B:269:0x0754), top: B:281:0x028d }] */
    /* JADX WARN: Code duplicated, block: B:107:0x02bf A[Catch: all -> 0x02c7, TryCatch #2 {all -> 0x02c7, blocks: (B:102:0x028d, B:103:0x02a6, B:105:0x02ac, B:107:0x02bf, B:111:0x02cc, B:112:0x02fb, B:114:0x0301, B:115:0x0311, B:116:0x032d, B:118:0x0333, B:120:0x034b, B:122:0x0353, B:123:0x0364, B:125:0x036a, B:126:0x0385, B:127:0x03a7, B:129:0x03ad, B:131:0x03be, B:132:0x03c2, B:133:0x03e0, B:135:0x03e6, B:137:0x03f7, B:138:0x03fb, B:139:0x040e, B:145:0x041e, B:155:0x0446, B:156:0x0450, B:170:0x048e, B:171:0x0497, B:177:0x04ab, B:188:0x04cb, B:189:0x04d5, B:204:0x052b, B:205:0x053a, B:212:0x0561, B:213:0x056b, B:220:0x0594, B:221:0x059e, B:228:0x05c5, B:229:0x05cd, B:233:0x05f1, B:241:0x060e, B:242:0x0625, B:246:0x0654, B:247:0x0667, B:251:0x068a, B:252:0x06a9, B:256:0x06bd, B:257:0x06dc, B:261:0x06f0, B:264:0x0716, B:269:0x0754), top: B:281:0x028d }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0301 A[Catch: all -> 0x02c7, LOOP:1: B:112:0x02fb->B:114:0x0301, LOOP_END, TryCatch #2 {all -> 0x02c7, blocks: (B:102:0x028d, B:103:0x02a6, B:105:0x02ac, B:107:0x02bf, B:111:0x02cc, B:112:0x02fb, B:114:0x0301, B:115:0x0311, B:116:0x032d, B:118:0x0333, B:120:0x034b, B:122:0x0353, B:123:0x0364, B:125:0x036a, B:126:0x0385, B:127:0x03a7, B:129:0x03ad, B:131:0x03be, B:132:0x03c2, B:133:0x03e0, B:135:0x03e6, B:137:0x03f7, B:138:0x03fb, B:139:0x040e, B:145:0x041e, B:155:0x0446, B:156:0x0450, B:170:0x048e, B:171:0x0497, B:177:0x04ab, B:188:0x04cb, B:189:0x04d5, B:204:0x052b, B:205:0x053a, B:212:0x0561, B:213:0x056b, B:220:0x0594, B:221:0x059e, B:228:0x05c5, B:229:0x05cd, B:233:0x05f1, B:241:0x060e, B:242:0x0625, B:246:0x0654, B:247:0x0667, B:251:0x068a, B:252:0x06a9, B:256:0x06bd, B:257:0x06dc, B:261:0x06f0, B:264:0x0716, B:269:0x0754), top: B:281:0x028d }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0333 A[Catch: all -> 0x02c7, TryCatch #2 {all -> 0x02c7, blocks: (B:102:0x028d, B:103:0x02a6, B:105:0x02ac, B:107:0x02bf, B:111:0x02cc, B:112:0x02fb, B:114:0x0301, B:115:0x0311, B:116:0x032d, B:118:0x0333, B:120:0x034b, B:122:0x0353, B:123:0x0364, B:125:0x036a, B:126:0x0385, B:127:0x03a7, B:129:0x03ad, B:131:0x03be, B:132:0x03c2, B:133:0x03e0, B:135:0x03e6, B:137:0x03f7, B:138:0x03fb, B:139:0x040e, B:145:0x041e, B:155:0x0446, B:156:0x0450, B:170:0x048e, B:171:0x0497, B:177:0x04ab, B:188:0x04cb, B:189:0x04d5, B:204:0x052b, B:205:0x053a, B:212:0x0561, B:213:0x056b, B:220:0x0594, B:221:0x059e, B:228:0x05c5, B:229:0x05cd, B:233:0x05f1, B:241:0x060e, B:242:0x0625, B:246:0x0654, B:247:0x0667, B:251:0x068a, B:252:0x06a9, B:256:0x06bd, B:257:0x06dc, B:261:0x06f0, B:264:0x0716, B:269:0x0754), top: B:281:0x028d }] */
    /* JADX WARN: Code duplicated, block: B:120:0x034b A[Catch: all -> 0x02c7, TryCatch #2 {all -> 0x02c7, blocks: (B:102:0x028d, B:103:0x02a6, B:105:0x02ac, B:107:0x02bf, B:111:0x02cc, B:112:0x02fb, B:114:0x0301, B:115:0x0311, B:116:0x032d, B:118:0x0333, B:120:0x034b, B:122:0x0353, B:123:0x0364, B:125:0x036a, B:126:0x0385, B:127:0x03a7, B:129:0x03ad, B:131:0x03be, B:132:0x03c2, B:133:0x03e0, B:135:0x03e6, B:137:0x03f7, B:138:0x03fb, B:139:0x040e, B:145:0x041e, B:155:0x0446, B:156:0x0450, B:170:0x048e, B:171:0x0497, B:177:0x04ab, B:188:0x04cb, B:189:0x04d5, B:204:0x052b, B:205:0x053a, B:212:0x0561, B:213:0x056b, B:220:0x0594, B:221:0x059e, B:228:0x05c5, B:229:0x05cd, B:233:0x05f1, B:241:0x060e, B:242:0x0625, B:246:0x0654, B:247:0x0667, B:251:0x068a, B:252:0x06a9, B:256:0x06bd, B:257:0x06dc, B:261:0x06f0, B:264:0x0716, B:269:0x0754), top: B:281:0x028d }] */
    /* JADX WARN: Code duplicated, block: B:125:0x036a A[Catch: all -> 0x02c7, LOOP:3: B:123:0x0364->B:125:0x036a, LOOP_END, TryCatch #2 {all -> 0x02c7, blocks: (B:102:0x028d, B:103:0x02a6, B:105:0x02ac, B:107:0x02bf, B:111:0x02cc, B:112:0x02fb, B:114:0x0301, B:115:0x0311, B:116:0x032d, B:118:0x0333, B:120:0x034b, B:122:0x0353, B:123:0x0364, B:125:0x036a, B:126:0x0385, B:127:0x03a7, B:129:0x03ad, B:131:0x03be, B:132:0x03c2, B:133:0x03e0, B:135:0x03e6, B:137:0x03f7, B:138:0x03fb, B:139:0x040e, B:145:0x041e, B:155:0x0446, B:156:0x0450, B:170:0x048e, B:171:0x0497, B:177:0x04ab, B:188:0x04cb, B:189:0x04d5, B:204:0x052b, B:205:0x053a, B:212:0x0561, B:213:0x056b, B:220:0x0594, B:221:0x059e, B:228:0x05c5, B:229:0x05cd, B:233:0x05f1, B:241:0x060e, B:242:0x0625, B:246:0x0654, B:247:0x0667, B:251:0x068a, B:252:0x06a9, B:256:0x06bd, B:257:0x06dc, B:261:0x06f0, B:264:0x0716, B:269:0x0754), top: B:281:0x028d }] */
    /* JADX WARN: Code duplicated, block: B:129:0x03ad A[Catch: all -> 0x02c7, TryCatch #2 {all -> 0x02c7, blocks: (B:102:0x028d, B:103:0x02a6, B:105:0x02ac, B:107:0x02bf, B:111:0x02cc, B:112:0x02fb, B:114:0x0301, B:115:0x0311, B:116:0x032d, B:118:0x0333, B:120:0x034b, B:122:0x0353, B:123:0x0364, B:125:0x036a, B:126:0x0385, B:127:0x03a7, B:129:0x03ad, B:131:0x03be, B:132:0x03c2, B:133:0x03e0, B:135:0x03e6, B:137:0x03f7, B:138:0x03fb, B:139:0x040e, B:145:0x041e, B:155:0x0446, B:156:0x0450, B:170:0x048e, B:171:0x0497, B:177:0x04ab, B:188:0x04cb, B:189:0x04d5, B:204:0x052b, B:205:0x053a, B:212:0x0561, B:213:0x056b, B:220:0x0594, B:221:0x059e, B:228:0x05c5, B:229:0x05cd, B:233:0x05f1, B:241:0x060e, B:242:0x0625, B:246:0x0654, B:247:0x0667, B:251:0x068a, B:252:0x06a9, B:256:0x06bd, B:257:0x06dc, B:261:0x06f0, B:264:0x0716, B:269:0x0754), top: B:281:0x028d }] */
    /* JADX WARN: Code duplicated, block: B:135:0x03e6 A[Catch: all -> 0x02c7, TryCatch #2 {all -> 0x02c7, blocks: (B:102:0x028d, B:103:0x02a6, B:105:0x02ac, B:107:0x02bf, B:111:0x02cc, B:112:0x02fb, B:114:0x0301, B:115:0x0311, B:116:0x032d, B:118:0x0333, B:120:0x034b, B:122:0x0353, B:123:0x0364, B:125:0x036a, B:126:0x0385, B:127:0x03a7, B:129:0x03ad, B:131:0x03be, B:132:0x03c2, B:133:0x03e0, B:135:0x03e6, B:137:0x03f7, B:138:0x03fb, B:139:0x040e, B:145:0x041e, B:155:0x0446, B:156:0x0450, B:170:0x048e, B:171:0x0497, B:177:0x04ab, B:188:0x04cb, B:189:0x04d5, B:204:0x052b, B:205:0x053a, B:212:0x0561, B:213:0x056b, B:220:0x0594, B:221:0x059e, B:228:0x05c5, B:229:0x05cd, B:233:0x05f1, B:241:0x060e, B:242:0x0625, B:246:0x0654, B:247:0x0667, B:251:0x068a, B:252:0x06a9, B:256:0x06bd, B:257:0x06dc, B:261:0x06f0, B:264:0x0716, B:269:0x0754), top: B:281:0x028d }] */
    /* JADX WARN: Code duplicated, block: B:145:0x041e A[Catch: all -> 0x02c7, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x02c7, blocks: (B:102:0x028d, B:103:0x02a6, B:105:0x02ac, B:107:0x02bf, B:111:0x02cc, B:112:0x02fb, B:114:0x0301, B:115:0x0311, B:116:0x032d, B:118:0x0333, B:120:0x034b, B:122:0x0353, B:123:0x0364, B:125:0x036a, B:126:0x0385, B:127:0x03a7, B:129:0x03ad, B:131:0x03be, B:132:0x03c2, B:133:0x03e0, B:135:0x03e6, B:137:0x03f7, B:138:0x03fb, B:139:0x040e, B:145:0x041e, B:155:0x0446, B:156:0x0450, B:170:0x048e, B:171:0x0497, B:177:0x04ab, B:188:0x04cb, B:189:0x04d5, B:204:0x052b, B:205:0x053a, B:212:0x0561, B:213:0x056b, B:220:0x0594, B:221:0x059e, B:228:0x05c5, B:229:0x05cd, B:233:0x05f1, B:241:0x060e, B:242:0x0625, B:246:0x0654, B:247:0x0667, B:251:0x068a, B:252:0x06a9, B:256:0x06bd, B:257:0x06dc, B:261:0x06f0, B:264:0x0716, B:269:0x0754), top: B:281:0x028d }] */
    /* JADX WARN: Code duplicated, block: B:160:0x045e A[Catch: all -> 0x0482, TRY_LEAVE, TryCatch #0 {all -> 0x0482, blocks: (B:158:0x0456, B:160:0x045e), top: B:277:0x0456 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x049d A[Catch: all -> 0x047b, TRY_ENTER, TryCatch #5 {all -> 0x047b, blocks: (B:162:0x0472, B:167:0x0486, B:168:0x048b, B:173:0x049d, B:175:0x04a7, B:180:0x04b5, B:185:0x04c2, B:192:0x04df, B:194:0x04e7, B:196:0x04ed, B:198:0x04f1, B:200:0x04f8, B:201:0x04fe, B:202:0x0527, B:203:0x052a, B:207:0x0540, B:209:0x0548, B:210:0x055d, B:211:0x0560, B:215:0x0571, B:217:0x0579, B:218:0x0590, B:219:0x0593, B:223:0x05a4, B:225:0x05ac, B:226:0x05c1, B:227:0x05c4, B:231:0x05d3, B:235:0x05fd, B:240:0x060a, B:244:0x062b, B:249:0x066d, B:254:0x06af, B:259:0x06e2, B:263:0x06fe), top: B:287:0x0472 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x04b5 A[Catch: all -> 0x047b, TRY_ENTER, TryCatch #5 {all -> 0x047b, blocks: (B:162:0x0472, B:167:0x0486, B:168:0x048b, B:173:0x049d, B:175:0x04a7, B:180:0x04b5, B:185:0x04c2, B:192:0x04df, B:194:0x04e7, B:196:0x04ed, B:198:0x04f1, B:200:0x04f8, B:201:0x04fe, B:202:0x0527, B:203:0x052a, B:207:0x0540, B:209:0x0548, B:210:0x055d, B:211:0x0560, B:215:0x0571, B:217:0x0579, B:218:0x0590, B:219:0x0593, B:223:0x05a4, B:225:0x05ac, B:226:0x05c1, B:227:0x05c4, B:231:0x05d3, B:235:0x05fd, B:240:0x060a, B:244:0x062b, B:249:0x066d, B:254:0x06af, B:259:0x06e2, B:263:0x06fe), top: B:287:0x0472 }] */
    /* JADX WARN: Code duplicated, block: B:182:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:183:0x04be  */
    /* JADX WARN: Code duplicated, block: B:185:0x04c2 A[Catch: all -> 0x047b, TRY_LEAVE, TryCatch #5 {all -> 0x047b, blocks: (B:162:0x0472, B:167:0x0486, B:168:0x048b, B:173:0x049d, B:175:0x04a7, B:180:0x04b5, B:185:0x04c2, B:192:0x04df, B:194:0x04e7, B:196:0x04ed, B:198:0x04f1, B:200:0x04f8, B:201:0x04fe, B:202:0x0527, B:203:0x052a, B:207:0x0540, B:209:0x0548, B:210:0x055d, B:211:0x0560, B:215:0x0571, B:217:0x0579, B:218:0x0590, B:219:0x0593, B:223:0x05a4, B:225:0x05ac, B:226:0x05c1, B:227:0x05c4, B:231:0x05d3, B:235:0x05fd, B:240:0x060a, B:244:0x062b, B:249:0x066d, B:254:0x06af, B:259:0x06e2, B:263:0x06fe), top: B:287:0x0472 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:192:0x04df A[Catch: all -> 0x047b, TRY_ENTER, TryCatch #5 {all -> 0x047b, blocks: (B:162:0x0472, B:167:0x0486, B:168:0x048b, B:173:0x049d, B:175:0x04a7, B:180:0x04b5, B:185:0x04c2, B:192:0x04df, B:194:0x04e7, B:196:0x04ed, B:198:0x04f1, B:200:0x04f8, B:201:0x04fe, B:202:0x0527, B:203:0x052a, B:207:0x0540, B:209:0x0548, B:210:0x055d, B:211:0x0560, B:215:0x0571, B:217:0x0579, B:218:0x0590, B:219:0x0593, B:223:0x05a4, B:225:0x05ac, B:226:0x05c1, B:227:0x05c4, B:231:0x05d3, B:235:0x05fd, B:240:0x060a, B:244:0x062b, B:249:0x066d, B:254:0x06af, B:259:0x06e2, B:263:0x06fe), top: B:287:0x0472 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x04e7 A[Catch: all -> 0x047b, TryCatch #5 {all -> 0x047b, blocks: (B:162:0x0472, B:167:0x0486, B:168:0x048b, B:173:0x049d, B:175:0x04a7, B:180:0x04b5, B:185:0x04c2, B:192:0x04df, B:194:0x04e7, B:196:0x04ed, B:198:0x04f1, B:200:0x04f8, B:201:0x04fe, B:202:0x0527, B:203:0x052a, B:207:0x0540, B:209:0x0548, B:210:0x055d, B:211:0x0560, B:215:0x0571, B:217:0x0579, B:218:0x0590, B:219:0x0593, B:223:0x05a4, B:225:0x05ac, B:226:0x05c1, B:227:0x05c4, B:231:0x05d3, B:235:0x05fd, B:240:0x060a, B:244:0x062b, B:249:0x066d, B:254:0x06af, B:259:0x06e2, B:263:0x06fe), top: B:287:0x0472 }] */
    /* JADX WARN: Code duplicated, block: B:196:0x04ed A[Catch: all -> 0x047b, TryCatch #5 {all -> 0x047b, blocks: (B:162:0x0472, B:167:0x0486, B:168:0x048b, B:173:0x049d, B:175:0x04a7, B:180:0x04b5, B:185:0x04c2, B:192:0x04df, B:194:0x04e7, B:196:0x04ed, B:198:0x04f1, B:200:0x04f8, B:201:0x04fe, B:202:0x0527, B:203:0x052a, B:207:0x0540, B:209:0x0548, B:210:0x055d, B:211:0x0560, B:215:0x0571, B:217:0x0579, B:218:0x0590, B:219:0x0593, B:223:0x05a4, B:225:0x05ac, B:226:0x05c1, B:227:0x05c4, B:231:0x05d3, B:235:0x05fd, B:240:0x060a, B:244:0x062b, B:249:0x066d, B:254:0x06af, B:259:0x06e2, B:263:0x06fe), top: B:287:0x0472 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x04f1 A[Catch: all -> 0x047b, TryCatch #5 {all -> 0x047b, blocks: (B:162:0x0472, B:167:0x0486, B:168:0x048b, B:173:0x049d, B:175:0x04a7, B:180:0x04b5, B:185:0x04c2, B:192:0x04df, B:194:0x04e7, B:196:0x04ed, B:198:0x04f1, B:200:0x04f8, B:201:0x04fe, B:202:0x0527, B:203:0x052a, B:207:0x0540, B:209:0x0548, B:210:0x055d, B:211:0x0560, B:215:0x0571, B:217:0x0579, B:218:0x0590, B:219:0x0593, B:223:0x05a4, B:225:0x05ac, B:226:0x05c1, B:227:0x05c4, B:231:0x05d3, B:235:0x05fd, B:240:0x060a, B:244:0x062b, B:249:0x066d, B:254:0x06af, B:259:0x06e2, B:263:0x06fe), top: B:287:0x0472 }] */
    /* JADX WARN: Code duplicated, block: B:199:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:207:0x0540 A[Catch: all -> 0x047b, TRY_ENTER, TryCatch #5 {all -> 0x047b, blocks: (B:162:0x0472, B:167:0x0486, B:168:0x048b, B:173:0x049d, B:175:0x04a7, B:180:0x04b5, B:185:0x04c2, B:192:0x04df, B:194:0x04e7, B:196:0x04ed, B:198:0x04f1, B:200:0x04f8, B:201:0x04fe, B:202:0x0527, B:203:0x052a, B:207:0x0540, B:209:0x0548, B:210:0x055d, B:211:0x0560, B:215:0x0571, B:217:0x0579, B:218:0x0590, B:219:0x0593, B:223:0x05a4, B:225:0x05ac, B:226:0x05c1, B:227:0x05c4, B:231:0x05d3, B:235:0x05fd, B:240:0x060a, B:244:0x062b, B:249:0x066d, B:254:0x06af, B:259:0x06e2, B:263:0x06fe), top: B:287:0x0472 }] */
    /* JADX WARN: Code duplicated, block: B:209:0x0548 A[Catch: all -> 0x047b, LOOP:10: B:205:0x053a->B:209:0x0548, LOOP_END, TryCatch #5 {all -> 0x047b, blocks: (B:162:0x0472, B:167:0x0486, B:168:0x048b, B:173:0x049d, B:175:0x04a7, B:180:0x04b5, B:185:0x04c2, B:192:0x04df, B:194:0x04e7, B:196:0x04ed, B:198:0x04f1, B:200:0x04f8, B:201:0x04fe, B:202:0x0527, B:203:0x052a, B:207:0x0540, B:209:0x0548, B:210:0x055d, B:211:0x0560, B:215:0x0571, B:217:0x0579, B:218:0x0590, B:219:0x0593, B:223:0x05a4, B:225:0x05ac, B:226:0x05c1, B:227:0x05c4, B:231:0x05d3, B:235:0x05fd, B:240:0x060a, B:244:0x062b, B:249:0x066d, B:254:0x06af, B:259:0x06e2, B:263:0x06fe), top: B:287:0x0472 }] */
    /* JADX WARN: Code duplicated, block: B:215:0x0571 A[Catch: all -> 0x047b, TRY_ENTER, TryCatch #5 {all -> 0x047b, blocks: (B:162:0x0472, B:167:0x0486, B:168:0x048b, B:173:0x049d, B:175:0x04a7, B:180:0x04b5, B:185:0x04c2, B:192:0x04df, B:194:0x04e7, B:196:0x04ed, B:198:0x04f1, B:200:0x04f8, B:201:0x04fe, B:202:0x0527, B:203:0x052a, B:207:0x0540, B:209:0x0548, B:210:0x055d, B:211:0x0560, B:215:0x0571, B:217:0x0579, B:218:0x0590, B:219:0x0593, B:223:0x05a4, B:225:0x05ac, B:226:0x05c1, B:227:0x05c4, B:231:0x05d3, B:235:0x05fd, B:240:0x060a, B:244:0x062b, B:249:0x066d, B:254:0x06af, B:259:0x06e2, B:263:0x06fe), top: B:287:0x0472 }] */
    /* JADX WARN: Code duplicated, block: B:217:0x0579 A[Catch: all -> 0x047b, LOOP:11: B:213:0x056b->B:217:0x0579, LOOP_END, TryCatch #5 {all -> 0x047b, blocks: (B:162:0x0472, B:167:0x0486, B:168:0x048b, B:173:0x049d, B:175:0x04a7, B:180:0x04b5, B:185:0x04c2, B:192:0x04df, B:194:0x04e7, B:196:0x04ed, B:198:0x04f1, B:200:0x04f8, B:201:0x04fe, B:202:0x0527, B:203:0x052a, B:207:0x0540, B:209:0x0548, B:210:0x055d, B:211:0x0560, B:215:0x0571, B:217:0x0579, B:218:0x0590, B:219:0x0593, B:223:0x05a4, B:225:0x05ac, B:226:0x05c1, B:227:0x05c4, B:231:0x05d3, B:235:0x05fd, B:240:0x060a, B:244:0x062b, B:249:0x066d, B:254:0x06af, B:259:0x06e2, B:263:0x06fe), top: B:287:0x0472 }] */
    /* JADX WARN: Code duplicated, block: B:223:0x05a4 A[Catch: all -> 0x047b, TRY_ENTER, TryCatch #5 {all -> 0x047b, blocks: (B:162:0x0472, B:167:0x0486, B:168:0x048b, B:173:0x049d, B:175:0x04a7, B:180:0x04b5, B:185:0x04c2, B:192:0x04df, B:194:0x04e7, B:196:0x04ed, B:198:0x04f1, B:200:0x04f8, B:201:0x04fe, B:202:0x0527, B:203:0x052a, B:207:0x0540, B:209:0x0548, B:210:0x055d, B:211:0x0560, B:215:0x0571, B:217:0x0579, B:218:0x0590, B:219:0x0593, B:223:0x05a4, B:225:0x05ac, B:226:0x05c1, B:227:0x05c4, B:231:0x05d3, B:235:0x05fd, B:240:0x060a, B:244:0x062b, B:249:0x066d, B:254:0x06af, B:259:0x06e2, B:263:0x06fe), top: B:287:0x0472 }] */
    /* JADX WARN: Code duplicated, block: B:225:0x05ac A[Catch: all -> 0x047b, LOOP:12: B:221:0x059e->B:225:0x05ac, LOOP_END, TryCatch #5 {all -> 0x047b, blocks: (B:162:0x0472, B:167:0x0486, B:168:0x048b, B:173:0x049d, B:175:0x04a7, B:180:0x04b5, B:185:0x04c2, B:192:0x04df, B:194:0x04e7, B:196:0x04ed, B:198:0x04f1, B:200:0x04f8, B:201:0x04fe, B:202:0x0527, B:203:0x052a, B:207:0x0540, B:209:0x0548, B:210:0x055d, B:211:0x0560, B:215:0x0571, B:217:0x0579, B:218:0x0590, B:219:0x0593, B:223:0x05a4, B:225:0x05ac, B:226:0x05c1, B:227:0x05c4, B:231:0x05d3, B:235:0x05fd, B:240:0x060a, B:244:0x062b, B:249:0x066d, B:254:0x06af, B:259:0x06e2, B:263:0x06fe), top: B:287:0x0472 }] */
    /* JADX WARN: Code duplicated, block: B:231:0x05d3 A[Catch: all -> 0x047b, LOOP:13: B:229:0x05cd->B:231:0x05d3, LOOP_END, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x047b, blocks: (B:162:0x0472, B:167:0x0486, B:168:0x048b, B:173:0x049d, B:175:0x04a7, B:180:0x04b5, B:185:0x04c2, B:192:0x04df, B:194:0x04e7, B:196:0x04ed, B:198:0x04f1, B:200:0x04f8, B:201:0x04fe, B:202:0x0527, B:203:0x052a, B:207:0x0540, B:209:0x0548, B:210:0x055d, B:211:0x0560, B:215:0x0571, B:217:0x0579, B:218:0x0590, B:219:0x0593, B:223:0x05a4, B:225:0x05ac, B:226:0x05c1, B:227:0x05c4, B:231:0x05d3, B:235:0x05fd, B:240:0x060a, B:244:0x062b, B:249:0x066d, B:254:0x06af, B:259:0x06e2, B:263:0x06fe), top: B:287:0x0472 }] */
    /* JADX WARN: Code duplicated, block: B:235:0x05fd A[Catch: all -> 0x047b, TRY_ENTER, TryCatch #5 {all -> 0x047b, blocks: (B:162:0x0472, B:167:0x0486, B:168:0x048b, B:173:0x049d, B:175:0x04a7, B:180:0x04b5, B:185:0x04c2, B:192:0x04df, B:194:0x04e7, B:196:0x04ed, B:198:0x04f1, B:200:0x04f8, B:201:0x04fe, B:202:0x0527, B:203:0x052a, B:207:0x0540, B:209:0x0548, B:210:0x055d, B:211:0x0560, B:215:0x0571, B:217:0x0579, B:218:0x0590, B:219:0x0593, B:223:0x05a4, B:225:0x05ac, B:226:0x05c1, B:227:0x05c4, B:231:0x05d3, B:235:0x05fd, B:240:0x060a, B:244:0x062b, B:249:0x066d, B:254:0x06af, B:259:0x06e2, B:263:0x06fe), top: B:287:0x0472 }] */
    /* JADX WARN: Code duplicated, block: B:237:0x0605  */
    /* JADX WARN: Code duplicated, block: B:238:0x0606  */
    /* JADX WARN: Code duplicated, block: B:240:0x060a A[Catch: all -> 0x047b, TRY_LEAVE, TryCatch #5 {all -> 0x047b, blocks: (B:162:0x0472, B:167:0x0486, B:168:0x048b, B:173:0x049d, B:175:0x04a7, B:180:0x04b5, B:185:0x04c2, B:192:0x04df, B:194:0x04e7, B:196:0x04ed, B:198:0x04f1, B:200:0x04f8, B:201:0x04fe, B:202:0x0527, B:203:0x052a, B:207:0x0540, B:209:0x0548, B:210:0x055d, B:211:0x0560, B:215:0x0571, B:217:0x0579, B:218:0x0590, B:219:0x0593, B:223:0x05a4, B:225:0x05ac, B:226:0x05c1, B:227:0x05c4, B:231:0x05d3, B:235:0x05fd, B:240:0x060a, B:244:0x062b, B:249:0x066d, B:254:0x06af, B:259:0x06e2, B:263:0x06fe), top: B:287:0x0472 }] */
    /* JADX WARN: Code duplicated, block: B:244:0x062b A[Catch: all -> 0x047b, LOOP:14: B:242:0x0625->B:244:0x062b, LOOP_END, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x047b, blocks: (B:162:0x0472, B:167:0x0486, B:168:0x048b, B:173:0x049d, B:175:0x04a7, B:180:0x04b5, B:185:0x04c2, B:192:0x04df, B:194:0x04e7, B:196:0x04ed, B:198:0x04f1, B:200:0x04f8, B:201:0x04fe, B:202:0x0527, B:203:0x052a, B:207:0x0540, B:209:0x0548, B:210:0x055d, B:211:0x0560, B:215:0x0571, B:217:0x0579, B:218:0x0590, B:219:0x0593, B:223:0x05a4, B:225:0x05ac, B:226:0x05c1, B:227:0x05c4, B:231:0x05d3, B:235:0x05fd, B:240:0x060a, B:244:0x062b, B:249:0x066d, B:254:0x06af, B:259:0x06e2, B:263:0x06fe), top: B:287:0x0472 }] */
    /* JADX WARN: Code duplicated, block: B:249:0x066d A[Catch: all -> 0x047b, LOOP:15: B:247:0x0667->B:249:0x066d, LOOP_END, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x047b, blocks: (B:162:0x0472, B:167:0x0486, B:168:0x048b, B:173:0x049d, B:175:0x04a7, B:180:0x04b5, B:185:0x04c2, B:192:0x04df, B:194:0x04e7, B:196:0x04ed, B:198:0x04f1, B:200:0x04f8, B:201:0x04fe, B:202:0x0527, B:203:0x052a, B:207:0x0540, B:209:0x0548, B:210:0x055d, B:211:0x0560, B:215:0x0571, B:217:0x0579, B:218:0x0590, B:219:0x0593, B:223:0x05a4, B:225:0x05ac, B:226:0x05c1, B:227:0x05c4, B:231:0x05d3, B:235:0x05fd, B:240:0x060a, B:244:0x062b, B:249:0x066d, B:254:0x06af, B:259:0x06e2, B:263:0x06fe), top: B:287:0x0472 }] */
    /* JADX WARN: Code duplicated, block: B:254:0x06af A[Catch: all -> 0x047b, LOOP:16: B:252:0x06a9->B:254:0x06af, LOOP_END, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x047b, blocks: (B:162:0x0472, B:167:0x0486, B:168:0x048b, B:173:0x049d, B:175:0x04a7, B:180:0x04b5, B:185:0x04c2, B:192:0x04df, B:194:0x04e7, B:196:0x04ed, B:198:0x04f1, B:200:0x04f8, B:201:0x04fe, B:202:0x0527, B:203:0x052a, B:207:0x0540, B:209:0x0548, B:210:0x055d, B:211:0x0560, B:215:0x0571, B:217:0x0579, B:218:0x0590, B:219:0x0593, B:223:0x05a4, B:225:0x05ac, B:226:0x05c1, B:227:0x05c4, B:231:0x05d3, B:235:0x05fd, B:240:0x060a, B:244:0x062b, B:249:0x066d, B:254:0x06af, B:259:0x06e2, B:263:0x06fe), top: B:287:0x0472 }] */
    /* JADX WARN: Code duplicated, block: B:259:0x06e2 A[Catch: all -> 0x047b, LOOP:17: B:257:0x06dc->B:259:0x06e2, LOOP_END, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x047b, blocks: (B:162:0x0472, B:167:0x0486, B:168:0x048b, B:173:0x049d, B:175:0x04a7, B:180:0x04b5, B:185:0x04c2, B:192:0x04df, B:194:0x04e7, B:196:0x04ed, B:198:0x04f1, B:200:0x04f8, B:201:0x04fe, B:202:0x0527, B:203:0x052a, B:207:0x0540, B:209:0x0548, B:210:0x055d, B:211:0x0560, B:215:0x0571, B:217:0x0579, B:218:0x0590, B:219:0x0593, B:223:0x05a4, B:225:0x05ac, B:226:0x05c1, B:227:0x05c4, B:231:0x05d3, B:235:0x05fd, B:240:0x060a, B:244:0x062b, B:249:0x066d, B:254:0x06af, B:259:0x06e2, B:263:0x06fe), top: B:287:0x0472 }] */
    /* JADX WARN: Code duplicated, block: B:263:0x06fe A[Catch: all -> 0x047b, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x047b, blocks: (B:162:0x0472, B:167:0x0486, B:168:0x048b, B:173:0x049d, B:175:0x04a7, B:180:0x04b5, B:185:0x04c2, B:192:0x04df, B:194:0x04e7, B:196:0x04ed, B:198:0x04f1, B:200:0x04f8, B:201:0x04fe, B:202:0x0527, B:203:0x052a, B:207:0x0540, B:209:0x0548, B:210:0x055d, B:211:0x0560, B:215:0x0571, B:217:0x0579, B:218:0x0590, B:219:0x0593, B:223:0x05a4, B:225:0x05ac, B:226:0x05c1, B:227:0x05c4, B:231:0x05d3, B:235:0x05fd, B:240:0x060a, B:244:0x062b, B:249:0x066d, B:254:0x06af, B:259:0x06e2, B:263:0x06fe), top: B:287:0x0472 }] */
    /* JADX WARN: Code duplicated, block: B:266:0x074c  */
    /* JADX WARN: Code duplicated, block: B:268:0x0751  */
    /* JADX WARN: Code duplicated, block: B:277:0x0456 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:0x0416 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x02c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x034e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:305:0x03be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x03a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:0x03f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:0x03e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x0434 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:0x0441 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x0486 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:0x04a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x0497 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:323:0x0527 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:324:0x052b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:0x04fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:0x055d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x0590 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:331:0x05c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:339:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f9 A[Catch: all -> 0x00dd, TryCatch #6 {all -> 0x00dd, blocks: (B:74:0x01d4, B:76:0x01de, B:78:0x01e8, B:80:0x01f2, B:83:0x01fd, B:85:0x0207, B:87:0x0211, B:93:0x0223, B:41:0x00c6, B:43:0x00d0, B:51:0x00e2, B:55:0x00f5, B:57:0x00f9, B:61:0x012d, B:63:0x0131, B:65:0x0139, B:67:0x0141, B:70:0x0152), top: B:288:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0128  */
    /* JADX WARN: Code duplicated, block: B:60:0x012b  */
    /* JADX WARN: Code duplicated, block: B:72:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:73:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:76:0x01de A[Catch: all -> 0x00dd, TryCatch #6 {all -> 0x00dd, blocks: (B:74:0x01d4, B:76:0x01de, B:78:0x01e8, B:80:0x01f2, B:83:0x01fd, B:85:0x0207, B:87:0x0211, B:93:0x0223, B:41:0x00c6, B:43:0x00d0, B:51:0x00e2, B:55:0x00f5, B:57:0x00f9, B:61:0x012d, B:63:0x0131, B:65:0x0139, B:67:0x0141, B:70:0x0152), top: B:288:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:91:0x021f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0223 A[Catch: all -> 0x00dd, TRY_LEAVE, TryCatch #6 {all -> 0x00dd, blocks: (B:74:0x01d4, B:76:0x01de, B:78:0x01e8, B:80:0x01f2, B:83:0x01fd, B:85:0x0207, B:87:0x0211, B:93:0x0223, B:41:0x00c6, B:43:0x00d0, B:51:0x00e2, B:55:0x00f5, B:57:0x00f9, B:61:0x012d, B:63:0x0131, B:65:0x0139, B:67:0x0141, B:70:0x0152), top: B:288:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x025c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0276  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c3, code lost:
    
        if (r0 == r7) goto L36;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:57:0x00f9, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [an4] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v40 */
    /* JADX WARN: Type inference failed for: r13v42 */
    /* JADX WARN: Type inference failed for: r13v48 */
    /* JADX WARN: Type inference failed for: r13v49 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v51 */
    /* JADX WARN: Type inference failed for: r13v52 */
    /* JADX WARN: Type inference failed for: r13v53 */
    /* JADX WARN: Type inference failed for: r13v54 */
    /* JADX WARN: Type inference failed for: r13v55 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r14v1, types: [an4] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [an4] */
    /* JADX WARN: Type inference failed for: r14v35 */
    /* JADX WARN: Type inference failed for: r14v37 */
    /* JADX WARN: Type inference failed for: r14v38 */
    /* JADX WARN: Type inference failed for: r14v5, types: [an4] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r41v0 */
    /* JADX WARN: Type inference failed for: r41v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r41v2 */
    /* JADX WARN: Type inference failed for: r6v56 */
    /* JADX WARN: Type inference failed for: r6v57, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r6v62 */
    /* JADX WARN: Type inference failed for: r6v63, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r6v76 */
    /* JADX WARN: Type inference failed for: r6v77 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.dy0 r43) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b37.b(dy0):java.lang.Object");
    }
}
