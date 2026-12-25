package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.core.Transition;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModel;
import com.android.systemui.qs.ui.composable.QuickSettingsThemeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FooterActionsKt$$ExternalSyntheticLambda5 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ FooterActionsKt$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = 1;
        switch (this.$r8$classId) {
            case 0:
                ContentScope contentScope = (ContentScope) this.f$0;
                FooterActionsViewModel footerActionsViewModel = (FooterActionsViewModel) this.f$1;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-500995624, iIntValue, -1, "com.android.systemui.qs.footer.ui.compose.FooterActionsWithAnimatedVisibility.<anonymous> (FooterActions.kt:133)");
                }
                FooterActionsKt$$ExternalSyntheticLambda12 footerActionsKt$$ExternalSyntheticLambda12 = new FooterActionsKt$$ExternalSyntheticLambda12(0);
                footerActionsKt$$ExternalSyntheticLambda12.f$0 = contentScope;
                footerActionsKt$$ExternalSyntheticLambda12.f$1 = footerActionsViewModel;
                VarHandle.storeStoreFence();
                QuickSettingsThemeKt.QuickSettingsTheme(ComposableLambdaKt.rememberComposableLambda(-1360331682, true, footerActionsKt$$ExternalSyntheticLambda12, composer, 54), composer, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
            case 1:
                Transition transition = (Transition) this.f$0;
                Function1 function1 = (Function1) this.f$1;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1611168430, iIntValue2, -1, "com.android.systemui.qs.footer.ui.compose.AnimatedFooterTextButton.<anonymous>.<anonymous> (FooterActions.kt:307)");
                }
                Object objRememberedValue = composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new FooterActionsKt$$ExternalSyntheticLambda4(i);
                    composer2.updateRememberedValue(objRememberedValue);
                }
                Function1 function12 = (Function1) objRememberedValue;
                FooterActionsKt$$ExternalSyntheticLambda26 footerActionsKt$$ExternalSyntheticLambda26 = new FooterActionsKt$$ExternalSyntheticLambda26();
                footerActionsKt$$ExternalSyntheticLambda26.f$0 = function1;
                VarHandle.storeStoreFence();
                AnimatedContentKt.AnimatedContent(transition, null, function12, null, null, ComposableLambdaKt.rememberComposableLambda(774459074, true, footerActionsKt$$ExternalSyntheticLambda26, composer2, 54), composer2, 196992, 13);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
            default:
                FooterActionsButtonViewModel footerActionsButtonViewModel = (FooterActionsButtonViewModel) this.f$0;
                ButtonColors buttonColors = (ButtonColors) this.f$1;
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1405763598, iIntValue3, -1, "com.android.systemui.qs.footer.ui.compose.IconButton.<anonymous> (FooterActions.kt:395)");
                }
                FooterActionsKt.m6428FooterIconFNF3uiM(footerActionsButtonViewModel.getIcon(), SizeKt.m504size3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(20.0f)), buttonColors.m6425getIcon0d7_KjU(), composer3, 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
