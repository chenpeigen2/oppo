package com.android.wm.shell.hierarchy.properties;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.window.TransitionInfo;
import com.android.wm.shell.dagger.hierarchy.WmSyncedProperty;
import com.android.wm.shell.hierarchy.updates.HierarchyChangeFlags;
import com.android.wm.shell.transition.FocusTransitionObserver;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RootContainerProperties extends ContainerProperties {
    private final DeviceState deviceState;
    private final FocusState focusState;
    private final FocusTransitionObserver focusTransitionObserver;
    private final UserState userState;

    public RootContainerProperties() {
        super(0, 1, null);
        this.focusState = new FocusState();
        this.userState = new UserState();
        this.deviceState = new DeviceState();
        this.focusTransitionObserver = new FocusTransitionObserver();
    }

    @WmSyncedProperty
    public static /* synthetic */ void getFocusState$annotations() {
    }

    @Override // com.android.wm.shell.hierarchy.properties.ContainerProperties
    public RootContainerProperties copy() {
        RootContainerProperties rootContainerProperties = new RootContainerProperties();
        rootContainerProperties.copyFrom(this);
        return rootContainerProperties;
    }

    @Override // com.android.wm.shell.hierarchy.properties.ContainerProperties
    public void copyFrom(ContainerProperties containerProperties) {
        RootContainerProperties rootContainerProperties = (RootContainerProperties) containerProperties;
        this.focusState.copyFrom(rootContainerProperties.focusState);
        this.userState.copyFrom(rootContainerProperties.userState);
        this.deviceState.copyFrom(rootContainerProperties.deviceState);
        super.copyFrom(containerProperties);
    }

    @Override // com.android.wm.shell.hierarchy.properties.ContainerProperties
    public void diff(ContainerProperties containerProperties, HierarchyChangeFlags hierarchyChangeFlags) {
        super.diff(containerProperties, hierarchyChangeFlags);
        RootContainerProperties rootContainerProperties = (RootContainerProperties) containerProperties;
        this.focusState.diff(rootContainerProperties.focusState, hierarchyChangeFlags);
        this.userState.diff(rootContainerProperties.userState, hierarchyChangeFlags);
        this.deviceState.diff(rootContainerProperties.deviceState, hierarchyChangeFlags);
    }

    public final DeviceState getDeviceState() {
        return this.deviceState;
    }

    public final FocusState getFocusState() {
        return this.focusState;
    }

    @Override // com.android.wm.shell.hierarchy.properties.ContainerProperties
    public String getTypeName() {
        return "Root";
    }

    public final UserState getUserState() {
        return this.userState;
    }

    @Override // com.android.wm.shell.hierarchy.properties.ContainerProperties
    public String propsToString() {
        return CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(super.propsToString(), " | ", CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt__CollectionsKt.listOf(this.userState, this.focusState, this.deviceState), " ", null, null, null, 62));
    }

    public final void updateFromTransition(TransitionInfo transitionInfo) {
        this.focusTransitionObserver.updateFocusState(transitionInfo);
        this.focusState.setGloballyFocusedDisplayId(this.focusTransitionObserver.getGloballyFocusedDisplayId());
        this.focusState.setGloballyFocusedTaskId(this.focusTransitionObserver.getGloballyFocusedTaskId());
        this.focusTransitionObserver.setFocusedTaskIdsPerDisplay(this.focusState.getPerDisplayFocusedTaskId());
    }
}
