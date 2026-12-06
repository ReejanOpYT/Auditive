package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.mediarouter.app.MediaRouteVolumeSlider;
import androidx.mediarouter.app.OverlayListView;
import com.auditive.app.R;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class t64 extends ArrayAdapter {
    public final float i;
    public final /* synthetic */ u64 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t64(u64 u64Var, Context context, ArrayList arrayList) {
        super(context, 0, arrayList);
        this.m = u64Var;
        this.i = ac1.o(context);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00b7  */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        u64 u64Var = this.m;
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mr_controller_volume_item, viewGroup, false);
        } else {
            u64.p((LinearLayout) view.findViewById(R.id.volume_item_container), u64Var.Z);
            View viewFindViewById = view.findViewById(R.id.mr_volume_item_icon);
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            int i2 = u64Var.Y;
            layoutParams.width = i2;
            layoutParams.height = i2;
            viewFindViewById.setLayoutParams(layoutParams);
        }
        c84 c84Var = (c84) getItem(i);
        if (c84Var != null) {
            boolean z = c84Var.g;
            TextView textView = (TextView) view.findViewById(R.id.mr_name);
            textView.setEnabled(z);
            textView.setText(c84Var.d);
            MediaRouteVolumeSlider mediaRouteVolumeSlider = (MediaRouteVolumeSlider) view.findViewById(R.id.mr_volume_slider);
            Context context = viewGroup.getContext();
            OverlayListView overlayListView = u64Var.P;
            int iM = ac1.m(context);
            if (Color.alpha(iM) != 255) {
                iM = qo0.g(iM, ((Integer) overlayListView.getTag()).intValue());
            }
            mediaRouteVolumeSlider.a(iM, iM);
            mediaRouteVolumeSlider.setTag(c84Var);
            u64Var.c0.put(c84Var, mediaRouteVolumeSlider);
            mediaRouteVolumeSlider.b(!z);
            mediaRouteVolumeSlider.setEnabled(z);
            if (z) {
                if (u64Var.J) {
                    if (((!c84Var.e() || e84.g()) ? c84Var.o : 0) == 1) {
                        mediaRouteVolumeSlider.setMax(c84Var.q);
                        mediaRouteVolumeSlider.setProgress(c84Var.p);
                        mediaRouteVolumeSlider.setOnSeekBarChangeListener(u64Var.W);
                    } else {
                        mediaRouteVolumeSlider.setMax(100);
                        mediaRouteVolumeSlider.setProgress(100);
                        mediaRouteVolumeSlider.setEnabled(false);
                    }
                } else {
                    mediaRouteVolumeSlider.setMax(100);
                    mediaRouteVolumeSlider.setProgress(100);
                    mediaRouteVolumeSlider.setEnabled(false);
                }
            }
            ((ImageView) view.findViewById(R.id.mr_volume_item_icon)).setAlpha(z ? 255 : (int) (this.i * 255.0f));
            ((LinearLayout) view.findViewById(R.id.volume_item_container)).setVisibility(u64Var.U.contains(c84Var) ? 4 : 0);
            HashSet hashSet = u64Var.S;
            if (hashSet != null && hashSet.contains(c84Var)) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                alphaAnimation.setDuration(0L);
                alphaAnimation.setFillEnabled(true);
                alphaAnimation.setFillAfter(true);
                view.clearAnimation();
                view.startAnimation(alphaAnimation);
            }
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i) {
        return false;
    }
}
