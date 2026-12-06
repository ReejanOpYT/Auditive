package defpackage;

import com.auditive.app.data.model.TopTrackEntry;
import com.auditive.app.data.model.TrackInfoAlbum;
import com.auditive.app.data.model.TrackInfoDetail;
import com.auditive.app.data.model.UserInfoUser;
import com.auditive.app.data.ytmusic.YtPlaylistMapping;
import com.auditive.app.playback.resolve.StreamCache;
import com.metrolist.innertubex.models.Thumbnails;
import com.metrolist.innertubex.models.YouTubeClient;
import com.metrolist.innertubex.models.body.SubscribeBody;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Unit;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yu6 implements qf2 {
    public final /* synthetic */ byte i;

    public /* synthetic */ yu6(byte b) {
        this.i = b;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        switch (b) {
            case 0:
                return StreamCache._childSerializers$_anonymous_();
            case 1:
                return SubscribeBody._childSerializers$_anonymous_();
            case 2:
                return new hm1(0.0f);
            case 3:
            case 4:
                return null;
            case 5:
                return di7.a;
            case 6:
                return new c83(0L);
            case 7:
                return new c83(0L);
            case 8:
                return ha1.a;
            case 9:
                return Boolean.TRUE;
            case 10:
                return Thumbnails._childSerializers$_anonymous_();
            case 11:
                String country = Locale.getDefault().getCountry();
                String str = country.length() == 2 ? country : null;
                if (str == null) {
                    return "US";
                }
                Locale locale = Locale.ROOT;
                locale.getClass();
                String upperCase = str.toUpperCase(locale);
                upperCase.getClass();
                return upperCase;
            case 12:
                return TopTrackEntry._childSerializers$_anonymous_();
            case 13:
                return unit;
            case 14:
                return jm6.k(VideoStream.RESOLUTION_UNKNOWN);
            case 15:
                return TrackInfoAlbum._childSerializers$_anonymous_();
            case 16:
                return TrackInfoDetail._childSerializers$_anonymous_();
            case 17:
                k77 k77Var = ci7.d;
                k77 k77Var2 = ci7.e;
                k77 k77Var3 = ci7.f;
                k77 k77Var4 = ci7.g;
                k77 k77Var5 = ci7.h;
                k77 k77Var6 = ci7.i;
                k77 k77Var7 = ci7.m;
                k77 k77Var8 = ci7.n;
                k77 k77Var9 = ci7.o;
                k77 k77Var10 = ci7.a;
                k77 k77Var11 = ci7.b;
                k77 k77Var12 = ci7.c;
                k77 k77Var13 = ci7.j;
                k77 k77Var14 = ci7.k;
                k77 k77Var15 = ci7.l;
                return new zh7(k77Var, k77Var2, k77Var3, k77Var4, k77Var5, k77Var6, k77Var7, k77Var8, k77Var9, k77Var10, k77Var11, k77Var12, k77Var13, k77Var14, k77Var15, k77Var, k77Var2, k77Var3, k77Var4, k77Var5, k77Var6, k77Var7, k77Var8, k77Var9, k77Var10, k77Var11, k77Var12, k77Var13, k77Var14, k77Var15);
            case 18:
                return UserInfoUser._childSerializers$_anonymous_();
            case 19:
                TimeZone timeZone = a51.a;
                return Long.valueOf(System.currentTimeMillis());
            case 20:
                return unit;
            case 21:
                return YouTubeClient._childSerializers$_anonymous_();
            default:
                return YtPlaylistMapping._childSerializers$_anonymous_();
        }
    }
}
