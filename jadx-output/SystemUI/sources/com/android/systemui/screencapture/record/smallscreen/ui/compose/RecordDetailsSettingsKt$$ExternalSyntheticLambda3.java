package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetViewModel;
import com.android.systemui.screencapture.record.ui.viewmodel.ScreenCaptureRecordParametersViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RecordDetailsSettingsKt$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HydratedActivatable f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        HydratedActivatable hydratedActivatable = this.f$0;
        switch (i) {
            case 0:
                ((ScreenCaptureRecordParametersViewModel) hydratedActivatable).setShouldRecordDevice(((Boolean) obj).booleanValue());
                break;
            case 1:
                ((ScreenCaptureRecordParametersViewModel) hydratedActivatable).setShouldRecordMicrophone(((Boolean) obj).booleanValue());
                break;
            case 2:
                ((ScreenCaptureRecordParametersViewModel) hydratedActivatable).setShouldShowFrontCamera(((Boolean) obj).booleanValue());
                break;
            case 3:
                ((ScreenCaptureRecordParametersViewModel) hydratedActivatable).setShouldShowTaps(((Boolean) obj).booleanValue());
                break;
            default:
                ((RecordDetailsTargetViewModel) hydratedActivatable).select$1(((Integer) obj).intValue());
                break;
        }
        return Unit.INSTANCE;
    }
}
