package com.android.systemui.lifecycle;

import androidx.compose.runtime.State;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class Hydrator$StateDelegateProvider$provideDelegate$1 implements ReadOnlyProperty {
    public /* synthetic */ State $internalState;

    @Override // kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty kProperty) {
        return this.$internalState.getValue();
    }
}
