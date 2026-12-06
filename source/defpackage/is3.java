package defpackage;

import com.auditive.app.data.local.db.RecommendationExclusionDao;
import com.auditive.app.data.local.db.SongPlayStatsDao;
import com.auditive.app.data.local.db.SongPlayStatsEntity;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class is3 {
    public final SongPlayStatsDao a;
    public final RecommendationExclusionDao b;
    public final wf5 c;
    public final o63 d;
    public final fu5 e;

    static {
        Set set = o63.s;
    }

    public is3(SongPlayStatsDao songPlayStatsDao, RecommendationExclusionDao recommendationExclusionDao, wf5 wf5Var, o63 o63Var, fu5 fu5Var) {
        songPlayStatsDao.getClass();
        recommendationExclusionDao.getClass();
        wf5Var.getClass();
        o63Var.getClass();
        fu5Var.getClass();
        this.a = songPlayStatsDao;
        this.b = recommendationExclusionDao;
        this.c = wf5Var;
        this.d = o63Var;
        this.e = fu5Var;
    }

    public static boolean a(String str) {
        List listE = o90.E("mashup", "mash up", "mash-up", "jukebox", "mega mix", "megamix", "non stop", "nonstop", "audio jukebox", "full album", "full songs", "compilation", "slowed + reverb", "slowed reverb", "slowed & reverb", "bass boosted", "8d audio", "karaoke", "ringtone", "instrumental", "1 hour", "10 hour", "clean version", "sped up");
        if (!listE.isEmpty()) {
            Iterator it = listE.iterator();
            while (it.hasNext()) {
                if (wv6.P(str, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static float c(SongPlayStatsEntity songPlayStatsEntity, Set set, Set set2, String str) {
        boolean zContains = set.contains(songPlayStatsEntity.getTrackKey());
        boolean zContains2 = set2.contains(songPlayStatsEntity.getTrackKey());
        float totalPlayTimeMs = (songPlayStatsEntity.getTotalPlayTimeMs() * 2.0f) - (songPlayStatsEntity.getSkipCount() * 3.0f);
        if (zContains) {
            totalPlayTimeMs += 5.0f;
        }
        if (zContains2) {
            totalPlayTimeMs += 1.5f;
        }
        float f = 1.3f;
        if (!ua3.m(str, "morning") ? !ua3.m(str, "night") || !zContains : !zContains2) {
            f = 1.0f;
        }
        float f2 = totalPlayTimeMs * f;
        if (f2 < 0.0f) {
            return 0.0f;
        }
        return f2;
    }

    public static nk2 d(kw7 kw7Var) {
        return new nk2(kw7Var.b, kw7Var.c, kw7Var.e, gn4.p("https://music.youtube.com/watch?v=", kw7Var.a), kw7Var.d, Token.ASSIGN_MOD);
    }

    /* JADX WARN: Code duplicated, block: B:138:0x0358  */
    /* JADX WARN: Code duplicated, block: B:140:0x0364  */
    /* JADX WARN: Code duplicated, block: B:147:0x0392  */
    /* JADX WARN: Code duplicated, block: B:149:0x0395  */
    /* JADX WARN: Code duplicated, block: B:152:0x039f  */
    /* JADX WARN: Code duplicated, block: B:155:0x03a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:156:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:115:0x02ee -> B:123:0x0321). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:117:0x0315 -> B:119:0x0319). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:141:0x0385 -> B:143:0x0389). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:147:0x0392 -> B:148:0x0393). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:164:0x03fd -> B:263:0x0401). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:217:0x056c -> B:259:0x056f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:225:0x0576 -> B:226:0x057c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(int r25, defpackage.dy0 r26) {
        /*
            Method dump skipped, instruction units count: 1688
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.is3.b(int, dy0):java.lang.Object");
    }
}
