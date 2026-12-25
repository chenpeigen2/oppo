package com.android.systemui.accessibility.domain.interactor;

import com.android.systemui.CoreStartable;
import com.android.systemui.accessibility.data.repository.SystemActionsRepository;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SystemActionsInteractor implements CoreStartable {
    private final CoroutineScope backgroundScope;
    private final Flow isShadeShowingOverHome;
    private final SystemActionsRepository systemActionsRepository;

    public SystemActionsInteractor(SystemActionsRepository systemActionsRepository, CoroutineScope coroutineScope, ShadeInteractor shadeInteractor, DeviceEntryInteractor deviceEntryInteractor) {
        this.systemActionsRepository = systemActionsRepository;
        this.backgroundScope = coroutineScope;
        this.isShadeShowingOverHome = FlowKt.distinctUntilChanged(FlowKt.combine(shadeInteractor.isAnyExpanded(), deviceEntryInteractor.isDeviceEntered(), new SystemActionsInteractor$isShadeShowingOverHome$1(3, null)));
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
