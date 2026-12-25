package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion;
import com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureToolbarViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PreCaptureToolbarKt$$ExternalSyntheticLambda9 implements Function2 {
    public /* synthetic */ PreCaptureToolbarViewModel f$0;
    public /* synthetic */ ScreenCaptureType f$1;
    public /* synthetic */ ScreenCaptureRegion f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ Modifier f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        PreCaptureToolbarViewModel preCaptureToolbarViewModel = this.f$0;
        ScreenCaptureType screenCaptureType = this.f$1;
        ScreenCaptureRegion screenCaptureRegion = this.f$2;
        Function1 function1 = this.f$3;
        Function1 function12 = this.f$4;
        Function0 function0 = this.f$5;
        Modifier modifier = this.f$6;
        int i = this.f$7;
        int i2 = this.f$8;
        ((Integer) obj2).intValue();
        PreCaptureToolbarKt.PreCaptureToolbar(preCaptureToolbarViewModel, screenCaptureType, screenCaptureRegion, function1, function12, function0, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
