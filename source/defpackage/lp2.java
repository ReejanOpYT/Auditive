package defpackage;

import java.util.function.Consumer;
import org.jsoup.parser.Tag;
import org.jsoup.parser.TagSet;
import org.mozilla.javascript.Hashtable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lp2 implements Consumer {
    public final /* synthetic */ byte a;

    public /* synthetic */ lp2(byte b) {
        this.a = b;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ((Hashtable.Entry) obj).clear();
                break;
            case 1:
                TagSet.lambda$initHtmlDefault$6((Tag) obj);
                break;
            case 2:
                TagSet.lambda$initHtmlDefault$7((Tag) obj);
                break;
            case 3:
                TagSet.lambda$initHtmlDefault$8((Tag) obj);
                break;
            case 4:
                TagSet.lambda$initHtmlDefault$9((Tag) obj);
                break;
            case 5:
                TagSet.lambda$initHtmlDefault$10((Tag) obj);
                break;
            case 6:
                TagSet.lambda$initHtmlDefault$1((Tag) obj);
                break;
            case 7:
                ((Tag) obj).set(0);
                break;
            case 8:
                TagSet.lambda$initHtmlDefault$12((Tag) obj);
                break;
            case 9:
                ((Tag) obj).set(0);
                break;
            case 10:
                TagSet.lambda$initHtmlDefault$14((Tag) obj);
                break;
            case 11:
                ((Tag) obj).set(0);
                break;
            case 12:
                TagSet.lambda$initHtmlDefault$3((Tag) obj);
                break;
            case 13:
                TagSet.lambda$initHtmlDefault$4((Tag) obj);
                break;
            default:
                TagSet.lambda$initHtmlDefault$5((Tag) obj);
                break;
        }
    }
}
