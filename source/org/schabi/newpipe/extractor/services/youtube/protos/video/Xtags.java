package org.schabi.newpipe.extractor.services.youtube.protos.video;

import defpackage.a45;
import defpackage.ek2;
import defpackage.fb4;
import defpackage.g93;
import defpackage.gb4;
import defpackage.gk2;
import defpackage.gn0;
import defpackage.i2;
import defpackage.kk2;
import defpackage.lk2;
import defpackage.rz1;
import defpackage.xb0;
import defpackage.z1;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class Xtags {

    /* JADX INFO: renamed from: org.schabi.newpipe.extractor.services.youtube.protos.video.Xtags$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[kk2.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[4] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[6] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[0] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[1] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public interface KeyValuePairOrBuilder extends gb4 {
        @Override // defpackage.gb4
        /* synthetic */ fb4 getDefaultInstanceForType();

        String getKey();

        xb0 getKeyBytes();

        String getValue();

        xb0 getValueBytes();

        boolean hasKey();

        boolean hasValue();

        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public interface XTagsOrBuilder extends gb4 {
        @Override // defpackage.gb4
        /* synthetic */ fb4 getDefaultInstanceForType();

        KeyValuePair getXtags(int i);

        int getXtagsCount();

        List<KeyValuePair> getXtagsList();

        /* synthetic */ boolean isInitialized();
    }

    private Xtags() {
    }

    public static void registerAllExtensions(rz1 rz1Var) {
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class KeyValuePair extends lk2 implements KeyValuePairOrBuilder {
        private static final KeyValuePair DEFAULT_INSTANCE;
        public static final int KEY_FIELD_NUMBER = 1;
        private static volatile a45 PARSER = null;
        public static final int VALUE_FIELD_NUMBER = 2;
        private int bitField0_;
        private String key_ = VideoStream.RESOLUTION_UNKNOWN;
        private String value_ = VideoStream.RESOLUTION_UNKNOWN;

        static {
            KeyValuePair keyValuePair = new KeyValuePair();
            DEFAULT_INSTANCE = keyValuePair;
            lk2.registerDefaultInstance(KeyValuePair.class, keyValuePair);
        }

        private KeyValuePair() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearKey() {
            this.bitField0_ &= -2;
            this.key_ = getDefaultInstance().getKey();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValue() {
            this.bitField0_ &= -3;
            this.value_ = getDefaultInstance().getValue();
        }

        public static KeyValuePair getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static KeyValuePair parseDelimitedFrom(InputStream inputStream) {
            return (KeyValuePair) lk2.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static KeyValuePair parseFrom(ByteBuffer byteBuffer) {
            return (KeyValuePair) lk2.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static a45 parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setKey(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.key_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setKeyBytes(xb0 xb0Var) {
            z1.checkByteStringIsUtf8(xb0Var);
            this.key_ = xb0Var.s();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValue(String str) {
            str.getClass();
            this.bitField0_ |= 2;
            this.value_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValueBytes(xb0 xb0Var) {
            z1.checkByteStringIsUtf8(xb0Var);
            this.value_ = xb0Var.s();
            this.bitField0_ |= 2;
        }

        @Override // defpackage.lk2
        public final Object dynamicMethod(kk2 kk2Var, Object obj, Object obj2) {
            a45 gk2Var;
            int iOrdinal = kk2Var.ordinal();
            if (iOrdinal == 0) {
                return (byte) 1;
            }
            if (iOrdinal == 2) {
                return lk2.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001", new Object[]{"bitField0_", "key_", "value_"});
            }
            if (iOrdinal == 3) {
                return new KeyValuePair();
            }
            if (iOrdinal == 4) {
                return new Builder(0);
            }
            if (iOrdinal == 5) {
                return DEFAULT_INSTANCE;
            }
            if (iOrdinal != 6) {
                throw null;
            }
            a45 a45Var = PARSER;
            if (a45Var != null) {
                return a45Var;
            }
            synchronized (KeyValuePair.class) {
                try {
                    gk2Var = PARSER;
                    if (gk2Var == null) {
                        gk2Var = new gk2(DEFAULT_INSTANCE);
                        PARSER = gk2Var;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return gk2Var;
        }

        @Override // org.schabi.newpipe.extractor.services.youtube.protos.video.Xtags.KeyValuePairOrBuilder
        public String getKey() {
            return this.key_;
        }

        @Override // org.schabi.newpipe.extractor.services.youtube.protos.video.Xtags.KeyValuePairOrBuilder
        public xb0 getKeyBytes() {
            return xb0.f(this.key_);
        }

        @Override // org.schabi.newpipe.extractor.services.youtube.protos.video.Xtags.KeyValuePairOrBuilder
        public String getValue() {
            return this.value_;
        }

        @Override // org.schabi.newpipe.extractor.services.youtube.protos.video.Xtags.KeyValuePairOrBuilder
        public xb0 getValueBytes() {
            return xb0.f(this.value_);
        }

        @Override // org.schabi.newpipe.extractor.services.youtube.protos.video.Xtags.KeyValuePairOrBuilder
        public boolean hasKey() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // org.schabi.newpipe.extractor.services.youtube.protos.video.Xtags.KeyValuePairOrBuilder
        public boolean hasValue() {
            return (this.bitField0_ & 2) != 0;
        }

        /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
        public static final class Builder extends ek2 implements KeyValuePairOrBuilder {
            private Builder() {
                super(KeyValuePair.DEFAULT_INSTANCE);
            }

            public Builder clearKey() {
                copyOnWrite();
                ((KeyValuePair) this.instance).clearKey();
                return this;
            }

            public Builder clearValue() {
                copyOnWrite();
                ((KeyValuePair) this.instance).clearValue();
                return this;
            }

            @Override // org.schabi.newpipe.extractor.services.youtube.protos.video.Xtags.KeyValuePairOrBuilder
            public String getKey() {
                return ((KeyValuePair) this.instance).getKey();
            }

            @Override // org.schabi.newpipe.extractor.services.youtube.protos.video.Xtags.KeyValuePairOrBuilder
            public xb0 getKeyBytes() {
                return ((KeyValuePair) this.instance).getKeyBytes();
            }

            @Override // org.schabi.newpipe.extractor.services.youtube.protos.video.Xtags.KeyValuePairOrBuilder
            public String getValue() {
                return ((KeyValuePair) this.instance).getValue();
            }

            @Override // org.schabi.newpipe.extractor.services.youtube.protos.video.Xtags.KeyValuePairOrBuilder
            public xb0 getValueBytes() {
                return ((KeyValuePair) this.instance).getValueBytes();
            }

            @Override // org.schabi.newpipe.extractor.services.youtube.protos.video.Xtags.KeyValuePairOrBuilder
            public boolean hasKey() {
                return ((KeyValuePair) this.instance).hasKey();
            }

            @Override // org.schabi.newpipe.extractor.services.youtube.protos.video.Xtags.KeyValuePairOrBuilder
            public boolean hasValue() {
                return ((KeyValuePair) this.instance).hasValue();
            }

            public Builder setKey(String str) {
                copyOnWrite();
                ((KeyValuePair) this.instance).setKey(str);
                return this;
            }

            public Builder setKeyBytes(xb0 xb0Var) {
                copyOnWrite();
                ((KeyValuePair) this.instance).setKeyBytes(xb0Var);
                return this;
            }

            public Builder setValue(String str) {
                copyOnWrite();
                ((KeyValuePair) this.instance).setValue(str);
                return this;
            }

            public Builder setValueBytes(xb0 xb0Var) {
                copyOnWrite();
                ((KeyValuePair) this.instance).setValueBytes(xb0Var);
                return this;
            }

            public /* synthetic */ Builder(int i) {
                this();
            }
        }

        public static Builder newBuilder(KeyValuePair keyValuePair) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(keyValuePair);
        }

        public static KeyValuePair parseDelimitedFrom(InputStream inputStream, rz1 rz1Var) {
            return (KeyValuePair) lk2.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, rz1Var);
        }

        public static KeyValuePair parseFrom(ByteBuffer byteBuffer, rz1 rz1Var) {
            return (KeyValuePair) lk2.parseFrom(DEFAULT_INSTANCE, byteBuffer, rz1Var);
        }

        public static KeyValuePair parseFrom(xb0 xb0Var) {
            return (KeyValuePair) lk2.parseFrom(DEFAULT_INSTANCE, xb0Var);
        }

        public static KeyValuePair parseFrom(xb0 xb0Var, rz1 rz1Var) {
            return (KeyValuePair) lk2.parseFrom(DEFAULT_INSTANCE, xb0Var, rz1Var);
        }

        public static KeyValuePair parseFrom(byte[] bArr) {
            return (KeyValuePair) lk2.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static KeyValuePair parseFrom(byte[] bArr, rz1 rz1Var) {
            return (KeyValuePair) lk2.parseFrom(DEFAULT_INSTANCE, bArr, rz1Var);
        }

        public static KeyValuePair parseFrom(InputStream inputStream) {
            return (KeyValuePair) lk2.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static KeyValuePair parseFrom(InputStream inputStream, rz1 rz1Var) {
            return (KeyValuePair) lk2.parseFrom(DEFAULT_INSTANCE, inputStream, rz1Var);
        }

        public static KeyValuePair parseFrom(gn0 gn0Var) {
            return (KeyValuePair) lk2.parseFrom(DEFAULT_INSTANCE, gn0Var);
        }

        public static KeyValuePair parseFrom(gn0 gn0Var, rz1 rz1Var) {
            return (KeyValuePair) lk2.parseFrom(DEFAULT_INSTANCE, gn0Var, rz1Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class XTags extends lk2 implements XTagsOrBuilder {
        private static final XTags DEFAULT_INSTANCE;
        private static volatile a45 PARSER = null;
        public static final int XTAGS_FIELD_NUMBER = 1;
        private g93 xtags_ = lk2.emptyProtobufList();

        static {
            XTags xTags = new XTags();
            DEFAULT_INSTANCE = xTags;
            lk2.registerDefaultInstance(XTags.class, xTags);
        }

        private XTags() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllXtags(Iterable<? extends KeyValuePair> iterable) {
            ensureXtagsIsMutable();
            z1.addAll(iterable, this.xtags_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addXtags(KeyValuePair keyValuePair) {
            keyValuePair.getClass();
            ensureXtagsIsMutable();
            this.xtags_.add(keyValuePair);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearXtags() {
            this.xtags_ = lk2.emptyProtobufList();
        }

        private void ensureXtagsIsMutable() {
            g93 g93Var = this.xtags_;
            if (((i2) g93Var).i) {
                return;
            }
            this.xtags_ = lk2.mutableCopy(g93Var);
        }

        public static XTags getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static XTags parseDelimitedFrom(InputStream inputStream) {
            return (XTags) lk2.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static XTags parseFrom(ByteBuffer byteBuffer) {
            return (XTags) lk2.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static a45 parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeXtags(int i) {
            ensureXtagsIsMutable();
            this.xtags_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setXtags(int i, KeyValuePair keyValuePair) {
            keyValuePair.getClass();
            ensureXtagsIsMutable();
            this.xtags_.set(i, keyValuePair);
        }

        @Override // defpackage.lk2
        public final Object dynamicMethod(kk2 kk2Var, Object obj, Object obj2) {
            a45 gk2Var;
            int iOrdinal = kk2Var.ordinal();
            if (iOrdinal == 0) {
                return (byte) 1;
            }
            if (iOrdinal == 2) {
                return lk2.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"xtags_", KeyValuePair.class});
            }
            if (iOrdinal == 3) {
                return new XTags();
            }
            if (iOrdinal == 4) {
                return new Builder(0);
            }
            if (iOrdinal == 5) {
                return DEFAULT_INSTANCE;
            }
            if (iOrdinal != 6) {
                throw null;
            }
            a45 a45Var = PARSER;
            if (a45Var != null) {
                return a45Var;
            }
            synchronized (XTags.class) {
                try {
                    gk2Var = PARSER;
                    if (gk2Var == null) {
                        gk2Var = new gk2(DEFAULT_INSTANCE);
                        PARSER = gk2Var;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return gk2Var;
        }

        @Override // org.schabi.newpipe.extractor.services.youtube.protos.video.Xtags.XTagsOrBuilder
        public KeyValuePair getXtags(int i) {
            return (KeyValuePair) this.xtags_.get(i);
        }

        @Override // org.schabi.newpipe.extractor.services.youtube.protos.video.Xtags.XTagsOrBuilder
        public int getXtagsCount() {
            return this.xtags_.size();
        }

        @Override // org.schabi.newpipe.extractor.services.youtube.protos.video.Xtags.XTagsOrBuilder
        public List<KeyValuePair> getXtagsList() {
            return this.xtags_;
        }

        public KeyValuePairOrBuilder getXtagsOrBuilder(int i) {
            return (KeyValuePairOrBuilder) this.xtags_.get(i);
        }

        public List<? extends KeyValuePairOrBuilder> getXtagsOrBuilderList() {
            return this.xtags_;
        }

        /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
        public static final class Builder extends ek2 implements XTagsOrBuilder {
            private Builder() {
                super(XTags.DEFAULT_INSTANCE);
            }

            public Builder addAllXtags(Iterable<? extends KeyValuePair> iterable) {
                copyOnWrite();
                ((XTags) this.instance).addAllXtags(iterable);
                return this;
            }

            public Builder addXtags(KeyValuePair.Builder builder) {
                copyOnWrite();
                ((XTags) this.instance).addXtags((KeyValuePair) builder.build());
                return this;
            }

            public Builder clearXtags() {
                copyOnWrite();
                ((XTags) this.instance).clearXtags();
                return this;
            }

            @Override // org.schabi.newpipe.extractor.services.youtube.protos.video.Xtags.XTagsOrBuilder
            public KeyValuePair getXtags(int i) {
                return ((XTags) this.instance).getXtags(i);
            }

            @Override // org.schabi.newpipe.extractor.services.youtube.protos.video.Xtags.XTagsOrBuilder
            public int getXtagsCount() {
                return ((XTags) this.instance).getXtagsCount();
            }

            @Override // org.schabi.newpipe.extractor.services.youtube.protos.video.Xtags.XTagsOrBuilder
            public List<KeyValuePair> getXtagsList() {
                return Collections.unmodifiableList(((XTags) this.instance).getXtagsList());
            }

            public Builder removeXtags(int i) {
                copyOnWrite();
                ((XTags) this.instance).removeXtags(i);
                return this;
            }

            public Builder setXtags(int i, KeyValuePair.Builder builder) {
                copyOnWrite();
                ((XTags) this.instance).setXtags(i, (KeyValuePair) builder.build());
                return this;
            }

            public /* synthetic */ Builder(int i) {
                this();
            }

            public Builder addXtags(int i, KeyValuePair keyValuePair) {
                copyOnWrite();
                ((XTags) this.instance).addXtags(i, keyValuePair);
                return this;
            }

            public Builder setXtags(int i, KeyValuePair keyValuePair) {
                copyOnWrite();
                ((XTags) this.instance).setXtags(i, keyValuePair);
                return this;
            }

            public Builder addXtags(KeyValuePair keyValuePair) {
                copyOnWrite();
                ((XTags) this.instance).addXtags(keyValuePair);
                return this;
            }

            public Builder addXtags(int i, KeyValuePair.Builder builder) {
                copyOnWrite();
                ((XTags) this.instance).addXtags(i, (KeyValuePair) builder.build());
                return this;
            }
        }

        public static Builder newBuilder(XTags xTags) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(xTags);
        }

        public static XTags parseDelimitedFrom(InputStream inputStream, rz1 rz1Var) {
            return (XTags) lk2.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, rz1Var);
        }

        public static XTags parseFrom(ByteBuffer byteBuffer, rz1 rz1Var) {
            return (XTags) lk2.parseFrom(DEFAULT_INSTANCE, byteBuffer, rz1Var);
        }

        public static XTags parseFrom(xb0 xb0Var) {
            return (XTags) lk2.parseFrom(DEFAULT_INSTANCE, xb0Var);
        }

        public static XTags parseFrom(xb0 xb0Var, rz1 rz1Var) {
            return (XTags) lk2.parseFrom(DEFAULT_INSTANCE, xb0Var, rz1Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addXtags(int i, KeyValuePair keyValuePair) {
            keyValuePair.getClass();
            ensureXtagsIsMutable();
            this.xtags_.add(i, keyValuePair);
        }

        public static XTags parseFrom(byte[] bArr) {
            return (XTags) lk2.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static XTags parseFrom(byte[] bArr, rz1 rz1Var) {
            return (XTags) lk2.parseFrom(DEFAULT_INSTANCE, bArr, rz1Var);
        }

        public static XTags parseFrom(InputStream inputStream) {
            return (XTags) lk2.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static XTags parseFrom(InputStream inputStream, rz1 rz1Var) {
            return (XTags) lk2.parseFrom(DEFAULT_INSTANCE, inputStream, rz1Var);
        }

        public static XTags parseFrom(gn0 gn0Var) {
            return (XTags) lk2.parseFrom(DEFAULT_INSTANCE, gn0Var);
        }

        public static XTags parseFrom(gn0 gn0Var, rz1 rz1Var) {
            return (XTags) lk2.parseFrom(DEFAULT_INSTANCE, gn0Var, rz1Var);
        }
    }
}
