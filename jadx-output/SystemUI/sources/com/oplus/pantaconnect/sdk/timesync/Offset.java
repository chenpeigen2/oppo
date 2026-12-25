package com.oplus.pantaconnect.sdk.timesync;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class Offset extends GeneratedMessageLite<Offset, Builder> implements OffsetOrBuilder {
    public static final int BOOTTIMEOFFSET_FIELD_NUMBER = 2;
    private static final Offset DEFAULT_INSTANCE;
    public static final int DEVIATION_FIELD_NUMBER = 4;
    private static volatile Parser<Offset> PARSER = null;
    public static final int RTTTIME_FIELD_NUMBER = 3;
    public static final int WALLTIMEOFFSET_FIELD_NUMBER = 1;
    private long bootTimeOffset_;
    private long deviation_;
    private long rttTime_;
    private long wallTimeOffset_;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.pantaconnect.sdk.timesync.Offset$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    static {
        Offset offset = new Offset();
        DEFAULT_INSTANCE = offset;
        GeneratedMessageLite.registerDefaultInstance(Offset.class, offset);
    }

    private Offset() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBootTimeOffset() {
        this.bootTimeOffset_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviation() {
        this.deviation_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRttTime() {
        this.rttTime_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWallTimeOffset() {
        this.wallTimeOffset_ = 0L;
    }

    public static Offset getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Offset parseDelimitedFrom(InputStream inputStream) {
        return (Offset) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Offset parseFrom(ByteBuffer byteBuffer) {
        return (Offset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Offset> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBootTimeOffset(long j) {
        this.bootTimeOffset_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviation(long j) {
        this.deviation_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRttTime(long j) {
        this.rttTime_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWallTimeOffset(long j) {
        this.wallTimeOffset_ = j;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        AnonymousClass1 anonymousClass1 = null;
        switch (i) {
            case 1:
                return new Offset();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0002\u0002\u0002\u0003\u0002\u0004\u0002", new Object[]{"wallTimeOffset_", "bootTimeOffset_", "rttTime_", "deviation_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Offset> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Offset.class) {
                    try {
                        defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                            PARSER = defaultInstanceBasedParser;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return defaultInstanceBasedParser;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }

    @Override // com.oplus.pantaconnect.sdk.timesync.OffsetOrBuilder
    public long getBootTimeOffset() {
        return this.bootTimeOffset_;
    }

    @Override // com.oplus.pantaconnect.sdk.timesync.OffsetOrBuilder
    public long getDeviation() {
        return this.deviation_;
    }

    @Override // com.oplus.pantaconnect.sdk.timesync.OffsetOrBuilder
    public long getRttTime() {
        return this.rttTime_;
    }

    @Override // com.oplus.pantaconnect.sdk.timesync.OffsetOrBuilder
    public long getWallTimeOffset() {
        return this.wallTimeOffset_;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder<Offset, Builder> implements OffsetOrBuilder {
        private Builder() {
            super(Offset.DEFAULT_INSTANCE);
        }

        public Builder clearBootTimeOffset() {
            copyOnWrite();
            ((Offset) this.instance).clearBootTimeOffset();
            return this;
        }

        public Builder clearDeviation() {
            copyOnWrite();
            ((Offset) this.instance).clearDeviation();
            return this;
        }

        public Builder clearRttTime() {
            copyOnWrite();
            ((Offset) this.instance).clearRttTime();
            return this;
        }

        public Builder clearWallTimeOffset() {
            copyOnWrite();
            ((Offset) this.instance).clearWallTimeOffset();
            return this;
        }

        @Override // com.oplus.pantaconnect.sdk.timesync.OffsetOrBuilder
        public long getBootTimeOffset() {
            return ((Offset) this.instance).getBootTimeOffset();
        }

        @Override // com.oplus.pantaconnect.sdk.timesync.OffsetOrBuilder
        public long getDeviation() {
            return ((Offset) this.instance).getDeviation();
        }

        @Override // com.oplus.pantaconnect.sdk.timesync.OffsetOrBuilder
        public long getRttTime() {
            return ((Offset) this.instance).getRttTime();
        }

        @Override // com.oplus.pantaconnect.sdk.timesync.OffsetOrBuilder
        public long getWallTimeOffset() {
            return ((Offset) this.instance).getWallTimeOffset();
        }

        public Builder setBootTimeOffset(long j) {
            copyOnWrite();
            ((Offset) this.instance).setBootTimeOffset(j);
            return this;
        }

        public Builder setDeviation(long j) {
            copyOnWrite();
            ((Offset) this.instance).setDeviation(j);
            return this;
        }

        public Builder setRttTime(long j) {
            copyOnWrite();
            ((Offset) this.instance).setRttTime(j);
            return this;
        }

        public Builder setWallTimeOffset(long j) {
            copyOnWrite();
            ((Offset) this.instance).setWallTimeOffset(j);
            return this;
        }

        public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public static Builder newBuilder(Offset offset) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(offset);
    }

    public static Offset parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Offset) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Offset parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Offset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Offset parseFrom(ByteString byteString) {
        return (Offset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Offset parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Offset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Offset parseFrom(byte[] bArr) {
        return (Offset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Offset parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Offset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Offset parseFrom(InputStream inputStream) {
        return (Offset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Offset parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Offset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Offset parseFrom(CodedInputStream codedInputStream) {
        return (Offset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Offset parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Offset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
