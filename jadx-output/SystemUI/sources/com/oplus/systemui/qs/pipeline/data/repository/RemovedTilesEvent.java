package com.oplus.systemui.qs.pipeline.data.repository;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RemovedTilesEvent {
    private final List<String> tileSpecs;
    public final int userId;

    public RemovedTilesEvent(int i, List<String> list) {
        this.userId = i;
        this.tileSpecs = list;
    }

    public final List<String> component2() {
        return this.tileSpecs;
    }

    public final RemovedTilesEvent copy(int i, List<String> list) {
        return new RemovedTilesEvent(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemovedTilesEvent)) {
            return false;
        }
        RemovedTilesEvent removedTilesEvent = (RemovedTilesEvent) obj;
        return this.userId == removedTilesEvent.userId && Intrinsics.areEqual(this.tileSpecs, removedTilesEvent.tileSpecs);
    }

    public final List<String> getTileSpecs() {
        return this.tileSpecs;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int hashCode() {
        return this.tileSpecs.hashCode() + (Integer.hashCode(this.userId) * 31);
    }

    public String toString() {
        return "RemovedTilesEvent(userId=" + this.userId + ", tileSpecs=" + this.tileSpecs + ")";
    }
}
