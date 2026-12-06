package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.core.content.FileProvider;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Unit;
import org.jsoup.internal.SharedConstants;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class m52 {
    public static final e52 Companion = new e52();
    public final Context a;

    public m52(Context context) {
        this.a = context;
    }

    public static void a(File file) {
        File[] fileArrListFiles;
        Object[] objArrCopyOf;
        File file2 = new File(file, "shared/lyrics_cards");
        if (file2.exists() && (fileArrListFiles = file2.listFiles()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (File file3 : fileArrListFiles) {
                if (jCurrentTimeMillis - file3.lastModified() > 86400000) {
                    file3.delete();
                }
            }
            File[] fileArrListFiles2 = file2.listFiles();
            if (fileArrListFiles2 != null && fileArrListFiles2.length > 10) {
                dl1 dl1Var = new dl1((byte) 15);
                if (fileArrListFiles2.length == 0) {
                    objArrCopyOf = fileArrListFiles2;
                } else {
                    objArrCopyOf = Arrays.copyOf(fileArrListFiles2, fileArrListFiles2.length);
                    if (objArrCopyOf.length > 1) {
                        Arrays.sort(objArrCopyOf, dl1Var);
                    }
                }
                List listAsList = Arrays.asList(objArrCopyOf);
                listAsList.getClass();
                int length = fileArrListFiles2.length - 10;
                for (int i = 0; i < length; i++) {
                    ((File) listAsList.get(i)).delete();
                }
            }
        }
    }

    public static String f(String str) {
        str.getClass();
        Pattern patternCompile = Pattern.compile("[\\\\/:*?\"<>|]");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(str).replaceAll("_");
        strReplaceAll.getClass();
        String string = wv6.I0(strReplaceAll).toString();
        return wv6.f0(string) ? "playlist" : string;
    }

    public final Uri b(String str) throws IOException {
        Uri uriWithAppendedPath;
        ContentResolver contentResolver = this.a.getContentResolver();
        Iterator it = o90.E(oj5.l(Environment.DIRECTORY_DOWNLOADS, "/Auditive/Backups/"), oj5.l(Environment.DIRECTORY_DOWNLOADS, "/Auditive/")).iterator();
        do {
            uriWithAppendedPath = null;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            Uri uri = MediaStore.Downloads.EXTERNAL_CONTENT_URI;
            Cursor cursorQuery = contentResolver.query(uri, new String[]{"_id"}, "_display_name=? AND relative_path=?", new String[]{str, str2}, "date_modified DESC");
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        uriWithAppendedPath = Uri.withAppendedPath(uri, String.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"))));
                    }
                    cursorQuery.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        m35.k(cursorQuery, th);
                        throw th2;
                    }
                }
            }
        } while (uriWithAppendedPath == null);
        return uriWithAppendedPath;
    }

    public final String c(String str) throws IOException {
        InputStream inputStreamOpenInputStream;
        Uri uriB = b(str);
        if (uriB == null || (inputStreamOpenInputStream = this.a.getContentResolver().openInputStream(uriB)) == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenInputStream, cj0.a), SharedConstants.DefaultBufferSize);
        try {
            String strK = pk6.k(bufferedReader);
            bufferedReader.close();
            return strK;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                m35.k(bufferedReader, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(dy0 dy0Var) throws Throwable {
        f52 f52Var;
        if (dy0Var instanceof f52) {
            f52Var = (f52) dy0Var;
            int i = f52Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                f52Var.n = i - Integer.MIN_VALUE;
            } else {
                f52Var = new f52(this, dy0Var);
            }
        } else {
            f52Var = new f52(this, dy0Var);
        }
        Object objX0 = f52Var.i;
        int i2 = f52Var.n;
        cy0 cy0Var = null;
        if (i2 == 0) {
            mt.R(objX0);
            n91 n91Var = wg1.a;
            e81 e81Var = e81.n;
            g52 g52Var = new g52(this, cy0Var, (byte) 0);
            f52Var.n = 1;
            objX0 = ua3.x0(e81Var, g52Var, f52Var);
            vz0 vz0Var = vz0.i;
            if (objX0 == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objX0);
        }
        return ((ex5) objX0).i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(dy0 dy0Var) throws Throwable {
        h52 h52Var;
        if (dy0Var instanceof h52) {
            h52Var = (h52) dy0Var;
            int i = h52Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                h52Var.n = i - Integer.MIN_VALUE;
            } else {
                h52Var = new h52(this, dy0Var);
            }
        } else {
            h52Var = new h52(this, dy0Var);
        }
        Object objX0 = h52Var.i;
        int i2 = h52Var.n;
        cy0 cy0Var = null;
        byte b = 1;
        if (i2 == 0) {
            mt.R(objX0);
            n91 n91Var = wg1.a;
            e81 e81Var = e81.n;
            g52 g52Var = new g52(this, cy0Var, b);
            h52Var.n = 1;
            objX0 = ua3.x0(e81Var, g52Var, h52Var);
            vz0 vz0Var = vz0.i;
            if (objX0 == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objX0);
        }
        return ((ex5) objX0).i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(Bitmap bitmap, String str, dy0 dy0Var) throws Throwable {
        i52 i52Var;
        if (dy0Var instanceof i52) {
            i52Var = (i52) dy0Var;
            int i = i52Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                i52Var.n = i - Integer.MIN_VALUE;
            } else {
                i52Var = new i52(this, dy0Var);
            }
        } else {
            i52Var = new i52(this, dy0Var);
        }
        Object objX0 = i52Var.i;
        int i2 = i52Var.n;
        if (i2 == 0) {
            mt.R(objX0);
            n91 n91Var = wg1.a;
            e81 e81Var = e81.n;
            os osVar = new os(this, str, bitmap, null, (byte) 5);
            i52Var.n = 1;
            objX0 = ua3.x0(e81Var, osVar, i52Var);
            vz0 vz0Var = vz0.i;
            if (objX0 == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objX0);
        }
        return ((ex5) objX0).i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(String str, List list, dy0 dy0Var) {
        j52 j52Var;
        if (dy0Var instanceof j52) {
            j52Var = (j52) dy0Var;
            int i = j52Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                j52Var.n = i - Integer.MIN_VALUE;
            } else {
                j52Var = new j52(this, dy0Var);
            }
        } else {
            j52Var = new j52(this, dy0Var);
        }
        Object objX0 = j52Var.i;
        int i2 = j52Var.n;
        if (i2 == 0) {
            mt.R(objX0);
            n91 n91Var = wg1.a;
            e81 e81Var = e81.n;
            os osVar = new os(this, str, list, null, (byte) 6);
            j52Var.n = 1;
            objX0 = ua3.x0(e81Var, osVar, j52Var);
            vz0 vz0Var = vz0.i;
            if (objX0 == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objX0);
        }
        return ((ex5) objX0).i;
    }

    public final File i(String str, String str2) {
        str2.getClass();
        Context context = this.a;
        File externalFilesDir = context.getExternalFilesDir("Documents");
        if (externalFilesDir == null) {
            externalFilesDir = context.getFilesDir();
        }
        if (!externalFilesDir.exists()) {
            externalFilesDir.mkdirs();
        }
        File file = new File(externalFilesDir, str);
        c62.Z(file, str2, cj0.a);
        return file;
    }

    public final void j(String str, String str2) {
        boolean zMoveToFirst;
        ContentResolver contentResolver = this.a.getContentResolver();
        String strL = oj5.l(Environment.DIRECTORY_DOWNLOADS, "/Auditive/Playlists");
        Uri uri = MediaStore.Downloads.EXTERNAL_CONTENT_URI;
        Cursor cursorQuery = contentResolver.query(uri, new String[]{"_id"}, "_display_name=? AND relative_path=?", new String[]{str, strL.concat("/")}, null);
        if (cursorQuery != null) {
            try {
                zMoveToFirst = cursorQuery.moveToFirst();
                cursorQuery.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    m35.k(cursorQuery, th);
                    throw th2;
                }
            }
        } else {
            zMoveToFirst = false;
        }
        if (zMoveToFirst) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", "audio/x-mpegurl");
        contentValues.put("relative_path", strL);
        Uri uriInsert = contentResolver.insert(uri, contentValues);
        if (uriInsert == null) {
            gc2.k("MediaStore refused to create ".concat(str));
            return;
        }
        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
        if (outputStreamOpenOutputStream == null) {
            gc2.k("Couldn't open output stream for ".concat(str));
            return;
        }
        try {
            byte[] bytes = str2.getBytes(cj0.a);
            bytes.getClass();
            outputStreamOpenOutputStream.write(bytes);
            outputStreamOpenOutputStream.close();
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                m35.k(outputStreamOpenOutputStream, th3);
                throw th4;
            }
        }
    }

    public final void k(String str, String str2, String str3) {
        str2.getClass();
        File fileI = i(str, str2);
        Context context = this.a;
        Uri uriC = FileProvider.c(context, context.getPackageName() + ".provider", fileI);
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(str3);
        intent.putExtra("android.intent.extra.STREAM", uriC);
        intent.addFlags(1);
        intent.addFlags(268435456);
        context.startActivity(Intent.createChooser(intent, "Share playlist").addFlags(268435456));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(Context context, Bitmap bitmap, String str, dy0 dy0Var) throws Throwable {
        k52 k52Var;
        if (dy0Var instanceof k52) {
            k52Var = (k52) dy0Var;
            int i = k52Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                k52Var.n = i - Integer.MIN_VALUE;
            } else {
                k52Var = new k52(this, dy0Var);
            }
        } else {
            k52Var = new k52(this, dy0Var);
        }
        Object objX0 = k52Var.i;
        int i2 = k52Var.n;
        if (i2 == 0) {
            mt.R(objX0);
            n91 n91Var = wg1.a;
            e81 e81Var = e81.n;
            o8 o8Var = new o8(this, str, context, bitmap, null, (byte) 2);
            k52Var.n = 1;
            objX0 = ua3.x0(e81Var, o8Var, k52Var);
            vz0 vz0Var = vz0.i;
            if (objX0 == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objX0);
        }
        return ((ex5) objX0).i;
    }

    public final void m(String str, String str2) throws IOException {
        Object dx5Var;
        Object dx5Var2;
        ContentResolver contentResolver = this.a.getContentResolver();
        try {
            dx5Var = b(str);
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        if (dx5Var instanceof dx5) {
            dx5Var = null;
        }
        Uri uri = (Uri) dx5Var;
        if (uri != null) {
            try {
                OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri, "wt");
                if (outputStreamOpenOutputStream == null) {
                    throw new IOException("Couldn't write ".concat(str));
                }
                try {
                    byte[] bytes = str2.getBytes(cj0.a);
                    bytes.getClass();
                    outputStreamOpenOutputStream.write(bytes);
                    outputStreamOpenOutputStream.close();
                    dx5Var2 = Unit.a;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        m35.k(outputStreamOpenOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                dx5Var2 = new dx5(th4);
            }
            if (!(dx5Var2 instanceof dx5)) {
                return;
            }
        }
        Uri uri2 = MediaStore.Downloads.EXTERNAL_CONTENT_URI;
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", "application/json");
        contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS + "/Auditive/Backups");
        Uri uriInsert = contentResolver.insert(uri2, contentValues);
        if (uriInsert == null) {
            gc2.k("MediaStore refused to create ".concat(str));
            return;
        }
        OutputStream outputStreamOpenOutputStream2 = contentResolver.openOutputStream(uriInsert, "wt");
        if (outputStreamOpenOutputStream2 == null) {
            gc2.k("Couldn't write ".concat(str));
            return;
        }
        try {
            byte[] bytes2 = str2.getBytes(cj0.a);
            bytes2.getClass();
            outputStreamOpenOutputStream2.write(bytes2);
            outputStreamOpenOutputStream2.close();
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                m35.k(outputStreamOpenOutputStream2, th5);
                throw th6;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(String str, dy0 dy0Var) throws Throwable {
        l52 l52Var;
        if (dy0Var instanceof l52) {
            l52Var = (l52) dy0Var;
            int i = l52Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                l52Var.n = i - Integer.MIN_VALUE;
            } else {
                l52Var = new l52(this, dy0Var);
            }
        } else {
            l52Var = new l52(this, dy0Var);
        }
        Object objX0 = l52Var.i;
        int i2 = l52Var.n;
        cy0 cy0Var = null;
        if (i2 == 0) {
            mt.R(objX0);
            n91 n91Var = wg1.a;
            e81 e81Var = e81.n;
            u uVar = new u((Object) this, (Object) str, cy0Var, (byte) 25);
            l52Var.n = 1;
            objX0 = ua3.x0(e81Var, uVar, l52Var);
            vz0 vz0Var = vz0.i;
            if (objX0 == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objX0);
        }
        return ((ex5) objX0).i;
    }
}
