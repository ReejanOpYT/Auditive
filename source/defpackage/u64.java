package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.media.MediaMetadata;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.a;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.mediarouter.app.MediaRouteExpandCollapseButton;
import androidx.mediarouter.app.MediaRouteVolumeSlider;
import androidx.mediarouter.app.OverlayListView;
import com.auditive.app.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class u64 extends w9 {
    public static final short A0;
    public ImageButton A;
    public MediaRouteExpandCollapseButton B;
    public FrameLayout C;
    public LinearLayout D;
    public FrameLayout E;
    public ImageView F;
    public TextView G;
    public TextView H;
    public TextView I;
    public final boolean J;
    public final boolean K;
    public LinearLayout L;
    public RelativeLayout M;
    public LinearLayout N;
    public View O;
    public OverlayListView P;
    public t64 Q;
    public ArrayList R;
    public HashSet S;
    public HashSet T;
    public HashSet U;
    public SeekBar V;
    public s64 W;
    public c84 X;
    public int Y;
    public int Z;
    public int a0;
    public final int b0;
    public HashMap c0;
    public m71 d0;
    public final r64 e0;
    public PlaybackStateCompat f0;
    public MediaDescriptionCompat g0;
    public q64 h0;
    public Bitmap i0;
    public Uri j0;
    public boolean k0;
    public Bitmap l0;
    public int m0;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public final e84 r;
    public boolean r0;
    public final d64 s;
    public int s0;
    public final c84 t;
    public int t0;
    public final Context u;
    public int u0;
    public boolean v;
    public Interpolator v0;
    public boolean w;
    public final Interpolator w0;
    public int x;
    public final Interpolator x0;
    public Button y;
    public final AccessibilityManager y0;
    public Button z;
    public final xd z0;

    static {
        Log.isLoggable("MediaRouteCtrlDialog", 3);
        A0 = (short) 30000;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public u64(Context context) {
        ContextThemeWrapper contextThemeWrapperG = ac1.g(context, true);
        int iA = ac1.A(contextThemeWrapperG, R.attr.mediaRouteTheme);
        super(contextThemeWrapperG, iA == 0 ? ac1.x(contextThemeWrapperG) : iA);
        this.J = true;
        this.z0 = new xd((Object) this, (byte) 12);
        Context context2 = getContext();
        this.u = context2;
        this.e0 = new r64(this, (byte) 0);
        this.r = e84.d(context2);
        this.K = e84.g();
        this.s = new d64(this, (byte) 2);
        this.t = e84.f();
        q(e84.e());
        this.b0 = context2.getResources().getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_padding_top);
        this.y0 = (AccessibilityManager) context2.getSystemService("accessibility");
        this.w0 = AnimationUtils.loadInterpolator(contextThemeWrapperG, R.interpolator.mr_linear_out_slow_in);
        this.x0 = AnimationUtils.loadInterpolator(contextThemeWrapperG, R.interpolator.mr_fast_out_slow_in);
    }

    public static void p(View view, int i) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i;
        view.setLayoutParams(layoutParams);
    }

    public final void i(View view, int i) {
        n64 n64Var = new n64(view.getLayoutParams().height, i, view, (byte) 0);
        n64Var.setDuration(this.s0);
        n64Var.setInterpolator(this.v0);
        view.startAnimation(n64Var);
    }

    public final boolean j() {
        return (this.g0 == null && this.f0 == null) ? false : true;
    }

    public final void k(boolean z) {
        OverlayListView overlayListView;
        HashSet hashSet;
        int firstVisiblePosition = this.P.getFirstVisiblePosition();
        int i = 0;
        while (true) {
            int childCount = this.P.getChildCount();
            overlayListView = this.P;
            if (i >= childCount) {
                break;
            }
            View childAt = overlayListView.getChildAt(i);
            c84 c84Var = (c84) this.Q.getItem(firstVisiblePosition + i);
            if (!z || (hashSet = this.S) == null || !hashSet.contains(c84Var)) {
                ((LinearLayout) childAt.findViewById(R.id.volume_item_container)).setVisibility(0);
                AnimationSet animationSet = new AnimationSet(true);
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 1.0f);
                alphaAnimation.setDuration(0L);
                animationSet.addAnimation(alphaAnimation);
                new TranslateAnimation(0.0f, 0.0f, 0.0f, 0.0f).setDuration(0L);
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
            }
            i++;
        }
        for (k05 k05Var : overlayListView.i) {
            k05Var.j = true;
            k05Var.k = true;
            m71 m71Var = k05Var.l;
            if (m71Var != null) {
                u64 u64Var = (u64) m71Var.n;
                u64Var.U.remove((c84) m71Var.m);
                u64Var.Q.notifyDataSetChanged();
            }
        }
        if (z) {
            return;
        }
        l(false);
    }

    public final void l(boolean z) {
        this.S = null;
        this.T = null;
        this.q0 = false;
        if (this.r0) {
            this.r0 = false;
            u(z);
        }
        this.P.setEnabled(true);
    }

    public final int m(int i, int i2) {
        float f;
        float f2;
        int i3 = this.x;
        if (i >= i2) {
            f = i3 * i2;
            f2 = i;
        } else {
            f = i3 * 9.0f;
            f2 = 16.0f;
        }
        return (int) ((f / f2) + 0.5f);
    }

    public final int n(boolean z) {
        if (!z && this.N.getVisibility() != 0) {
            return 0;
        }
        int paddingBottom = this.L.getPaddingBottom() + this.L.getPaddingTop();
        if (z) {
            paddingBottom += this.M.getMeasuredHeight();
        }
        if (this.N.getVisibility() == 0) {
            paddingBottom += this.N.getMeasuredHeight();
        }
        return (z && this.N.getVisibility() == 0) ? this.O.getMeasuredHeight() + paddingBottom : paddingBottom;
    }

    public final boolean o() {
        c84 c84Var = this.t;
        return c84Var.e() && Collections.unmodifiableList(c84Var.v).size() > 1;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.w = true;
        this.r.a(w74.c, this.s, 2);
        q(e84.e());
    }

    @Override // defpackage.w9, defpackage.un, defpackage.uq0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        setContentView(R.layout.mr_controller_material_dialog_b);
        findViewById(android.R.id.button3).setVisibility(8);
        p64 p64Var = new p64(this, (byte) 0);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.mr_expandable_area);
        this.C = frameLayout;
        frameLayout.setOnClickListener(new p64(this, (byte) 1));
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.mr_dialog_area);
        this.D = linearLayout;
        linearLayout.setOnClickListener(new l64());
        Context context = this.u;
        int iZ = ac1.z(context, R.attr.colorPrimary);
        if (qo0.d(iZ, ac1.z(context, android.R.attr.colorBackground)) < 3.0d) {
            iZ = ac1.z(context, R.attr.colorAccent);
        }
        Button button = (Button) findViewById(android.R.id.button2);
        this.y = button;
        button.setText(R.string.mr_controller_disconnect);
        this.y.setTextColor(iZ);
        this.y.setOnClickListener(p64Var);
        Button button2 = (Button) findViewById(android.R.id.button1);
        this.z = button2;
        button2.setText(R.string.mr_controller_stop_casting);
        this.z.setTextColor(iZ);
        this.z.setOnClickListener(p64Var);
        this.I = (TextView) findViewById(R.id.mr_name);
        ((ImageButton) findViewById(R.id.mr_close)).setOnClickListener(p64Var);
        this.E = (FrameLayout) findViewById(R.id.mr_default_control);
        p64 p64Var2 = new p64(this, (byte) 2);
        ImageView imageView = (ImageView) findViewById(R.id.mr_art);
        this.F = imageView;
        imageView.setOnClickListener(p64Var2);
        findViewById(R.id.mr_control_title_container).setOnClickListener(p64Var2);
        this.L = (LinearLayout) findViewById(R.id.mr_media_main_control);
        this.O = findViewById(R.id.mr_control_divider);
        this.M = (RelativeLayout) findViewById(R.id.mr_playback_control);
        this.G = (TextView) findViewById(R.id.mr_control_title);
        this.H = (TextView) findViewById(R.id.mr_control_subtitle);
        ImageButton imageButton = (ImageButton) findViewById(R.id.mr_control_playback_ctrl);
        this.A = imageButton;
        imageButton.setOnClickListener(p64Var);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.mr_volume_control);
        this.N = linearLayout2;
        linearLayout2.setVisibility(8);
        SeekBar seekBar = (SeekBar) findViewById(R.id.mr_volume_slider);
        this.V = seekBar;
        c84 c84Var = this.t;
        seekBar.setTag(c84Var);
        s64 s64Var = new s64(this);
        this.W = s64Var;
        this.V.setOnSeekBarChangeListener(s64Var);
        this.P = (OverlayListView) findViewById(R.id.mr_volume_group_list);
        this.R = new ArrayList();
        t64 t64Var = new t64(this, this.P.getContext(), this.R);
        this.Q = t64Var;
        this.P.setAdapter((ListAdapter) t64Var);
        this.U = new HashSet();
        LinearLayout linearLayout3 = this.L;
        OverlayListView overlayListView = this.P;
        boolean zO = o();
        int iZ2 = ac1.z(context, R.attr.colorPrimary);
        int iZ3 = ac1.z(context, R.attr.colorPrimaryDark);
        if (zO && ac1.m(context) == -570425344) {
            iZ3 = iZ2;
            iZ2 = -1;
        }
        linearLayout3.setBackgroundColor(iZ2);
        overlayListView.setBackgroundColor(iZ3);
        linearLayout3.setTag(Integer.valueOf(iZ2));
        overlayListView.setTag(Integer.valueOf(iZ3));
        MediaRouteVolumeSlider mediaRouteVolumeSlider = (MediaRouteVolumeSlider) this.V;
        LinearLayout linearLayout4 = this.L;
        int iM = ac1.m(context);
        if (Color.alpha(iM) != 255) {
            iM = qo0.g(iM, ((Integer) linearLayout4.getTag()).intValue());
        }
        mediaRouteVolumeSlider.a(iM, iM);
        HashMap map = new HashMap();
        this.c0 = map;
        map.put(c84Var, this.V);
        MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton = (MediaRouteExpandCollapseButton) findViewById(R.id.mr_group_expand_collapse);
        this.B = mediaRouteExpandCollapseButton;
        mediaRouteExpandCollapseButton.t = new p64(this, (byte) 3);
        this.v0 = this.p0 ? this.w0 : this.x0;
        this.s0 = context.getResources().getInteger(R.integer.mr_controller_volume_group_list_animation_duration_ms);
        this.t0 = context.getResources().getInteger(R.integer.mr_controller_volume_group_list_fade_in_duration_ms);
        this.u0 = context.getResources().getInteger(R.integer.mr_controller_volume_group_list_fade_out_duration_ms);
        this.v = true;
        t();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.r.h(this.s);
        q(null);
        this.w = false;
        super.onDetachedFromWindow();
    }

    @Override // defpackage.w9, android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 25 && i != 24) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.K || !this.p0) {
            this.t.k(i == 25 ? -1 : 1);
        }
        return true;
    }

    @Override // defpackage.w9, android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 25 || i == 24) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    public final void q(MediaSessionCompat$Token mediaSessionCompat$Token) {
        MediaMetadataCompat mediaMetadataCompatCreateFromParcel;
        PlaybackStateCompat playbackStateCompatD;
        m71 m71Var = this.d0;
        r64 r64Var = this.e0;
        if (m71Var != null) {
            m71Var.h0(r64Var);
            this.d0 = null;
        }
        if (mediaSessionCompat$Token != null && this.w) {
            m71 m71Var2 = new m71(this.u, mediaSessionCompat$Token);
            this.d0 = m71Var2;
            m71Var2.g0(r64Var);
            MediaMetadata metadata = ((a) this.d0.m).a.getMetadata();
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
            this.g0 = mediaMetadataCompatCreateFromParcel == null ? null : mediaMetadataCompatCreateFromParcel.a();
            a aVar = (a) this.d0.m;
            MediaSessionCompat$Token mediaSessionCompat$Token2 = aVar.e;
            if (mediaSessionCompat$Token2.a() != null) {
                try {
                    playbackStateCompatD = mediaSessionCompat$Token2.a().d();
                } catch (RemoteException e) {
                    Log.e("MediaControllerCompat", "Dead object in getPlaybackState.", e);
                    PlaybackState playbackState = aVar.a.getPlaybackState();
                    playbackStateCompatD = playbackState != null ? PlaybackStateCompat.a(playbackState) : null;
                }
            } else {
                PlaybackState playbackState2 = aVar.a.getPlaybackState();
                playbackStateCompatD = playbackState2 != null ? PlaybackStateCompat.a(playbackState2) : null;
            }
            this.f0 = playbackStateCompatD;
            s();
            r(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0169  */
    /* JADX WARN: Code duplicated, block: B:107:0x0186 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x0188  */
    /* JADX WARN: Code duplicated, block: B:111:0x019a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x019c  */
    /* JADX WARN: Code duplicated, block: B:115:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:119:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:122:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:87:0x014a  */
    /* JADX WARN: Code duplicated, block: B:88:0x014c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0154  */
    /* JADX WARN: Code duplicated, block: B:92:0x0156  */
    /* JADX WARN: Code duplicated, block: B:95:0x015e  */
    public final void r(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        int i2;
        PlaybackStateCompat playbackStateCompat;
        int i3;
        boolean z4;
        Context context;
        int i4;
        int i5;
        boolean z5 = true;
        if (this.X != null) {
            this.n0 = true;
            this.o0 = z | this.o0;
            return;
        }
        this.n0 = false;
        this.o0 = false;
        c84 c84Var = this.t;
        if (!c84Var.g() || c84Var.d()) {
            dismiss();
            return;
        }
        if (this.v) {
            this.I.setText(c84Var.d);
            this.y.setVisibility(c84Var.j ? 0 : 8);
            if (this.k0) {
                Bitmap bitmap = this.l0;
                if (bitmap == null || !bitmap.isRecycled()) {
                    this.F.setImageBitmap(this.l0);
                    this.F.setBackgroundColor(this.m0);
                } else {
                    Log.w("MediaRouteCtrlDialog", "Can't set artwork image with recycled bitmap: " + this.l0);
                }
                this.k0 = false;
                this.l0 = null;
                this.m0 = 0;
            }
            boolean z6 = this.K;
            if (!z6 && o()) {
                this.N.setVisibility(8);
                this.p0 = true;
                this.P.setVisibility(0);
                this.v0 = this.p0 ? this.w0 : this.x0;
                u(false);
            } else if ((!this.p0 || z6) && this.J) {
                if (((!c84Var.e() || e84.g()) ? c84Var.o : 0) != 1) {
                    this.N.setVisibility(8);
                } else if (this.N.getVisibility() == 8) {
                    this.N.setVisibility(0);
                    this.V.setMax(c84Var.q);
                    this.V.setProgress(c84Var.p);
                    this.B.setVisibility(o() ? 0 : 8);
                }
            } else {
                this.N.setVisibility(8);
            }
            if (j()) {
                MediaDescriptionCompat mediaDescriptionCompat = this.g0;
                CharSequence charSequence = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.m;
                boolean zIsEmpty = TextUtils.isEmpty(charSequence);
                MediaDescriptionCompat mediaDescriptionCompat2 = this.g0;
                CharSequence charSequence2 = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.n : null;
                boolean zIsEmpty2 = TextUtils.isEmpty(charSequence2);
                if (c84Var.r != -1) {
                    this.G.setText(R.string.mr_controller_casting_screen);
                } else {
                    PlaybackStateCompat playbackStateCompat2 = this.f0;
                    if (playbackStateCompat2 == null || playbackStateCompat2.i == 0) {
                        this.G.setText(R.string.mr_controller_no_media_selected);
                    } else {
                        if (zIsEmpty && zIsEmpty2) {
                            this.G.setText(R.string.mr_controller_no_info_available);
                        } else {
                            if (zIsEmpty) {
                                z2 = false;
                            } else {
                                this.G.setText(charSequence);
                                z2 = true;
                            }
                            if (zIsEmpty2) {
                                z3 = false;
                            } else {
                                this.H.setText(charSequence2);
                                z3 = true;
                            }
                        }
                        TextView textView = this.G;
                        if (z2) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        textView.setVisibility(i);
                        TextView textView2 = this.H;
                        if (z3) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        textView2.setVisibility(i2);
                        playbackStateCompat = this.f0;
                        if (playbackStateCompat != null) {
                            i3 = playbackStateCompat.i;
                            if (i3 != 6 || i3 == 3) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            context = this.A.getContext();
                            if (!z4 && (this.f0.p & 514) != 0) {
                                i4 = R.attr.mediaRoutePauseDrawable;
                                i5 = R.string.mr_controller_pause;
                            } else if (!z4 && (this.f0.p & 1) != 0) {
                                i4 = R.attr.mediaRouteStopDrawable;
                                i5 = R.string.mr_controller_stop;
                            } else if (!z4 || (this.f0.p & 516) == 0) {
                                z5 = false;
                                i4 = 0;
                                i5 = 0;
                            } else {
                                i4 = R.attr.mediaRoutePlayDrawable;
                                i5 = R.string.mr_controller_play;
                            }
                            this.A.setVisibility(z5 ? 0 : 8);
                            if (z5) {
                                this.A.setImageResource(ac1.A(context, i4));
                                this.A.setContentDescription(context.getResources().getText(i5));
                            }
                        }
                    }
                }
                z3 = false;
                z2 = true;
                TextView textView3 = this.G;
                if (z2) {
                    i = 0;
                } else {
                    i = 8;
                }
                textView3.setVisibility(i);
                TextView textView4 = this.H;
                if (z3) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                textView4.setVisibility(i2);
                playbackStateCompat = this.f0;
                if (playbackStateCompat != null) {
                    i3 = playbackStateCompat.i;
                    if (i3 != 6) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    context = this.A.getContext();
                    if (!z4) {
                        if (!z4) {
                            if (z4) {
                                z5 = false;
                                i4 = 0;
                                i5 = 0;
                            } else {
                                z5 = false;
                                i4 = 0;
                                i5 = 0;
                            }
                        } else if (z4) {
                            z5 = false;
                            i4 = 0;
                            i5 = 0;
                        } else {
                            z5 = false;
                            i4 = 0;
                            i5 = 0;
                        }
                    } else if (!z4) {
                        if (z4) {
                            z5 = false;
                            i4 = 0;
                            i5 = 0;
                        } else {
                            z5 = false;
                            i4 = 0;
                            i5 = 0;
                        }
                    } else if (z4) {
                        z5 = false;
                        i4 = 0;
                        i5 = 0;
                    } else {
                        z5 = false;
                        i4 = 0;
                        i5 = 0;
                    }
                    this.A.setVisibility(z5 ? 0 : 8);
                    if (z5) {
                        this.A.setImageResource(ac1.A(context, i4));
                        this.A.setContentDescription(context.getResources().getText(i5));
                    }
                }
            }
            u(z);
        }
    }

    public final void s() {
        MediaDescriptionCompat mediaDescriptionCompat = this.g0;
        Bitmap bitmap = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.p;
        Uri uri = mediaDescriptionCompat != null ? mediaDescriptionCompat.q : null;
        q64 q64Var = this.h0;
        Bitmap bitmap2 = q64Var == null ? this.i0 : q64Var.a;
        Uri uri2 = q64Var == null ? this.j0 : q64Var.b;
        if (bitmap2 == bitmap) {
            if (bitmap2 != null) {
                return;
            }
            if (uri2 != null && uri2.equals(uri)) {
                return;
            }
            if (uri2 == null && uri == null) {
                return;
            }
        }
        if (!o() || this.K) {
            q64 q64Var2 = this.h0;
            if (q64Var2 != null) {
                q64Var2.cancel(true);
            }
            q64 q64Var3 = new q64(this);
            this.h0 = q64Var3;
            q64Var3.execute(new Void[0]);
        }
    }

    public final void t() {
        Context context = this.u;
        int iR = ob1.r(context);
        getWindow().setLayout(iR, -2);
        View decorView = getWindow().getDecorView();
        this.x = (iR - decorView.getPaddingLeft()) - decorView.getPaddingRight();
        Resources resources = context.getResources();
        this.Y = resources.getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_item_icon_size);
        this.Z = resources.getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_item_height);
        this.a0 = resources.getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_max_height);
        this.i0 = null;
        this.j0 = null;
        s();
        r(false);
    }

    public final void u(boolean z) {
        this.E.requestLayout();
        this.E.getViewTreeObserver().addOnGlobalLayoutListener(new m64(this, z));
    }

    public final void v(boolean z) {
        int i = 0;
        this.O.setVisibility((this.N.getVisibility() == 0 && z) ? 0 : 8);
        LinearLayout linearLayout = this.L;
        if (this.N.getVisibility() == 8 && !z) {
            i = 8;
        }
        linearLayout.setVisibility(i);
    }
}
