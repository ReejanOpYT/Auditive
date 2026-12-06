package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.SystemClock;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.a;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.auditive.app.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class p74 extends un {
    public static final /* synthetic */ int e0 = 0;
    public boolean A;
    public long B;
    public final yv C;
    public RecyclerView D;
    public n74 E;
    public o74 F;
    public HashMap G;
    public c84 H;
    public HashMap I;
    public boolean J;
    public boolean K;
    public boolean L;
    public ImageButton M;
    public Button N;
    public ImageView O;
    public View P;
    public ImageView Q;
    public TextView R;
    public TextView S;
    public String T;
    public m71 U;
    public final r64 V;
    public MediaDescriptionCompat W;
    public g74 X;
    public Bitmap Y;
    public Uri Z;
    public boolean a0;
    public Bitmap b0;
    public int c0;
    public final boolean d0;
    public final e84 q;
    public final d64 r;
    public w74 s;
    public c84 t;
    public final ArrayList u;
    public final ArrayList v;
    public final ArrayList w;
    public final ArrayList x;
    public final Context y;
    public boolean z;

    static {
        Log.isLoggable("MediaRouteCtrlDialog", 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public p74(Context context) {
        ContextThemeWrapper contextThemeWrapperG = ac1.g(context, false);
        int iA = ac1.A(contextThemeWrapperG, R.attr.mediaRouteTheme);
        super(contextThemeWrapperG, iA == 0 ? ac1.x(contextThemeWrapperG) : iA);
        this.s = w74.c;
        this.u = new ArrayList();
        this.v = new ArrayList();
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.C = new yv(this, (byte) 7);
        Context context2 = getContext();
        this.y = context2;
        this.q = e84.d(context2);
        this.d0 = e84.g();
        this.r = new d64(this, (byte) 4);
        this.t = e84.f();
        this.V = new r64(this, (byte) 1);
        j(e84.e());
    }

    public final void f(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            c84 c84Var = (c84) list.get(size);
            if (c84Var.d() || !c84Var.g || !c84Var.h(this.s) || this.t == c84Var) {
                list.remove(size);
            }
        }
    }

    public final void i() {
        MediaDescriptionCompat mediaDescriptionCompat = this.W;
        Bitmap bitmap = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.p;
        Uri uri = mediaDescriptionCompat != null ? mediaDescriptionCompat.q : null;
        g74 g74Var = this.X;
        Bitmap bitmap2 = g74Var == null ? this.Y : g74Var.a;
        Uri uri2 = g74Var == null ? this.Z : g74Var.b;
        if (bitmap2 != bitmap || (bitmap2 == null && !Objects.equals(uri2, uri))) {
            g74 g74Var2 = this.X;
            if (g74Var2 != null) {
                g74Var2.cancel(true);
            }
            g74 g74Var3 = new g74(this);
            this.X = g74Var3;
            g74Var3.execute(new Void[0]);
        }
    }

    public final void j(MediaSessionCompat$Token mediaSessionCompat$Token) {
        MediaMetadataCompat mediaMetadataCompatCreateFromParcel;
        m71 m71Var = this.U;
        r64 r64Var = this.V;
        if (m71Var != null) {
            m71Var.h0(r64Var);
            this.U = null;
        }
        if (mediaSessionCompat$Token != null && this.A) {
            m71 m71Var2 = new m71(this.y, mediaSessionCompat$Token);
            this.U = m71Var2;
            m71Var2.g0(r64Var);
            MediaMetadata metadata = ((a) this.U.m).a.getMetadata();
            if (metadata != null) {
                nr nrVar = MediaMetadataCompat.o;
                Parcel parcelObtain = Parcel.obtain();
                metadata.writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                mediaMetadataCompatCreateFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(parcelObtain);
                parcelObtain.recycle();
                mediaMetadataCompatCreateFromParcel.m = metadata;
            } else {
                mediaMetadataCompatCreateFromParcel = null;
            }
            this.W = mediaMetadataCompatCreateFromParcel != null ? mediaMetadataCompatCreateFromParcel.a() : null;
            i();
            m();
        }
    }

    public final void k(w74 w74Var) {
        if (w74Var == null) {
            ed0.j("selector must not be null");
            return;
        }
        if (this.s.equals(w74Var)) {
            return;
        }
        this.s = w74Var;
        if (this.A) {
            e84 e84Var = this.q;
            d64 d64Var = this.r;
            e84Var.h(d64Var);
            e84Var.a(w74Var, d64Var, 1);
            n();
        }
    }

    public final void l() {
        Context context = this.y;
        getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : ob1.r(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        this.Y = null;
        this.Z = null;
        i();
        m();
        o();
    }

    public final void m() {
        Bitmap bitmap;
        if ((this.H != null || this.J) ? true : !this.z) {
            this.L = true;
            return;
        }
        this.L = false;
        if (!this.t.g() || this.t.d()) {
            dismiss();
        }
        if (!this.a0 || (((bitmap = this.b0) != null && bitmap.isRecycled()) || this.b0 == null)) {
            Bitmap bitmap2 = this.b0;
            if (bitmap2 != null && bitmap2.isRecycled()) {
                Log.w("MediaRouteCtrlDialog", "Can't set artwork image with recycled bitmap: " + this.b0);
            }
            this.Q.setVisibility(8);
            this.P.setVisibility(8);
            this.O.setImageBitmap(null);
        } else {
            this.Q.setVisibility(0);
            this.Q.setImageBitmap(this.b0);
            this.Q.setBackgroundColor(this.c0);
            this.P.setVisibility(0);
            Bitmap bitmap3 = this.b0;
            RenderScript renderScriptCreate = RenderScript.create(this.y);
            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap3);
            Allocation allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
            ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            scriptIntrinsicBlurCreate.setRadius(10.0f);
            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
            Bitmap bitmapCopy = bitmap3.copy(bitmap3.getConfig(), true);
            allocationCreateTyped.copyTo(bitmapCopy);
            allocationCreateFromBitmap.destroy();
            allocationCreateTyped.destroy();
            scriptIntrinsicBlurCreate.destroy();
            renderScriptCreate.destroy();
            this.O.setImageBitmap(bitmapCopy);
        }
        this.a0 = false;
        this.b0 = null;
        this.c0 = 0;
        MediaDescriptionCompat mediaDescriptionCompat = this.W;
        CharSequence charSequence = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.m;
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        MediaDescriptionCompat mediaDescriptionCompat2 = this.W;
        CharSequence charSequence2 = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.n : null;
        boolean zIsEmpty2 = TextUtils.isEmpty(charSequence2);
        TextView textView = this.R;
        if (zIsEmpty) {
            textView.setText(this.T);
        } else {
            textView.setText(charSequence);
        }
        TextView textView2 = this.S;
        if (zIsEmpty2) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(charSequence2);
            this.S.setVisibility(0);
        }
    }

    public final void n() {
        ArrayList arrayList = this.u;
        arrayList.clear();
        ArrayList arrayList2 = this.v;
        arrayList2.clear();
        ArrayList arrayList3 = this.w;
        arrayList3.clear();
        arrayList.addAll(Collections.unmodifiableList(this.t.v));
        z74 z74VarA = this.t.a();
        if (z74VarA != null) {
            b84 b84Var = this.t.a;
            e84.b();
            for (c84 c84Var : Collections.unmodifiableList(b84Var.b)) {
                if (z74VarA.o(c84Var)) {
                    arrayList2.add(c84Var);
                }
                r74 r74Var = (r74) z74VarA.x.get(c84Var.c);
                if (r74Var != null && r74Var.e) {
                    arrayList3.add(c84Var);
                }
            }
        }
        f(arrayList2);
        f(arrayList3);
        sa2 sa2Var = sa2.q;
        Collections.sort(arrayList, sa2Var);
        Collections.sort(arrayList2, sa2Var);
        Collections.sort(arrayList3, sa2Var);
        this.E.i();
    }

    public final void o() {
        if (this.A) {
            if (SystemClock.uptimeMillis() - this.B < 300) {
                yv yvVar = this.C;
                yvVar.removeMessages(1);
                yvVar.sendEmptyMessageAtTime(1, this.B + 300);
                return;
            }
            if ((this.H != null || this.J) ? true : !this.z) {
                this.K = true;
                return;
            }
            this.K = false;
            if (!this.t.g() || this.t.d()) {
                dismiss();
            }
            this.B = SystemClock.uptimeMillis();
            this.E.h();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A = true;
        this.q.a(this.s, this.r, 1);
        n();
        j(e84.e());
    }

    @Override // defpackage.un, defpackage.uq0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mr_cast_dialog);
        View decorView = getWindow().getDecorView();
        Context context = this.y;
        decorView.setBackgroundColor(context.getColor(ac1.F(context) ? R.color.mr_dynamic_dialog_background_light : R.color.mr_dynamic_dialog_background_dark));
        ImageButton imageButton = (ImageButton) findViewById(R.id.mr_cast_close_button);
        this.M = imageButton;
        imageButton.setColorFilter(-1);
        this.M.setOnClickListener(new f74(this, (byte) 0));
        Button button = (Button) findViewById(R.id.mr_cast_stop_button);
        this.N = button;
        button.setTextColor(-1);
        this.N.setOnClickListener(new f74(this, (byte) 1));
        this.E = new n74(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.mr_cast_list);
        this.D = recyclerView;
        recyclerView.setAdapter(this.E);
        this.D.setLayoutManager(new LinearLayoutManager());
        this.F = new o74(this);
        this.G = new HashMap();
        this.I = new HashMap();
        this.O = (ImageView) findViewById(R.id.mr_cast_meta_background);
        this.P = findViewById(R.id.mr_cast_meta_black_scrim);
        this.Q = (ImageView) findViewById(R.id.mr_cast_meta_art);
        TextView textView = (TextView) findViewById(R.id.mr_cast_meta_title);
        this.R = textView;
        textView.setTextColor(-1);
        TextView textView2 = (TextView) findViewById(R.id.mr_cast_meta_subtitle);
        this.S = textView2;
        textView2.setTextColor(-1);
        this.T = context.getResources().getString(R.string.mr_cast_dialog_title_view_placeholder);
        this.z = true;
        l();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A = false;
        this.q.h(this.r);
        this.C.removeCallbacksAndMessages(null);
        j(null);
    }

    public final void p() {
        if (this.K) {
            o();
        }
        if (this.L) {
            m();
        }
    }
}
