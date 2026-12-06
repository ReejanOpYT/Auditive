package defpackage;

import android.app.WallpaperColors;
import android.app.WallpaperManager;
import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.auditive.app.data.model.ArtistRef;
import com.auditive.app.data.model.RecentTrack;
import java.util.Arrays;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class n87 {
    public final Context a;
    public final f87 b;
    public final ve6 c;
    public final qu4 d;
    public final lu e;
    public final us2 f;
    public final uz0 g;
    public final iu6 h;
    public final iu6 i;
    public final iu6 j;
    public final er1 k;
    public final rp5 l;

    public n87(Context context, f87 f87Var, ve6 ve6Var, qu4 qu4Var, lu luVar, us2 us2Var, uz0 uz0Var) {
        f87Var.getClass();
        ve6Var.getClass();
        qu4Var.getClass();
        luVar.getClass();
        us2Var.getClass();
        uz0Var.getClass();
        this.a = context;
        this.b = f87Var;
        this.c = ve6Var;
        this.d = qu4Var;
        this.e = luVar;
        this.f = us2Var;
        this.g = uz0Var;
        cy0 cy0Var = null;
        this.h = ua3.f(null);
        this.i = ua3.f(null);
        this.j = ua3.f(null);
        byte b = 5;
        this.k = new er1(uz0Var, "theme", new z37(this, b), new lb(this, cy0Var, b));
        byte b2 = 3;
        ua3.Y(uz0Var, null, null, new j87(this, cy0Var, (byte) 0), 3);
        ua3.Y(uz0Var, null, null, new j87(this, cy0Var, (byte) 1), 3);
        try {
            WallpaperManager.getInstance(context).addOnColorsChangedListener(new WallpaperManager.OnColorsChangedListener() { // from class: h87
                @Override // android.app.WallpaperManager.OnColorsChangedListener
                public final void onColorsChanged(WallpaperColors wallpaperColors, int i) {
                    if ((i & 1) != 0) {
                        n87 n87Var = this.a;
                        n87Var.h.setValue(n87Var.a());
                    }
                }
            }, new Handler(Looper.getMainLooper()));
        } catch (Exception e) {
            Log.w("ThemeRepository", "Wallpaper listener unavailable", e);
        } catch (LinkageError e2) {
            Log.w("ThemeRepository", "Wallpaper listener unsupported on this ROM", e2);
        }
        this.l = vf1.M(new f82(new r72[]{this.b.b, this.h, this.j, this.c.c}, new m87(this, null), b2), this.g, yk6.a, new o87(y81.w("#E03030", false), y81.y("#E03030"), u77.SYSTEM, y81.w("#E03030", false), false, e3.MANUAL, "#E03030", true, true, false, false));
    }

    public final String a() {
        Color primaryColor;
        try {
            WallpaperColors wallpaperColors = WallpaperManager.getInstance(this.a).getWallpaperColors(1);
            if (wallpaperColors != null && (primaryColor = wallpaperColors.getPrimaryColor()) != null) {
                return String.format("#%02X%02X%02X", Arrays.copyOf(new Object[]{Integer.valueOf((int) (primaryColor.red() * 255.0f)), Integer.valueOf((int) (primaryColor.green() * 255.0f)), Integer.valueOf((int) (primaryColor.blue() * 255.0f))}, 3));
            }
        } catch (Exception | LinkageError unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object b(dy0 dy0Var) {
        k87 k87Var;
        Object objE;
        ArtistRef artist;
        if (dy0Var instanceof k87) {
            k87Var = (k87) dy0Var;
            int i = k87Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                k87Var.n = i - Integer.MIN_VALUE;
            } else {
                k87Var = new k87(this, dy0Var);
            }
        } else {
            k87Var = new k87(this, dy0Var);
        }
        k87 k87Var2 = k87Var;
        Object obj = k87Var2.i;
        int i2 = k87Var2.n;
        String displayName = null;
        try {
            if (i2 == 0) {
                mt.R(obj);
                us2 us2Var = this.f;
                k87Var2.n = 1;
                objE = us2.e(us2Var, 1, 1, null, k87Var2, 12);
                vz0 vz0Var = vz0.i;
                if (objE == vz0Var) {
                    return vz0Var;
                }
            } else {
                if (i2 != 1) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mt.R(obj);
                objE = ((ex5) obj).i;
            }
            if (objE instanceof dx5) {
                objE = null;
            }
            uq5 uq5Var = (uq5) objE;
            RecentTrack recentTrack = uq5Var != null ? uq5Var.a : null;
            String name = recentTrack != null ? recentTrack.getName() : null;
            if (recentTrack != null && (artist = recentTrack.getArtist()) != null) {
                displayName = artist.getDisplayName();
            }
            d(name, displayName);
        } catch (Exception unused) {
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(boolean z, dy0 dy0Var) {
        l87 l87Var;
        if (dy0Var instanceof l87) {
            l87Var = (l87) dy0Var;
            int i = l87Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                l87Var.o = i - Integer.MIN_VALUE;
            } else {
                l87Var = new l87(this, dy0Var);
            }
        } else {
            l87Var = new l87(this, dy0Var);
        }
        Object obj = l87Var.m;
        int i2 = l87Var.o;
        Object obj2 = vz0.i;
        if (i2 == 0) {
            mt.R(obj);
            l87Var.i = z;
            l87Var.o = 1;
            if (this.c.w(z, l87Var) != obj2) {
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
        z = l87Var.i;
        mt.R(obj);
        if (!z) {
            return Unit.a;
        }
        l87Var.i = z;
        l87Var.o = 2;
        Object objB = b(l87Var);
        return objB == obj2 ? obj2 : objB;
    }

    public final void d(String str, String str2) {
        er1 er1Var = this.k;
        iu6 iu6Var = this.i;
        if (str == null || wv6.f0(str) || str2 == null || wv6.f0(str2)) {
            iu6Var.setValue(null);
            er1Var.b();
            return;
        }
        String strB = wt.b(str, str2);
        if (strB.equals(iu6Var.getValue())) {
            return;
        }
        iu6Var.getClass();
        iu6Var.j(null, strB);
        er1Var.k(str, str2);
    }
}
