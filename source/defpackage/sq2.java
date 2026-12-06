package defpackage;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.util.Log;
import com.auditive.app.playback.MusicPlaybackService;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sq2 extends Service implements bk2 {
    public static final boolean u = Log.isLoggable("MBServiceCompat", 3);
    public v24 i;
    public final c81 m = new c81(this, 27);
    public final ArrayList n;
    public final nr o;
    public final yv p;
    public MediaSessionCompat$Token q;
    public volatile xa6 r;
    public final Object s;
    public boolean t;

    public sq2() {
        new r24(this, "android.media.session.MediaController", -1, -1, null);
        this.n = new ArrayList();
        this.o = new nr(0);
        yv yvVar = new yv();
        yvVar.b = this;
        this.p = yvVar;
        this.s = new Object();
        this.t = false;
    }

    public static List b(List list, Bundle bundle) {
        if (list == null) {
            return null;
        }
        int i = bundle.getInt("android.media.browse.extra.PAGE", -1);
        int i2 = bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
        if (i == -1 && i2 == -1) {
            return list;
        }
        int i3 = i2 * i;
        int size = i3 + i2;
        if (i < 0 || i2 < 1 || i3 >= list.size()) {
            return Collections.EMPTY_LIST;
        }
        if (size > list.size()) {
            size = list.size();
        }
        return list.subList(i3, size);
    }

    @Override // defpackage.bk2
    public final Object a() {
        if (this.r == null) {
            synchronized (this.s) {
                try {
                    if (this.r == null) {
                        this.r = new xa6(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.r.a();
    }

    public final void c(String str) {
        v24 v24Var = this.i;
        v24Var.getClass();
        ((u24) v24Var.b).notifyChildrenChanged(str);
        ((sq2) v24Var.d).p.post(new v4(v24Var, str, (byte) 8));
    }

    public final void d() {
        super.onCreate();
        v24 v24Var = new v24(this);
        this.i = v24Var;
        u24 u24Var = new u24(v24Var, this);
        v24Var.b = u24Var;
        u24Var.onCreate();
    }

    @Override // android.app.Service
    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public abstract q24 e(int i, String str);

    public abstract void f(String str, w24 w24Var);

    public final void g(String str, r24 r24Var, Bundle bundle) {
        o24 o24Var = new o24(this, str, r24Var, str, bundle);
        if (bundle == null) {
            f(str, o24Var);
        } else {
            o24Var.d = (byte) 1;
            f(str, o24Var);
        }
        if (o24Var.b()) {
            return;
        }
        ed0.l(oj5.p(new StringBuilder("onLoadChildren must call detach() or sendResult() before returning for package="), r24Var.a, " id=", str));
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return ((u24) this.i.b).onBind(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        if (!this.t) {
            this.t = true;
            MusicPlaybackService musicPlaybackService = (MusicPlaybackService) this;
            x21 x21Var = ((v21) ((ai4) a())).a;
            musicPlaybackService.v = (zk4) x21Var.i0.get();
            musicPlaybackService.w = (t36) x21Var.W0.get();
            musicPlaybackService.x = (y36) x21Var.d1.get();
            musicPlaybackService.y = (n87) x21Var.x.get();
            musicPlaybackService.z = (lu) x21Var.v.get();
            musicPlaybackService.A = (zc) x21Var.e1.get();
            musicPlaybackService.B = (pq3) x21Var.f1.get();
        }
        d();
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.p.b = null;
    }
}
