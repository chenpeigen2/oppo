package com.android.systemui.screencapture.record.smallscreen.shared.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SmallScreenRecordTargetsModel {
    private final List<RecordDetailsTargetModel> items;
    public final int selectedIndex;

    /* JADX WARN: Multi-variable type inference failed */
    public SmallScreenRecordTargetsModel(List<? extends RecordDetailsTargetModel> list, int i) {
        this.items = list;
        this.selectedIndex = i;
        if (list.isEmpty()) {
            Path$$ExternalSyntheticBUOutline0.m("items can't be empty");
            throw null;
        }
        int size = list.size();
        if (i < 0 || i >= size) {
            Path$$ExternalSyntheticBUOutline0.m("selectedIndex is out of items bounds");
            throw null;
        }
    }

    public final List<RecordDetailsTargetModel> component1() {
        return this.items;
    }

    public final SmallScreenRecordTargetsModel copy(List<? extends RecordDetailsTargetModel> list, int i) {
        return new SmallScreenRecordTargetsModel(list, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SmallScreenRecordTargetsModel)) {
            return false;
        }
        SmallScreenRecordTargetsModel smallScreenRecordTargetsModel = (SmallScreenRecordTargetsModel) obj;
        return Intrinsics.areEqual(this.items, smallScreenRecordTargetsModel.items) && this.selectedIndex == smallScreenRecordTargetsModel.selectedIndex;
    }

    public final List<RecordDetailsTargetModel> getItems() {
        return this.items;
    }

    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public final int hashCode() {
        return Integer.hashCode(this.selectedIndex) + (this.items.hashCode() * 31);
    }

    public String toString() {
        return "SmallScreenRecordTargetsModel(items=" + this.items + ", selectedIndex=" + this.selectedIndex + ")";
    }
}
