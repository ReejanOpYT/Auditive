package defpackage;

import android.util.SparseArray;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sc0 implements od0 {
    public boolean i;
    public Object m;
    public Object n;
    public Object o;
    public Object p;

    public static int i(nd0 nd0Var, int i) {
        int iHashCode = nd0Var.b.hashCode() + (nd0Var.a * 31);
        r61 r61Var = nd0Var.e;
        if (i < 2) {
            long jA = dx0.a(r61Var);
            return (iHashCode * 31) + ((int) (jA ^ (jA >>> 32)));
        }
        return r61Var.hashCode() + (iHashCode * 31);
    }

    public static nd0 q(int i, DataInputStream dataInputStream) throws IOException {
        r61 r61VarR;
        int i2 = dataInputStream.readInt();
        String utf = dataInputStream.readUTF();
        if (i < 2) {
            long j = dataInputStream.readLong();
            v63 v63Var = new v63((byte) 20);
            v63Var.k(Long.valueOf(j), "exo_len");
            r61VarR = r61.c.b(v63Var);
        } else {
            r61VarR = vn.r(dataInputStream);
        }
        return new nd0(i2, utf, r61VarR);
    }

    public void a() {
        synchronized (((tc0) this.p)) {
            if (this.i) {
                return;
            }
            this.i = true;
            ml7.d((bn6) this.n);
            try {
                ((eg1) this.m).a();
            } catch (IOException unused) {
            }
        }
    }

    @Override // defpackage.od0
    public void b(HashMap map) throws Throwable {
        v63 v63Var = (v63) this.o;
        DataOutputStream dataOutputStream = null;
        try {
            nw nwVarE = v63Var.E();
            px5 px5Var = (px5) this.p;
            if (px5Var == null) {
                this.p = new px5(nwVarE);
            } else {
                px5Var.c(nwVarE);
            }
            DataOutputStream dataOutputStream2 = new DataOutputStream((px5) this.p);
            try {
                dataOutputStream2.writeInt(2);
                dataOutputStream2.writeInt(0);
                dataOutputStream2.writeInt(map.size());
                int i = 0;
                for (nd0 nd0Var : map.values()) {
                    dataOutputStream2.writeInt(nd0Var.a);
                    dataOutputStream2.writeUTF(nd0Var.b);
                    vn.v(nd0Var.e, dataOutputStream2);
                    i += i(nd0Var, 2);
                }
                dataOutputStream2.writeInt(i);
                dataOutputStream2.close();
                ((File) v63Var.n).delete();
                int i2 = nl7.a;
                this.i = false;
            } catch (Throwable th) {
                th = th;
                dataOutputStream = dataOutputStream2;
                nl7.h(dataOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public void c(fx4 fx4Var) {
        ((vw) this.n).g(new h88(o27.a, fx4Var));
        w();
    }

    @Override // defpackage.od0
    public void d(nd0 nd0Var, boolean z) {
        this.i = true;
    }

    public void e(ox4 ox4Var) {
        ((vw) this.n).g(new h88(o27.a, ox4Var));
        w();
    }

    public IOException f(boolean z, boolean z2, IOException iOException) {
        yp5 yp5Var = (yp5) this.m;
        if (iOException != null) {
            s(iOException);
        }
        return yp5Var.g(this, z2, z, iOException);
    }

    public Exception g() {
        Exception exc;
        synchronized (this.m) {
            exc = (Exception) this.p;
        }
        return exc;
    }

    public Object h() {
        Object obj;
        synchronized (this.m) {
            try {
                fd1.q("Task is not yet complete", this.i);
                Exception exc = (Exception) this.p;
                if (exc != null) {
                    throw new dq0(exc);
                }
                obj = this.o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // defpackage.od0
    public void j(nd0 nd0Var) {
        this.i = true;
    }

    public boolean k() {
        boolean z;
        synchronized (this.m) {
            z = false;
            if (this.i && ((Exception) this.p) == null) {
                z = true;
            }
        }
        return z;
    }

    @Override // defpackage.od0
    public boolean l() {
        v63 v63Var = (v63) this.o;
        return ((File) v63Var.m).exists() || ((File) v63Var.n).exists();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int m(pb4 pb4Var, ae aeVar, boolean z) {
        int i;
        Object[] objArr;
        int i2;
        int i3;
        uq2 uq2Var = (uq2) this.n;
        xq2 xq2Var = (xq2) this.p;
        if (this.i) {
            return 0;
        }
        try {
            this.i = true;
            vw vwVarK = ((p44) this.o).K(pb4Var, aeVar);
            ju3 ju3Var = (ju3) vwVarK.c;
            int iF = ju3Var.f();
            while (true) {
                if (i >= iF) {
                    objArr = true;
                    break;
                }
                nh5 nh5Var = (nh5) ju3Var.g(i);
                i = (nh5Var.d || nh5Var.h) ? 0 : i + 1;
                objArr = false;
                break;
            }
            int iF2 = ju3Var.f();
            for (int i4 = 0; i4 < iF2; i4++) {
                nh5 nh5Var2 = (nh5) ju3Var.g(i4);
                if (objArr != false || ob1.j(nh5Var2)) {
                    ((ki3) this.m).C(nh5Var2.c, xq2Var, nh5Var2.i, true);
                    if (!xq2Var.i.h()) {
                        uq2Var.a(nh5Var2.a, xq2Var, ob1.j(nh5Var2));
                        xq2Var.clear();
                    }
                }
            }
            boolean zB = uq2Var.b(vwVarK, z);
            if (vwVarK.b) {
                i2 = 0;
                break;
            }
            int iF3 = ju3Var.f();
            int i5 = 0;
            while (true) {
                if (i5 >= iF3) {
                    i2 = 0;
                    break;
                }
                nh5 nh5Var3 = (nh5) ju3Var.g(i5);
                if (!pv4.b(ob1.G(nh5Var3, true), 0L) && nh5Var3.c()) {
                    i2 = 1;
                    break;
                }
                i5++;
            }
            int iF4 = ju3Var.f();
            for (int i6 = 0; i6 < iF4; i6++) {
                if (((nh5) ju3Var.g(i6)).c()) {
                    i3 = 1;
                    return (zB ? 1 : 0) | (i2 << 1) | (i3 << 2);
                }
            }
            i3 = 0;
            return (zB ? 1 : 0) | (i2 << 1) | (i3 << 2);
        } finally {
            this.i = false;
        }
    }

    @Override // defpackage.od0
    public void n(HashMap map) throws Throwable {
        if (this.i) {
            b(map);
        }
    }

    @Override // defpackage.od0
    public void o(long j) {
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    @Override // defpackage.od0
    public void p(HashMap map, SparseArray sparseArray) throws Throwable {
        DataInputStream dataInputStream;
        l5.j(!this.i);
        Cipher cipher = (Cipher) this.m;
        v63 v63Var = (v63) this.o;
        File file = (File) v63Var.m;
        File file2 = (File) v63Var.m;
        File file3 = (File) v63Var.n;
        if (file.exists() || file3.exists()) {
            DataInputStream dataInputStream2 = null;
            try {
                if (file3.exists()) {
                    file2.delete();
                    file3.renameTo(file2);
                }
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file2));
                DataInputStream dataInputStream3 = new DataInputStream(bufferedInputStream);
                try {
                    int i = dataInputStream3.readInt();
                    if (i < 0 || i > 2) {
                        nl7.h(dataInputStream3);
                    } else {
                        if ((dataInputStream3.readInt() & 1) == 0) {
                            dataInputStream = dataInputStream3;
                        } else if (cipher == null) {
                            nl7.h(dataInputStream3);
                        } else {
                            byte[] bArr = new byte[16];
                            dataInputStream3.readFully(bArr);
                            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
                            try {
                                SecretKeySpec secretKeySpec = (SecretKeySpec) this.n;
                                int i2 = nl7.a;
                                cipher.init(2, secretKeySpec, ivParameterSpec);
                                dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, cipher));
                            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                                throw new IllegalStateException(e);
                            }
                        }
                        try {
                            int i3 = dataInputStream.readInt();
                            int i4 = 0;
                            for (int i5 = 0; i5 < i3; i5++) {
                                nd0 nd0VarQ = q(i, dataInputStream);
                                String str = nd0VarQ.b;
                                map.put(str, nd0VarQ);
                                sparseArray.put(nd0VarQ.a, str);
                                i4 += i(nd0VarQ, i);
                            }
                            int i6 = dataInputStream.readInt();
                            boolean z = dataInputStream.read() == -1;
                            if (i6 == i4 && z) {
                                nl7.h(dataInputStream);
                                return;
                            }
                            nl7.h(dataInputStream);
                        } catch (IOException unused) {
                            dataInputStream2 = dataInputStream;
                            if (dataInputStream2 != null) {
                                nl7.h(dataInputStream2);
                            }
                        } catch (Throwable th) {
                            dataInputStream2 = dataInputStream;
                            th = th;
                            if (dataInputStream2 != null) {
                                nl7.h(dataInputStream2);
                            }
                            throw th;
                        }
                    }
                } catch (IOException unused2) {
                    dataInputStream2 = dataInputStream3;
                } catch (Throwable th2) {
                    th = th2;
                    dataInputStream2 = dataInputStream3;
                }
            } catch (IOException unused3) {
            } catch (Throwable th3) {
                th = th3;
            }
            map.clear();
            sparseArray.clear();
            file2.delete();
            file3.delete();
        }
    }

    public qw5 r(boolean z) throws IOException {
        try {
            qw5 qw5VarD = ((rw1) this.o).d(z);
            if (qw5VarD == null) {
                return qw5VarD;
            }
            qw5VarD.m = this;
            return qw5VarD;
        } catch (IOException e) {
            s(e);
            throw e;
        }
    }

    public void s(IOException iOException) {
        this.i = true;
        ((sw1) this.n).b(iOException);
        bq5 bq5VarF = ((rw1) this.o).f();
        yp5 yp5Var = (yp5) this.m;
        synchronized (bq5VarF) {
            try {
                if (!(iOException instanceof iv6)) {
                    if (!(bq5VarF.g != null) || (iOException instanceof ev0)) {
                        bq5VarF.j = true;
                        if (bq5VarF.m == 0) {
                            bq5.d(yp5Var.i, bq5VarF.b, iOException);
                            bq5VarF.l++;
                        }
                    }
                } else if (((iv6) iOException).i == 8) {
                    int i = bq5VarF.n + 1;
                    bq5VarF.n = i;
                    if (i > 1) {
                        bq5VarF.j = true;
                        bq5VarF.l++;
                    }
                } else if (((iv6) iOException).i != 9 || !yp5Var.x) {
                    bq5VarF.j = true;
                    bq5VarF.l++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void t(int i, int i2) {
        if (i < 0.0f) {
            f43.a("Index should be non-negative (" + i + ")");
        }
        ((o35) this.m).l(i);
        ((fk3) this.p).a(i);
        ((o35) this.n).l(i2);
    }

    public void u() {
        boolean z;
        String strConcat;
        if (this.i) {
            synchronized (this.m) {
                z = this.i;
            }
            if (!z) {
                throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            Exception excG = g();
            if (excG == null) {
                strConcat = k() ? "result ".concat(String.valueOf(h())) : "unknown issue";
            } else {
                strConcat = "failure";
            }
        }
    }

    @Override // defpackage.od0
    public void v() {
        v63 v63Var = (v63) this.o;
        ((File) v63Var.m).delete();
        ((File) v63Var.n).delete();
    }

    public void w() {
        synchronized (this.m) {
            try {
                if (this.i) {
                    ((vw) this.n).h(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
