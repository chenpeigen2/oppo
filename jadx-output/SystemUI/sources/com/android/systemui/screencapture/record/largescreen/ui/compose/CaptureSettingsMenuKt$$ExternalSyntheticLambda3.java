package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureToolbarViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CaptureSettingsMenuKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ PreCaptureToolbarViewModel f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        PreCaptureToolbarViewModel preCaptureToolbarViewModel = this.f$0;
        boolean z = this.f$1;
        int i = this.f$2;
        ((Integer) obj2).intValue();
        CaptureSettingsMenuKt.CaptureSettingsMenu(preCaptureToolbarViewModel, z, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
