package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class a06 implements Closeable {
    public static final bu1 q = new bu1("proto");
    public final z26 i;
    public final om0 m;
    public final om0 n;
    public final d00 o;
    public final ej3 p;

    public a06(om0 om0Var, om0 om0Var2, d00 d00Var, z26 z26Var, ej3 ej3Var) {
        this.i = z26Var;
        this.m = om0Var;
        this.n = om0Var2;
        this.o = d00Var;
        this.p = ej3Var;
    }

    public static Long e(SQLiteDatabase sQLiteDatabase, l00 l00Var) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(l00Var.a, String.valueOf(mk5.a(l00Var.c))));
        byte[] bArr = l00Var.b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor cursorQuery = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !cursorQuery.moveToNext() ? null : Long.valueOf(cursorQuery.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    public static String r(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((i00) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object w(Cursor cursor, yz5 yz5Var) {
        try {
            return yz5Var.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase c() {
        z26 z26Var = this.i;
        Objects.requireNonNull(z26Var);
        om0 om0Var = this.n;
        long jB = om0Var.b();
        while (true) {
            try {
                return z26Var.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (om0Var.b() >= ((long) this.o.c) + jB) {
                    throw new jz6("Timed out while trying to open db.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.i.close();
    }

    public final Object h(yz5 yz5Var) {
        SQLiteDatabase sQLiteDatabaseC = c();
        sQLiteDatabaseC.beginTransaction();
        try {
            Object objApply = yz5Var.apply(sQLiteDatabaseC);
            sQLiteDatabaseC.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseC.endTransaction();
        }
    }

    public final void j(long j, ct3 ct3Var, String str) {
        h(new xz5(j, str, ct3Var));
    }

    public final Object n(kz6 kz6Var) {
        SQLiteDatabase sQLiteDatabaseC = c();
        om0 om0Var = this.n;
        long jB = om0Var.b();
        while (true) {
            try {
                sQLiteDatabaseC.beginTransaction();
                try {
                    Object objExecute = kz6Var.execute();
                    sQLiteDatabaseC.setTransactionSuccessful();
                    return objExecute;
                } finally {
                    sQLiteDatabaseC.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (om0Var.b() >= ((long) this.o.c) + jB) {
                    throw new jz6("Timed out while trying to acquire the lock.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
