package com.android.systemui.settings.brightness;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.brightness.ui.compose.BrightnessSliderDimensions;
import com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ComposeDialogComposableProviderKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ BrightnessSliderViewModel.Factory f$0;
    public /* synthetic */ BrightnessSliderDimensions f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        ComposeDialogComposableProviderKt.BrightnessSliderForDialog(this.f$0, this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
        return Unit.INSTANCE;
    }
}
