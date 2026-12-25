package com.android.systemui.touchpad.tutorial.ui.view;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.theme.PlatformThemeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TouchpadTutorialActivity$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TouchpadTutorialActivity f$0;

    public /* synthetic */ TouchpadTutorialActivity$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        TouchpadTutorialActivity touchpadTutorialActivity = this.f$0;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                int i2 = TouchpadTutorialActivity.$r8$clinit;
                int i3 = 1;
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-404230632, iIntValue, -1, "com.android.systemui.touchpad.tutorial.ui.view.TouchpadTutorialActivity.onCreate.<anonymous> (TouchpadTutorialActivity.kt:75)");
                    }
                    TouchpadTutorialActivity$$ExternalSyntheticLambda1 touchpadTutorialActivity$$ExternalSyntheticLambda1 = new TouchpadTutorialActivity$$ExternalSyntheticLambda1(i3);
                    touchpadTutorialActivity$$ExternalSyntheticLambda1.f$0 = touchpadTutorialActivity;
                    VarHandle.storeStoreFence();
                    PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(-2016162462, true, touchpadTutorialActivity$$ExternalSyntheticLambda1, composer, 54), composer, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            default:
                return TouchpadTutorialActivity.$r8$lambda$nFqfUMR4MzEPn3ifZipz4EAR0pg(touchpadTutorialActivity, composer, iIntValue);
        }
    }
}
