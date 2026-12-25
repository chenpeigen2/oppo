package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.SharedTransitionScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ToolbarKt$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ ToolbarViewModel f$1;
    public /* synthetic */ Function0 f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z = this.f$0;
        ToolbarViewModel toolbarViewModel = this.f$1;
        Function0 function0 = this.f$2;
        SharedTransitionScope sharedTransitionScope = (SharedTransitionScope) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(sharedTransitionScope) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1077056509, iIntValue, -1, "com.android.systemui.qs.panels.ui.compose.toolbar.Toolbar.<anonymous>.<anonymous> (Toolbar.kt:91)");
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            Alignment centerStart = Alignment.Companion.getCenterStart();
            ToolbarKt$$ExternalSyntheticLambda2 toolbarKt$$ExternalSyntheticLambda2 = new ToolbarKt$$ExternalSyntheticLambda2();
            toolbarKt$$ExternalSyntheticLambda2.f$0 = sharedTransitionScope;
            toolbarKt$$ExternalSyntheticLambda2.f$1 = toolbarViewModel;
            toolbarKt$$ExternalSyntheticLambda2.f$2 = function0;
            VarHandle.storeStoreFence();
            AnimatedContentKt.AnimatedContent(boolValueOf, null, null, centerStart, "Toolbar.CollapsedSecurityInfo", null, ComposableLambdaKt.rememberComposableLambda(-1055969894, true, toolbarKt$$ExternalSyntheticLambda2, composer, 54), composer, 1600512, 38);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
