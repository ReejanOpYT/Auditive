package defpackage;

import com.auditive.app.data.local.db.SongPlayStatsDao;
import com.auditive.app.data.local.db.SongPlayStatsEntity;
import kotlin.Unit;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jr6 {
    public final SongPlayStatsDao a;

    public jr6(SongPlayStatsDao songPlayStatsDao) {
        songPlayStatsDao.getClass();
        this.a = songPlayStatsDao;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v8 */
    public final Object a(String str, String str2, String str3, String str4, long j, boolean z, dy0 dy0Var) {
        gr6 gr6Var;
        String str5;
        ?? r3;
        String str6;
        Object obj;
        String videoId;
        String str7;
        String artworkUrl;
        SongPlayStatsEntity songPlayStatsEntity;
        String str8;
        String str9;
        long j2 = j;
        if (dy0Var instanceof gr6) {
            gr6Var = (gr6) dy0Var;
            int i = gr6Var.u;
            if ((i & Integer.MIN_VALUE) != 0) {
                gr6Var.u = i - Integer.MIN_VALUE;
            } else {
                gr6Var = new gr6(this, dy0Var);
            }
        } else {
            gr6Var = new gr6(this, dy0Var);
        }
        Object obj2 = gr6Var.s;
        int i2 = gr6Var.u;
        SongPlayStatsDao songPlayStatsDao = this.a;
        vz0 vz0Var = vz0.i;
        if (i2 == 0) {
            mt.R(obj2);
            if (wv6.f0(str) || wv6.f0(str2) || j2 <= 0) {
                return Unit.a;
            }
            String strO = gl7.o(str, str2);
            gr6Var.i = str;
            gr6Var.m = str2;
            gr6Var.n = str3;
            gr6Var.o = str4;
            gr6Var.p = strO;
            gr6Var.q = j2;
            gr6Var.r = z;
            gr6Var.u = 1;
            Object objE = songPlayStatsDao.e(strO, gr6Var);
            if (objE != vz0Var) {
                str5 = strO;
                r3 = z;
                str6 = str2;
                obj = objE;
                videoId = str3;
                str7 = str;
                artworkUrl = str4;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                mt.R(obj2);
                return obj2;
            }
            ed0.l("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        boolean z2 = gr6Var.r;
        long j3 = gr6Var.q;
        String str10 = gr6Var.p;
        artworkUrl = gr6Var.o;
        videoId = gr6Var.n;
        String str11 = gr6Var.m;
        String str12 = gr6Var.i;
        mt.R(obj2);
        str6 = str11;
        str7 = str12;
        r3 = z2;
        str5 = str10;
        obj = obj2;
        j2 = j3;
        SongPlayStatsEntity songPlayStatsEntity2 = (SongPlayStatsEntity) obj;
        if (songPlayStatsEntity2 == null) {
            songPlayStatsEntity = new SongPlayStatsEntity(str5, str7, str6, null, null, 0L, 0, 0, 0L, 504, null);
        } else {
            songPlayStatsEntity = songPlayStatsEntity2;
        }
        if (videoId != null) {
            str8 = videoId;
        } else if (songPlayStatsEntity2 != null) {
            videoId = songPlayStatsEntity2.getVideoId();
            str8 = videoId;
        } else {
            str8 = null;
        }
        if (artworkUrl != null) {
            str9 = artworkUrl;
        } else if (songPlayStatsEntity2 != null) {
            artworkUrl = songPlayStatsEntity2.getArtworkUrl();
            str9 = artworkUrl;
        } else {
            str9 = null;
        }
        SongPlayStatsEntity songPlayStatsEntityCopy$default = SongPlayStatsEntity.copy$default(songPlayStatsEntity, null, null, null, str8, str9, (songPlayStatsEntity2 != null ? songPlayStatsEntity2.getTotalPlayTimeMs() : 0L) + j2, (songPlayStatsEntity2 != null ? songPlayStatsEntity2.getPlayCount() : 0) + r3, 0, System.currentTimeMillis(), Token.VAR, null);
        gr6Var.i = null;
        gr6Var.m = null;
        gr6Var.n = null;
        gr6Var.o = null;
        gr6Var.p = null;
        gr6Var.q = j2;
        gr6Var.r = r3;
        gr6Var.u = 2;
        Object objB = songPlayStatsDao.b(songPlayStatsEntityCopy$default, gr6Var);
        return objB == vz0Var ? vz0Var : objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object b(String str, String str2, String str3, dy0 dy0Var) {
        hr6 hr6Var;
        String strO;
        String str4;
        String str5;
        String videoId;
        SongPlayStatsEntity songPlayStatsEntity;
        String str6;
        if (dy0Var instanceof hr6) {
            hr6Var = (hr6) dy0Var;
            int i = hr6Var.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                hr6Var.r = i - Integer.MIN_VALUE;
            } else {
                hr6Var = new hr6(this, dy0Var);
            }
        } else {
            hr6Var = new hr6(this, dy0Var);
        }
        Object obj = hr6Var.p;
        int i2 = hr6Var.r;
        SongPlayStatsDao songPlayStatsDao = this.a;
        vz0 vz0Var = vz0.i;
        if (i2 == 0) {
            mt.R(obj);
            if (wv6.f0(str) || wv6.f0(str2)) {
                return Unit.a;
            }
            strO = gl7.o(str, str2);
            hr6Var.i = str;
            hr6Var.m = str2;
            hr6Var.n = str3;
            hr6Var.o = strO;
            hr6Var.r = 1;
            Object objE = songPlayStatsDao.e(strO, hr6Var);
            if (objE != vz0Var) {
                str4 = str;
                str5 = str2;
                videoId = str3;
                obj = objE;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                mt.R(obj);
                return obj;
            }
            ed0.l("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        strO = hr6Var.o;
        videoId = hr6Var.n;
        String str7 = hr6Var.m;
        String str8 = hr6Var.i;
        mt.R(obj);
        str5 = str7;
        str4 = str8;
        String str9 = strO;
        SongPlayStatsEntity songPlayStatsEntity2 = (SongPlayStatsEntity) obj;
        if (songPlayStatsEntity2 == null) {
            songPlayStatsEntity = new SongPlayStatsEntity(str9, str4, str5, null, null, 0L, 0, 0, 0L, 504, null);
        } else {
            songPlayStatsEntity = songPlayStatsEntity2;
        }
        if (videoId != null) {
            str6 = videoId;
        } else if (songPlayStatsEntity2 != null) {
            videoId = songPlayStatsEntity2.getVideoId();
            str6 = videoId;
        } else {
            str6 = null;
        }
        SongPlayStatsEntity songPlayStatsEntityCopy$default = SongPlayStatsEntity.copy$default(songPlayStatsEntity, null, null, null, str6, null, 0L, 0, (songPlayStatsEntity2 != null ? songPlayStatsEntity2.getSkipCount() : 0) + 1, System.currentTimeMillis(), Token.INC, null);
        hr6Var.i = null;
        hr6Var.m = null;
        hr6Var.n = null;
        hr6Var.o = null;
        hr6Var.r = 2;
        Object objB = songPlayStatsDao.b(songPlayStatsEntityCopy$default, hr6Var);
        return objB == vz0Var ? vz0Var : objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, String str2, dy0 dy0Var) {
        ir6 ir6Var;
        if (dy0Var instanceof ir6) {
            ir6Var = (ir6) dy0Var;
            int i = ir6Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                ir6Var.n = i - Integer.MIN_VALUE;
            } else {
                ir6Var = new ir6(this, dy0Var);
            }
        } else {
            ir6Var = new ir6(this, dy0Var);
        }
        Object objE = ir6Var.i;
        int i2 = ir6Var.n;
        if (i2 == 0) {
            mt.R(objE);
            String strO = gl7.o(str, str2);
            ir6Var.n = 1;
            objE = this.a.e(strO, ir6Var);
            vz0 vz0Var = vz0.i;
            if (objE == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objE);
        }
        SongPlayStatsEntity songPlayStatsEntity = (SongPlayStatsEntity) objE;
        return new Integer(songPlayStatsEntity != null ? songPlayStatsEntity.getSkipCount() : 0);
    }
}
