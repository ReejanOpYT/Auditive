package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.Messenger;
import android.os.Process;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class m24 {
    public final Context a;
    public final MediaBrowser b;
    public final Bundle c;
    public final k24 d = new k24(this);
    public final nr e = new nr(0);
    public m71 f;
    public Messenger g;
    public MediaSessionCompat$Token h;

    public m24(Context context, ComponentName componentName, vn vnVar) {
        this.a = context;
        Bundle bundle = new Bundle();
        this.c = bundle;
        bundle.putInt("extra_client_version", 1);
        bundle.putInt("extra_calling_pid", Process.myPid());
        vnVar.c = this;
        this.b = new MediaBrowser(context, componentName, (l24) vnVar.b, bundle);
    }
}
