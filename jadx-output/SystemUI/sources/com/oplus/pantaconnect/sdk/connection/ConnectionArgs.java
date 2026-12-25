package com.oplus.pantaconnect.sdk.connection;

import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import com.oplus.pantaconnect.sdk.carambola;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ConnectionArgs {
    private final String argsMessage;
    private final ConnectionArgsType argsType;

    public ConnectionArgs(ConnectionArgsType connectionArgsType, String str) {
        this.argsType = connectionArgsType;
        this.argsMessage = str;
    }

    public static /* synthetic */ ConnectionArgs copy$default(ConnectionArgs connectionArgs, ConnectionArgsType connectionArgsType, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            connectionArgsType = connectionArgs.argsType;
        }
        if ((i & 2) != 0) {
            str = connectionArgs.argsMessage;
        }
        return connectionArgs.copy(connectionArgsType, str);
    }

    public final ConnectionArgsType component1() {
        return this.argsType;
    }

    public final String component2() {
        return this.argsMessage;
    }

    public final ConnectionArgs copy(ConnectionArgsType connectionArgsType, String str) {
        return new ConnectionArgs(connectionArgsType, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConnectionArgs)) {
            return false;
        }
        ConnectionArgs connectionArgs = (ConnectionArgs) obj;
        return this.argsType == connectionArgs.argsType && Intrinsics.areEqual(this.argsMessage, connectionArgs.argsMessage);
    }

    public final String getArgsMessage() {
        return this.argsMessage;
    }

    public final ConnectionArgsType getArgsType() {
        return this.argsType;
    }

    public int hashCode() {
        return this.argsMessage.hashCode() + (this.argsType.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sbCarambola = carambola.carambola("ConnectionArgs(argsType=");
        sbCarambola.append(this.argsType);
        sbCarambola.append(", argsMessage=");
        return OpaqueKey$$ExternalSyntheticOutline0.m(sbCarambola, this.argsMessage, ')');
    }
}
