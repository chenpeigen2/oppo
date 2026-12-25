package com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.algsession;

import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class StepStatus implements IStepStatus {
    public final int index;
    private final List<TileConfig> tiles;

    public StepStatus(List<TileConfig> list, int i) {
        this.tiles = list;
        this.index = i;
    }

    public final List<TileConfig> component1() {
        return this.tiles;
    }

    public final StepStatus copy(List<TileConfig> list, int i) {
        return new StepStatus(list, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StepStatus)) {
            return false;
        }
        StepStatus stepStatus = (StepStatus) obj;
        return Intrinsics.areEqual(this.tiles, stepStatus.tiles) && this.index == stepStatus.index;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.algsession.IStepStatus
    public int getIndex() {
        return this.index;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.algsession.IStepStatus
    public List<TileConfig> getTiles() {
        return this.tiles;
    }

    public final int hashCode() {
        return Integer.hashCode(this.index) + (this.tiles.hashCode() * 31);
    }

    public String toString() {
        return "StepStatus(tiles=" + this.tiles + ", index=" + this.index + ")";
    }
}
