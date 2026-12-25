package com.android.systemui.screencapture.data.repository;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.sync.Mutex;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ComponentContext {
    private final Mutex mutex;
    private final MutableStateFlow state;

    public ComponentContext(Mutex mutex, MutableStateFlow mutableStateFlow) {
        this.mutex = mutex;
        this.state = mutableStateFlow;
    }

    public final Mutex component1() {
        return this.mutex;
    }

    public final MutableStateFlow component2() {
        return this.state;
    }

    public final ComponentContext copy(Mutex mutex, MutableStateFlow mutableStateFlow) {
        return new ComponentContext(mutex, mutableStateFlow);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComponentContext)) {
            return false;
        }
        ComponentContext componentContext = (ComponentContext) obj;
        return Intrinsics.areEqual(this.mutex, componentContext.mutex) && Intrinsics.areEqual(this.state, componentContext.state);
    }

    public final Mutex getMutex() {
        return this.mutex;
    }

    public final MutableStateFlow getState() {
        return this.state;
    }

    public final int hashCode() {
        return this.state.hashCode() + (this.mutex.hashCode() * 31);
    }

    public String toString() {
        return "ComponentContext(mutex=" + this.mutex + ", state=" + this.state + ")";
    }
}
