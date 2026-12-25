package com.android.systemui.kairos.internal;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ActivationResult {
    private final NodeConnection connection;
    public final boolean needsEval;

    public ActivationResult(NodeConnection nodeConnection, boolean z) {
        this.connection = nodeConnection;
        this.needsEval = z;
    }

    public final NodeConnection component1() {
        return this.connection;
    }

    public final ActivationResult copy(NodeConnection nodeConnection, boolean z) {
        return new ActivationResult(nodeConnection, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivationResult)) {
            return false;
        }
        ActivationResult activationResult = (ActivationResult) obj;
        return Intrinsics.areEqual(this.connection, activationResult.connection) && this.needsEval == activationResult.needsEval;
    }

    public final NodeConnection getConnection() {
        return this.connection;
    }

    public final boolean getNeedsEval() {
        return this.needsEval;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.needsEval) + (this.connection.hashCode() * 31);
    }

    public String toString() {
        return "ActivationResult(connection=" + this.connection + ", needsEval=" + this.needsEval + ")";
    }
}
