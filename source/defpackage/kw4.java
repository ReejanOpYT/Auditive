package defpackage;

import java.io.FileNotFoundException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class kw4 implements kp5 {
    public final u52 a;
    public final l45 b;
    public final mw c;

    public kw4(u52 u52Var, l45 l45Var) {
        l45Var.getClass();
        this.a = u52Var;
        this.b = l45Var;
        this.c = new mw();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x007f A[Catch: FileNotFoundException -> 0x0083, TRY_ENTER, TryCatch #2 {FileNotFoundException -> 0x0083, blocks: (B:43:0x007f, B:46:0x0087, B:20:0x003f), top: B:58:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0087 A[Catch: FileNotFoundException -> 0x0083, TRY_LEAVE, TryCatch #2 {FileNotFoundException -> 0x0083, blocks: (B:43:0x007f, B:46:0x0087, B:20:0x003f), top: B:58:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:54:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object b(kw4 kw4Var, dy0 dy0Var) throws Throwable {
        jw4 jw4Var;
        kw4 kw4Var2;
        FileNotFoundException e;
        up5 up5Var;
        if (dy0Var instanceof jw4) {
            jw4Var = (jw4) dy0Var;
            int i = jw4Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                jw4Var.p = i - Integer.MIN_VALUE;
            } else {
                jw4Var = new jw4(kw4Var, dy0Var);
            }
        } else {
            jw4Var = new jw4(kw4Var, dy0Var);
        }
        Object objJ = jw4Var.n;
        int i2 = jw4Var.p;
        Throwable th = null;
        if (i2 != 0) {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            up5Var = jw4Var.m;
            kw4Var2 = jw4Var.i;
            try {
                mt.R(objJ);
                if (up5Var != null) {
                    try {
                        up5Var.close();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (up5Var != null) {
                    try {
                        up5Var.close();
                    } catch (Throwable th4) {
                        try {
                            bc1.f(th, th4);
                        } catch (FileNotFoundException e2) {
                            e = e2;
                            if (kw4Var2.a.g(kw4Var2.b)) {
                                throw e;
                            }
                            return nb1.l();
                        }
                    }
                }
                th = th;
                objJ = null;
            }
            if (th == null) {
                throw th;
            }
            objJ.getClass();
            return objJ;
        }
        mt.R(objJ);
        if (kw4Var.c.a.get()) {
            ed0.l("This scope has already been closed.");
            return null;
        }
        try {
            sr6 sr6VarN = kw4Var.a.n(kw4Var.b);
            sr6VarN.getClass();
            up5 up5Var2 = new up5(sr6VarN);
            try {
                jw4Var.i = kw4Var;
                jw4Var.m = up5Var2;
                jw4Var.p = 1;
                objJ = nn2.j(up5Var2);
                vz0 vz0Var = vz0.i;
                if (objJ == vz0Var) {
                    return vz0Var;
                }
                kw4Var2 = kw4Var;
                up5Var = up5Var2;
                if (up5Var != null) {
                    up5Var.close();
                }
                if (th == null) {
                    throw th;
                }
                objJ.getClass();
                return objJ;
            } catch (Throwable th5) {
                th = th5;
                kw4Var2 = kw4Var;
                up5Var = up5Var2;
                if (up5Var != null) {
                    up5Var.close();
                }
                th = th;
                objJ = null;
            }
        } catch (FileNotFoundException e3) {
            kw4Var2 = kw4Var;
            e = e3;
            if (kw4Var2.a.g(kw4Var2.b)) {
                return nb1.l();
            }
            throw e;
        }
    }

    @Override // defpackage.kp5
    public final Object a(ic5 ic5Var) {
        return b(this, ic5Var);
    }

    @Override // defpackage.tm0
    public final void close() {
        this.c.a.set(true);
    }
}
