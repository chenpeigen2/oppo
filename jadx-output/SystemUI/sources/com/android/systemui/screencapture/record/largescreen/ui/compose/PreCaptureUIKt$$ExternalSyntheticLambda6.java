package com.android.systemui.screencapture.record.largescreen.ui.compose;

import android.app.ActivityManager;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.focus.FocusStateImpl;
import com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PreCaptureUIKt$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ PreCaptureViewModel f$0;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PreCaptureViewModel preCaptureViewModel = this.f$0;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.f$1;
        if (((FocusStateImpl) ((FocusState) obj)).isFocused()) {
            preCaptureViewModel.focusTask(runningTaskInfo);
        } else {
            preCaptureViewModel.unfocusTask(runningTaskInfo);
        }
        return Unit.INSTANCE;
    }
}
