package com.android.systemui.kairos.internal;

import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BuildScopeImplKt {
    public static final BuildScopeImpl access$reenterBuildScope(EvalScope evalScope, BuildScopeImpl buildScopeImpl, CoroutineScope coroutineScope) {
        return new BuildScopeImpl(buildScopeImpl.getNameData(), buildScopeImpl.getCreatedEpoch(), new StateScopeImpl(buildScopeImpl.getStateScope().getNameData(), buildScopeImpl.getStateScope().getCreatedEpoch(), evalScope, buildScopeImpl.getStateScope().getDeathSignalLazy()), coroutineScope);
    }
}
