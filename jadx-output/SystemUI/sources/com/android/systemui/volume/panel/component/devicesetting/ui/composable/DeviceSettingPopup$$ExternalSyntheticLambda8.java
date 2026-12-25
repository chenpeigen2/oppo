package com.android.systemui.volume.panel.component.devicesetting.ui.composable;

import android.content.Context;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.style.TextAlign;
import com.android.settingslib.bluetooth.devicesettings.shared.model.ToggleModel;
import com.android.systemui.bluetooth.devicesettings.shared.model.DeviceSettingModelKt;
import com.android.systemui.common.ui.compose.IconKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DeviceSettingPopup$$ExternalSyntheticLambda8 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ToggleModel f$0;

    public /* synthetic */ DeviceSettingPopup$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.$r8$classId;
        ToggleModel toggleModel = this.f$0;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1874184604, iIntValue, -1, "com.android.systemui.volume.panel.component.devicesetting.ui.composable.DeviceSettingPopup.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DeviceSettingPopup.kt:106)");
                    }
                    IconKt.m5562IconFNF3uiM(DeviceSettingModelKt.toSysUiIcon(toggleModel.getIcon(), (Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext()), null), null, 0L, composer, 0, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (composer2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1012571941, iIntValue2, -1, "com.android.systemui.volume.panel.component.devicesetting.ui.composable.DeviceSettingPopup.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DeviceSettingPopup.kt:109)");
                    }
                    TextKt.m1734TextNvy7gAk(toggleModel.getLabel(), Modifier.Companion, ((Color) composer2.consume(ContentColorKt.getLocalContentColor())).value, null, 0L, null, null, null, 0L, null, TextAlign.m4450boximpl(TextAlign.Companion.m4452getCentere0LSkKk()), 0L, 0, false, 2, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, 0).getLabelMedium(), composer2, 48, 24576, 113656);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
