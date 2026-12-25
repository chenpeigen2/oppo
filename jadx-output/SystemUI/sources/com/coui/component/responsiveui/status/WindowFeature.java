package com.coui.component.responsiveui.status;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.window.layout.DisplayFeature;
import androidx.window.layout.FoldingFeature;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WindowFeature {
    private final List<DisplayFeature> displayFeatureList;
    private final List<FoldingFeature> foldingFeatureList;

    public /* synthetic */ WindowFeature(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WindowFeature copy$default(WindowFeature windowFeature, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = windowFeature.displayFeatureList;
        }
        if ((i & 2) != 0) {
            list2 = windowFeature.foldingFeatureList;
        }
        return windowFeature.copy(list, list2);
    }

    public final List<DisplayFeature> component1() {
        return this.displayFeatureList;
    }

    public final List<FoldingFeature> component2() {
        return this.foldingFeatureList;
    }

    public final WindowFeature copy(List<? extends DisplayFeature> list, List<? extends FoldingFeature> list2) {
        return new WindowFeature(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowFeature)) {
            return false;
        }
        WindowFeature windowFeature = (WindowFeature) obj;
        return Intrinsics.areEqual(this.displayFeatureList, windowFeature.displayFeatureList) && Intrinsics.areEqual(this.foldingFeatureList, windowFeature.foldingFeatureList);
    }

    public final List<DisplayFeature> getDisplayFeatureList() {
        return this.displayFeatureList;
    }

    public final List<FoldingFeature> getFoldingFeatureList() {
        return this.foldingFeatureList;
    }

    public int hashCode() {
        return this.foldingFeatureList.hashCode() + (this.displayFeatureList.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("WindowFeature { displayFeature = ");
        sb.append(this.displayFeatureList);
        sb.append(", foldingFeature = ");
        return CarZone$$ExternalSyntheticOutline0.m(sb, this.foldingFeatureList, " }");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WindowFeature(List<? extends DisplayFeature> list, List<? extends FoldingFeature> list2) {
        this.displayFeatureList = list;
        this.foldingFeatureList = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WindowFeature() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
