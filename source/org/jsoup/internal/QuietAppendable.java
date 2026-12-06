package org.jsoup.internal;

import java.io.IOException;
import org.jsoup.SerializationException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class QuietAppendable {
    public static QuietAppendable wrap(Appendable appendable) {
        return appendable instanceof StringBuilder ? new StringBuilderAppendable((StringBuilder) appendable) : new BaseAppendable(appendable);
    }

    public abstract QuietAppendable append(char c);

    public abstract QuietAppendable append(CharSequence charSequence);

    public abstract QuietAppendable append(char[] cArr, int i, int i2);

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class StringBuilderAppendable extends QuietAppendable {
        private final StringBuilder sb;

        private StringBuilderAppendable(StringBuilder sb) {
            this.sb = sb;
        }

        @Override // org.jsoup.internal.QuietAppendable
        public StringBuilderAppendable append(CharSequence charSequence) {
            this.sb.append(charSequence);
            return this;
        }

        public String toString() {
            return this.sb.toString();
        }

        @Override // org.jsoup.internal.QuietAppendable
        public StringBuilderAppendable append(char c) {
            this.sb.append(c);
            return this;
        }

        @Override // org.jsoup.internal.QuietAppendable
        public QuietAppendable append(char[] cArr, int i, int i2) {
            this.sb.append(cArr, i, i2);
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class BaseAppendable extends QuietAppendable {
        private final Appendable a;

        /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
        @FunctionalInterface
        public interface Action {
            void append();
        }

        private BaseAppendable(Appendable appendable) {
            this.a = appendable;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$append$0(CharSequence charSequence) throws IOException {
            this.a.append(charSequence);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$append$1(char c) throws IOException {
            this.a.append(c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$append$2(char[] cArr, int i, int i2) throws IOException {
            this.a.append(new String(cArr, i, i2));
        }

        private BaseAppendable quiet(Action action) {
            try {
                action.append();
                return this;
            } catch (IOException e) {
                throw new SerializationException(e);
            }
        }

        @Override // org.jsoup.internal.QuietAppendable
        public BaseAppendable append(final CharSequence charSequence) {
            return quiet(new Action() { // from class: org.jsoup.internal.c
                @Override // org.jsoup.internal.QuietAppendable.BaseAppendable.Action
                public final void append() throws IOException {
                    this.a.lambda$append$0(charSequence);
                }
            });
        }

        @Override // org.jsoup.internal.QuietAppendable
        public BaseAppendable append(final char c) {
            return quiet(new Action() { // from class: org.jsoup.internal.a
                @Override // org.jsoup.internal.QuietAppendable.BaseAppendable.Action
                public final void append() throws IOException {
                    this.a.lambda$append$1(c);
                }
            });
        }

        @Override // org.jsoup.internal.QuietAppendable
        public QuietAppendable append(final char[] cArr, final int i, final int i2) {
            return quiet(new Action() { // from class: org.jsoup.internal.b
                @Override // org.jsoup.internal.QuietAppendable.BaseAppendable.Action
                public final void append() throws IOException {
                    this.a.lambda$append$2(cArr, i, i2);
                }
            });
        }
    }
}
