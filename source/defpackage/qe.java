package defpackage;

import android.content.ClipData;
import android.util.SizeF;
import android.view.ContentInfo;
import android.widget.RemoteViews;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class qe {
    public static /* synthetic */ ContentInfo.Builder a(ClipData clipData, int i) {
        return new ContentInfo.Builder(clipData, i);
    }

    public static /* synthetic */ RemoteViews b(Map map) {
        return new RemoteViews((Map<SizeF, RemoteViews>) map);
    }
}
