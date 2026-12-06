package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class og0 extends r2 {
    public static final Parcelable.Creator<og0> CREATOR;
    public static final l88 D = new l88(false);
    public static final r88 E = new r88(0);
    public static final ng0 F;
    public r88 A;
    public final boolean B;
    public final boolean C;
    public final String i;
    public final ArrayList m;
    public final boolean n;
    public final mh3 o;
    public final boolean p;
    public final ng0 q;
    public final boolean r;
    public final double s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public final List w;
    public final boolean x;
    public final boolean y;
    public final l88 z;

    static {
        new nu4(nu4.T, nu4.U, 10000L, null, fd1.R("smallIconDrawableResId"), fd1.R("stopLiveStreamDrawableResId"), fd1.R("pauseDrawableResId"), fd1.R("playDrawableResId"), fd1.R("skipNextDrawableResId"), fd1.R("skipPrevDrawableResId"), fd1.R("forwardDrawableResId"), fd1.R("forward10DrawableResId"), fd1.R("forward30DrawableResId"), fd1.R("rewindDrawableResId"), fd1.R("rewind10DrawableResId"), fd1.R("rewind30DrawableResId"), fd1.R("disconnectDrawableResId"), fd1.R("notificationImageSizeDimenResId"), fd1.R("castingToDeviceStringResId"), fd1.R("stopLiveStreamStringResId"), fd1.R("pauseStringResId"), fd1.R("playStringResId"), fd1.R("skipNextStringResId"), fd1.R("skipPrevStringResId"), fd1.R("forwardStringResId"), fd1.R("forward10StringResId"), fd1.R("forward30StringResId"), fd1.R("rewindStringResId"), fd1.R("rewind10StringResId"), fd1.R("rewind30StringResId"), fd1.R("disconnectStringResId"), null, false, false);
        F = new ng0("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new v58((byte) 28);
    }

    public og0(String str, ArrayList arrayList, boolean z, mh3 mh3Var, boolean z2, ng0 ng0Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, l88 l88Var, r88 r88Var, boolean z9, boolean z10) {
        this.i = true == TextUtils.isEmpty(str) ? VideoStream.RESOLUTION_UNKNOWN : str;
        int size = arrayList == null ? 0 : arrayList.size();
        ArrayList arrayList3 = new ArrayList(size);
        this.m = arrayList3;
        if (size > 0) {
            arrayList3.addAll(arrayList);
        }
        this.n = z;
        this.o = mh3Var == null ? new mh3() : mh3Var;
        this.p = z2;
        this.q = ng0Var;
        this.r = z3;
        this.s = d;
        this.t = z4;
        this.u = z5;
        this.v = z6;
        this.w = arrayList2;
        this.x = z7;
        this.y = z8;
        this.z = l88Var;
        this.A = r88Var;
        this.B = z9;
        this.C = z10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iI0 = be1.I0(parcel, 20293);
        be1.B0(parcel, 2, this.i);
        be1.C0(parcel, 3, Collections.unmodifiableList(this.m));
        be1.H0(parcel, 4, 4);
        parcel.writeInt(this.n ? 1 : 0);
        be1.A0(parcel, 5, this.o, i);
        be1.H0(parcel, 6, 4);
        parcel.writeInt(this.p ? 1 : 0);
        be1.A0(parcel, 7, this.q, i);
        be1.H0(parcel, 8, 4);
        parcel.writeInt(this.r ? 1 : 0);
        be1.H0(parcel, 9, 8);
        parcel.writeDouble(this.s);
        be1.H0(parcel, 10, 4);
        parcel.writeInt(this.t ? 1 : 0);
        be1.H0(parcel, 11, 4);
        parcel.writeInt(this.u ? 1 : 0);
        be1.H0(parcel, 12, 4);
        parcel.writeInt(this.v ? 1 : 0);
        be1.C0(parcel, 13, Collections.unmodifiableList(this.w));
        be1.H0(parcel, 14, 4);
        parcel.writeInt(this.x ? 1 : 0);
        be1.H0(parcel, 15, 4);
        parcel.writeInt(0);
        be1.H0(parcel, 16, 4);
        parcel.writeInt(this.y ? 1 : 0);
        be1.A0(parcel, 17, this.z, i);
        be1.A0(parcel, 18, this.A, i);
        be1.H0(parcel, 19, 4);
        parcel.writeInt(this.B ? 1 : 0);
        be1.H0(parcel, 20, 4);
        parcel.writeInt(this.C ? 1 : 0);
        be1.J0(parcel, iI0);
    }
}
