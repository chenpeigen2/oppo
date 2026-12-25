package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModel;
import com.android.systemui.qs.footer.ui.viewmodel.FooterTextButtonViewModel;
import com.android.systemui.qs.shared.ui.QuickSettings$Elements;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FooterActionsKt$$ExternalSyntheticLambda12 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ FooterActionsKt$$ExternalSyntheticLambda12(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ContentScope contentScope = (ContentScope) this.f$0;
                FooterActionsViewModel footerActionsViewModel = (FooterActionsViewModel) this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1360331682, iIntValue, -1, "com.android.systemui.qs.footer.ui.compose.FooterActionsWithAnimatedVisibility.<anonymous>.<anonymous> (FooterActions.kt:136)");
                    }
                    ElementKey footerActions = QuickSettings$Elements.INSTANCE.getFooterActions();
                    Modifier.Companion companion = Modifier.Companion;
                    FooterActionsKt$$ExternalSyntheticLambda16 footerActionsKt$$ExternalSyntheticLambda16 = new FooterActionsKt$$ExternalSyntheticLambda16(0);
                    footerActionsKt$$ExternalSyntheticLambda16.f$0 = footerActionsViewModel;
                    VarHandle.storeStoreFence();
                    contentScope.Element(footerActions, companion, ComposableLambdaKt.rememberComposableLambda(889579894, true, footerActionsKt$$ExternalSyntheticLambda16, composer, 54), composer, 432);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                FooterActionsKt.AnimatedFooterTextButton((FooterTextButtonViewModel) this.f$0, (Modifier) this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(49));
                break;
        }
        return Unit.INSTANCE;
    }
}
