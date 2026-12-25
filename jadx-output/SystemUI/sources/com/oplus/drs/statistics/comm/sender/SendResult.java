package com.oplus.drs.statistics.comm.sender;

import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SendResult {
    public final Code code;
    public final String message;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Code {
        public static final /* synthetic */ Code[] $VALUES;
        public static final Code FLOW_CONTROLLED;
        public static final Code INTERNAL_ERROR;
        public static final Code OK;
        public static final Code TRANSPORT_ERROR;

        static {
            Code code = new Code("OK", 0);
            OK = code;
            Code code2 = new Code("FLOW_CONTROLLED", 1);
            FLOW_CONTROLLED = code2;
            Code code3 = new Code("TRANSPORT_ERROR", 2);
            TRANSPORT_ERROR = code3;
            Code code4 = new Code("PROVIDER_VERSION_TOO_LOW", 3);
            Code code5 = new Code("INTERNAL_ERROR", 4);
            INTERNAL_ERROR = code5;
            $VALUES = new Code[]{code, code2, code3, code4, code5};
        }

        public static Code valueOf(String str) {
            return (Code) Enum.valueOf(Code.class, str);
        }

        public static Code[] values() {
            return (Code[]) $VALUES.clone();
        }
    }

    public SendResult(Code code, String str) {
        this.code = code;
        this.message = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SendResult{code=");
        sb.append(this.code);
        sb.append(", msg=");
        return OpaqueKey$$ExternalSyntheticOutline0.m(sb, this.message, '}');
    }
}
