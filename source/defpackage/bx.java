package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bx extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final /* synthetic */ cx c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx(cx cxVar, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = cxVar;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        cx cxVar = this.c;
        cxVar.b(yw.a((Context) cxVar.b));
    }
}
