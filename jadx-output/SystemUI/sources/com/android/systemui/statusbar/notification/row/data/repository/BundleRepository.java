package com.android.systemui.statusbar.notification.row.data.repository;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BundleRepository {
    public final int bundleIcon;
    public final int bundleType;
    private final String summaryText;
    private final Integer summaryTextRes;
    public final int titleText;
    private final MutableState numberOfChildren$delegate = SnapshotStateKt.mutableStateOf(0, SnapshotStateKt.structuralEqualityPolicy());
    private MutableStateFlow appDataList = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
    private final MutableState state$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
    private final MutableState lastCollapseTime$delegate = SnapshotStateKt.mutableStateOf(0L, SnapshotStateKt.structuralEqualityPolicy());

    public BundleRepository(int i, int i2, Integer num, String str, int i3) {
        this.titleText = i;
        this.bundleIcon = i2;
        this.summaryTextRes = num;
        this.summaryText = str;
        this.bundleType = i3;
    }

    public final MutableStateFlow getAppDataList() {
        return this.appDataList;
    }

    public final int getBundleIcon() {
        return this.bundleIcon;
    }

    public final int getBundleType() {
        return this.bundleType;
    }

    public final long getLastCollapseTime() {
        return ((Number) this.lastCollapseTime$delegate.getValue()).longValue();
    }

    public final Integer getNumberOfChildren() {
        return (Integer) this.numberOfChildren$delegate.getValue();
    }

    public final MutableSceneTransitionLayoutState getState() {
        return (MutableSceneTransitionLayoutState) this.state$delegate.getValue();
    }

    public final String getSummaryText() {
        return this.summaryText;
    }

    public final Integer getSummaryTextRes() {
        return this.summaryTextRes;
    }

    public final int getTitleText() {
        return this.titleText;
    }

    public final void setAppDataList(MutableStateFlow mutableStateFlow) {
        this.appDataList = mutableStateFlow;
    }

    public final void setLastCollapseTime(long j) {
        this.lastCollapseTime$delegate.setValue(Long.valueOf(j));
    }

    public final void setNumberOfChildren(Integer num) {
        this.numberOfChildren$delegate.setValue(num);
    }

    public final void setState(MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState) {
        this.state$delegate.setValue(mutableSceneTransitionLayoutState);
    }
}
