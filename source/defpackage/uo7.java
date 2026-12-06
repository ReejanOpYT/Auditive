package defpackage;

import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uo7 {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static cx0 b(View view, cx0 cx0Var) {
        ContentInfo contentInfoE = cx0Var.a.e();
        Objects.requireNonNull(contentInfoE);
        ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoE);
        if (contentInfoPerformReceiveContent == null) {
            return null;
        }
        return contentInfoPerformReceiveContent == contentInfoE ? cx0Var : new cx0(new yw0(contentInfoPerformReceiveContent));
    }
}
