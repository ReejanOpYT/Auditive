package defpackage;

import android.content.Context;
import android.widget.Toast;
import com.auditive.app.R;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ec7 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ Context m;
    public final /* synthetic */ qf2 n;

    public /* synthetic */ ec7(Context context, qf2 qf2Var, byte b) {
        this.i = b;
        this.m = context;
        this.n = qf2Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        qf2 qf2Var = this.n;
        Context context = this.m;
        switch (b) {
            case 0:
                Toast.makeText(context, context.getString(R.string.menu_already_downloaded), 0).show();
                qf2Var.b();
                break;
            case 1:
                Toast.makeText(context, context.getString(R.string.menu_download_progress), 0).show();
                qf2Var.b();
                break;
            case 2:
                Toast.makeText(context, "Track is already downloaded", 0).show();
                qf2Var.b();
                break;
            default:
                Toast.makeText(context, "Download is in progress", 0).show();
                qf2Var.b();
                break;
        }
        return unit;
    }
}
