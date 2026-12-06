package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public enum g01 {
    UNCAUGHT_EXCEPTION("Uncaught exception"),
    ANR("App not responding"),
    NATIVE_CRASH("Native crash"),
    LOW_MEMORY("Low memory kill"),
    EXCESSIVE_RESOURCE_USE("Excessive resource use"),
    UNKNOWN_TERMINATION("Ended without a clean-shutdown marker"),
    /* JADX INFO: Fake field, exist only in values array */
    LEGACY("Imported from an earlier version");

    public final String i;

    g01(String str) {
        this.i = str;
    }
}
