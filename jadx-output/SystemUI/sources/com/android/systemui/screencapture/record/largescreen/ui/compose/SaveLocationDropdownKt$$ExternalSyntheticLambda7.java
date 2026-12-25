package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.runtime.MutableState;
import com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureToolbarViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SaveLocationDropdownKt$$ExternalSyntheticLambda7 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PreCaptureToolbarViewModel f$0;
    public /* synthetic */ MutableState f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                PreCaptureToolbarViewModel preCaptureToolbarViewModel = this.f$0;
                MutableState mutableState = this.f$1;
                preCaptureToolbarViewModel.setCustomSaveLocationActiveStatus(false);
                mutableState.setValue(Boolean.FALSE);
                break;
            default:
                PreCaptureToolbarViewModel preCaptureToolbarViewModel2 = this.f$0;
                MutableState mutableState2 = this.f$1;
                preCaptureToolbarViewModel2.setCustomSaveLocationActiveStatus(true);
                mutableState2.setValue(Boolean.FALSE);
                break;
        }
        return Unit.INSTANCE;
    }
}
