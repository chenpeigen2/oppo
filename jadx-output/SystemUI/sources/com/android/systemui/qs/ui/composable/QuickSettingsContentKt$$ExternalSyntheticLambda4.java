package com.android.systemui.qs.ui.composable;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import com.android.compose.gesture.GesturesDisabledKt;
import com.android.systemui.R;
import com.android.systemui.brightness.ui.compose.BrightnessSliderKt;
import com.android.systemui.brightness.ui.compose.ContainerColors;
import com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel;
import com.android.systemui.media.remedia.ui.compose.Media;
import com.android.systemui.media.remedia.ui.compose.MediaKt;
import com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle;
import com.android.systemui.media.remedia.ui.compose.MediaUiBehavior;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.reflect.KFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsContentKt$$ExternalSyntheticLambda4 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QuickSettingsContainerViewModel f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ QuickSettingsContentKt$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                QuickSettingsContainerViewModel quickSettingsContainerViewModel = this.f$0;
                Function0 function0 = (Function0) this.f$1;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-832893617, iIntValue, -1, "com.android.systemui.qs.ui.composable.QuickSettingsContent.<anonymous>.<anonymous> (QuickSettingsContent.kt:109)");
                    }
                    MediaViewModel.Factory mediaViewModelFactory = quickSettingsContainerViewModel.getMediaViewModelFactory();
                    MediaPresentationStyle mediaPresentationStyle = MediaPresentationStyle.Default;
                    MediaUiBehavior mediaUiBehavior = QuickSettingsContainerViewModel.Companion.getMediaUiBehavior();
                    boolean zChangedInstance = composer.changedInstance(quickSettingsContainerViewModel);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                        QuickSettingsContentKt$QuickSettingsContent$4$1$1$1 quickSettingsContentKt$QuickSettingsContent$4$1$1$1 = new QuickSettingsContentKt$QuickSettingsContent$4$1$1$1(0, quickSettingsContainerViewModel, QuickSettingsContainerViewModel.class, "onMediaSwipeToDismiss", "onMediaSwipeToDismiss()V", 0);
                        composer.updateRememberedValue(quickSettingsContentKt$QuickSettingsContent$4$1$1$1);
                        objRememberedValue = quickSettingsContentKt$QuickSettingsContent$4$1$1$1;
                    }
                    MediaKt.Media(mediaViewModelFactory, mediaPresentationStyle, mediaUiBehavior, (Function0) ((KFunction) objRememberedValue), null, null, function0, Media.Location.QS, null, composer, 12583344, 304);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                QuickSettingsContainerViewModel quickSettingsContainerViewModel2 = this.f$0;
                MutableState mutableState = (MutableState) this.f$1;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (composer2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(35033745, iIntValue2, -1, "com.android.systemui.qs.ui.composable.QuickSettingsContent.<anonymous>.<anonymous> (QuickSettingsContent.kt:68)");
                    }
                    BrightnessSliderViewModel brightnessSliderViewModel = quickSettingsContainerViewModel2.getBrightnessSliderViewModel();
                    ContainerColors containerColors = new ContainerColors(Color.Companion.m3027getTransparent0d7_KjU(), ContainerColors.Companion.getDefaultContainerColor(composer2, 6));
                    Modifier.Companion companion = Modifier.Companion;
                    Modifier modifierM466paddingVpY3zN4$default = PaddingKt.m466paddingVpY3zN4$default(companion, 0.0f, PrimitiveResources_androidKt.dimensionResource(R.dimen.qs_brightness_margin_top, composer2, 0), 1, null);
                    if (!((Boolean) mutableState.getValue()).booleanValue()) {
                        modifierM466paddingVpY3zN4$default = modifierM466paddingVpY3zN4$default.then(GesturesDisabledKt.gesturesDisabled(companion));
                    }
                    BrightnessSliderKt.BrightnessSliderContainer(brightnessSliderViewModel, modifierM466paddingVpY3zN4$default, containerColors, null, composer2, 0, 8);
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
