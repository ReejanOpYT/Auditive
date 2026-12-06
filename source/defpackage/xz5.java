package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xz5 implements yz5, kz6 {
    public final /* synthetic */ long i;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ xz5(long j, Object obj, Object obj2) {
        this.m = obj;
        this.n = obj2;
        this.i = j;
    }

    @Override // defpackage.yz5
    public Object apply(Object obj) {
        String str = (String) this.m;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((ct3) this.n).i;
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(b)});
        try {
            boolean z = cursorRawQuery.getCount() > 0;
            cursorRawQuery.close();
            long j = this.i;
            if (z) {
                sQLiteDatabase.execSQL(gn4.o(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(b)});
                return null;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(b));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            return null;
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    @Override // defpackage.kz6
    public Object execute() {
        jk7 jk7Var = (jk7) this.m;
        l00 l00Var = (l00) this.n;
        a06 a06Var = (a06) jk7Var.c;
        long jB = ((om0) jk7Var.h).b() + this.i;
        a06Var.getClass();
        a06Var.h(new wz5(jB, l00Var));
        return null;
    }
}
