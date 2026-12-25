package com.android.systemui.keyguard.ui.binder;

import com.android.systemui.deviceentry.ui.view.UdfpsAccessibilityOverlayOverlappingTouchHandlingView;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class KeyguardTouchViewBinder$bind$1$1$3$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ UdfpsAccessibilityOverlayOverlappingTouchHandlingView f$0;
    public /* synthetic */ KeyguardTouchHandlingViewModel f$1;
    public /* synthetic */ MutableStateFlow f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView = this.f$0;
        KeyguardTouchHandlingViewModel keyguardTouchHandlingViewModel = this.f$1;
        MutableStateFlow mutableStateFlow = this.f$2;
        udfpsAccessibilityOverlayOverlappingTouchHandlingView.setLongPressHandlingEnabled(keyguardTouchHandlingViewModel.isLongPressHandlingEnabled());
        udfpsAccessibilityOverlayOverlappingTouchHandlingView.setDoublePressHandlingEnabled(keyguardTouchHandlingViewModel.isDoubleTapHandlingEnabled());
        mutableStateFlow.setValue(Boolean.valueOf(keyguardTouchHandlingViewModel.isLongPressHandlingEnabled()));
        return Unit.INSTANCE;
    }
}
