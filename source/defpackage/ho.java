package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ho {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        zw0 yw0Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                yw0Var = new yw0(clipData, 3);
            } else {
                ax0 ax0Var = new ax0();
                ax0Var.b = clipData;
                ax0Var.c = (byte) 3;
                yw0Var = ax0Var;
            }
            vo7.d(textView, yw0Var.build());
            return true;
        } finally {
            textView.endBatchEdit();
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        zw0 yw0Var;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            yw0Var = new yw0(clipData, 3);
        } else {
            ax0 ax0Var = new ax0();
            ax0Var.b = clipData;
            ax0Var.c = (byte) 3;
            yw0Var = ax0Var;
        }
        vo7.d(view, yw0Var.build());
        return true;
    }
}
