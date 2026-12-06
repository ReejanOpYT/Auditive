package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u52 {
    public static final me3 a;

    static {
        me3 me3Var;
        try {
            Class.forName("java.nio.file.Files");
            me3Var = new bt4();
        } catch (ClassNotFoundException unused) {
            me3Var = new me3();
        }
        a = me3Var;
        String str = l45.m;
        String property = System.getProperty("java.io.tmpdir");
        property.getClass();
        b98.i(property, false);
        ClassLoader classLoader = fw5.class.getClassLoader();
        classLoader.getClass();
        new fw5(classLoader);
    }

    public bn6 a(l45 l45Var) {
        File file = l45Var.toFile();
        Logger logger = sw4.a;
        return new qv(new FileOutputStream(file, true), new x97(), (byte) 1);
    }

    public void b(l45 l45Var, l45 l45Var2) throws IOException {
        l45Var2.getClass();
        if (l45Var.toFile().renameTo(l45Var2.toFile())) {
            return;
        }
        throw new IOException("failed to move " + l45Var + " to " + l45Var2);
    }

    public final void c(l45 l45Var) throws IOException {
        hr<l45> hrVar = new hr();
        while (l45Var != null && !g(l45Var)) {
            hrVar.addFirst(l45Var);
            l45Var = l45Var.c();
        }
        for (l45 l45Var2 : hrVar) {
            l45Var2.getClass();
            d(l45Var2);
        }
    }

    public void d(l45 l45Var) throws IOException {
        throw new IOException(this + " is read-only");
    }

    public void e(l45 l45Var) {
        l45Var.getClass();
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = l45Var.toFile();
        if (file.delete() || !file.exists()) {
            return;
        }
        hs6.m(l45Var, "failed to delete ");
    }

    public final void f(l45 l45Var) {
        l45Var.getClass();
        e(l45Var);
    }

    public final boolean g(l45 l45Var) {
        l45Var.getClass();
        return j(l45Var) != null;
    }

    public List h(l45 l45Var) throws IOException {
        l45Var.getClass();
        File file = l45Var.toFile();
        String[] list = file.list();
        if (list == null) {
            if (file.exists()) {
                hs6.m(l45Var, "failed to list ");
                return null;
            }
            lo0.o(l45Var, "no such file: ");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            str.getClass();
            arrayList.add(l45Var.e(str));
        }
        sn0.U(arrayList);
        return arrayList;
    }

    public final s52 i(l45 l45Var) throws FileNotFoundException {
        l45Var.getClass();
        s52 s52VarJ = j(l45Var);
        if (s52VarJ != null) {
            return s52VarJ;
        }
        lo0.o(l45Var, "no such file: ");
        return null;
    }

    public s52 j(l45 l45Var) {
        l45Var.getClass();
        File file = l45Var.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (!zIsFile && !zIsDirectory && jLastModified == 0 && length == 0 && !file.exists()) {
            return null;
        }
        return new s52(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null);
    }

    public le3 k(l45 l45Var) {
        return new le3(false, new RandomAccessFile(l45Var.toFile(), "r"));
    }

    public le3 l(l45 l45Var) {
        l45Var.getClass();
        return new le3(true, new RandomAccessFile(l45Var.toFile(), "rw"));
    }

    public bn6 m(l45 l45Var) {
        l45Var.getClass();
        File file = l45Var.toFile();
        Logger logger = sw4.a;
        return new qv(new FileOutputStream(file, false), new x97(), (byte) 1);
    }

    public sr6 n(l45 l45Var) {
        l45Var.getClass();
        File file = l45Var.toFile();
        Logger logger = sw4.a;
        return new rv(new FileInputStream(file), x97.d);
    }
}
