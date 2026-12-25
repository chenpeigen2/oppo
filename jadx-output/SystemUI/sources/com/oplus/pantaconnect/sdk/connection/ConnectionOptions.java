package com.oplus.pantaconnect.sdk.connection;

import com.oplus.pantaconnect.sdk.carambola;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ConnectionOptions {
    private final ConnectionArgs connectionArgs;
    private final ConnectionType connectionType;
    private final PairAction pairAction;
    private final Wakeup wakeupArgs;

    public /* synthetic */ ConnectionOptions(ConnectionType connectionType, PairAction pairAction, Wakeup wakeup, ConnectionArgs connectionArgs, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? ConnectionType.NONE : connectionType, (i & 2) != 0 ? PairAction.ACCEPT : pairAction, (i & 4) != 0 ? null : wakeup, (i & 8) != 0 ? null : connectionArgs);
    }

    public static /* synthetic */ ConnectionOptions copy$default(ConnectionOptions connectionOptions, ConnectionType connectionType, PairAction pairAction, Wakeup wakeup, ConnectionArgs connectionArgs, int i, Object obj) {
        if ((i & 1) != 0) {
            connectionType = connectionOptions.connectionType;
        }
        if ((i & 2) != 0) {
            pairAction = connectionOptions.pairAction;
        }
        if ((i & 4) != 0) {
            wakeup = connectionOptions.wakeupArgs;
        }
        if ((i & 8) != 0) {
            connectionArgs = connectionOptions.connectionArgs;
        }
        return connectionOptions.copy(connectionType, pairAction, wakeup, connectionArgs);
    }

    public final ConnectionType component1() {
        return this.connectionType;
    }

    public final PairAction component2() {
        return this.pairAction;
    }

    public final Wakeup component3() {
        return this.wakeupArgs;
    }

    public final ConnectionArgs component4() {
        return this.connectionArgs;
    }

    public final ConnectionOptions copy(ConnectionType connectionType, PairAction pairAction, Wakeup wakeup, ConnectionArgs connectionArgs) {
        return new ConnectionOptions(connectionType, pairAction, wakeup, connectionArgs);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConnectionOptions)) {
            return false;
        }
        ConnectionOptions connectionOptions = (ConnectionOptions) obj;
        return this.connectionType == connectionOptions.connectionType && this.pairAction == connectionOptions.pairAction && Intrinsics.areEqual(this.wakeupArgs, connectionOptions.wakeupArgs) && Intrinsics.areEqual(this.connectionArgs, connectionOptions.connectionArgs);
    }

    public final ConnectionArgs getConnectionArgs() {
        return this.connectionArgs;
    }

    public final ConnectionType getConnectionType() {
        return this.connectionType;
    }

    public final PairAction getPairAction() {
        return this.pairAction;
    }

    public final Wakeup getWakeupArgs() {
        return this.wakeupArgs;
    }

    public int hashCode() {
        int iHashCode = (this.pairAction.hashCode() + (this.connectionType.hashCode() * 31)) * 31;
        Wakeup wakeup = this.wakeupArgs;
        int iHashCode2 = (iHashCode + (wakeup == null ? 0 : wakeup.hashCode())) * 31;
        ConnectionArgs connectionArgs = this.connectionArgs;
        return iHashCode2 + (connectionArgs != null ? connectionArgs.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbCarambola = carambola.carambola("ConnectionOptions(connectionType=");
        sbCarambola.append(this.connectionType);
        sbCarambola.append(", pairAction=");
        sbCarambola.append(this.pairAction);
        sbCarambola.append(", wakeupArgs=");
        sbCarambola.append(this.wakeupArgs);
        sbCarambola.append(", connectionArgs=");
        sbCarambola.append(this.connectionArgs);
        sbCarambola.append(')');
        return sbCarambola.toString();
    }

    public ConnectionOptions(ConnectionType connectionType) {
        this(connectionType, null, null, null, 14, null);
    }

    public ConnectionOptions(ConnectionType connectionType, PairAction pairAction) {
        this(connectionType, pairAction, null, null, 12, null);
    }

    public ConnectionOptions(ConnectionType connectionType, PairAction pairAction, Wakeup wakeup) {
        this(connectionType, pairAction, wakeup, null, 8, null);
    }

    public ConnectionOptions(ConnectionType connectionType, PairAction pairAction, Wakeup wakeup, ConnectionArgs connectionArgs) {
        this.connectionType = connectionType;
        this.pairAction = pairAction;
        this.wakeupArgs = wakeup;
        this.connectionArgs = connectionArgs;
    }

    public ConnectionOptions() {
        this(null, null, null, null, 15, null);
    }
}
