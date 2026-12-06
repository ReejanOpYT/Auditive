package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import java.io.Closeable;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ke2 implements Closeable {
    public static final String[] m = new String[0];
    public static final Lazy n;
    public static final Lazy o;
    public final SQLiteDatabase i;

    static {
        xt0 xt0Var = new xt0((byte) 22);
        xl3 xl3Var = xl3.n;
        n = ec1.g0(xl3Var, xt0Var);
        o = ec1.g0(xl3Var, new xt0((byte) 23));
    }

    public ke2(SQLiteDatabase sQLiteDatabase) {
        this.i = sQLiteDatabase;
    }

    public final Cursor A(String str) {
        return x(new oh1((byte) 6, str, false));
    }

    public final void B() {
        this.i.setTransactionSuccessful();
    }

    public final void c() {
        this.i.beginTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.i.close();
    }

    public final void e() {
        this.i.beginTransactionNonExclusive();
    }

    public final re2 h(String str) {
        str.getClass();
        SQLiteStatement sQLiteStatementCompileStatement = this.i.compileStatement(str);
        sQLiteStatementCompileStatement.getClass();
        return new re2(sQLiteStatementCompileStatement);
    }

    public final void j() {
        this.i.endTransaction();
    }

    public final void n(String str) {
        this.i.execSQL(str);
    }

    public final void r(Object[] objArr) {
        this.i.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
    }

    public final boolean w() {
        return this.i.inTransaction();
    }

    public final Cursor x(gy6 gy6Var) {
        final ug ugVar = new ug(gy6Var, (byte) 1);
        Cursor cursorRawQueryWithFactory = this.i.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: je2
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return (Cursor) ugVar.g(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, gy6Var.h(), m, null);
        cursorRawQueryWithFactory.getClass();
        return cursorRawQueryWithFactory;
    }
}
