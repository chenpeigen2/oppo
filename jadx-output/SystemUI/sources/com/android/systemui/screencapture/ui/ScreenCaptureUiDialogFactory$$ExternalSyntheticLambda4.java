package com.android.systemui.screencapture.ui;

import androidx.compose.animation.core.Transition;
import com.android.systemui.screencapture.ui.viewmodel.ScreenCaptureUiDialogViewModel;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenCaptureUiDialogFactory$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ ScreenCaptureUiDialogViewModel f$0;
    public /* synthetic */ Transition f$1;
    public /* synthetic */ SystemUIDialog f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ScreenCaptureUiDialogViewModel screenCaptureUiDialogViewModel = this.f$0;
        Transition transition = this.f$1;
        SystemUIDialog systemUIDialog = this.f$2;
        if (screenCaptureUiDialogViewModel.isDismissed && ScreenCaptureUiDialogFactoryKt.access$isIdle(transition)) {
            systemUIDialog.setDismissOverride(null);
            systemUIDialog.dismissWithoutAnimation();
        }
        return Unit.INSTANCE;
    }
}
