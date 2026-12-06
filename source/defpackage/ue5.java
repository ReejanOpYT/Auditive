package defpackage;

import android.util.Log;
import com.auditive.app.data.generate.StoredTrack;
import com.auditive.app.data.local.db.SavedPlaylistDao;
import com.auditive.app.data.local.db.SavedPlaylistEntity;
import com.auditive.app.data.playlist.PlaylistMirrorEntry;
import com.auditive.app.data.playlist.PlaylistMirrorFile;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.internal.ArrayListSerializer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ue5 {
    public final SavedPlaylistDao a;
    public final m52 b;
    public final rd3 c;
    public final cn4 d;

    public ue5(SavedPlaylistDao savedPlaylistDao, m52 m52Var) {
        savedPlaylistDao.getClass();
        m52Var.getClass();
        this.a = savedPlaylistDao;
        this.b = m52Var;
        this.c = y81.m(new ba5((byte) 12));
        this.d = new cn4();
    }

    public final PlaylistMirrorFile a(String str) {
        try {
            Object objB = this.c.b(PlaylistMirrorFile.Companion.serializer(), str);
            PlaylistMirrorFile playlistMirrorFile = (PlaylistMirrorFile) objB;
            if (!ua3.m(playlistMirrorFile.getType(), "auditive-playlists") || playlistMirrorFile.getSchemaVersion() > 4) {
                objB = null;
            }
            return (PlaylistMirrorFile) objB;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:61:0x0100  */
    /* JADX WARN: Code duplicated, block: B:64:0x0108 A[Catch: all -> 0x003c, Exception -> 0x003f, TryCatch #0 {Exception -> 0x003f, blocks: (B:15:0x0033, B:62:0x0102, B:64:0x0108, B:65:0x010f, B:54:0x00d8), top: B:73:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [ue5] */
    /* JADX WARN: Type inference failed for: r11v10, types: [ue5] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [an4] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v3, types: [an4] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [an4] */
    public final Serializable b(String str, dy0 dy0Var) {
        qe5 qe5Var;
        Serializable dx5Var;
        ?? r13;
        Serializable dx5Var2;
        ?? r12;
        an4 an4Var;
        ?? r14;
        PlaylistMirrorFile playlistMirrorFile;
        an4 an4Var2;
        Object objA;
        PlaylistMirrorFile playlistMirrorFile2;
        ?? r11;
        Object objF;
        PlaylistMirrorFile playlistMirrorFile3;
        Throwable thA;
        if (dy0Var instanceof qe5) {
            qe5Var = (qe5) dy0Var;
            int i = qe5Var.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                qe5Var.r = i - Integer.MIN_VALUE;
            } else {
                qe5Var = new qe5(this, dy0Var);
            }
        } else {
            qe5Var = new qe5(this, dy0Var);
        }
        Object obj = qe5Var.p;
        ?? r1 = qe5Var.r;
        SavedPlaylistDao savedPlaylistDao = this.a;
        vz0 vz0Var = vz0.i;
        try {
            try {
                try {
                    try {
                        if (r1 == 0) {
                            mt.R(obj);
                            qe5Var.i = str;
                            cn4 cn4Var = this.d;
                            qe5Var.m = cn4Var;
                            qe5Var.r = 1;
                            Object objC = cn4Var.c(qe5Var);
                            r14 = str;
                            an4Var = cn4Var;
                            if (objC != vz0Var) {
                            }
                            return vz0Var;
                        }
                        if (r1 == 1) {
                            an4 an4Var3 = qe5Var.m;
                            String str2 = qe5Var.i;
                            mt.R(obj);
                            an4Var = an4Var3;
                            r14 = str2;
                        } else {
                            if (r1 == 2) {
                                PlaylistMirrorFile playlistMirrorFile4 = qe5Var.n;
                                an4 an4Var4 = qe5Var.m;
                                mt.R(obj);
                                playlistMirrorFile = playlistMirrorFile4;
                                an4Var2 = an4Var4;
                                qe5Var.i = null;
                                qe5Var.m = an4Var2;
                                qe5Var.n = playlistMirrorFile;
                                qe5Var.o = this;
                                qe5Var.r = 3;
                                objA = savedPlaylistDao.a(qe5Var);
                                if (objA != vz0Var) {
                                    r1 = an4Var2;
                                    playlistMirrorFile2 = playlistMirrorFile;
                                    obj = objA;
                                    this = this;
                                    qe5Var.i = null;
                                    qe5Var.m = r1;
                                    qe5Var.n = playlistMirrorFile2;
                                    qe5Var.o = null;
                                    qe5Var.r = 4;
                                    objF = r11.f((List) obj, qe5Var);
                                    if (objF != vz0Var) {
                                        playlistMirrorFile3 = playlistMirrorFile2;
                                        str = r1;
                                    }
                                }
                                return vz0Var;
                            }
                            if (r1 == 3) {
                                ue5 ue5Var = qe5Var.o;
                                playlistMirrorFile2 = qe5Var.n;
                                an4 an4Var5 = qe5Var.m;
                                mt.R(obj);
                                r1 = an4Var5;
                                r11 = ue5Var;
                                qe5Var.i = null;
                                qe5Var.m = r1;
                                qe5Var.n = playlistMirrorFile2;
                                qe5Var.o = null;
                                qe5Var.r = 4;
                                objF = r11.f((List) obj, qe5Var);
                                if (objF != vz0Var) {
                                    playlistMirrorFile3 = playlistMirrorFile2;
                                    str = r1;
                                }
                                return vz0Var;
                            }
                            if (r1 != 4) {
                                ed0.l("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            playlistMirrorFile3 = qe5Var.n;
                            an4 an4Var6 = qe5Var.m;
                            mt.R(obj);
                            objF = ((ex5) obj).i;
                            str = an4Var6;
                        }
                        thA = ex5.a(objF);
                        if (thA != null) {
                            Log.e("PlaylistPublicMirror", "Imported playlists but couldn't refresh public JSON", thA);
                        }
                        dx5Var = new Integer(playlistMirrorFile3.getPlaylists().size());
                        r12 = str;
                        Serializable serializable = dx5Var;
                        r13 = r12;
                        dx5Var2 = serializable;
                        r13.e(null);
                        return dx5Var2;
                        PlaylistMirrorFile playlistMirrorFileA = a(r14);
                        if (playlistMirrorFileA == null) {
                            dx5Var2 = new dx5(new IllegalArgumentException("Invalid Auditive playlist JSON"));
                            r13 = an4Var;
                        } else {
                            try {
                                List<PlaylistMirrorEntry> playlists = playlistMirrorFileA.getPlaylists();
                                ArrayList arrayList = new ArrayList(pn0.S(playlists, 10));
                                Iterator it = playlists.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(d((PlaylistMirrorEntry) it.next()));
                                }
                                qe5Var.i = null;
                                qe5Var.m = an4Var;
                                qe5Var.n = playlistMirrorFileA;
                                qe5Var.r = 2;
                                if (savedPlaylistDao.h(arrayList, qe5Var) != vz0Var) {
                                    an4 an4Var7 = an4Var;
                                    playlistMirrorFile = playlistMirrorFileA;
                                    an4Var2 = an4Var7;
                                    qe5Var.i = null;
                                    qe5Var.m = an4Var2;
                                    qe5Var.n = playlistMirrorFile;
                                    qe5Var.o = this;
                                    qe5Var.r = 3;
                                    objA = savedPlaylistDao.a(qe5Var);
                                    if (objA != vz0Var) {
                                        r1 = an4Var2;
                                        playlistMirrorFile2 = playlistMirrorFile;
                                        obj = objA;
                                        this = this;
                                        qe5Var.i = null;
                                        qe5Var.m = r1;
                                        qe5Var.n = playlistMirrorFile2;
                                        qe5Var.o = null;
                                        qe5Var.r = 4;
                                        objF = r11.f((List) obj, qe5Var);
                                        if (objF != vz0Var) {
                                            playlistMirrorFile3 = playlistMirrorFile2;
                                            str = r1;
                                            thA = ex5.a(objF);
                                            if (thA != null) {
                                                Log.e("PlaylistPublicMirror", "Imported playlists but couldn't refresh public JSON", thA);
                                            }
                                            dx5Var = new Integer(playlistMirrorFile3.getPlaylists().size());
                                            r12 = str;
                                            Serializable serializable2 = dx5Var;
                                            r13 = r12;
                                            dx5Var2 = serializable2;
                                        }
                                    }
                                }
                                return vz0Var;
                            } catch (Exception e) {
                                e = e;
                                str = an4Var;
                                dx5Var = new dx5(e);
                                r12 = str;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        str = an4Var;
                        str.e(null);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
            str = r1;
        } catch (Throwable th3) {
            th = th3;
            str = r1;
        }
        r13.e(null);
        return dx5Var2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0184 A[Catch: all -> 0x006e, LOOP:0: B:99:0x017e->B:101:0x0184, LOOP_END, TryCatch #3 {all -> 0x006e, blocks: (B:64:0x00ed, B:66:0x00f3, B:67:0x00fc, B:71:0x0103, B:73:0x0107, B:75:0x010d, B:87:0x014f, B:91:0x0158, B:93:0x015c, B:97:0x0164, B:98:0x016b, B:99:0x017e, B:101:0x0184, B:102:0x0192, B:78:0x0123, B:81:0x012e, B:82:0x0135, B:85:0x0149, B:28:0x0066, B:49:0x00b8, B:51:0x00be, B:52:0x00c7, B:56:0x00ce, B:58:0x00d2, B:60:0x00d8, B:33:0x0074, B:43:0x00a1, B:46:0x00ac), top: B:120:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:105:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a9 A[PHI: r3
      0x00a9: PHI (r3v6 an4) = (r3v4 an4), (r3v7 an4), (r3v7 an4) binds: [B:44:0x00a7, B:97:0x0164, B:95:0x0160] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ac A[Catch: all -> 0x006e, TryCatch #3 {all -> 0x006e, blocks: (B:64:0x00ed, B:66:0x00f3, B:67:0x00fc, B:71:0x0103, B:73:0x0107, B:75:0x010d, B:87:0x014f, B:91:0x0158, B:93:0x015c, B:97:0x0164, B:98:0x016b, B:99:0x017e, B:101:0x0184, B:102:0x0192, B:78:0x0123, B:81:0x012e, B:82:0x0135, B:85:0x0149, B:28:0x0066, B:49:0x00b8, B:51:0x00be, B:52:0x00c7, B:56:0x00ce, B:58:0x00d2, B:60:0x00d8, B:33:0x0074, B:43:0x00a1, B:46:0x00ac), top: B:120:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b8 A[Catch: all -> 0x006e, PHI: r1 r3
      0x00b8: PHI (r1v9 java.lang.Object) = (r1v8 java.lang.Object), (r1v17 java.lang.Object) binds: [B:47:0x00b4, B:28:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x00b8: PHI (r3v5 an4) = (r3v4 an4), (r3v10 an4) binds: [B:47:0x00b4, B:28:0x0066] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x006e, blocks: (B:64:0x00ed, B:66:0x00f3, B:67:0x00fc, B:71:0x0103, B:73:0x0107, B:75:0x010d, B:87:0x014f, B:91:0x0158, B:93:0x015c, B:97:0x0164, B:98:0x016b, B:99:0x017e, B:101:0x0184, B:102:0x0192, B:78:0x0123, B:81:0x012e, B:82:0x0135, B:85:0x0149, B:28:0x0066, B:49:0x00b8, B:51:0x00be, B:52:0x00c7, B:56:0x00ce, B:58:0x00d2, B:60:0x00d8, B:33:0x0074, B:43:0x00a1, B:46:0x00ac), top: B:120:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00be A[Catch: all -> 0x006e, TryCatch #3 {all -> 0x006e, blocks: (B:64:0x00ed, B:66:0x00f3, B:67:0x00fc, B:71:0x0103, B:73:0x0107, B:75:0x010d, B:87:0x014f, B:91:0x0158, B:93:0x015c, B:97:0x0164, B:98:0x016b, B:99:0x017e, B:101:0x0184, B:102:0x0192, B:78:0x0123, B:81:0x012e, B:82:0x0135, B:85:0x0149, B:28:0x0066, B:49:0x00b8, B:51:0x00be, B:52:0x00c7, B:56:0x00ce, B:58:0x00d2, B:60:0x00d8, B:33:0x0074, B:43:0x00a1, B:46:0x00ac), top: B:120:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d2 A[Catch: all -> 0x006e, TryCatch #3 {all -> 0x006e, blocks: (B:64:0x00ed, B:66:0x00f3, B:67:0x00fc, B:71:0x0103, B:73:0x0107, B:75:0x010d, B:87:0x014f, B:91:0x0158, B:93:0x015c, B:97:0x0164, B:98:0x016b, B:99:0x017e, B:101:0x0184, B:102:0x0192, B:78:0x0123, B:81:0x012e, B:82:0x0135, B:85:0x0149, B:28:0x0066, B:49:0x00b8, B:51:0x00be, B:52:0x00c7, B:56:0x00ce, B:58:0x00d2, B:60:0x00d8, B:33:0x0074, B:43:0x00a1, B:46:0x00ac), top: B:120:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f3 A[Catch: all -> 0x006e, TryCatch #3 {all -> 0x006e, blocks: (B:64:0x00ed, B:66:0x00f3, B:67:0x00fc, B:71:0x0103, B:73:0x0107, B:75:0x010d, B:87:0x014f, B:91:0x0158, B:93:0x015c, B:97:0x0164, B:98:0x016b, B:99:0x017e, B:101:0x0184, B:102:0x0192, B:78:0x0123, B:81:0x012e, B:82:0x0135, B:85:0x0149, B:28:0x0066, B:49:0x00b8, B:51:0x00be, B:52:0x00c7, B:56:0x00ce, B:58:0x00d2, B:60:0x00d8, B:33:0x0074, B:43:0x00a1, B:46:0x00ac), top: B:120:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0100  */
    /* JADX WARN: Code duplicated, block: B:70:0x0102  */
    /* JADX WARN: Code duplicated, block: B:73:0x0107 A[Catch: all -> 0x006e, TryCatch #3 {all -> 0x006e, blocks: (B:64:0x00ed, B:66:0x00f3, B:67:0x00fc, B:71:0x0103, B:73:0x0107, B:75:0x010d, B:87:0x014f, B:91:0x0158, B:93:0x015c, B:97:0x0164, B:98:0x016b, B:99:0x017e, B:101:0x0184, B:102:0x0192, B:78:0x0123, B:81:0x012e, B:82:0x0135, B:85:0x0149, B:28:0x0066, B:49:0x00b8, B:51:0x00be, B:52:0x00c7, B:56:0x00ce, B:58:0x00d2, B:60:0x00d8, B:33:0x0074, B:43:0x00a1, B:46:0x00ac), top: B:120:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:74:0x010c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0121  */
    /* JADX WARN: Code duplicated, block: B:78:0x0123 A[Catch: all -> 0x006e, TryCatch #3 {all -> 0x006e, blocks: (B:64:0x00ed, B:66:0x00f3, B:67:0x00fc, B:71:0x0103, B:73:0x0107, B:75:0x010d, B:87:0x014f, B:91:0x0158, B:93:0x015c, B:97:0x0164, B:98:0x016b, B:99:0x017e, B:101:0x0184, B:102:0x0192, B:78:0x0123, B:81:0x012e, B:82:0x0135, B:85:0x0149, B:28:0x0066, B:49:0x00b8, B:51:0x00be, B:52:0x00c7, B:56:0x00ce, B:58:0x00d2, B:60:0x00d8, B:33:0x0074, B:43:0x00a1, B:46:0x00ac), top: B:120:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x012d  */
    /* JADX WARN: Code duplicated, block: B:81:0x012e A[Catch: all -> 0x006e, TryCatch #3 {all -> 0x006e, blocks: (B:64:0x00ed, B:66:0x00f3, B:67:0x00fc, B:71:0x0103, B:73:0x0107, B:75:0x010d, B:87:0x014f, B:91:0x0158, B:93:0x015c, B:97:0x0164, B:98:0x016b, B:99:0x017e, B:101:0x0184, B:102:0x0192, B:78:0x0123, B:81:0x012e, B:82:0x0135, B:85:0x0149, B:28:0x0066, B:49:0x00b8, B:51:0x00be, B:52:0x00c7, B:56:0x00ce, B:58:0x00d2, B:60:0x00d8, B:33:0x0074, B:43:0x00a1, B:46:0x00ac), top: B:120:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0145  */
    /* JADX WARN: Code duplicated, block: B:89:0x0154 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x0162 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0164 A[Catch: all -> 0x006e, TryCatch #3 {all -> 0x006e, blocks: (B:64:0x00ed, B:66:0x00f3, B:67:0x00fc, B:71:0x0103, B:73:0x0107, B:75:0x010d, B:87:0x014f, B:91:0x0158, B:93:0x015c, B:97:0x0164, B:98:0x016b, B:99:0x017e, B:101:0x0184, B:102:0x0192, B:78:0x0123, B:81:0x012e, B:82:0x0135, B:85:0x0149, B:28:0x0066, B:49:0x00b8, B:51:0x00be, B:52:0x00c7, B:56:0x00ce, B:58:0x00d2, B:60:0x00d8, B:33:0x0074, B:43:0x00a1, B:46:0x00ac), top: B:120:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:98:0x016b A[Catch: all -> 0x006e, TryCatch #3 {all -> 0x006e, blocks: (B:64:0x00ed, B:66:0x00f3, B:67:0x00fc, B:71:0x0103, B:73:0x0107, B:75:0x010d, B:87:0x014f, B:91:0x0158, B:93:0x015c, B:97:0x0164, B:98:0x016b, B:99:0x017e, B:101:0x0184, B:102:0x0192, B:78:0x0123, B:81:0x012e, B:82:0x0135, B:85:0x0149, B:28:0x0066, B:49:0x00b8, B:51:0x00be, B:52:0x00c7, B:56:0x00ce, B:58:0x00d2, B:60:0x00d8, B:33:0x0074, B:43:0x00a1, B:46:0x00ac), top: B:120:0x002f }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [an4] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [an4] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [an4] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    public final Object c(dy0 dy0Var) throws Throwable {
        re5 re5Var;
        ?? r2;
        an4 an4Var;
        an4 an4Var2;
        Object objD;
        Throwable thA;
        Object obj;
        String str;
        PlaylistMirrorFile playlistMirrorFileA;
        Object objE;
        Object obj2;
        Object obj3;
        String str2;
        Throwable thA2;
        Object obj4;
        String str3;
        PlaylistMirrorFile playlistMirrorFileA2;
        Iterator it;
        Object next;
        long updatedAtMillis;
        Object next2;
        long updatedAtMillis2;
        PlaylistMirrorFile playlistMirrorFile;
        ArrayList arrayList;
        Iterator it2;
        ?? r3;
        PlaylistMirrorFile playlistMirrorFile2;
        if (dy0Var instanceof re5) {
            re5Var = (re5) dy0Var;
            int i = re5Var.s;
            if ((i & Integer.MIN_VALUE) != 0) {
                re5Var.s = i - Integer.MIN_VALUE;
            } else {
                re5Var = new re5(this, dy0Var);
            }
        } else {
            re5Var = new re5(this, dy0Var);
        }
        Object obj5 = re5Var.q;
        ?? r4 = re5Var.s;
        m52 m52Var = this.b;
        SavedPlaylistDao savedPlaylistDao = this.a;
        int size = 0;
        vz0 vz0Var = vz0.i;
        try {
            try {
                if (r4 == 0) {
                    mt.R(obj5);
                    an4Var = this.d;
                    re5Var.i = an4Var;
                    re5Var.s = 1;
                    if (an4Var.c(re5Var) != vz0Var) {
                    }
                    return vz0Var;
                }
                if (r4 != 1) {
                    if (r4 == 2) {
                        an4Var2 = re5Var.i;
                        mt.R(obj5);
                        if (((List) obj5).isEmpty()) {
                            re5Var.i = an4Var2;
                            re5Var.s = 3;
                            objD = m52Var.d(re5Var);
                            if (objD == vz0Var) {
                                thA = ex5.a(objD);
                                if (thA != null) {
                                    o90.j(Log.w("PlaylistPublicMirror", "Primary playlist JSON read failed", thA));
                                }
                                if (objD instanceof dx5) {
                                    obj = null;
                                } else {
                                    obj = objD;
                                }
                                str = (String) obj;
                                if (str != null) {
                                    playlistMirrorFileA = a(str);
                                } else {
                                    playlistMirrorFileA = null;
                                }
                                re5Var.i = an4Var2;
                                re5Var.m = objD;
                                re5Var.n = str;
                                re5Var.o = playlistMirrorFileA;
                                re5Var.s = 4;
                                objE = m52Var.e(re5Var);
                                if (objE != vz0Var) {
                                    obj2 = objD;
                                    obj3 = objE;
                                    str2 = str;
                                    thA2 = ex5.a(obj3);
                                    if (thA2 != null) {
                                        o90.j(Log.w("PlaylistPublicMirror", "Recovery playlist JSON read failed", thA2));
                                    }
                                    if (obj3 instanceof dx5) {
                                        obj4 = null;
                                    } else {
                                        obj4 = obj3;
                                    }
                                    str3 = (String) obj4;
                                    if (str3 != null) {
                                        playlistMirrorFileA2 = a(str3);
                                    } else {
                                        playlistMirrorFileA2 = null;
                                    }
                                    it = ((ArrayList) qr.W(new PlaylistMirrorFile[]{playlistMirrorFileA, playlistMirrorFileA2})).iterator();
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (!it.hasNext()) {
                                            updatedAtMillis = ((PlaylistMirrorFile) next).getUpdatedAtMillis();
                                            do {
                                                next2 = it.next();
                                                updatedAtMillis2 = ((PlaylistMirrorFile) next2).getUpdatedAtMillis();
                                                if (updatedAtMillis < updatedAtMillis2) {
                                                    next = next2;
                                                    updatedAtMillis = updatedAtMillis2;
                                                }
                                            } while (it.hasNext());
                                        }
                                    } else {
                                        next = null;
                                    }
                                    playlistMirrorFile = (PlaylistMirrorFile) next;
                                    if (playlistMirrorFile == null) {
                                        if (playlistMirrorFile != null) {
                                            Log.e("PlaylistPublicMirror", "No valid playlist JSON snapshot was readable; Room was left unchanged");
                                        } else {
                                            List<PlaylistMirrorEntry> playlists = playlistMirrorFile.getPlaylists();
                                            arrayList = new ArrayList(pn0.S(playlists, 10));
                                            it2 = playlists.iterator();
                                            while (it2.hasNext()) {
                                                arrayList.add(d((PlaylistMirrorEntry) it2.next()));
                                            }
                                            re5Var.i = an4Var2;
                                            re5Var.m = null;
                                            re5Var.n = null;
                                            re5Var.o = null;
                                            re5Var.p = playlistMirrorFile;
                                            re5Var.s = 5;
                                            if (savedPlaylistDao.h(arrayList, re5Var) != vz0Var) {
                                                r3 = an4Var2;
                                                playlistMirrorFile2 = playlistMirrorFile;
                                                size = playlistMirrorFile2.getPlaylists().size();
                                                r2 = r3;
                                            }
                                        }
                                    } else if (playlistMirrorFile != null) {
                                        Log.e("PlaylistPublicMirror", "No valid playlist JSON snapshot was readable; Room was left unchanged");
                                    } else {
                                        List<PlaylistMirrorEntry> playlists2 = playlistMirrorFile.getPlaylists();
                                        arrayList = new ArrayList(pn0.S(playlists2, 10));
                                        it2 = playlists2.iterator();
                                        while (it2.hasNext()) {
                                            arrayList.add(d((PlaylistMirrorEntry) it2.next()));
                                        }
                                        re5Var.i = an4Var2;
                                        re5Var.m = null;
                                        re5Var.n = null;
                                        re5Var.o = null;
                                        re5Var.p = playlistMirrorFile;
                                        re5Var.s = 5;
                                        if (savedPlaylistDao.h(arrayList, re5Var) != vz0Var) {
                                            r3 = an4Var2;
                                            playlistMirrorFile2 = playlistMirrorFile;
                                            size = playlistMirrorFile2.getPlaylists().size();
                                            r2 = r3;
                                        }
                                    }
                                    r2 = an4Var2;
                                }
                            }
                            return vz0Var;
                        }
                        r2 = an4Var2;
                        Integer num = new Integer(size);
                        r2.e(null);
                        return num;
                    }
                    if (r4 != 3) {
                        if (r4 != 4) {
                            if (r4 != 5) {
                                ed0.l("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            playlistMirrorFile2 = re5Var.p;
                            r2 = re5Var.i;
                            try {
                                mt.R(obj5);
                                r3 = r2;
                                size = playlistMirrorFile2.getPlaylists().size();
                                r2 = r3;
                                Integer num2 = new Integer(size);
                                r2.e(null);
                                return num2;
                            } catch (Throwable th) {
                                th = th;
                                r2.e(null);
                                throw th;
                            }
                        }
                        PlaylistMirrorFile playlistMirrorFile3 = re5Var.o;
                        str2 = re5Var.n;
                        obj2 = re5Var.m;
                        an4 an4Var3 = re5Var.i;
                        try {
                            mt.R(obj5);
                            obj3 = ((ex5) obj5).i;
                            playlistMirrorFileA = playlistMirrorFile3;
                            an4Var2 = an4Var3;
                            thA2 = ex5.a(obj3);
                            if (thA2 != null) {
                                o90.j(Log.w("PlaylistPublicMirror", "Recovery playlist JSON read failed", thA2));
                            }
                            if (obj3 instanceof dx5) {
                                obj4 = null;
                            } else {
                                obj4 = obj3;
                            }
                            str3 = (String) obj4;
                            if (str3 != null) {
                                playlistMirrorFileA2 = a(str3);
                            } else {
                                playlistMirrorFileA2 = null;
                            }
                            it = ((ArrayList) qr.W(new PlaylistMirrorFile[]{playlistMirrorFileA, playlistMirrorFileA2})).iterator();
                            if (it.hasNext()) {
                                next = null;
                            } else {
                                next = it.next();
                                if (!it.hasNext()) {
                                    updatedAtMillis = ((PlaylistMirrorFile) next).getUpdatedAtMillis();
                                    do {
                                        next2 = it.next();
                                        updatedAtMillis2 = ((PlaylistMirrorFile) next2).getUpdatedAtMillis();
                                        if (updatedAtMillis < updatedAtMillis2) {
                                            next = next2;
                                            updatedAtMillis = updatedAtMillis2;
                                        }
                                    } while (it.hasNext());
                                }
                            }
                            playlistMirrorFile = (PlaylistMirrorFile) next;
                            if (playlistMirrorFile == null || str2 != null || str3 != null || (obj2 instanceof dx5) || (obj3 instanceof dx5)) {
                                if (playlistMirrorFile != null) {
                                    List<PlaylistMirrorEntry> playlists3 = playlistMirrorFile.getPlaylists();
                                    arrayList = new ArrayList(pn0.S(playlists3, 10));
                                    it2 = playlists3.iterator();
                                    while (it2.hasNext()) {
                                        arrayList.add(d((PlaylistMirrorEntry) it2.next()));
                                    }
                                    re5Var.i = an4Var2;
                                    re5Var.m = null;
                                    re5Var.n = null;
                                    re5Var.o = null;
                                    re5Var.p = playlistMirrorFile;
                                    re5Var.s = 5;
                                    if (savedPlaylistDao.h(arrayList, re5Var) != vz0Var) {
                                        r3 = an4Var2;
                                        playlistMirrorFile2 = playlistMirrorFile;
                                        size = playlistMirrorFile2.getPlaylists().size();
                                        r2 = r3;
                                        Integer num3 = new Integer(size);
                                        r2.e(null);
                                        return num3;
                                    }
                                    return vz0Var;
                                }
                                Log.e("PlaylistPublicMirror", "No valid playlist JSON snapshot was readable; Room was left unchanged");
                            }
                            r2 = an4Var2;
                            Integer num4 = new Integer(size);
                            r2.e(null);
                            return num4;
                        } catch (Throwable th2) {
                            th = th2;
                            r2 = an4Var3;
                            r2.e(null);
                            throw th;
                        }
                    }
                    an4Var2 = re5Var.i;
                    mt.R(obj5);
                    objD = ((ex5) obj5).i;
                    thA = ex5.a(objD);
                    if (thA != null) {
                        o90.j(Log.w("PlaylistPublicMirror", "Primary playlist JSON read failed", thA));
                    }
                    if (objD instanceof dx5) {
                        obj = null;
                    } else {
                        obj = objD;
                    }
                    str = (String) obj;
                    if (str != null) {
                        playlistMirrorFileA = a(str);
                    } else {
                        playlistMirrorFileA = null;
                    }
                    re5Var.i = an4Var2;
                    re5Var.m = objD;
                    re5Var.n = str;
                    re5Var.o = playlistMirrorFileA;
                    re5Var.s = 4;
                    objE = m52Var.e(re5Var);
                    if (objE != vz0Var) {
                        obj2 = objD;
                        obj3 = objE;
                        str2 = str;
                        thA2 = ex5.a(obj3);
                        if (thA2 != null) {
                            o90.j(Log.w("PlaylistPublicMirror", "Recovery playlist JSON read failed", thA2));
                        }
                        if (obj3 instanceof dx5) {
                            obj4 = null;
                        } else {
                            obj4 = obj3;
                        }
                        str3 = (String) obj4;
                        if (str3 != null) {
                            playlistMirrorFileA2 = a(str3);
                        } else {
                            playlistMirrorFileA2 = null;
                        }
                        it = ((ArrayList) qr.W(new PlaylistMirrorFile[]{playlistMirrorFileA, playlistMirrorFileA2})).iterator();
                        if (it.hasNext()) {
                            next = null;
                        } else {
                            next = it.next();
                            if (!it.hasNext()) {
                                updatedAtMillis = ((PlaylistMirrorFile) next).getUpdatedAtMillis();
                                do {
                                    next2 = it.next();
                                    updatedAtMillis2 = ((PlaylistMirrorFile) next2).getUpdatedAtMillis();
                                    if (updatedAtMillis < updatedAtMillis2) {
                                        next = next2;
                                        updatedAtMillis = updatedAtMillis2;
                                    }
                                } while (it.hasNext());
                            }
                        }
                        playlistMirrorFile = (PlaylistMirrorFile) next;
                        if (playlistMirrorFile == null) {
                            if (playlistMirrorFile != null) {
                                Log.e("PlaylistPublicMirror", "No valid playlist JSON snapshot was readable; Room was left unchanged");
                            } else {
                                List<PlaylistMirrorEntry> playlists4 = playlistMirrorFile.getPlaylists();
                                arrayList = new ArrayList(pn0.S(playlists4, 10));
                                it2 = playlists4.iterator();
                                while (it2.hasNext()) {
                                    arrayList.add(d((PlaylistMirrorEntry) it2.next()));
                                }
                                re5Var.i = an4Var2;
                                re5Var.m = null;
                                re5Var.n = null;
                                re5Var.o = null;
                                re5Var.p = playlistMirrorFile;
                                re5Var.s = 5;
                                if (savedPlaylistDao.h(arrayList, re5Var) != vz0Var) {
                                    r3 = an4Var2;
                                    playlistMirrorFile2 = playlistMirrorFile;
                                    size = playlistMirrorFile2.getPlaylists().size();
                                    r2 = r3;
                                    Integer num5 = new Integer(size);
                                    r2.e(null);
                                    return num5;
                                }
                            }
                        } else if (playlistMirrorFile != null) {
                            Log.e("PlaylistPublicMirror", "No valid playlist JSON snapshot was readable; Room was left unchanged");
                        } else {
                            List<PlaylistMirrorEntry> playlists5 = playlistMirrorFile.getPlaylists();
                            arrayList = new ArrayList(pn0.S(playlists5, 10));
                            it2 = playlists5.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(d((PlaylistMirrorEntry) it2.next()));
                            }
                            re5Var.i = an4Var2;
                            re5Var.m = null;
                            re5Var.n = null;
                            re5Var.o = null;
                            re5Var.p = playlistMirrorFile;
                            re5Var.s = 5;
                            if (savedPlaylistDao.h(arrayList, re5Var) != vz0Var) {
                                r3 = an4Var2;
                                playlistMirrorFile2 = playlistMirrorFile;
                                size = playlistMirrorFile2.getPlaylists().size();
                                r2 = r3;
                                Integer num6 = new Integer(size);
                                r2.e(null);
                                return num6;
                            }
                        }
                        r2 = an4Var2;
                        Integer num7 = new Integer(size);
                        r2.e(null);
                        return num7;
                    }
                    return vz0Var;
                }
                an4 an4Var4 = re5Var.i;
                mt.R(obj5);
                an4Var = an4Var4;
                re5Var.i = an4Var;
                re5Var.s = 2;
                Object objA = savedPlaylistDao.a(re5Var);
                if (objA != vz0Var) {
                    an4Var2 = an4Var;
                    obj5 = objA;
                    if (((List) obj5).isEmpty()) {
                        r2 = an4Var2;
                    } else {
                        re5Var.i = an4Var2;
                        re5Var.s = 3;
                        objD = m52Var.d(re5Var);
                        if (objD == vz0Var) {
                            thA = ex5.a(objD);
                            if (thA != null) {
                                o90.j(Log.w("PlaylistPublicMirror", "Primary playlist JSON read failed", thA));
                            }
                            if (objD instanceof dx5) {
                                obj = null;
                            } else {
                                obj = objD;
                            }
                            str = (String) obj;
                            if (str != null) {
                                playlistMirrorFileA = a(str);
                            } else {
                                playlistMirrorFileA = null;
                            }
                            re5Var.i = an4Var2;
                            re5Var.m = objD;
                            re5Var.n = str;
                            re5Var.o = playlistMirrorFileA;
                            re5Var.s = 4;
                            objE = m52Var.e(re5Var);
                            if (objE != vz0Var) {
                                obj2 = objD;
                                obj3 = objE;
                                str2 = str;
                                thA2 = ex5.a(obj3);
                                if (thA2 != null) {
                                    o90.j(Log.w("PlaylistPublicMirror", "Recovery playlist JSON read failed", thA2));
                                }
                                if (obj3 instanceof dx5) {
                                    obj4 = null;
                                } else {
                                    obj4 = obj3;
                                }
                                str3 = (String) obj4;
                                if (str3 != null) {
                                    playlistMirrorFileA2 = a(str3);
                                } else {
                                    playlistMirrorFileA2 = null;
                                }
                                it = ((ArrayList) qr.W(new PlaylistMirrorFile[]{playlistMirrorFileA, playlistMirrorFileA2})).iterator();
                                if (it.hasNext()) {
                                    next = null;
                                } else {
                                    next = it.next();
                                    if (!it.hasNext()) {
                                        updatedAtMillis = ((PlaylistMirrorFile) next).getUpdatedAtMillis();
                                        do {
                                            next2 = it.next();
                                            updatedAtMillis2 = ((PlaylistMirrorFile) next2).getUpdatedAtMillis();
                                            if (updatedAtMillis < updatedAtMillis2) {
                                                next = next2;
                                                updatedAtMillis = updatedAtMillis2;
                                            }
                                        } while (it.hasNext());
                                    }
                                }
                                playlistMirrorFile = (PlaylistMirrorFile) next;
                                if (playlistMirrorFile == null) {
                                    if (playlistMirrorFile != null) {
                                        Log.e("PlaylistPublicMirror", "No valid playlist JSON snapshot was readable; Room was left unchanged");
                                    } else {
                                        List<PlaylistMirrorEntry> playlists6 = playlistMirrorFile.getPlaylists();
                                        arrayList = new ArrayList(pn0.S(playlists6, 10));
                                        it2 = playlists6.iterator();
                                        while (it2.hasNext()) {
                                            arrayList.add(d((PlaylistMirrorEntry) it2.next()));
                                        }
                                        re5Var.i = an4Var2;
                                        re5Var.m = null;
                                        re5Var.n = null;
                                        re5Var.o = null;
                                        re5Var.p = playlistMirrorFile;
                                        re5Var.s = 5;
                                        if (savedPlaylistDao.h(arrayList, re5Var) != vz0Var) {
                                            r3 = an4Var2;
                                            playlistMirrorFile2 = playlistMirrorFile;
                                            size = playlistMirrorFile2.getPlaylists().size();
                                            r2 = r3;
                                        }
                                    }
                                } else if (playlistMirrorFile != null) {
                                    Log.e("PlaylistPublicMirror", "No valid playlist JSON snapshot was readable; Room was left unchanged");
                                } else {
                                    List<PlaylistMirrorEntry> playlists7 = playlistMirrorFile.getPlaylists();
                                    arrayList = new ArrayList(pn0.S(playlists7, 10));
                                    it2 = playlists7.iterator();
                                    while (it2.hasNext()) {
                                        arrayList.add(d((PlaylistMirrorEntry) it2.next()));
                                    }
                                    re5Var.i = an4Var2;
                                    re5Var.m = null;
                                    re5Var.n = null;
                                    re5Var.o = null;
                                    re5Var.p = playlistMirrorFile;
                                    re5Var.s = 5;
                                    if (savedPlaylistDao.h(arrayList, re5Var) != vz0Var) {
                                        r3 = an4Var2;
                                        playlistMirrorFile2 = playlistMirrorFile;
                                        size = playlistMirrorFile2.getPlaylists().size();
                                        r2 = r3;
                                    }
                                }
                                r2 = an4Var2;
                            }
                        }
                    }
                    Integer num8 = new Integer(size);
                    r2.e(null);
                    return num8;
                }
                return vz0Var;
            } catch (Throwable th3) {
                th = th3;
                r2 = an4Var;
                r2.e(null);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            r2 = r4;
        }
    }

    public final SavedPlaylistEntity d(PlaylistMirrorEntry playlistMirrorEntry) {
        long id = playlistMirrorEntry.getId();
        String title = playlistMirrorEntry.getTitle();
        String subtitle = playlistMirrorEntry.getSubtitle();
        String mode = playlistMirrorEntry.getMode();
        List<StoredTrack> tracks = playlistMirrorEntry.getTracks();
        return new SavedPlaylistEntity(id, title, subtitle, mode, this.c.c(new ArrayListSerializer(StoredTrack.Companion.serializer()), tracks), playlistMirrorEntry.getCreatedAtMillis(), playlistMirrorEntry.getDiscoverSignature(), playlistMirrorEntry.getCustomCoverUri(), playlistMirrorEntry.isPinned());
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(dy0 dy0Var) {
        se5 se5Var;
        an4 an4Var;
        Object objA;
        Throwable th;
        an4 an4Var2;
        Object objF;
        Object obj;
        if (dy0Var instanceof se5) {
            se5Var = (se5) dy0Var;
            int i = se5Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                se5Var.p = i - Integer.MIN_VALUE;
            } else {
                se5Var = new se5(this, dy0Var);
            }
        } else {
            se5Var = new se5(this, dy0Var);
        }
        Object obj2 = se5Var.n;
        int i2 = se5Var.p;
        vz0 vz0Var = vz0.i;
        try {
            if (i2 == 0) {
                mt.R(obj2);
                an4Var = this.d;
                se5Var.i = an4Var;
                se5Var.p = 1;
                if (an4Var.c(se5Var) != vz0Var) {
                }
                return vz0Var;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    this = se5Var.m;
                    an4 an4Var3 = se5Var.i;
                    try {
                        mt.R(obj2);
                        objA = obj2;
                        an4Var = an4Var3;
                        se5Var.i = an4Var;
                        se5Var.m = null;
                        se5Var.p = 3;
                        objF = this.f((List) objA, se5Var);
                        if (objF != vz0Var) {
                            an4 an4Var4 = an4Var;
                            obj = objF;
                            an4Var2 = an4Var4;
                        }
                        return vz0Var;
                    } catch (Throwable th2) {
                        th = th2;
                        an4Var2 = an4Var3;
                    }
                } else {
                    if (i2 != 3) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    an4Var2 = se5Var.i;
                    try {
                        mt.R(obj2);
                        obj = ((ex5) obj2).i;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                an4Var2.e(null);
                throw th;
            }
            an4 an4Var5 = se5Var.i;
            mt.R(obj2);
            an4Var = an4Var5;
            an4Var2.e(null);
            return obj;
            SavedPlaylistDao savedPlaylistDao = this.a;
            se5Var.i = an4Var;
            se5Var.m = this;
            se5Var.p = 2;
            objA = savedPlaylistDao.a(se5Var);
            if (objA != vz0Var) {
                se5Var.i = an4Var;
                se5Var.m = null;
                se5Var.p = 3;
                objF = this.f((List) objA, se5Var);
                if (objF != vz0Var) {
                    an4 an4Var6 = an4Var;
                    obj = objF;
                    an4Var2 = an4Var6;
                    an4Var2.e(null);
                    return obj;
                }
            }
            return vz0Var;
        } catch (Throwable th4) {
            an4 an4Var7 = an4Var;
            th = th4;
            an4Var2 = an4Var7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object f(List list, dy0 dy0Var) {
        te5 te5Var;
        rd3 rd3Var;
        Object dx5Var;
        if (dy0Var instanceof te5) {
            te5Var = (te5) dy0Var;
            int i = te5Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                te5Var.n = i - Integer.MIN_VALUE;
            } else {
                te5Var = new te5(this, dy0Var);
            }
        } else {
            te5Var = new te5(this, dy0Var);
        }
        Object obj = te5Var.i;
        int i2 = te5Var.n;
        if (i2 != 0) {
            if (i2 == 1) {
                mt.R(obj);
                return ((ex5) obj).i;
            }
            ed0.l("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mt.R(obj);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList(pn0.S(list, 10));
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            rd3Var = this.c;
            if (!zHasNext) {
                break;
            }
            SavedPlaylistEntity savedPlaylistEntity = (SavedPlaylistEntity) it.next();
            long id = savedPlaylistEntity.getId();
            String title = savedPlaylistEntity.getTitle();
            String subtitle = savedPlaylistEntity.getSubtitle();
            String mode = savedPlaylistEntity.getMode();
            try {
                dx5Var = (List) rd3Var.b(new ArrayListSerializer(StoredTrack.Companion.serializer()), savedPlaylistEntity.getTracksJson());
            } catch (Throwable th) {
                dx5Var = new dx5(th);
            }
            if (dx5Var instanceof dx5) {
                dx5Var = pt1.i;
            }
            arrayList.add(new PlaylistMirrorEntry(id, title, subtitle, mode, (List) dx5Var, savedPlaylistEntity.getCreatedAtMillis(), savedPlaylistEntity.getDiscoverSignature(), savedPlaylistEntity.getCustomCoverUri(), savedPlaylistEntity.isPinned()));
        }
        String strC = rd3Var.c(PlaylistMirrorFile.Companion.serializer(), new PlaylistMirrorFile((String) null, 0, jCurrentTimeMillis, arrayList, 3, (DefaultConstructorMarker) null));
        te5Var.n = 1;
        Object objN = this.b.n(strC, te5Var);
        vz0 vz0Var = vz0.i;
        return objN == vz0Var ? vz0Var : objN;
    }
}
