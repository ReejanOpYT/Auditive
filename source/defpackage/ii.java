package defpackage;

import android.R;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.textclassifier.TextClassification;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ii {
    public final ji a;
    public final gi b;
    public final gi c;
    public final View d;

    public ii(ji jiVar, gi giVar, gi giVar2, View view) {
        this.a = jiVar;
        this.b = giVar;
        this.c = giVar2;
        this.d = view;
    }

    public final boolean a(Menu menu) {
        int i;
        int i2;
        t37 t37Var = (t37) this.b.b();
        final byte b = 0;
        if (ua3.m(t37Var, null)) {
            return false;
        }
        menu.clear();
        List list = t37Var.a;
        int size = list.size();
        final byte b2 = 1;
        int i3 = 0;
        int i4 = 1;
        int i5 = 1;
        while (i3 < size) {
            s37 s37Var = (s37) list.get(i3);
            if (s37Var instanceof b47) {
                i = i4 + 1;
                Object obj = s37Var.a;
                if (ua3.m(obj, e58.N)) {
                    i2 = R.id.cut;
                } else if (ua3.m(obj, e58.O)) {
                    i2 = R.id.copy;
                } else if (ua3.m(obj, e58.P)) {
                    i2 = R.id.paste;
                } else if (ua3.m(obj, e58.Q)) {
                    i2 = R.id.selectAll;
                } else {
                    i2 = ua3.m(obj, e58.R) ? R.id.autofill : i4;
                }
                final b47 b47Var = (b47) s37Var;
                MenuItem menuItemAdd = menu.add(i5, i2, i4, b47Var.b);
                menuItemAdd.setShowAsAction(2);
                menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: hi
                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) throws PendingIntent.CanceledException {
                        byte b3 = b;
                        Object obj2 = this;
                        Object obj3 = b47Var;
                        switch (b3) {
                            case 0:
                                ((b47) obj3).d.invoke(((ii) obj2).a);
                                break;
                            default:
                                Context context = (Context) obj3;
                                TextClassification textClassification = (TextClassification) obj2;
                                String text = textClassification.getText();
                                PendingIntent activity = PendingIntent.getActivity(context, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592);
                                if (Build.VERSION.SDK_INT < 34) {
                                    activity.send();
                                } else {
                                    k3.u(activity);
                                }
                                break;
                        }
                        return true;
                    }
                });
            } else {
                if (s37Var instanceof h47) {
                    i = i4 + 1;
                    final Context context = this.d.getContext();
                    h47 h47Var = (h47) s37Var;
                    final TextClassification textClassification = h47Var.b;
                    int i6 = h47Var.c;
                    Drawable drawable = h47Var.d;
                    if (i6 < 0) {
                        MenuItem menuItemAdd2 = menu.add(R.id.textAssist, R.id.textAssist, i4, textClassification.getLabel());
                        menuItemAdd2.setShowAsAction(2);
                        menuItemAdd2.setIcon(drawable);
                        menuItemAdd2.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: hi
                            @Override // android.view.MenuItem.OnMenuItemClickListener
                            public final boolean onMenuItemClick(MenuItem menuItem) throws PendingIntent.CanceledException {
                                byte b3 = b2;
                                Object obj2 = textClassification;
                                Object obj3 = context;
                                switch (b3) {
                                    case 0:
                                        ((b47) obj3).d.invoke(((ii) obj2).a);
                                        break;
                                    default:
                                        Context context2 = (Context) obj3;
                                        TextClassification textClassification2 = (TextClassification) obj2;
                                        String text = textClassification2.getText();
                                        PendingIntent activity = PendingIntent.getActivity(context2, text != null ? text.hashCode() : 0, textClassification2.getIntent(), 201326592);
                                        if (Build.VERSION.SDK_INT < 34) {
                                            activity.send();
                                        } else {
                                            k3.u(activity);
                                        }
                                        break;
                                }
                                return true;
                            }
                        });
                    } else {
                        byte b3 = i6 == 0 ? (byte) 1 : b;
                        final RemoteAction remoteAction = textClassification.getActions().get(i6);
                        MenuItem menuItemAdd3 = menu.add(R.id.textAssist, b3 != 0 ? 16908353 : b, i4, remoteAction.getTitle());
                        menuItemAdd3.setShowAsAction(b3 == 0 ? 0 : 2);
                        if (drawable != null) {
                            menuItemAdd3.setIcon(drawable);
                        }
                        menuItemAdd3.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: m77
                            @Override // android.view.MenuItem.OnMenuItemClickListener
                            public final boolean onMenuItemClick(MenuItem menuItem) throws PendingIntent.CanceledException {
                                PendingIntent actionIntent = remoteAction.getActionIntent();
                                if (Build.VERSION.SDK_INT >= 34) {
                                    k3.u(actionIntent);
                                    return true;
                                }
                                actionIntent.send();
                                return true;
                            }
                        });
                    }
                } else if (s37Var instanceof f47) {
                    i5++;
                }
                i3++;
                b = 0;
            }
            i4 = i;
            i3++;
            b = 0;
        }
        return true;
    }
}
