package com.android.systemui.shade;

import dagger.internal.Factory;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ShadeDisplayAwareModule_ProvideShadeDisplayAwareCoroutineScopeFactory implements Factory {
    public static CoroutineScope provideShadeDisplayAwareCoroutineScope(CoroutineContext coroutineContext) {
        CoroutineScope coroutineScopeProvideShadeDisplayAwareCoroutineScope = ShadeDisplayAwareModule.INSTANCE.provideShadeDisplayAwareCoroutineScope(coroutineContext);
        coroutineScopeProvideShadeDisplayAwareCoroutineScope.getClass();
        return coroutineScopeProvideShadeDisplayAwareCoroutineScope;
    }
}
