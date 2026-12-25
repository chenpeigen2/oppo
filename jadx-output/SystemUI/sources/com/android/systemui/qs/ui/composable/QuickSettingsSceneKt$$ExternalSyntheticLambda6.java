package com.android.systemui.qs.ui.composable;

import android.content.Context;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.qs.composefragment.ui.GridAnchorKt;
import com.android.systemui.qs.panels.ui.compose.EditModeKt;
import com.android.systemui.qs.ui.composable.QuickSettingsScene;
import com.android.systemui.qs.ui.composable.QuickSettingsShade;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import com.android.systemui.util.kotlin.UtilsKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsSceneKt$$ExternalSyntheticLambda6 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QuickSettingsSceneContentViewModel f$0;
    public /* synthetic */ ShadeHeaderViewModel f$1;
    public /* synthetic */ ContentScope f$2;

    public /* synthetic */ QuickSettingsSceneKt$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                QuickSettingsSceneContentViewModel quickSettingsSceneContentViewModel = this.f$0;
                ShadeHeaderViewModel shadeHeaderViewModel = this.f$1;
                ContentScope contentScope = this.f$2;
                ContentScope contentScope2 = (ContentScope) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= composer.changed(contentScope2) ? 4 : 2;
                }
                if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(607199993, iIntValue, -1, "com.android.systemui.qs.ui.composable.QuickSettingsScene.<anonymous>.<anonymous>.<anonymous>.<anonymous> (QuickSettingsScene.kt:272)");
                    }
                    ElementKey rootElementKey = QuickSettingsScene.Companion.InternalScenes.INSTANCE.getQS().getRootElementKey();
                    Modifier modifier = Modifier.Companion;
                    QuickSettingsSceneKt$$ExternalSyntheticLambda8 quickSettingsSceneKt$$ExternalSyntheticLambda8 = new QuickSettingsSceneKt$$ExternalSyntheticLambda8();
                    quickSettingsSceneKt$$ExternalSyntheticLambda8.f$0 = contentScope2;
                    quickSettingsSceneKt$$ExternalSyntheticLambda8.f$1 = quickSettingsSceneContentViewModel;
                    quickSettingsSceneKt$$ExternalSyntheticLambda8.f$2 = shadeHeaderViewModel;
                    quickSettingsSceneKt$$ExternalSyntheticLambda8.f$3 = contentScope;
                    VarHandle.storeStoreFence();
                    contentScope2.Element(rootElementKey, modifier, ComposableLambdaKt.rememberComposableLambda(-261238767, true, quickSettingsSceneKt$$ExternalSyntheticLambda8, composer, 54), composer, ((iIntValue << 9) & 7168) | 432);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                ContentScope contentScope3 = this.f$2;
                QuickSettingsSceneContentViewModel quickSettingsSceneContentViewModel2 = this.f$0;
                ShadeHeaderViewModel shadeHeaderViewModel2 = this.f$1;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (composer2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-983577272, iIntValue2, -1, "com.android.systemui.qs.ui.composable.QuickSettingsScene.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (QuickSettingsScene.kt:284)");
                    }
                    GridAnchorKt.GridAnchor(contentScope3, null, composer2, 0, 1);
                    EditModeKt.EditMode(quickSettingsSceneContentViewModel2.getQsContainerViewModel().getEditModeViewModel(), PaddingKt.m468paddingqDBjuR0$default(PaddingKt.m466paddingVpY3zN4$default(TestTagKt.testTag(Modifier.Companion, "edit_mode_scene"), QuickSettingsShade.Dimensions.INSTANCE.getHorizontalPadding(composer2, 6), 0.0f, 2, null), 0.0f, Dp.m4514constructorimpl(UtilsKt.toDp(shadeHeaderViewModel2.getStatusBarHeightPx(), (Context) composer2.consume(AndroidCompositionLocals_androidKt.getLocalContext()))), 0.0f, 0.0f, 13, null), composer2, 0, 0);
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
