package com.android.systemui.screencapture.record.smallscreen.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.theme.PlatformThemeKt;
import com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmallScreenPostRecordingActivity$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SmallScreenPostRecordingActivity f$0;

    public /* synthetic */ SmallScreenPostRecordingActivity$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        int i2 = 2;
        SmallScreenPostRecordingActivity smallScreenPostRecordingActivity = this.f$0;
        Composer composer = (Composer) obj;
        Integer num = (Integer) obj2;
        switch (i) {
            case 0:
                int iIntValue = num.intValue();
                SmallScreenPostRecordingActivity.Companion companion = SmallScreenPostRecordingActivity.Companion;
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-561472439, iIntValue, -1, "com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity.onCreate.<anonymous> (SmallScreenPostRecordingActivity.kt:104)");
                    }
                    SmallScreenPostRecordingActivity$$ExternalSyntheticLambda0 smallScreenPostRecordingActivity$$ExternalSyntheticLambda0 = new SmallScreenPostRecordingActivity$$ExternalSyntheticLambda0(i2);
                    smallScreenPostRecordingActivity$$ExternalSyntheticLambda0.f$0 = smallScreenPostRecordingActivity;
                    VarHandle.storeStoreFence();
                    PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(1304072979, true, smallScreenPostRecordingActivity$$ExternalSyntheticLambda0, composer, 54), composer, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 1:
                num.getClass();
                SmallScreenPostRecordingActivity.Companion companion2 = SmallScreenPostRecordingActivity.Companion;
                smallScreenPostRecordingActivity.Content$1(composer, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            default:
                int iIntValue2 = num.intValue();
                SmallScreenPostRecordingActivity.Companion companion3 = SmallScreenPostRecordingActivity.Companion;
                if (composer.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1304072979, iIntValue2, -1, "com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity.onCreate.<anonymous>.<anonymous> (SmallScreenPostRecordingActivity.kt:104)");
                    }
                    smallScreenPostRecordingActivity.Content$1(composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
