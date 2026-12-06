package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Locale;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ax0 implements zw0, bx0 {
    public final /* synthetic */ byte a = 0;
    public ClipData b;
    public byte c;
    public int d;
    public Uri e;
    public Bundle f;

    public ax0(ax0 ax0Var) {
        ClipData clipData = ax0Var.b;
        clipData.getClass();
        this.b = clipData;
        byte b = ax0Var.c;
        if (b < 0) {
            Locale locale = Locale.US;
            ed0.j("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (b > 5) {
            Locale locale2 = Locale.US;
            ed0.j("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.c = b;
        int i = ax0Var.d;
        if ((i & 1) == i) {
            this.d = i;
            this.e = ax0Var.e;
            this.f = ax0Var.f;
            return;
        }
        throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
    }

    @Override // defpackage.bx0
    public ClipData a() {
        return this.b;
    }

    @Override // defpackage.zw0
    public void b(Uri uri) {
        this.e = uri;
    }

    @Override // defpackage.zw0
    public cx0 build() {
        return new cx0(new ax0(this));
    }

    @Override // defpackage.zw0
    public void c(int i) {
        this.d = i;
    }

    @Override // defpackage.bx0
    public int d() {
        return this.d;
    }

    @Override // defpackage.bx0
    public ContentInfo e() {
        return null;
    }

    @Override // defpackage.bx0
    public int f() {
        return this.c;
    }

    @Override // defpackage.zw0
    public void setExtras(Bundle bundle) {
        this.f = bundle;
    }

    public String toString() {
        String strValueOf;
        String str;
        switch (this.a) {
            case 1:
                Uri uri = this.e;
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(this.b.getDescription());
                sb.append(", source=");
                byte b = this.c;
                if (b == 0) {
                    strValueOf = "SOURCE_APP";
                } else if (b == 1) {
                    strValueOf = "SOURCE_CLIPBOARD";
                } else if (b == 2) {
                    strValueOf = "SOURCE_INPUT_METHOD";
                } else if (b == 3) {
                    strValueOf = "SOURCE_DRAG_AND_DROP";
                } else if (b != 4) {
                    strValueOf = b != 5 ? String.valueOf((int) b) : "SOURCE_PROCESS_TEXT";
                } else {
                    strValueOf = "SOURCE_AUTOFILL";
                }
                sb.append(strValueOf);
                sb.append(", flags=");
                int i = this.d;
                sb.append((i & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i));
                String str2 = VideoStream.RESOLUTION_UNKNOWN;
                if (uri == null) {
                    str = VideoStream.RESOLUTION_UNKNOWN;
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                if (this.f != null) {
                    str2 = ", hasExtras";
                }
                return oj5.o(sb, str2, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ax0() {
    }
}
