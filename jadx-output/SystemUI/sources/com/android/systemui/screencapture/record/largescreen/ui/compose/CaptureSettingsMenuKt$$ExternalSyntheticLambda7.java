package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.runtime.MutableState;
import com.android.systemui.screencapture.record.ui.viewmodel.ScreenCaptureRecordParametersViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CaptureSettingsMenuKt$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((ScreenCaptureRecordParametersViewModel) obj2).setShouldShowTaps(((Boolean) obj).booleanValue());
                break;
            case 1:
                ((ScreenCaptureRecordParametersViewModel) obj2).setShouldShowFrontCamera(((Boolean) obj).booleanValue());
                break;
            case 2:
                ((ScreenCaptureRecordParametersViewModel) obj2).setShouldRecordDevice(((Boolean) obj).booleanValue());
                break;
            case 3:
                ((ScreenCaptureRecordParametersViewModel) obj2).setShouldRecordMicrophone(((Boolean) obj).booleanValue());
                break;
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((MutableState) obj2).setValue(bool);
                break;
        }
        return Unit.INSTANCE;
    }
}
