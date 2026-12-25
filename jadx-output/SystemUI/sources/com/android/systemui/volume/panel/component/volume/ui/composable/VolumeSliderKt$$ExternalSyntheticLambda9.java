package com.android.systemui.volume.panel.component.volume.ui.composable;

import android.content.res.Resources;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.ui.compose.IconKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumeSliderKt$$ExternalSyntheticLambda9 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Icon.Loaded f$0;
    public /* synthetic */ VolumeSliderDimensions f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        switch (this.$r8$classId) {
            case 0:
                Icon.Loaded loaded = this.f$0;
                VolumeSliderDimensions volumeSliderDimensions = this.f$1;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2129365442, iIntValue, -1, "com.android.systemui.volume.panel.component.volume.ui.composable.VolumeSlider.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VolumeSlider.kt:130)");
                    }
                    IconKt.Icon(loaded, null, TestTagKt.testTag(SizeKt.m504size3ABfNKs(Modifier.Companion, volumeSliderDimensions.m6955getIconSizeD9Ej5fM()), VolumeSlidersMotionTestKeys.ACTIVE_ICON_TAG), composer, 48, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                Icon.Loaded loaded2 = this.f$0;
                VolumeSliderDimensions volumeSliderDimensions2 = this.f$1;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (composer2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1655439622, iIntValue2, -1, "com.android.systemui.volume.panel.component.volume.ui.composable.VolumeSlider.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VolumeSlider.kt:150)");
                    }
                    IconKt.Icon(loaded2, null, TestTagKt.testTag(SizeKt.m504size3ABfNKs(Modifier.Companion, volumeSliderDimensions2.m6955getIconSizeD9Ej5fM()), VolumeSlidersMotionTestKeys.INACTIVE_ICON_TAG), composer2, 48, 0);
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
