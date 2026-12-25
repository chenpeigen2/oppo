package com.android.systemui.brightness.ui.compose;

import androidx.compose.runtime.MutableState;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BrightnessSliderKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BrightnessSliderViewModel f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ MutableState f$2;

    public /* synthetic */ BrightnessSliderKt$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                BrightnessSliderViewModel brightnessSliderViewModel = this.f$0;
                CoroutineScope coroutineScope = (CoroutineScope) this.f$1;
                MutableState mutableState = this.f$2;
                int iIntValue = ((Integer) obj).intValue();
                brightnessSliderViewModel.setIsDragging(true);
                mutableState.setValue(Boolean.TRUE);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new BrightnessSliderKt$BrightnessSliderContainer$4$5$1$1(brightnessSliderViewModel, iIntValue, null), 7);
                return Unit.INSTANCE;
            case 1:
                BrightnessSliderViewModel brightnessSliderViewModel2 = this.f$0;
                CoroutineScope coroutineScope2 = (CoroutineScope) this.f$1;
                MutableState mutableState2 = this.f$2;
                int iIntValue2 = ((Integer) obj).intValue();
                brightnessSliderViewModel2.setIsDragging(false);
                mutableState2.setValue(Boolean.FALSE);
                CoroutineTracingKt.launchTraced$default(coroutineScope2, null, null, null, new BrightnessSliderKt$BrightnessSliderContainer$4$6$1$1(brightnessSliderViewModel2, iIntValue2, null), 7);
                return Unit.INSTANCE;
            default:
                MutableState mutableState3 = this.f$2;
                BrightnessSliderViewModel brightnessSliderViewModel3 = this.f$0;
                MutableState mutableState4 = (MutableState) this.f$1;
                mutableState3.setValue(Boolean.TRUE);
                BrightnessSliderKt$BrightnessSliderContainer$lambda$52$lambda$51$$inlined$onDispose$1 brightnessSliderKt$BrightnessSliderContainer$lambda$52$lambda$51$$inlined$onDispose$1 = new BrightnessSliderKt$BrightnessSliderContainer$lambda$52$lambda$51$$inlined$onDispose$1();
                brightnessSliderKt$BrightnessSliderContainer$lambda$52$lambda$51$$inlined$onDispose$1.$viewModel$inlined = brightnessSliderViewModel3;
                brightnessSliderKt$BrightnessSliderContainer$lambda$52$lambda$51$$inlined$onDispose$1.$dragging$delegate$inlined = mutableState4;
                brightnessSliderKt$BrightnessSliderContainer$lambda$52$lambda$51$$inlined$onDispose$1.$enabled$delegate$inlined = mutableState3;
                VarHandle.storeStoreFence();
                return brightnessSliderKt$BrightnessSliderContainer$lambda$52$lambda$51$$inlined$onDispose$1;
        }
    }
}
