package com.android.systemui.qs.ui.composable;

import androidx.compose.runtime.MutableState;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsContentKt$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ MutableState f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableState mutableState = this.f$0;
        mutableState.setValue(Boolean.TRUE);
        QuickSettingsContentKt$QuickSettingsContent$lambda$18$lambda$14$lambda$13$$inlined$onStopOrDispose$1 quickSettingsContentKt$QuickSettingsContent$lambda$18$lambda$14$lambda$13$$inlined$onStopOrDispose$1 = new QuickSettingsContentKt$QuickSettingsContent$lambda$18$lambda$14$lambda$13$$inlined$onStopOrDispose$1();
        quickSettingsContentKt$QuickSettingsContent$lambda$18$lambda$14$lambda$13$$inlined$onStopOrDispose$1.$listening$delegate$inlined = mutableState;
        VarHandle.storeStoreFence();
        return quickSettingsContentKt$QuickSettingsContent$lambda$18$lambda$14$lambda$13$$inlined$onStopOrDispose$1;
    }
}
