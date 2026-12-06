package com.auditive.app.data.lyrics;

import defpackage.ec1;
import defpackage.gn4;
import defpackage.jb1;
import defpackage.ta6;
import defpackage.ua3;
import defpackage.xl3;
import defpackage.xr3;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
@ta6
public final class LyricsTranslation$CachedTranslation {
    public static final int $stable = 8;
    private final String sourceLanguage;
    private final String targetLanguage;
    private final List<String> texts;
    private final int version;
    public static final Companion Companion = new Companion();
    private static final Lazy[] $childSerializers = {null, null, null, ec1.g0(xl3.m, new xr3(5))};

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Companion {
        public final KSerializer serializer() {
            return LyricsTranslation$CachedTranslation$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ LyricsTranslation$CachedTranslation(int i, int i2, String str, String str2, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (14 != (i & 14)) {
            jb1.O(i, 14, LyricsTranslation$CachedTranslation$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        if ((i & 1) == 0) {
            this.version = 1;
        } else {
            this.version = i2;
        }
        this.sourceLanguage = str;
        this.targetLanguage = str2;
        this.texts = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LyricsTranslation$CachedTranslation copy$default(LyricsTranslation$CachedTranslation lyricsTranslation$CachedTranslation, int i, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = lyricsTranslation$CachedTranslation.version;
        }
        if ((i2 & 2) != 0) {
            str = lyricsTranslation$CachedTranslation.sourceLanguage;
        }
        if ((i2 & 4) != 0) {
            str2 = lyricsTranslation$CachedTranslation.targetLanguage;
        }
        if ((i2 & 8) != 0) {
            list = lyricsTranslation$CachedTranslation.texts;
        }
        return lyricsTranslation$CachedTranslation.copy(i, str, str2, list);
    }

    public static final /* synthetic */ void write$Self$LastWave_app_release(LyricsTranslation$CachedTranslation lyricsTranslation$CachedTranslation, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        Lazy[] lazyArr = $childSerializers;
        if (compositeEncoder.D(serialDescriptor) || lyricsTranslation$CachedTranslation.version != 1) {
            compositeEncoder.o(0, lyricsTranslation$CachedTranslation.version, serialDescriptor);
        }
        compositeEncoder.s(serialDescriptor, 1, lyricsTranslation$CachedTranslation.sourceLanguage);
        compositeEncoder.s(serialDescriptor, 2, lyricsTranslation$CachedTranslation.targetLanguage);
        compositeEncoder.x(serialDescriptor, 3, (SerializationStrategy) lazyArr[3].getValue(), lyricsTranslation$CachedTranslation.texts);
    }

    public final int component1() {
        return this.version;
    }

    public final String component2() {
        return this.sourceLanguage;
    }

    public final String component3() {
        return this.targetLanguage;
    }

    public final List<String> component4() {
        return this.texts;
    }

    public final LyricsTranslation$CachedTranslation copy(int i, String str, String str2, List<String> list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        return new LyricsTranslation$CachedTranslation(i, str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LyricsTranslation$CachedTranslation)) {
            return false;
        }
        LyricsTranslation$CachedTranslation lyricsTranslation$CachedTranslation = (LyricsTranslation$CachedTranslation) obj;
        return this.version == lyricsTranslation$CachedTranslation.version && ua3.m(this.sourceLanguage, lyricsTranslation$CachedTranslation.sourceLanguage) && ua3.m(this.targetLanguage, lyricsTranslation$CachedTranslation.targetLanguage) && ua3.m(this.texts, lyricsTranslation$CachedTranslation.texts);
    }

    public final String getSourceLanguage() {
        return this.sourceLanguage;
    }

    public final String getTargetLanguage() {
        return this.targetLanguage;
    }

    public final List<String> getTexts() {
        return this.texts;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.texts.hashCode() + gn4.d(gn4.d(Integer.hashCode(this.version) * 31, 31, this.sourceLanguage), 31, this.targetLanguage);
    }

    public String toString() {
        return "CachedTranslation(version=" + this.version + ", sourceLanguage=" + this.sourceLanguage + ", targetLanguage=" + this.targetLanguage + ", texts=" + this.texts + ")";
    }

    public LyricsTranslation$CachedTranslation(int i, String str, String str2, List<String> list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.version = i;
        this.sourceLanguage = str;
        this.targetLanguage = str2;
        this.texts = list;
    }

    public /* synthetic */ LyricsTranslation$CachedTranslation(int i, String str, String str2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 1 : i, str, str2, list);
    }
}
