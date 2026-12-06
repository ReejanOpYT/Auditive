package defpackage;

import io.ktor.http.Url;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface jy2 extends qx2, uz0 {
    pw2 A();

    qw getAttributes();

    @Override // defpackage.uz0
    default lz0 getCoroutineContext() {
        return A().getCoroutineContext();
    }

    rx2 getMethod();

    Url getUrl();
}
