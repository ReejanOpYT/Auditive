package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.File;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gw {
    public final /* synthetic */ byte i;
    public int m;

    public /* synthetic */ gw(int i, byte b) {
        this.i = b;
        this.m = i;
    }

    public static void b(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = ua3.x(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        if (str.subSequence(i, length + 1).toString().length() == 0) {
            return;
        }
        Log.w("SupportSQLite", "deleting the database file: ".concat(str));
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception e) {
            Log.w("SupportSQLite", "delete failed: ", e);
        }
    }

    public static String d(int i) {
        return VideoStream.RESOLUTION_UNKNOWN + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255));
    }

    public static int n(int i) {
        return (i >> 24) & 255;
    }

    public void a(int i) {
        this.m = i | this.m;
    }

    public boolean e(int i) {
        return (this.m & i) == i;
    }

    public void g(ke2 ke2Var) {
    }

    public abstract void h(ke2 ke2Var);

    public abstract void j(ke2 ke2Var, int i, int i2);

    public abstract void l(ke2 ke2Var);

    public abstract void m(ke2 ke2Var, int i, int i2);

    public String toString() {
        switch (this.i) {
            case 0:
                return d(this.m);
            default:
                return super.toString();
        }
    }
}
