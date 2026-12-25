package com.oplus.channel.client.data;

import android.os.Parcel;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommandClient {
    public static final Companion Companion = new Companion(null);
    private static final int DATA_ITEM_END = 100;
    private static final int DATA_TYPE_BYTE_ARRAY = 3;
    private static final int DATA_TYPE_INT = 1;
    private static final int DATA_TYPE_STRING = 2;
    public static final int DATA_VERSION_OF_TYPE = 1;
    private final String callbackId;
    private final int methodType;
    private final byte[] params;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Method {
        public static final Method INSTANCE = new Method();
        public static final int OBSERVE = 2;
        public static final int REPLACE_OBSERVE = 3;
        public static final int REQUEST = 0;
        public static final int REQUEST_ONCE = 1;
        public static final int STOP_OBSERVE = 4;

        private Method() {
        }
    }

    public /* synthetic */ CommandClient(int i, String str, byte[] bArr, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : bArr);
    }

    public final String getCallbackId() {
        return this.callbackId;
    }

    public final int getMethodType() {
        return this.methodType;
    }

    public final byte[] getParams() {
        return this.params;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Command(methodType=");
        sb.append(this.methodType);
        sb.append(", callbackId=");
        return OpaqueKey$$ExternalSyntheticOutline0.m(sb, this.callbackId, ')');
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void passObject(Parcel parcel) {
            int i = 0;
            while (i != 100) {
                i = parcel.readInt();
                if (i == 1) {
                    parcel.readInt();
                } else if (i == 2) {
                    parcel.readString();
                } else if (i == 3) {
                    parcel.readByteArray(new byte[parcel.readInt()]);
                }
            }
        }

        private Companion() {
        }
    }

    public CommandClient(int i, String str, byte[] bArr) {
        this.methodType = i;
        this.callbackId = str;
        this.params = bArr;
    }
}
