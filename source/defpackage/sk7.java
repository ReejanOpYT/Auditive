package defpackage;

import android.hardware.usb.UsbDeviceConnection;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sk7 {
    public final UsbDeviceConnection a;
    public final int b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;

    public sk7(UsbDeviceConnection usbDeviceConnection, int i, String str, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        this.a = usbDeviceConnection;
        this.b = i;
        this.c = str;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = i6;
        this.i = i7;
        this.j = i8;
        this.k = i9;
        this.l = i10;
        this.m = i11;
        this.n = i12;
        this.o = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sk7)) {
            return false;
        }
        sk7 sk7Var = (sk7) obj;
        return this.a.equals(sk7Var.a) && this.b == sk7Var.b && this.c.equals(sk7Var.c) && this.d == sk7Var.d && this.e == sk7Var.e && this.f == sk7Var.f && this.g == sk7Var.g && this.h == sk7Var.h && this.i == sk7Var.i && this.j == sk7Var.j && this.k == sk7Var.k && this.l == sk7Var.l && this.m == sk7Var.m && this.n == sk7Var.n && this.o == sk7Var.o;
    }

    public final int hashCode() {
        return Integer.hashCode(this.o) + g21.c(this.n, g21.c(this.m, g21.c(this.l, g21.c(this.k, g21.c(this.j, g21.c(this.i, g21.c(this.h, g21.c(this.g, g21.c(this.f, g21.c(this.e, g21.c(this.d, gn4.d(g21.c(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UsbAudioDeviceInfo(connection=");
        sb.append(this.a);
        sb.append(", fd=");
        sb.append(this.b);
        sb.append(", deviceName=");
        sb.append(this.c);
        sb.append(", interfaceId=");
        sb.append(this.d);
        sb.append(", endpointOutAddress=");
        gn4.A(sb, this.e, ", endpointFeedbackAddress=", this.f, ", maxPacketSize=");
        gn4.A(sb, this.g, ", dataInterval=", this.h, ", feedbackPacketSize=");
        gn4.A(sb, this.i, ", feedbackInterval=", this.j, ", altSettingCount=");
        gn4.A(sb, this.k, ", clockSourceId=", this.l, ", bestAltSetting=");
        gn4.A(sb, this.m, ", bestBitDepth=", this.n, ", uacVersion=");
        return gn4.n(this.o, ")", sb);
    }
}
