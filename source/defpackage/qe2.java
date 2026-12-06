package defpackage;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class qe2 implements fy6 {
    public final SQLiteProgram i;

    public qe2(SQLiteProgram sQLiteProgram) {
        this.i = sQLiteProgram;
    }

    @Override // defpackage.fy6
    public final void G(int i, byte[] bArr) {
        this.i.bindBlob(i, bArr);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.i.close();
    }

    @Override // defpackage.fy6
    public final void d(int i, long j) {
        this.i.bindLong(i, j);
    }

    @Override // defpackage.fy6
    public final void f(int i) {
        this.i.bindNull(i);
    }

    @Override // defpackage.fy6
    public final void m(int i, String str) {
        str.getClass();
        this.i.bindString(i, str);
    }

    @Override // defpackage.fy6
    public final void p(int i, double d) {
        this.i.bindDouble(i, d);
    }
}
