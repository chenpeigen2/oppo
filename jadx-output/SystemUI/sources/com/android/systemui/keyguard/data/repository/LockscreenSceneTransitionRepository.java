package com.android.systemui.keyguard.data.repository;

import com.android.systemui.keyguard.shared.model.KeyguardState;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LockscreenSceneTransitionRepository {
    public static final Companion Companion = new Companion();
    private static final KeyguardState DEFAULT_STATE = KeyguardState.LOCKSCREEN;
    private final MutableStateFlow nextLockscreenTargetState = StateFlowKt.MutableStateFlow(null);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public final KeyguardState getDEFAULT_STATE() {
            return LockscreenSceneTransitionRepository.DEFAULT_STATE;
        }
    }

    public final MutableStateFlow getNextLockscreenTargetState() {
        return this.nextLockscreenTargetState;
    }
}
