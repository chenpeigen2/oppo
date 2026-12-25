package com.android.systemui.qs;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSUtils$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ LifecycleOwner f$0;
    public /* synthetic */ FooterActionsViewModel f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LifecycleOwner lifecycleOwner = this.f$0;
        FooterActionsViewModel footerActionsViewModel = this.f$1;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int i = 0;
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-416510701, iIntValue, -1, "com.android.systemui.qs.QSUtils.setFooterActionsViewContent.<anonymous> (QSUtils.kt:41)");
            }
            ProvidedValue providedValueProvides = LocalLifecycleOwnerKt.getLocalLifecycleOwner().provides(lifecycleOwner);
            QSUtils$$ExternalSyntheticLambda1 qSUtils$$ExternalSyntheticLambda1 = new QSUtils$$ExternalSyntheticLambda1(i);
            qSUtils$$ExternalSyntheticLambda1.f$0 = footerActionsViewModel;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(587489363, true, qSUtils$$ExternalSyntheticLambda1, composer, 54), composer, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
