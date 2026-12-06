package com.auditive.app.playback.resolve;

import defpackage.ed0;
import defpackage.g21;
import defpackage.gn4;
import defpackage.ua3;
import defpackage.wv6;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class TrackIdentity {
    public final String a;
    public final String b;

    public TrackIdentity(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        if (wv6.f0(str)) {
            ed0.j("trackId is required");
            throw null;
        }
        if (wv6.f0(str2)) {
            ed0.j("youtubeVideoId is required");
            throw null;
        }
    }

    public final String a() {
        return g21.A(this.a, "+", this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrackIdentity)) {
            return false;
        }
        TrackIdentity trackIdentity = (TrackIdentity) obj;
        return ua3.m(this.a, trackIdentity.a) && ua3.m(this.b, trackIdentity.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return gn4.q("TrackIdentity(trackId=", this.a, ", youtubeVideoId=", this.b, ")");
    }
}
