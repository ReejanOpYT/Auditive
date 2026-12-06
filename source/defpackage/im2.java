package defpackage;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import androidx.glance.appwidget.GlanceRemoteViewsService;
import androidx.glance.appwidget.UnmanagedSessionReceiver;
import com.auditive.app.R;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class im2 implements RemoteViewsService.RemoteViewsFactory {
    public final GlanceRemoteViewsService a;
    public final int b;
    public final int c;
    public final String d;

    public im2(GlanceRemoteViewsService glanceRemoteViewsService, int i, int i2, String str) {
        this.a = glanceRemoteViewsService;
        this.b = i;
        this.c = i2;
        this.d = str;
    }

    public final qu5 a() {
        qu5 qu5Var;
        ud3 ud3Var = GlanceRemoteViewsService.i;
        int i = this.b;
        int i2 = this.c;
        String str = this.d;
        ud3 ud3Var2 = GlanceRemoteViewsService.i;
        synchronized (ud3Var2) {
            qu5Var = (qu5) ud3Var2.a.get(ud3.c(i, i2, str));
            if (qu5Var == null) {
                qu5Var = qu5.d;
            }
        }
        return qu5Var;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0088 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(dy0 dy0Var) {
        hm2 hm2Var;
        ComponentName componentName;
        String className;
        Object objD0;
        vz0 vz0Var;
        if (dy0Var instanceof hm2) {
            hm2Var = (hm2) dy0Var;
            int i = hm2Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                hm2Var.n = i - Integer.MIN_VALUE;
            } else {
                hm2Var = new hm2(this, dy0Var);
            }
        } else {
            hm2Var = new hm2(this, dy0Var);
        }
        Object obj = hm2Var.i;
        int i2 = hm2Var.n;
        Unit unit = Unit.a;
        fc3 fc3Var = null;
        if (i2 != 0) {
            if (i2 == 1) {
                mt.R(obj);
                fc3 fc3Var2 = (fc3) obj;
                if (fc3Var2 == null) {
                    this = null;
                } else {
                    fc3Var = fc3Var2;
                }
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        mt.R(obj);
                        return unit;
                    }
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mt.R(obj);
                fc3Var = (fc3) obj;
            }
            if (fc3Var != null) {
                hm2Var.n = 3;
                objD0 = fc3Var.d0(hm2Var);
                vz0Var = vz0.i;
                if (objD0 == vz0Var) {
                    return vz0Var;
                }
            }
            return unit;
        }
        mt.R(obj);
        AppWidgetProviderInfo appWidgetInfo = AppWidgetManager.getInstance(this.a).getAppWidgetInfo(this.b);
        if (appWidgetInfo != null && (componentName = appWidgetInfo.provider) != null && (className = componentName.getClassName()) != null) {
            Class.forName(className).getDeclaredConstructor(null).newInstance(null).getClass();
            cr4.a();
            return null;
        }
        r27 r27Var = UnmanagedSessionReceiver.a;
        r27.d(this.b);
        if (fc3Var != null) {
            hm2Var.n = 3;
            objD0 = fc3Var.d0(hm2Var);
            vz0Var = vz0.i;
            if (objD0 == vz0Var) {
                return vz0Var;
            }
        }
        return unit;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final int getCount() {
        return a().a.length;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final long getItemId(int i) {
        try {
            return a().a[i];
        } catch (ArrayIndexOutOfBoundsException unused) {
            return -1L;
        }
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final RemoteViews getLoadingView() {
        return null;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final RemoteViews getViewAt(int i) {
        try {
            return a().b[i];
        } catch (ArrayIndexOutOfBoundsException unused) {
            return new RemoteViews(this.a.getPackageName(), R.layout.glance_invalid_list_item);
        }
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final int getViewTypeCount() {
        return a().c;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final boolean hasStableIds() {
        a().getClass();
        return false;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final void onCreate() {
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final void onDataSetChanged() throws Throwable {
        u14.F(mt1.i, new tq6((Object) this, (cy0) null, (byte) 16));
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final void onDestroy() {
        ud3 ud3Var = GlanceRemoteViewsService.i;
        int i = this.b;
        int i2 = this.c;
        String str = this.d;
        ud3 ud3Var2 = GlanceRemoteViewsService.i;
        synchronized (ud3Var2) {
            ud3Var2.a.remove(ud3.c(i, i2, str));
        }
    }
}
