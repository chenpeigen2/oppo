package com.android.systemui.communal.proto;

import com.android.systemui.communal.nano.CommunalHubState;
import com.google.protobuf.nano.MessageNano;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class CommunalHubStateExtKt {
    public static final byte[] toByteArray(CommunalHubState communalHubState) {
        return MessageNano.toByteArray(communalHubState);
    }

    public static final CommunalHubState toCommunalHubState(byte[] bArr) {
        return CommunalHubState.parseFrom(bArr);
    }
}
