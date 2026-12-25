package com.android.compose.animation;

import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.MutableState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ExpandableControllerKt$rememberExpandableController_T042LqI$lambda$9$lambda$8$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ ExpandableController $controller$inlined;
    public /* synthetic */ MutableState $isComposed$delegate$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$isComposed$delegate$inlined.setValue(Boolean.FALSE);
        ((ExpandableControllerImpl) this.$controller$inlined).onDispose();
    }
}
