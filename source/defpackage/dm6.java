package defpackage;

import android.database.SQLException;
import android.os.ConditionVariable;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dm6 {
    public static final HashSet j = new HashSet();
    public final File a;
    public final am3 b;
    public final vn c;
    public final v63 d;
    public final HashMap e;
    public final Random f;
    public final boolean g;
    public long h;
    public oc0 i;

    public dm6(File file, am3 am3Var, st6 st6Var) {
        boolean zAdd;
        vn vnVar = new vn(st6Var, file);
        v63 v63Var = new v63((Object) st6Var, (byte) 2);
        synchronized (dm6.class) {
            zAdd = j.add(file.getAbsoluteFile());
        }
        if (!zAdd) {
            ed0.g(file, "Another SimpleCache instance uses the folder: ");
            throw null;
        }
        this.a = file;
        this.b = am3Var;
        this.c = vnVar;
        this.d = v63Var;
        this.e = new HashMap();
        this.f = new Random();
        this.g = true;
        this.h = -1L;
        ConditionVariable conditionVariable = new ConditionVariable();
        new cm6(this, conditionVariable).start();
        conditionVariable.block();
    }

    public static void d(File file) throws oc0 {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        dr7.l("SimpleCache", str);
        throw new oc0(str);
    }

    public final void a(em6 em6Var) {
        String str = em6Var.i;
        this.c.k(str).c.add(em6Var);
        ArrayList arrayList = (ArrayList) this.e.get(str);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((am3) arrayList.get(size)).b(this, em6Var);
            }
        }
        this.b.b(this, em6Var);
    }

    public final synchronized void b(String str, v63 v63Var) {
        c();
        vn vnVar = this.c;
        nd0 nd0VarK = vnVar.k(str);
        r61 r61Var = nd0VarK.e;
        r61 r61VarB = r61Var.b(v63Var);
        nd0VarK.e = r61VarB;
        if (!r61VarB.equals(r61Var)) {
            ((od0) vnVar.f).j(nd0VarK);
        }
        try {
            this.c.t();
        } catch (IOException e) {
            throw new oc0(e);
        }
    }

    public final synchronized void c() {
        oc0 oc0Var = this.i;
        if (oc0Var != null) {
            throw oc0Var;
        }
    }

    public final synchronized long e(long j2, long j3, String str) {
        nd0 nd0VarJ;
        if (j3 == -1) {
            j3 = Long.MAX_VALUE;
        }
        nd0VarJ = this.c.j(str);
        return nd0VarJ != null ? nd0VarJ.a(j2, j3) : -j3;
    }

    public final synchronized r61 f(String str) {
        nd0 nd0VarJ;
        nd0VarJ = this.c.j(str);
        return nd0VarJ != null ? nd0VarJ.e : r61.c;
    }

    public final void g() {
        long jAbs;
        vn vnVar = this.c;
        File file = this.a;
        if (!file.exists()) {
            try {
                d(file);
            } catch (oc0 e) {
                this.i = e;
                return;
            }
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            String str = "Failed to list cache directory files: " + file;
            dr7.l("SimpleCache", str);
            this.i = new oc0(str);
            return;
        }
        int length = fileArrListFiles.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                jAbs = -1;
                break;
            }
            File file2 = fileArrListFiles[i];
            String name = file2.getName();
            if (name.endsWith(".uid")) {
                try {
                    jAbs = Long.parseLong(name.substring(0, name.indexOf(46)), 16);
                    break;
                } catch (NumberFormatException unused) {
                    dr7.l("SimpleCache", "Malformed UID file: " + file2);
                    file2.delete();
                }
            }
            i++;
        }
        this.h = jAbs;
        if (jAbs == -1) {
            try {
                long jNextLong = new SecureRandom().nextLong();
                jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
                File file3 = new File(file, oj5.l(Long.toString(jAbs, 16), ".uid"));
                if (!file3.createNewFile()) {
                    hs6.m(file3, "Failed to create UID file: ");
                    jAbs = 0;
                }
                this.h = jAbs;
            } catch (IOException e2) {
                String str2 = "Failed to create cache UID: " + file;
                dr7.m("SimpleCache", str2, e2);
                this.i = new oc0(str2, e2);
                return;
            }
        }
        try {
            vnVar.n(jAbs);
            v63 v63Var = this.d;
            if (v63Var != null) {
                v63Var.r(this.h);
                HashMap mapO = v63Var.o();
                h(file, true, fileArrListFiles, mapO);
                v63Var.A(mapO.keySet());
            } else {
                h(file, true, fileArrListFiles, null);
            }
            mj7 mj7VarO = p23.l(((HashMap) vnVar.b).keySet()).iterator();
            while (mj7VarO.hasNext()) {
                vnVar.p((String) mj7VarO.next());
            }
            try {
                vnVar.t();
            } catch (IOException e3) {
                dr7.m("SimpleCache", "Storing index file failed", e3);
            }
        } catch (IOException e4) {
            String str3 = "Failed to initialize cache indices: " + file;
            dr7.m("SimpleCache", str3, e4);
            this.i = new oc0(str3, e4);
        }
    }

    public final void h(File file, boolean z, File[] fileArr, Map map) {
        long j2;
        long j3;
        if (fileArr == null || fileArr.length == 0) {
            if (z) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z && name.indexOf(46) == -1) {
                h(file2, false, file2.listFiles(), map);
            } else if (!z || (!name.startsWith("cached_content_index.exi") && !name.endsWith(".uid"))) {
                cd0 cd0Var = map != null ? (cd0) map.remove(name) : null;
                if (cd0Var != null) {
                    j2 = cd0Var.a;
                    j3 = cd0Var.b;
                } else {
                    j2 = -1;
                    j3 = -9223372036854775807L;
                }
                em6 em6VarB = em6.b(file2, j2, j3, this.c);
                if (em6VarB != null) {
                    a(em6VarB);
                } else {
                    file2.delete();
                }
            }
        }
    }

    public final synchronized void i(em6 em6Var) {
        nd0 nd0VarJ = this.c.j(em6Var.i);
        nd0VarJ.getClass();
        long j2 = em6Var.m;
        ArrayList arrayList = nd0VarJ.d;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((md0) arrayList.get(i)).a == j2) {
                arrayList.remove(i);
                this.c.p(nd0VarJ.b);
                notifyAll();
            }
        }
        throw new IllegalStateException();
    }

    public final synchronized void j(String str) {
        nd0 nd0VarJ;
        synchronized (this) {
            try {
                nd0VarJ = this.c.j(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = ((nd0VarJ == null || nd0VarJ.c.isEmpty()) ? new TreeSet() : new TreeSet((Collection) nd0VarJ.c)).iterator();
        while (it.hasNext()) {
            k((em6) it.next());
        }
    }

    public final void k(em6 em6Var) {
        String str = em6Var.i;
        long j2 = em6Var.n;
        File file = em6Var.p;
        vn vnVar = this.c;
        nd0 nd0VarJ = vnVar.j(str);
        if (nd0VarJ == null || !nd0VarJ.c.remove(em6Var)) {
            return;
        }
        if (file != null) {
            file.delete();
        }
        v63 v63Var = this.d;
        if (v63Var != null) {
            file.getClass();
            String name = file.getName();
            try {
                ((String) v63Var.n).getClass();
                try {
                    ((st6) v63Var.m).getWritableDatabase().delete((String) v63Var.n, "name = ?", new String[]{name});
                } catch (SQLException e) {
                    throw new vm0(e);
                }
            } catch (IOException unused) {
                gn4.z("Failed to remove file index entry for: ", name, "SimpleCache");
            }
        }
        vnVar.p(nd0VarJ.b);
        ArrayList arrayList = (ArrayList) this.e.get(em6Var.i);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                am3 am3Var = (am3) arrayList.get(size);
                am3Var.b.remove(em6Var);
                am3Var.c -= j2;
            }
        }
        am3 am3Var2 = this.b;
        am3Var2.b.remove(em6Var);
        am3Var2.c -= j2;
    }

    public final void l() {
        ArrayList arrayList = new ArrayList();
        Iterator it = Collections.unmodifiableCollection(((HashMap) this.c.b).values()).iterator();
        while (it.hasNext()) {
            for (em6 em6Var : ((nd0) it.next()).c) {
                File file = em6Var.p;
                file.getClass();
                if (file.length() != em6Var.n) {
                    arrayList.add(em6Var);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            k((em6) arrayList.get(i));
        }
    }

    public final synchronized em6 m(long j2, long j3, String str) {
        long j4;
        em6 em6VarB;
        c();
        nd0 nd0VarJ = this.c.j(str);
        if (nd0VarJ != null) {
            j4 = j2;
            while (true) {
                em6VarB = nd0VarJ.b(j4, j3);
                if (!em6VarB.o) {
                    break;
                }
                File file = em6VarB.p;
                file.getClass();
                if (file.length() == em6VarB.n) {
                    break;
                }
                l();
            }
        } else {
            j4 = j2;
            em6VarB = new em6(str, j4, j3, -9223372036854775807L, null);
        }
        if (em6VarB.o) {
            return n(str, em6VarB);
        }
        nd0 nd0VarK = this.c.k(str);
        long j5 = em6VarB.n;
        ArrayList arrayList = nd0VarK.d;
        for (int i = 0; i < arrayList.size(); i++) {
            md0 md0Var = (md0) arrayList.get(i);
            long j6 = md0Var.a;
            if (j6 <= j4) {
                long j7 = md0Var.b;
                if (j7 == -1 || j6 + j7 > j4) {
                    return null;
                }
            } else {
                if (j5 == -1 || j4 + j5 > j6) {
                    return null;
                }
            }
        }
        arrayList.add(new md0(j4, j5));
        return em6VarB;
    }

    public final em6 n(String str, em6 em6Var) {
        boolean z;
        File file;
        long j2 = em6Var.n;
        File file2 = em6Var.p;
        if (!this.g) {
            return em6Var;
        }
        file2.getClass();
        String name = file2.getName();
        long j3 = em6Var.n;
        long jCurrentTimeMillis = System.currentTimeMillis();
        v63 v63Var = this.d;
        if (v63Var != null) {
            try {
                v63Var.B(j3, jCurrentTimeMillis, name);
            } catch (IOException unused) {
                jCurrentTimeMillis = jCurrentTimeMillis;
                dr7.F("SimpleCache", "Failed to update index with new touch timestamp.");
            }
            z = false;
        } else {
            z = true;
        }
        nd0 nd0VarJ = this.c.j(str);
        nd0VarJ.getClass();
        TreeSet treeSet = nd0VarJ.c;
        l5.j(treeSet.remove(em6Var));
        file2.getClass();
        if (z) {
            File parentFile = file2.getParentFile();
            parentFile.getClass();
            File fileC = em6.c(parentFile, nd0VarJ.a, em6Var.m, jCurrentTimeMillis);
            if (file2.renameTo(fileC)) {
                file = fileC;
            } else {
                dr7.F("CachedContent", "Failed to rename " + file2 + " to " + fileC);
                file = file2;
            }
        } else {
            file = file2;
        }
        l5.j(em6Var.o);
        em6 em6Var2 = new em6(em6Var.i, em6Var.m, em6Var.n, jCurrentTimeMillis, file);
        treeSet.add(em6Var2);
        ArrayList arrayList = (ArrayList) this.e.get(em6Var.i);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                am3 am3Var = (am3) arrayList.get(size);
                am3Var.b.remove(em6Var);
                am3Var.c -= j2;
                am3Var.b(this, em6Var2);
            }
        }
        am3 am3Var2 = this.b;
        am3Var2.b.remove(em6Var);
        am3Var2.c -= j2;
        am3Var2.b(this, em6Var2);
        return em6Var2;
    }
}
