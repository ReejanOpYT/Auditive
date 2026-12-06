package defpackage;

import java.util.Map;
import java.util.function.Predicate;
import org.schabi.newpipe.extractor.localization.TimeAgoParser;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m97 implements Predicate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TimeAgoParser b;
    public final /* synthetic */ String c;

    public /* synthetic */ m97(TimeAgoParser timeAgoParser, String str, byte b) {
        this.a = b;
        this.b = timeAgoParser;
        this.c = str;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        byte b = this.a;
        String str = this.c;
        TimeAgoParser timeAgoParser = this.b;
        switch (b) {
            case 0:
                return timeAgoParser.lambda$parseChronoUnit$0(str, (String) obj);
            default:
                return timeAgoParser.lambda$parseChronoUnit$1(str, (Map.Entry) obj);
        }
    }
}
