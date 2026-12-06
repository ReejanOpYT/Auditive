package defpackage;

import java.io.File;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class z52 extends c1 {
    public final ArrayDeque n;
    public final /* synthetic */ hc1 o;

    public z52(hc1 hc1Var) {
        this.o = hc1Var;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.n = arrayDeque;
        File file = (File) hc1Var.c;
        if (file.isDirectory()) {
            arrayDeque.push(b(file));
        } else if (!file.isFile()) {
            this.i = (byte) 2;
        } else {
            file.getClass();
            arrayDeque.push(new x52(file));
        }
    }

    @Override // defpackage.c1
    public final void a() {
        File file;
        while (true) {
            ArrayDeque arrayDeque = this.n;
            a62 a62Var = (a62) arrayDeque.peek();
            if (a62Var == null) {
                file = null;
                break;
            }
            File fileA = a62Var.a();
            if (fileA == null) {
                arrayDeque.pop();
            } else {
                if (fileA.equals(a62Var.a) || !fileA.isDirectory() || arrayDeque.size() >= this.o.b) {
                    file = fileA;
                    break;
                }
                arrayDeque.push(b(fileA));
            }
        }
        if (file == null) {
            this.i = (byte) 2;
        } else {
            this.m = file;
            this.i = (byte) 1;
        }
    }

    public final v52 b(File file) {
        int iOrdinal = ((b62) this.o.d).ordinal();
        if (iOrdinal == 0) {
            file.getClass();
            return new y52(file);
        }
        if (iOrdinal == 1) {
            file.getClass();
            return new w52(file);
        }
        ed0.b();
        return null;
    }
}
