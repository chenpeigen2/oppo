package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.runtime.MutableState;
import com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureToolbarViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SaveLocationDropdownKt$$ExternalSyntheticLambda9 implements Function0 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ PreCaptureToolbarViewModel f$1;
    public /* synthetic */ MutableState f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function0 function0 = this.f$0;
        PreCaptureToolbarViewModel preCaptureToolbarViewModel = this.f$1;
        this.f$2.setValue(Boolean.FALSE);
        function0.invoke();
        preCaptureToolbarViewModel.requestLaunchDirectoryPicker();
        return Unit.INSTANCE;
    }
}
