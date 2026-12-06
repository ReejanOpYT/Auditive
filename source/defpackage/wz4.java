package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wz4 {
    private qw extensionProperties;

    public Long getContentLength() {
        return 0L;
    }

    public nx0 getContentType() {
        return null;
    }

    public wp2 getHeaders() {
        wp2.a.getClass();
        return tp2.b;
    }

    public <T> T getProperty(pw pwVar) {
        pwVar.getClass();
        qw qwVar = this.extensionProperties;
        if (qwVar != null) {
            return (T) ((ku0) qwVar).c().get(pwVar);
        }
        return null;
    }

    public oz2 getStatus() {
        return null;
    }

    public <T> void setProperty(pw pwVar, T t) {
        pwVar.getClass();
        if (t == null && this.extensionProperties == null) {
            return;
        }
        qw qwVarF = this.extensionProperties;
        if (t == null) {
            if (qwVarF != null) {
                ((ku0) qwVarF).c().remove(pwVar);
            }
        } else {
            if (qwVarF == null) {
                qwVarF = fu4.F(false);
            }
            this.extensionProperties = qwVarF;
            ((ku0) qwVarF).e(pwVar, t);
        }
    }

    public wp2 trailers() {
        return null;
    }
}
