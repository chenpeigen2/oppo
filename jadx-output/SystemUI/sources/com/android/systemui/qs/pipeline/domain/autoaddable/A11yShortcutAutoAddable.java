package com.android.systemui.qs.pipeline.domain.autoaddable;

import android.content.ComponentName;
import com.android.systemui.accessibility.data.repository.AccessibilityQsShortcutsRepository;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.qs.pipeline.domain.model.AutoAddTracking;
import com.android.systemui.qs.pipeline.domain.model.AutoAddable;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class A11yShortcutAutoAddable implements AutoAddable {
    private final AccessibilityQsShortcutsRepository a11yQsShortcutsRepository;
    private final AutoAddTracking.Always autoAddTracking = AutoAddTracking.Always.INSTANCE;
    private final CoroutineDispatcher bgDispatcher;
    private final ComponentName componentName;
    private final String description;
    private final TileSpec spec;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        A11yShortcutAutoAddable create(TileSpec tileSpec, ComponentName componentName);
    }

    public A11yShortcutAutoAddable(AccessibilityQsShortcutsRepository accessibilityQsShortcutsRepository, CoroutineDispatcher coroutineDispatcher, TileSpec tileSpec, ComponentName componentName) {
        this.a11yQsShortcutsRepository = accessibilityQsShortcutsRepository;
        this.bgDispatcher = coroutineDispatcher;
        this.spec = tileSpec;
        this.componentName = componentName;
        this.description = "A11yShortcutAutoAddableSetting: " + tileSpec + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + componentName + " (" + getAutoAddTracking() + ")";
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public Flow autoAddSignal(int i) {
        SharedFlow sharedFlowA11yQsShortcutTargets = this.a11yQsShortcutsRepository.a11yQsShortcutTargets(i);
        A11yShortcutAutoAddable$autoAddSignal$$inlined$map$1 a11yShortcutAutoAddable$autoAddSignal$$inlined$map$1 = new A11yShortcutAutoAddable$autoAddSignal$$inlined$map$1(0);
        a11yShortcutAutoAddable$autoAddSignal$$inlined$map$1.$this_unsafeTransform$inlined = sharedFlowA11yQsShortcutTargets;
        a11yShortcutAutoAddable$autoAddSignal$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.filterNotNull(a11yShortcutAutoAddable$autoAddSignal$$inlined$map$1));
        A11yShortcutAutoAddable$autoAddSignal$$inlined$map$1 a11yShortcutAutoAddable$autoAddSignal$$inlined$map$12 = new A11yShortcutAutoAddable$autoAddSignal$$inlined$map$1(1);
        a11yShortcutAutoAddable$autoAddSignal$$inlined$map$12.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        a11yShortcutAutoAddable$autoAddSignal$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(a11yShortcutAutoAddable$autoAddSignal$$inlined$map$12, this.bgDispatcher);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof A11yShortcutAutoAddable)) {
            return false;
        }
        A11yShortcutAutoAddable a11yShortcutAutoAddable = (A11yShortcutAutoAddable) obj;
        return Intrinsics.areEqual(this.spec, a11yShortcutAutoAddable.spec) && Intrinsics.areEqual(this.componentName, a11yShortcutAutoAddable.componentName);
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public String getDescription() {
        return this.description;
    }

    public final int hashCode() {
        return Objects.hash(this.spec, this.componentName);
    }

    public String toString() {
        return getDescription();
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public AutoAddTracking.Always getAutoAddTracking() {
        return this.autoAddTracking;
    }
}
