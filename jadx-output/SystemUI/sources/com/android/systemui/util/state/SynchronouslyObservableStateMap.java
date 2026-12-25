package com.android.systemui.util.state;

import com.android.compose.animation.scene.ContentKey;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SynchronouslyObservableStateMap implements ObservableState {
    private final SynchronouslyObservableState internalState;
    private final Function1 selector;
    private final Map<Object, Object> valuesMap = new LinkedHashMap();

    public SynchronouslyObservableStateMap(Function1 function1) {
        this.selector = function1;
        this.internalState = new SynchronouslyObservableState(function1.invoke(MapsKt__MapsKt.emptyMap()));
    }

    @Override // com.android.systemui.util.state.ObservableState
    public Object getValue() {
        return this.internalState.getValue();
    }

    @Override // com.android.systemui.util.state.ObservableState
    public DisposableHandle observe(boolean z, Function1 function1) {
        return this.internalState.observe(z, function1);
    }

    public final void remove(ContentKey contentKey) {
        this.valuesMap.remove(contentKey);
        this.internalState.setValue(this.selector.invoke(this.valuesMap));
    }

    public final void set(ContentKey contentKey, Object obj) {
        this.valuesMap.put(contentKey, obj);
        this.internalState.setValue(this.selector.invoke(this.valuesMap));
    }

    public String toString() {
        return "StateMap(value:" + getValue() + " storedValues:" + this.valuesMap + ")";
    }
}
