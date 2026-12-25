package com.android.systemui.statusbar.chips.ui.model;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MultipleOngoingActivityChipsModel {
    private final List<OngoingActivityChipModel.Active> active;
    private final List<OngoingActivityChipModel.Inactive> inactive;
    private final List<OngoingActivityChipModel.Active> overflow;

    public /* synthetic */ MultipleOngoingActivityChipsModel() {
        this(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public final List<OngoingActivityChipModel.Active> component1() {
        return this.active;
    }

    public final List<OngoingActivityChipModel.Active> component2() {
        return this.overflow;
    }

    public final List<OngoingActivityChipModel.Inactive> component3() {
        return this.inactive;
    }

    public final MultipleOngoingActivityChipsModel copy(List<OngoingActivityChipModel.Active> list, List<OngoingActivityChipModel.Active> list2, List<OngoingActivityChipModel.Inactive> list3) {
        return new MultipleOngoingActivityChipsModel(list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MultipleOngoingActivityChipsModel)) {
            return false;
        }
        MultipleOngoingActivityChipsModel multipleOngoingActivityChipsModel = (MultipleOngoingActivityChipsModel) obj;
        return Intrinsics.areEqual(this.active, multipleOngoingActivityChipsModel.active) && Intrinsics.areEqual(this.overflow, multipleOngoingActivityChipsModel.overflow) && Intrinsics.areEqual(this.inactive, multipleOngoingActivityChipsModel.inactive);
    }

    public final List<OngoingActivityChipModel.Active> getActive() {
        return this.active;
    }

    public final List<OngoingActivityChipModel.Inactive> getInactive() {
        return this.inactive;
    }

    public final List<OngoingActivityChipModel.Active> getOverflow() {
        return this.overflow;
    }

    public final int hashCode() {
        return this.inactive.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.active.hashCode() * 31, 31, this.overflow);
    }

    public String toString() {
        List<OngoingActivityChipModel.Active> list = this.active;
        List<OngoingActivityChipModel.Active> list2 = this.overflow;
        List<OngoingActivityChipModel.Inactive> list3 = this.inactive;
        StringBuilder sb = new StringBuilder("MultipleOngoingActivityChipsModel(active=");
        sb.append(list);
        sb.append(", overflow=");
        sb.append(list2);
        sb.append(", inactive=");
        return CarZone$$ExternalSyntheticOutline0.m(sb, list3, ")");
    }

    public MultipleOngoingActivityChipsModel(List<OngoingActivityChipModel.Active> list, List<OngoingActivityChipModel.Active> list2, List<OngoingActivityChipModel.Inactive> list3) {
        this.active = list;
        this.overflow = list2;
        this.inactive = list3;
    }
}
