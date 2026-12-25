package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.animation.CrossfadeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RecordDetailsSettingsKt$$ExternalSyntheticLambda7 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ RecordDetailsSettingsKt$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.$r8$classId;
        Object obj4 = this.f$0;
        switch (i) {
            case 0:
                RecordDetailsTargetViewModel recordDetailsTargetViewModel = (RecordDetailsTargetViewModel) obj4;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1646179829, iIntValue, -1, "com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsSettings.<anonymous>.<anonymous>.<anonymous> (RecordDetailsSettings.kt:170)");
                    }
                    CrossfadeKt.Crossfade(Integer.valueOf(recordDetailsTargetViewModel.getWarningMessageRes()), (Modifier) null, MaterialTheme.INSTANCE.getMotionScheme(composer, 0).fastEffectsSpec(), (String) null, ComposableSingletons$RecordDetailsSettingsKt.INSTANCE.m6612x591a9d14(), composer, 24576, 10);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                String str = (String) obj4;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(471053940, iIntValue2, -1, "com.android.systemui.screencapture.record.smallscreen.ui.compose.AppSelectorButton.<anonymous>.<anonymous>.<anonymous> (RecordDetailsSettings.kt:276)");
                }
                if (str == null) {
                    str = "";
                }
                String str2 = str;
                MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                TextKt.m1734TextNvy7gAk(str2, Modifier.Companion, materialTheme.getColorScheme(composer2, 0).m1173getOnSurfaceVariant0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, materialTheme.getTypography(composer2, 0).getBodyMedium(), composer2, 48, 24576, 114680);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
