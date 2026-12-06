package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.Flushable;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mg1 implements Closeable, Flushable {
    public static final gt5 C = new gt5("[a-z0-9_-]{1,120}");
    public static final String D = "CLEAN";
    public static final String E = "DIRTY";
    public static final String F = "REMOVE";
    public static final String G = "READ";
    public final q27 A;
    public final kg1 B;
    public final File i;
    public final File m;
    public final File n;
    public final File o;
    public long p;
    public tp5 q;
    public final LinkedHashMap r;
    public int s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public mg1(File file, s27 s27Var) {
        s27Var.getClass();
        this.i = file;
        this.r = new LinkedHashMap(0, 0.75f, true);
        this.A = s27Var.d();
        this.B = new kg1((Object) this, oj5.o(new StringBuilder(), ml7.g, " Cache"), (byte) 0);
        this.m = new File(file, "journal");
        this.n = new File(file, "journal.tmp");
        this.o = new File(file, "journal.bkp");
    }

    public static void M(String str) {
        if (C.e(str)) {
            return;
        }
        ed0.d(gn4.j('\"', "keys must match regex [a-z0-9_-]{1,120}: \"", str));
    }

    public final void A() {
        File file = this.m;
        file.getClass();
        Logger logger = sw4.a;
        up5 up5Var = new up5(new rv(new FileInputStream(file), x97.d));
        try {
            String strZ = up5Var.z(Long.MAX_VALUE);
            String strZ2 = up5Var.z(Long.MAX_VALUE);
            String strZ3 = up5Var.z(Long.MAX_VALUE);
            String strZ4 = up5Var.z(Long.MAX_VALUE);
            String strZ5 = up5Var.z(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strZ) || !"1".equals(strZ2) || !ua3.m(String.valueOf(201105), strZ3) || !ua3.m(String.valueOf(2), strZ4) || strZ5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strZ + ", " + strZ2 + ", " + strZ4 + ", " + strZ5 + ']');
            }
            int i = 0;
            while (true) {
                try {
                    B(up5Var.z(Long.MAX_VALUE));
                    i++;
                } catch (EOFException unused) {
                    this.s = i - this.r.size();
                    if (up5Var.u()) {
                        this.q = w();
                    } else {
                        C();
                    }
                    up5Var.close();
                    return;
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                m35.k(up5Var, th);
                throw th2;
            }
        }
    }

    public final void B(String str) throws IOException {
        String strSubstring;
        int iC0 = wv6.c0(str, ' ', 0, 6);
        if (iC0 == -1) {
            gc2.k("unexpected journal line: ".concat(str));
            return;
        }
        int i = iC0 + 1;
        int iC1 = wv6.c0(str, ' ', i, 4);
        LinkedHashMap linkedHashMap = this.r;
        if (iC1 == -1) {
            strSubstring = str.substring(i);
            String str2 = F;
            if (iC0 == str2.length() && dw6.K(str, str2, false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iC1);
        }
        gg1 gg1Var = (gg1) linkedHashMap.get(strSubstring);
        if (gg1Var == null) {
            gg1Var = new gg1(this, strSubstring);
            linkedHashMap.put(strSubstring, gg1Var);
        }
        if (iC1 != -1) {
            String str3 = D;
            if (iC0 == str3.length() && dw6.K(str, str3, false)) {
                List listT0 = wv6.t0(str.substring(iC1 + 1), new char[]{' '}, 6);
                gg1Var.e = true;
                gg1Var.g = null;
                int size = listT0.size();
                gg1Var.j.getClass();
                if (size != 2) {
                    hs6.m(listT0, "unexpected journal line: ");
                    return;
                }
                try {
                    int size2 = listT0.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        gg1Var.b[i2] = Long.parseLong((String) listT0.get(i2));
                    }
                    return;
                } catch (NumberFormatException unused) {
                    hs6.m(listT0, "unexpected journal line: ");
                    return;
                }
            }
        }
        if (iC1 == -1) {
            String str4 = E;
            if (iC0 == str4.length() && dw6.K(str, str4, false)) {
                gg1Var.g = new eg1(this, gg1Var);
                return;
            }
        }
        if (iC1 == -1) {
            String str5 = G;
            if (iC0 == str5.length() && dw6.K(str, str5, false)) {
                return;
            }
        }
        gc2.k("unexpected journal line: ".concat(str));
    }

    public final synchronized void C() {
        qv qvVar;
        try {
            tp5 tp5Var = this.q;
            if (tp5Var != null) {
                tp5Var.close();
            }
            File file = this.n;
            file.getClass();
            byte b = 1;
            try {
                Logger logger = sw4.a;
                qvVar = new qv(new FileOutputStream(file, false), new x97(), b);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                Logger logger2 = sw4.a;
                qvVar = new qv(new FileOutputStream(file, false), new x97(), b);
            }
            tp5 tp5Var2 = new tp5(qvVar);
            try {
                tp5Var2.I("libcore.io.DiskLruCache");
                tp5Var2.writeByte(10);
                tp5Var2.I("1");
                tp5Var2.writeByte(10);
                tp5Var2.Z(201105L);
                tp5Var2.writeByte(10);
                tp5Var2.Z(2L);
                tp5Var2.writeByte(10);
                tp5Var2.writeByte(10);
                for (gg1 gg1Var : this.r.values()) {
                    if (gg1Var.g != null) {
                        tp5Var2.I(E);
                        tp5Var2.writeByte(32);
                        tp5Var2.I(gg1Var.a);
                        tp5Var2.writeByte(10);
                    } else {
                        tp5Var2.I(D);
                        tp5Var2.writeByte(32);
                        tp5Var2.I(gg1Var.a);
                        for (long j : gg1Var.b) {
                            tp5Var2.writeByte(32);
                            tp5Var2.Z(j);
                        }
                        tp5Var2.writeByte(10);
                    }
                }
                tp5Var2.close();
                y06 y06Var = y06.y;
                if (y06Var.m(this.m)) {
                    y06Var.o(this.m, this.o);
                }
                y06Var.o(this.n, this.m);
                y06Var.i(this.o);
                this.q = w();
                this.t = false;
                this.y = false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    m35.k(tp5Var2, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final void E(gg1 gg1Var) throws IOException {
        tp5 tp5Var;
        String str = gg1Var.a;
        if (!this.u) {
            if (gg1Var.h > 0 && (tp5Var = this.q) != null) {
                tp5Var.I(E);
                tp5Var.writeByte(32);
                tp5Var.I(str);
                tp5Var.writeByte(10);
                tp5Var.flush();
            }
            if (gg1Var.h > 0 || gg1Var.g != null) {
                gg1Var.f = true;
                return;
            }
        }
        eg1 eg1Var = gg1Var.g;
        if (eg1Var != null) {
            eg1Var.d();
        }
        for (int i = 0; i < 2; i++) {
            File file = (File) gg1Var.c.get(i);
            file.getClass();
            if (!file.delete() && file.exists()) {
                hs6.m(file, "failed to delete ");
                return;
            }
            long j = this.p;
            long[] jArr = gg1Var.b;
            this.p = j - jArr[i];
            jArr[i] = 0;
        }
        this.s++;
        tp5 tp5Var2 = this.q;
        if (tp5Var2 != null) {
            tp5Var2.I(F);
            tp5Var2.writeByte(32);
            tp5Var2.I(str);
            tp5Var2.writeByte(10);
        }
        this.r.remove(str);
        if (r()) {
            this.A.c(this.B, 0L);
        }
    }

    public final void F() throws IOException {
        while (this.p > 8388608) {
            for (gg1 gg1Var : this.r.values()) {
                if (!gg1Var.f) {
                    E(gg1Var);
                }
            }
            return;
        }
        this.x = false;
    }

    public final synchronized void c() {
        if (this.w) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.v && !this.w) {
                Collection collectionValues = this.r.values();
                collectionValues.getClass();
                for (gg1 gg1Var : (gg1[]) collectionValues.toArray(new gg1[0])) {
                    eg1 eg1Var = gg1Var.g;
                    if (eg1Var != null) {
                        eg1Var.d();
                    }
                }
                F();
                tp5 tp5Var = this.q;
                tp5Var.getClass();
                tp5Var.close();
                this.q = null;
                this.w = true;
                return;
            }
            this.w = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e(eg1 eg1Var, boolean z) {
        gg1 gg1Var = (gg1) eg1Var.n;
        if (!ua3.m(gg1Var.g, eg1Var)) {
            throw new IllegalStateException("Check failed.");
        }
        if (z && !gg1Var.e) {
            for (int i = 0; i < 2; i++) {
                boolean[] zArr = (boolean[]) eg1Var.m;
                zArr.getClass();
                if (!zArr[i]) {
                    eg1Var.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                File file = (File) gg1Var.d.get(i);
                file.getClass();
                if (!file.exists()) {
                    eg1Var.a();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            File file2 = (File) gg1Var.d.get(i2);
            if (!z || gg1Var.f) {
                file2.getClass();
                if (!file2.delete() && file2.exists()) {
                    throw new IOException("failed to delete " + file2);
                }
            } else {
                y06 y06Var = y06.y;
                if (y06Var.m(file2)) {
                    File file3 = (File) gg1Var.c.get(i2);
                    y06Var.o(file2, file3);
                    long j = gg1Var.b[i2];
                    long length = file3.length();
                    gg1Var.b[i2] = length;
                    this.p = (this.p - j) + length;
                }
            }
        }
        gg1Var.g = null;
        if (gg1Var.f) {
            E(gg1Var);
            return;
        }
        this.s++;
        tp5 tp5Var = this.q;
        tp5Var.getClass();
        if (gg1Var.e || z) {
            gg1Var.e = true;
            tp5Var.I(D);
            tp5Var.writeByte(32);
            tp5Var.I(gg1Var.a);
            for (long j2 : gg1Var.b) {
                tp5Var.writeByte(32);
                tp5Var.Z(j2);
            }
            tp5Var.writeByte(10);
            if (z) {
                long j3 = this.z;
                this.z = 1 + j3;
                gg1Var.i = j3;
            }
        } else {
            this.r.remove(gg1Var.a);
            tp5Var.I(F);
            tp5Var.writeByte(32);
            tp5Var.I(gg1Var.a);
            tp5Var.writeByte(10);
        }
        tp5Var.flush();
        if (this.p > 8388608 || r()) {
            this.A.c(this.B, 0L);
        }
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.v) {
            c();
            F();
            tp5 tp5Var = this.q;
            tp5Var.getClass();
            tp5Var.flush();
        }
    }

    public final synchronized eg1 h(long j, String str) {
        str.getClass();
        n();
        c();
        M(str);
        gg1 gg1Var = (gg1) this.r.get(str);
        if (j != -1 && (gg1Var == null || gg1Var.i != j)) {
            return null;
        }
        if ((gg1Var != null ? gg1Var.g : null) != null) {
            return null;
        }
        if (gg1Var != null && gg1Var.h != 0) {
            return null;
        }
        if (!this.x && !this.y) {
            tp5 tp5Var = this.q;
            tp5Var.getClass();
            tp5Var.I(E);
            tp5Var.writeByte(32);
            tp5Var.I(str);
            tp5Var.writeByte(10);
            tp5Var.flush();
            if (this.t) {
                return null;
            }
            if (gg1Var == null) {
                gg1Var = new gg1(this, str);
                this.r.put(str, gg1Var);
            }
            eg1 eg1Var = new eg1(this, gg1Var);
            gg1Var.g = eg1Var;
            return eg1Var;
        }
        this.A.c(this.B, 0L);
        return null;
    }

    public final synchronized ig1 j(String str) {
        str.getClass();
        n();
        c();
        M(str);
        gg1 gg1Var = (gg1) this.r.get(str);
        if (gg1Var == null) {
            return null;
        }
        ig1 ig1VarA = gg1Var.a();
        if (ig1VarA == null) {
            return null;
        }
        this.s++;
        tp5 tp5Var = this.q;
        tp5Var.getClass();
        tp5Var.I(G);
        tp5Var.writeByte(32);
        tp5Var.I(str);
        tp5Var.writeByte(10);
        if (r()) {
            this.A.c(this.B, 0L);
        }
        return ig1VarA;
    }

    public final synchronized void n() {
        boolean z;
        try {
            byte[] bArr = ml7.a;
            if (this.v) {
                return;
            }
            y06 y06Var = y06.y;
            if (y06Var.m(this.o)) {
                boolean zM = y06Var.m(this.m);
                File file = this.o;
                if (zM) {
                    y06Var.i(file);
                } else {
                    y06Var.o(file, this.m);
                }
            }
            File file2 = this.o;
            file2.getClass();
            qv qvVarQ = y06Var.q(file2);
            try {
                try {
                    y06Var.i(file2);
                    qvVarQ.close();
                    z = true;
                } catch (IOException unused) {
                    qvVarQ.close();
                    y06Var.i(file2);
                    z = false;
                }
                this.u = z;
                File file3 = this.m;
                file3.getClass();
                if (file3.exists()) {
                    try {
                        A();
                        x();
                        this.v = true;
                        return;
                    } catch (IOException e) {
                        h75 h75Var = h75.a;
                        h75 h75Var2 = h75.a;
                        String str = "DiskLruCache " + this.i + " is corrupt: " + e.getMessage() + ", removing";
                        h75Var2.getClass();
                        h75.i(str, 5, e);
                        try {
                            close();
                            y06.y.j(this.i);
                            this.w = false;
                            C();
                            this.v = true;
                        } catch (Throwable th) {
                            this.w = false;
                            throw th;
                        }
                    }
                }
                C();
                this.v = true;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    m35.k(qvVarQ, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public final boolean r() {
        int i = this.s;
        return i >= 2000 && i >= this.r.size();
    }

    public final tp5 w() {
        qv qvVar;
        File file = this.m;
        file.getClass();
        byte b = 1;
        try {
            Logger logger = sw4.a;
            qvVar = new qv(new FileOutputStream(file, true), new x97(), b);
        } catch (FileNotFoundException unused) {
            file.getParentFile().mkdirs();
            Logger logger2 = sw4.a;
            qvVar = new qv(new FileOutputStream(file, true), new x97(), b);
        }
        return new tp5(new y02(qvVar, new zj((Object) this, (byte) 6), (byte) 0));
    }

    public final void x() throws IOException {
        y06 y06Var = y06.y;
        y06Var.i(this.n);
        Iterator it = this.r.values().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            gg1 gg1Var = (gg1) next;
            int i = 0;
            if (gg1Var.g == null) {
                while (i < 2) {
                    this.p += gg1Var.b[i];
                    i++;
                }
            } else {
                gg1Var.g = null;
                while (i < 2) {
                    y06Var.i((File) gg1Var.c.get(i));
                    y06Var.i((File) gg1Var.d.get(i));
                    i++;
                }
                it.remove();
            }
        }
    }
}
