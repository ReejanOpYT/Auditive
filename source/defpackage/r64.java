package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class r64 implements IBinder.DeathRecipient {
    public final h44 a = new h44(this);
    public a71 b;
    public i44 c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ un e;

    public r64(un unVar, byte b) {
        this.d = b;
        this.e = unVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        un unVar = this.e;
        switch (b) {
            case 0:
                u64 u64Var = (u64) unVar;
                u64Var.g0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                u64Var.s();
                u64Var.r(false);
                break;
            default:
                p74 p74Var = (p74) unVar;
                p74Var.W = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                p74Var.i();
                p74Var.m();
                break;
        }
    }

    public void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                u64 u64Var = (u64) this.e;
                u64Var.f0 = playbackStateCompat;
                u64Var.r(false);
                break;
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        e(8, null, null);
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }

    public final void d() {
        byte b = this.d;
        un unVar = this.e;
        switch (b) {
            case 0:
                u64 u64Var = (u64) unVar;
                m71 m71Var = u64Var.d0;
                if (m71Var != null) {
                    m71Var.h0(u64Var.e0);
                    u64Var.d0 = null;
                }
                break;
            default:
                p74 p74Var = (p74) unVar;
                m71 m71Var2 = p74Var.U;
                if (m71Var2 != null) {
                    m71Var2.h0(p74Var.V);
                    p74Var.U = null;
                }
                break;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        a71 a71Var = this.b;
        if (a71Var != null) {
            Message messageObtainMessage = a71Var.obtainMessage(i, obj);
            messageObtainMessage.setData(bundle);
            messageObtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler != null) {
            a71 a71Var = new a71(this, handler.getLooper());
            this.b = a71Var;
            a71Var.b = true;
        } else {
            a71 a71Var2 = this.b;
            if (a71Var2 != null) {
                a71Var2.b = false;
                a71Var2.removeCallbacksAndMessages(null);
                this.b = null;
            }
        }
    }
}
