package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmallScreenCaptureRecordContent$$ExternalSyntheticLambda14 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SmallScreenCaptureRecordViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        SmallScreenCaptureRecordViewModel smallScreenCaptureRecordViewModel = this.f$0;
        switch (i) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    smallScreenCaptureRecordViewModel.showSettings();
                } else {
                    smallScreenCaptureRecordViewModel.resetDetailsPopup();
                }
                break;
            case 1:
                smallScreenCaptureRecordViewModel.setMarkupEnabled(((Boolean) obj).booleanValue());
                break;
            case 2:
                if (((Boolean) obj).booleanValue()) {
                    smallScreenCaptureRecordViewModel.showCameraColorSelector();
                } else {
                    smallScreenCaptureRecordViewModel.resetDetailsPopup();
                }
                break;
            default:
                smallScreenCaptureRecordViewModel.getRecordDetailsTargetViewModel().selectTask((ScreenCaptureRecentTask) obj);
                smallScreenCaptureRecordViewModel.showSettings();
                break;
        }
        return Unit.INSTANCE;
    }
}
