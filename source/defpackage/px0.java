package defpackage;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class px0 {
    static {
        qr.m0(new String[]{"json", "ld+json", "xml", "xhtml+xml", "rss+xml", "atom+xml", "x-www-form-urlencoded", "svg+xml"});
    }

    public static final Charset a(nx0 nx0Var) {
        String strA = nx0Var.a("charset");
        if (strA == null) {
            return null;
        }
        try {
            Charset charset = cj0.a;
            Charset charsetForName = Charset.forName(strA);
            charsetForName.getClass();
            return charsetForName;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        if (defpackage.dw6.C(r1.b, r7, true) != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.nx0 b(defpackage.nx0 r6, java.nio.charset.Charset r7) {
        /*
            r6.getClass()
            r7.getClass()
            java.lang.String r7 = r7.name()
            r7.getClass()
            java.util.List r0 = r6.b
            int r1 = r0.size()
            java.lang.String r2 = "charset"
            if (r1 == 0) goto L5a
            r3 = 1
            if (r1 == r3) goto L42
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L21
            goto L5a
        L21:
            java.util.Iterator r1 = r0.iterator()
        L25:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L5a
            java.lang.Object r4 = r1.next()
            rp2 r4 = (defpackage.rp2) r4
            java.lang.String r5 = r4.a
            boolean r5 = defpackage.dw6.C(r5, r2, r3)
            if (r5 == 0) goto L25
            java.lang.String r4 = r4.b
            boolean r4 = defpackage.dw6.C(r4, r7, r3)
            if (r4 == 0) goto L25
            goto L59
        L42:
            r1 = 0
            java.lang.Object r1 = r0.get(r1)
            rp2 r1 = (defpackage.rp2) r1
            java.lang.String r4 = r1.a
            boolean r4 = defpackage.dw6.C(r4, r2, r3)
            if (r4 == 0) goto L5a
            java.lang.String r1 = r1.b
            boolean r1 = defpackage.dw6.C(r1, r7, r3)
            if (r1 == 0) goto L5a
        L59:
            return r6
        L5a:
            nx0 r1 = new nx0
            java.lang.String r3 = r6.c
            java.lang.String r4 = r6.d
            java.lang.String r6 = r6.a
            rp2 r5 = new rp2
            r5.<init>(r2, r7)
            java.util.ArrayList r7 = defpackage.on0.C0(r0, r5)
            r1.<init>(r3, r4, r6, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.px0.b(nx0, java.nio.charset.Charset):nx0");
    }
}
