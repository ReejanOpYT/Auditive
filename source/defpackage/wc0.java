package defpackage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wc0 {
    public final dm6 a;
    public final long b;
    public y31 c;
    public long d;
    public File e;
    public OutputStream f;
    public long g;
    public long h;
    public px5 i;

    public wc0(dm6 dm6Var) {
        dm6Var.getClass();
        this.a = dm6Var;
        this.b = 5242880L;
    }

    public final void a() {
        OutputStream outputStream = this.f;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            nl7.h(this.f);
            this.f = null;
            File file = this.e;
            this.e = null;
            dm6 dm6Var = this.a;
            long j = this.g;
            synchronized (dm6Var) {
                if (file.exists()) {
                    if (j == 0) {
                        file.delete();
                        return;
                    }
                    em6 em6VarB = em6.b(file, j, -9223372036854775807L, dm6Var.c);
                    em6VarB.getClass();
                    nd0 nd0VarJ = dm6Var.c.j(em6VarB.i);
                    nd0VarJ.getClass();
                    l5.j(nd0VarJ.c(em6VarB.m, em6VarB.n));
                    long jA = dx0.a(nd0VarJ.e);
                    if (jA != -1) {
                        l5.j(em6VarB.m + em6VarB.n <= jA);
                    }
                    if (dm6Var.d == null) {
                        dm6Var.a(em6VarB);
                        dm6Var.c.t();
                        dm6Var.notifyAll();
                        return;
                    }
                    try {
                        dm6Var.d.B(em6VarB.n, em6VarB.q, file.getName());
                        dm6Var.a(em6VarB);
                        try {
                            dm6Var.c.t();
                            dm6Var.notifyAll();
                            return;
                        } catch (IOException e) {
                            throw new oc0(e);
                        }
                    } catch (IOException e2) {
                        throw new oc0(e2);
                    }
                    throw th;
                }
            }
        } catch (Throwable th) {
            nl7.h(this.f);
            this.f = null;
            File file2 = this.e;
            this.e = null;
            file2.delete();
            throw th;
        }
    }

    public final void b(y31 y31Var) {
        File fileC;
        long j = y31Var.g;
        long jMin = j == -1 ? -1L : Math.min(j - this.h, this.d);
        dm6 dm6Var = this.a;
        String str = y31Var.h;
        int i = nl7.a;
        long j2 = y31Var.f + this.h;
        synchronized (dm6Var) {
            try {
                dm6Var.c();
                nd0 nd0VarJ = dm6Var.c.j(str);
                nd0VarJ.getClass();
                l5.j(nd0VarJ.c(j2, jMin));
                if (!dm6Var.a.exists()) {
                    dm6.d(dm6Var.a);
                    dm6Var.l();
                }
                am3 am3Var = dm6Var.b;
                if (jMin != -1) {
                    am3Var.a(dm6Var, jMin);
                } else {
                    am3Var.getClass();
                }
                File file = new File(dm6Var.a, Integer.toString(dm6Var.f.nextInt(10)));
                if (!file.exists()) {
                    dm6.d(file);
                }
                fileC = em6.c(file, nd0VarJ.a, j2, System.currentTimeMillis());
            } catch (Throwable th) {
                throw th;
            }
        }
        this.e = fileC;
        FileOutputStream fileOutputStream = new FileOutputStream(this.e);
        px5 px5Var = this.i;
        if (px5Var == null) {
            this.i = new px5(fileOutputStream, 20480);
        } else {
            px5Var.c(fileOutputStream);
        }
        this.f = this.i;
        this.g = 0L;
    }
}
