package com.android.systemui.statusbar.events.data.repository;

import com.android.systemui.statusbar.events.SystemStatusAnimationScheduler;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SystemStatusEventAnimationRepositoryImpl implements SystemStatusEventAnimationRepository {
    private final StateFlow animationState;

    public SystemStatusEventAnimationRepositoryImpl(SystemStatusAnimationScheduler systemStatusAnimationScheduler) {
        this.animationState = systemStatusAnimationScheduler.getAnimationState();
    }

    @Override // com.android.systemui.statusbar.events.data.repository.SystemStatusEventAnimationRepository
    public StateFlow getAnimationState() {
        return this.animationState;
    }
}
