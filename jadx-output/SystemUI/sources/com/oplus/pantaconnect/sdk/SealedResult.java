package com.oplus.pantaconnect.sdk;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SealedResult extends GeneratedMessageLite<SealedResult, Builder> implements SealedResultOrBuilder {
    public static final int DATA_FIELD_NUMBER = 2;
    private static final SealedResult DEFAULT_INSTANCE;
    public static final int ERRORCODE_FIELD_NUMBER = 3;
    public static final int MESSAGE_FIELD_NUMBER = 4;
    private static volatile Parser<SealedResult> PARSER = null;
    public static final int RESULTCODE_FIELD_NUMBER = 1;
    private int errorCode_;
    private int resultCode_;
    private ByteString data_ = ByteString.EMPTY;
    private String message_ = "";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.pantaconnect.sdk.SealedResult$1, reason: invalid class name */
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
        SealedResult sealedResult = new SealedResult();
        DEFAULT_INSTANCE = sealedResult;
        GeneratedMessageLite.registerDefaultInstance(SealedResult.class, sealedResult);
    }

    private SealedResult() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = getDefaultInstance().getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearErrorCode() {
        this.errorCode_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMessage() {
        this.message_ = getDefaultInstance().getMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResultCode() {
        this.resultCode_ = 0;
    }

    public static SealedResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static SealedResult parseDelimitedFrom(InputStream inputStream) {
        return (SealedResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SealedResult parseFrom(ByteBuffer byteBuffer) {
        return (SealedResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<SealedResult> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(ByteString byteString) {
        byteString.getClass();
        this.data_ = byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setErrorCode(ErrorCode errorCode) {
        this.errorCode_ = errorCode.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setErrorCodeValue(int i) {
        this.errorCode_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMessage(String str) {
        str.getClass();
        this.message_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMessageBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.message_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResultCode(ResultCode resultCode) {
        this.resultCode_ = resultCode.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResultCodeValue(int i) {
        this.resultCode_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        AnonymousClass1 anonymousClass1 = null;
        switch (i) {
            case 1:
                return new SealedResult();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002\n\u0003\f\u0004Ȉ", new Object[]{"resultCode_", "data_", "errorCode_", "message_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<SealedResult> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (SealedResult.class) {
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

    @Override // com.oplus.pantaconnect.sdk.SealedResultOrBuilder
    public ByteString getData() {
        return this.data_;
    }

    @Override // com.oplus.pantaconnect.sdk.SealedResultOrBuilder
    public ErrorCode getErrorCode() {
        ErrorCode errorCodeForNumber = ErrorCode.forNumber(this.errorCode_);
        return errorCodeForNumber == null ? ErrorCode.UNRECOGNIZED : errorCodeForNumber;
    }

    @Override // com.oplus.pantaconnect.sdk.SealedResultOrBuilder
    public int getErrorCodeValue() {
        return this.errorCode_;
    }

    @Override // com.oplus.pantaconnect.sdk.SealedResultOrBuilder
    public String getMessage() {
        return this.message_;
    }

    @Override // com.oplus.pantaconnect.sdk.SealedResultOrBuilder
    public ByteString getMessageBytes() {
        return ByteString.copyFromUtf8(this.message_);
    }

    @Override // com.oplus.pantaconnect.sdk.SealedResultOrBuilder
    public ResultCode getResultCode() {
        ResultCode resultCodeForNumber = ResultCode.forNumber(this.resultCode_);
        return resultCodeForNumber == null ? ResultCode.UNRECOGNIZED : resultCodeForNumber;
    }

    @Override // com.oplus.pantaconnect.sdk.SealedResultOrBuilder
    public int getResultCodeValue() {
        return this.resultCode_;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder<SealedResult, Builder> implements SealedResultOrBuilder {
        private Builder() {
            super(SealedResult.DEFAULT_INSTANCE);
        }

        public Builder clearData() {
            copyOnWrite();
            ((SealedResult) this.instance).clearData();
            return this;
        }

        public Builder clearErrorCode() {
            copyOnWrite();
            ((SealedResult) this.instance).clearErrorCode();
            return this;
        }

        public Builder clearMessage() {
            copyOnWrite();
            ((SealedResult) this.instance).clearMessage();
            return this;
        }

        public Builder clearResultCode() {
            copyOnWrite();
            ((SealedResult) this.instance).clearResultCode();
            return this;
        }

        @Override // com.oplus.pantaconnect.sdk.SealedResultOrBuilder
        public ByteString getData() {
            return ((SealedResult) this.instance).getData();
        }

        @Override // com.oplus.pantaconnect.sdk.SealedResultOrBuilder
        public ErrorCode getErrorCode() {
            return ((SealedResult) this.instance).getErrorCode();
        }

        @Override // com.oplus.pantaconnect.sdk.SealedResultOrBuilder
        public int getErrorCodeValue() {
            return ((SealedResult) this.instance).getErrorCodeValue();
        }

        @Override // com.oplus.pantaconnect.sdk.SealedResultOrBuilder
        public String getMessage() {
            return ((SealedResult) this.instance).getMessage();
        }

        @Override // com.oplus.pantaconnect.sdk.SealedResultOrBuilder
        public ByteString getMessageBytes() {
            return ((SealedResult) this.instance).getMessageBytes();
        }

        @Override // com.oplus.pantaconnect.sdk.SealedResultOrBuilder
        public ResultCode getResultCode() {
            return ((SealedResult) this.instance).getResultCode();
        }

        @Override // com.oplus.pantaconnect.sdk.SealedResultOrBuilder
        public int getResultCodeValue() {
            return ((SealedResult) this.instance).getResultCodeValue();
        }

        public Builder setData(ByteString byteString) {
            copyOnWrite();
            ((SealedResult) this.instance).setData(byteString);
            return this;
        }

        public Builder setErrorCode(ErrorCode errorCode) {
            copyOnWrite();
            ((SealedResult) this.instance).setErrorCode(errorCode);
            return this;
        }

        public Builder setErrorCodeValue(int i) {
            copyOnWrite();
            ((SealedResult) this.instance).setErrorCodeValue(i);
            return this;
        }

        public Builder setMessage(String str) {
            copyOnWrite();
            ((SealedResult) this.instance).setMessage(str);
            return this;
        }

        public Builder setMessageBytes(ByteString byteString) {
            copyOnWrite();
            ((SealedResult) this.instance).setMessageBytes(byteString);
            return this;
        }

        public Builder setResultCode(ResultCode resultCode) {
            copyOnWrite();
            ((SealedResult) this.instance).setResultCode(resultCode);
            return this;
        }

        public Builder setResultCodeValue(int i) {
            copyOnWrite();
            ((SealedResult) this.instance).setResultCodeValue(i);
            return this;
        }

        public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public static Builder newBuilder(SealedResult sealedResult) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(sealedResult);
    }

    public static SealedResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (SealedResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SealedResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (SealedResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static SealedResult parseFrom(ByteString byteString) {
        return (SealedResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static SealedResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (SealedResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static SealedResult parseFrom(byte[] bArr) {
        return (SealedResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static SealedResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (SealedResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static SealedResult parseFrom(InputStream inputStream) {
        return (SealedResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SealedResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (SealedResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SealedResult parseFrom(CodedInputStream codedInputStream) {
        return (SealedResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static SealedResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (SealedResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
