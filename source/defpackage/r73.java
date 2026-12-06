package defpackage;

import kotlin.time.Instant;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class r73 implements t73 {
    public final /* synthetic */ byte a;
    public final String b;
    public final String c;

    public /* synthetic */ r73(String str, String str2, byte b) {
        this.a = b;
        this.b = str;
        this.c = str2;
    }

    @Override // defpackage.t73
    public Instant toInstant() {
        throw new oh0(this.b + " when parsing an Instant from \"" + dr7.C(64, this.c) + '\"');
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return this.b + ", " + this.c;
            default:
                return super.toString();
        }
    }
}
