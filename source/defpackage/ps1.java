package defpackage;

import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ps1 implements p81 {
    public final /* synthetic */ ts0 i;

    public ps1(EmojiCompatInitializer emojiCompatInitializer, ts0 ts0Var) {
        this.i = ts0Var;
    }

    @Override // defpackage.p81
    public final void n(ym3 ym3Var) {
        gu0.a(Looper.getMainLooper()).postDelayed(new rs1((byte) 0), 500L);
        this.i.s(this);
    }
}
