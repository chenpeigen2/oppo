package com.android.systemui.statusbar.quickactions.av.shared.model;

import com.android.systemui.statusbar.quickactions.av.shared.model.SensorActivityModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AvControlsChipModel {
    private final List<SensorAccess> sensorAccessList;
    private final SensorActivityModel sensorActivityModel;

    public /* synthetic */ AvControlsChipModel(SensorActivityModel.Inactive inactive, int i) {
        this((i & 1) != 0 ? SensorActivityModel.Inactive.INSTANCE : inactive, (List<SensorAccess>) CollectionsKt__CollectionsKt.emptyList());
    }

    public final SensorActivityModel component1() {
        return this.sensorActivityModel;
    }

    public final List<SensorAccess> component2() {
        return this.sensorAccessList;
    }

    public final AvControlsChipModel copy(SensorActivityModel sensorActivityModel, List<SensorAccess> list) {
        return new AvControlsChipModel(sensorActivityModel, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AvControlsChipModel)) {
            return false;
        }
        AvControlsChipModel avControlsChipModel = (AvControlsChipModel) obj;
        return Intrinsics.areEqual(this.sensorActivityModel, avControlsChipModel.sensorActivityModel) && Intrinsics.areEqual(this.sensorAccessList, avControlsChipModel.sensorAccessList);
    }

    public final List<SensorAccess> getSensorAccessList() {
        return this.sensorAccessList;
    }

    public final SensorActivityModel getSensorActivityModel() {
        return this.sensorActivityModel;
    }

    public final int hashCode() {
        return this.sensorAccessList.hashCode() + (this.sensorActivityModel.hashCode() * 31);
    }

    public String toString() {
        return "AvControlsChipModel(sensorActivityModel=" + this.sensorActivityModel + ", sensorAccessList=" + this.sensorAccessList + ")";
    }

    public AvControlsChipModel(SensorActivityModel sensorActivityModel, List<SensorAccess> list) {
        this.sensorActivityModel = sensorActivityModel;
        this.sensorAccessList = list;
    }
}
