package defpackage;

import java.io.IOException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pw4 implements tm0 {
    public final u52 a;
    public final l45 b;
    public final pm6 c;
    public final lw4 d;
    public final mw e;
    public final cn4 f;

    public pw4(u52 u52Var, l45 l45Var, pm6 pm6Var, lw4 lw4Var) {
        l45Var.getClass();
        pm6Var.getClass();
        this.a = u52Var;
        this.b = l45Var;
        this.c = pm6Var;
        this.d = lw4Var;
        this.e = new mw();
        this.f = new cn4();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x008e */
    /* JADX WARN: Code duplicated, block: B:31:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0077  */
    /* JADX WARN: Code duplicated, block: B:60:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.ic5 r8, defpackage.dy0 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.nw4
            if (r0 == 0) goto L13
            r0 = r9
            nw4 r0 = (defpackage.nw4) r0
            int r1 = r0.q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.q = r1
            goto L18
        L13:
            nw4 r0 = new nw4
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.o
            int r1 = r0.q
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L38
            if (r1 != r2) goto L32
            boolean r7 = r0.n
            kw4 r8 = r0.m
            pw4 r0 = r0.i
            defpackage.mt.R(r9)     // Catch: java.lang.Throwable -> L2c
            goto L6d
        L2c:
            r9 = move-exception
            r6 = r9
            r9 = r7
            r7 = r0
            r0 = r6
            goto L85
        L32:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ed0.l(r7)
            return r3
        L38:
            defpackage.mt.R(r9)
            mw r9 = r7.e
            java.util.concurrent.atomic.AtomicBoolean r9 = r9.a
            boolean r9 = r9.get()
            if (r9 != 0) goto L97
            cn4 r9 = r7.f
            boolean r9 = r9.tryLock()
            kw4 r1 = new kw4     // Catch: java.lang.Throwable -> L8e
            u52 r4 = r7.a     // Catch: java.lang.Throwable -> L8e
            l45 r5 = r7.b     // Catch: java.lang.Throwable -> L8e
            r1.<init>(r4, r5)     // Catch: java.lang.Throwable -> L8e
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r9)     // Catch: java.lang.Throwable -> L82
            r0.i = r7     // Catch: java.lang.Throwable -> L82
            r0.m = r1     // Catch: java.lang.Throwable -> L82
            r0.n = r9     // Catch: java.lang.Throwable -> L82
            r0.q = r2     // Catch: java.lang.Throwable -> L82
            java.lang.Object r8 = r8.invoke(r1, r4, r0)     // Catch: java.lang.Throwable -> L82
            vz0 r0 = defpackage.vz0.i
            if (r8 != r0) goto L69
            return r0
        L69:
            r0 = r7
            r7 = r9
            r9 = r8
            r8 = r1
        L6d:
            r8.close()     // Catch: java.lang.Throwable -> L72
            r8 = r3
            goto L73
        L72:
            r8 = move-exception
        L73:
            if (r8 != 0) goto L7d
            if (r7 == 0) goto L7c
            cn4 r7 = r0.f
            r7.e(r3)
        L7c:
            return r9
        L7d:
            throw r8     // Catch: java.lang.Throwable -> L7e
        L7e:
            r8 = move-exception
            r9 = r7
            r7 = r0
            goto L8f
        L82:
            r8 = move-exception
            r0 = r8
            r8 = r1
        L85:
            r8.close()     // Catch: java.lang.Throwable -> L89
            goto L8d
        L89:
            r8 = move-exception
            defpackage.bc1.f(r0, r8)     // Catch: java.lang.Throwable -> L8e
        L8d:
            throw r0     // Catch: java.lang.Throwable -> L8e
        L8e:
            r8 = move-exception
        L8f:
            if (r9 == 0) goto L96
            cn4 r7 = r7.f
            r7.e(r3)
        L96:
            throw r8
        L97:
            java.lang.String r7 = "StorageConnection has already been disposed."
            defpackage.ed0.l(r7)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pw4.b(ic5, dy0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ba A[Catch: all -> 0x00ca, IOException -> 0x00cd, TRY_ENTER, TryCatch #9 {IOException -> 0x00cd, all -> 0x00ca, blocks: (B:38:0x00ba, B:40:0x00c2, B:48:0x00d6, B:55:0x00e5, B:54:0x00e2, B:51:0x00dd), top: B:85:0x0023, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2 A[Catch: all -> 0x00ca, IOException -> 0x00cd, TRY_LEAVE, TryCatch #9 {IOException -> 0x00cd, all -> 0x00ca, blocks: (B:38:0x00ba, B:40:0x00c2, B:48:0x00d6, B:55:0x00e5, B:54:0x00e2, B:51:0x00dd), top: B:85:0x0023, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d6 A[Catch: all -> 0x00ca, IOException -> 0x00cd, TRY_ENTER, TRY_LEAVE, TryCatch #9 {IOException -> 0x00cd, all -> 0x00ca, blocks: (B:38:0x00ba, B:40:0x00c2, B:48:0x00d6, B:55:0x00e5, B:54:0x00e2, B:51:0x00dd), top: B:85:0x0023, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x00f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:86:? A[Catch: all -> 0x00e6, SYNTHETIC, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x00e6, blocks: (B:60:0x00eb, B:62:0x00f3, B:63:0x00f8, B:28:0x0086, B:29:0x0096), top: B:77:0x0086 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [an4] */
    /* JADX WARN: Type inference failed for: r0v14, types: [an4] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [u52] */
    /* JADX WARN: Type inference failed for: r0v5, types: [u52] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, u41] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v2, types: [l45] */
    /* JADX WARN: Type inference failed for: r10v5, types: [l45] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [l45] */
    /* JADX WARN: Type inference failed for: r10v9, types: [l45] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [an4] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [pw4] */
    /* JADX WARN: Type inference failed for: r1v12, types: [pw4] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2, types: [cy0, java.lang.Object, ow4] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [pw4] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v2, types: [cn4, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [gg2] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [u52] */
    /* JADX WARN: Type inference failed for: r9v17, types: [u52] */
    /* JADX WARN: Type inference failed for: r9v20, types: [u52] */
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
    public final Object c(u41 u41Var, dy0 dy0Var) {
        ?? ow4Var;
        ?? r11;
        ?? r10;
        ?? r1;
        ?? r2;
        l45 l45Var;
        ?? r7;
        rw4 rw4Var;
        tm0 tm0Var;
        Throwable th;
        ?? r3;
        ?? r0;
        ?? r12;
        ?? r4 = ".tmp";
        if (dy0Var instanceof ow4) {
            ow4 ow4Var2 = (ow4) dy0Var;
            int i = ow4Var2.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                ow4Var2.r = i - Integer.MIN_VALUE;
                ow4Var = ow4Var2;
            } else {
                ow4Var = new ow4(this, dy0Var);
            }
        } else {
            ow4Var = new ow4(this, dy0Var);
        }
        Object obj = ow4Var.p;
        int i2 = ow4Var.r;
        vz0 vz0Var = vz0.i;
        try {
            try {
                try {
                    try {
                        if (i2 == 0) {
                            mt.R(obj);
                            if (this.e.a.get()) {
                                ed0.l("StorageConnection has already been disposed.");
                                return null;
                            }
                            l45 l45VarC = this.b.c();
                            if (l45VarC == null) {
                                ed0.l("must have a parent path");
                                return null;
                            }
                            this.a.c(l45VarC);
                            ow4Var.i = this;
                            ow4Var.m = u41Var;
                            ow4Var.n = l45VarC;
                            ?? r5 = this.f;
                            ow4Var.o = r5;
                            ow4Var.r = 1;
                            if (r5.c(ow4Var) != vz0Var) {
                                r2 = u41Var;
                                l45Var = l45VarC;
                                r11 = r5;
                            }
                            return vz0Var;
                        }
                        if (i2 != 1) {
                            if (i2 != 2) {
                                ed0.l("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            tm0Var = (tm0) ow4Var.o;
                            u41Var = ow4Var.n;
                            r4 = (an4) ow4Var.m;
                            ow4Var = ow4Var.i;
                            try {
                                mt.R(obj);
                                r0 = r4;
                                r3 = ow4Var;
                                r12 = u41Var;
                                try {
                                    tm0Var.close();
                                    th = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                                if (th == null) {
                                    throw th;
                                }
                                if (r3.a.g(r12)) {
                                    r3.a.b(r12, r3.b);
                                }
                                r0.e(null);
                                return Unit.a;
                            } catch (Throwable th3) {
                                th = th3;
                                try {
                                    tm0Var.close();
                                } catch (Throwable th4) {
                                    bc1.f(th, th4);
                                }
                                throw th;
                            }
                        }
                        an4 an4Var = (an4) ow4Var.o;
                        l45Var = ow4Var.n;
                        gg2 gg2Var = (gg2) ow4Var.m;
                        pw4 pw4Var = ow4Var.i;
                        mt.R(obj);
                        r11 = an4Var;
                        this = pw4Var;
                        r2 = gg2Var;
                        ow4Var.i = this;
                        ow4Var.m = r11;
                        ow4Var.n = u41Var;
                        ow4Var.o = rw4Var;
                        ow4Var.r = 2;
                        if (r2.invoke(rw4Var, ow4Var) != vz0Var) {
                            r3 = this;
                            tm0Var = rw4Var;
                            r0 = r11;
                            r12 = u41Var;
                            tm0Var.close();
                            th = null;
                            if (th == null) {
                                throw th;
                            }
                            if (r3.a.g(r12)) {
                                r3.a.b(r12, r3.b);
                            }
                            r0.e(null);
                            return Unit.a;
                        }
                        return vz0Var;
                    } catch (Throwable th5) {
                        ow4Var = this;
                        tm0Var = rw4Var;
                        r4 = r11;
                        th = th5;
                        tm0Var.close();
                        throw th;
                    }
                    r7.e(u41Var);
                    rw4Var = new rw4(r7, u41Var);
                } catch (IOException e) {
                    r1 = this;
                    e = e;
                    r10 = u41Var;
                    r11 = r11;
                    if (r1.a.g(r10)) {
                        throw e;
                    }
                    try {
                        r1.a.e(r10);
                        throw e;
                    } catch (IOException unused) {
                        throw e;
                    }
                }
                l45 l45Var2 = this.b;
                r7 = this.a;
                u41Var = l45Var.e(l45Var2.b().concat(".tmp"));
            } catch (Throwable th6) {
                th = th6;
                r11.e(null);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            r11 = r4;
            r1 = ow4Var;
            r10 = u41Var;
            if (r1.a.g(r10)) {
                throw e;
            }
            r1.a.e(r10);
            throw e;
        } catch (Throwable th7) {
            th = th7;
            r11 = r4;
            r11.e(null);
            throw th;
        }
    }

    @Override // defpackage.tm0
    public final void close() {
        this.e.a.set(true);
        this.d.b();
    }
}
