package com.android.systemui.keyguard.ui.composable.elements;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class IndicationAreaElementProvider$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ DisposableHandle f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DisposableHandle disposableHandle = this.f$0;
        if (disposableHandle != null) {
            disposableHandle.dispose();
        }
        return Unit.INSTANCE;
    }
}
