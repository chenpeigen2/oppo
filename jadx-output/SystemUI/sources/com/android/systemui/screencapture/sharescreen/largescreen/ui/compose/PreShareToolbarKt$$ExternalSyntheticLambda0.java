package com.android.systemui.screencapture.sharescreen.largescreen.ui.compose;

import com.android.systemui.screencapture.common.shared.model.ScreenCaptureTarget;
import com.android.systemui.screencapture.sharescreen.ui.viewmodel.ScreenCaptureShareScreenViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PreShareToolbarKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenCaptureShareScreenViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        ScreenCaptureShareScreenViewModel screenCaptureShareScreenViewModel = this.f$0;
        switch (i) {
            case 0:
                screenCaptureShareScreenViewModel.setTargetViewModel(new ScreenCaptureTarget.AppContent(0));
                break;
            case 1:
                screenCaptureShareScreenViewModel.setTargetViewModel(new ScreenCaptureTarget.App(0, 0));
                break;
            case 2:
                screenCaptureShareScreenViewModel.setTargetViewModel(new ScreenCaptureTarget.Fullscreen(0));
                break;
            default:
                screenCaptureShareScreenViewModel.onShareClicked();
                break;
        }
        return Unit.INSTANCE;
    }
}
