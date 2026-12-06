package defpackage;

import android.content.Intent;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class x18 extends d28 {
    public final /* synthetic */ Intent i;
    public final /* synthetic */ GoogleApiActivity m;

    public x18(Intent intent, GoogleApiActivity googleApiActivity) {
        this.i = intent;
        this.m = googleApiActivity;
    }

    @Override // defpackage.d28
    public final void a() {
        Intent intent = this.i;
        if (intent != null) {
            this.m.startActivityForResult(intent, 2);
        }
    }
}
