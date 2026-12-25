package com.android.systemui.qs;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.compose.theme.PlatformThemeKt;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.qs.footer.ui.compose.FooterActionsKt;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSUtils$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FooterActionsViewModel f$0;

    public /* synthetic */ QSUtils$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        char c = 1;
        FooterActionsViewModel footerActionsViewModel = this.f$0;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(587489363, iIntValue, -1, "com.android.systemui.qs.QSUtils.setFooterActionsViewContent.<anonymous>.<anonymous> (QSUtils.kt:42)");
                    }
                    QSUtils$$ExternalSyntheticLambda1 qSUtils$$ExternalSyntheticLambda1 = new QSUtils$$ExternalSyntheticLambda1(c == true ? 1 : 0);
                    qSUtils$$ExternalSyntheticLambda1.f$0 = footerActionsViewModel;
                    VarHandle.storeStoreFence();
                    PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(1008975817, true, qSUtils$$ExternalSyntheticLambda1, composer, 54), composer, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1008975817, iIntValue, -1, "com.android.systemui.qs.QSUtils.setFooterActionsViewContent.<anonymous>.<anonymous>.<anonymous> (QSUtils.kt:42)");
                    }
                    FooterActionsKt.FooterActions(footerActionsViewModel, SysuiTestTagKt.sysUiResTagContainer(Modifier.Companion), composer, 48, 0);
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
