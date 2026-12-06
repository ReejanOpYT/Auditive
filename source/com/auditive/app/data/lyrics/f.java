package com.auditive.app.data.lyrics;

import defpackage.qf2;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements qf2 {
    public final /* synthetic */ byte i;

    public /* synthetic */ f(byte b) {
        this.i = b;
    }

    @Override // defpackage.qf2
    public final Object b() {
        switch (this.i) {
            case 0:
                return BiniSearchResponse._childSerializers$_anonymous_();
            case 1:
                return ITunesSearchResponse._childSerializers$_anonymous_();
            case 2:
                return KugouSearchResponse._childSerializers$_anonymous_();
            case 3:
                return MxmTrackSearchBody._childSerializers$_anonymous_();
            case 4:
                return PaxEnvelope._childSerializers$_anonymous_();
            case 5:
                return PaxLine._childSerializers$_anonymous_();
            case 6:
                return PaxLine._childSerializers$_anonymous_$0();
            default:
                return SimpResponse._childSerializers$_anonymous_();
        }
    }
}
