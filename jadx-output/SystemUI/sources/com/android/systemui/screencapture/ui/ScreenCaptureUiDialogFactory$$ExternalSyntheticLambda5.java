package com.android.systemui.screencapture.ui;

import androidx.compose.animation.core.Transition;
import com.android.systemui.screencapture.ui.viewmodel.ScreenCaptureUiViewModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenCaptureUiDialogFactory$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ Transition f$0;
    public /* synthetic */ ScreenCaptureUiViewModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Transition transition = this.f$0;
        ScreenCaptureUiViewModel screenCaptureUiViewModel = this.f$1;
        if (ScreenCaptureUiDialogFactoryKt.access$isIdle(transition)) {
            screenCaptureUiViewModel.onFinishedChangingVisibility();
        }
        return new ScreenCaptureUiDialogFactory$DialogContent$lambda$16$lambda$15$$inlined$onDispose$1(1);
    }
}
