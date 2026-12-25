package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.SharedTransitionDefaults;
import androidx.compose.animation.SharedTransitionScope;
import androidx.compose.animation.SharedTransitionScopeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel;
import com.heytap.accessory.constant.AFConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ToolbarKt$$ExternalSyntheticLambda2 implements Function4 {
    public /* synthetic */ SharedTransitionScope f$0;
    public /* synthetic */ ToolbarViewModel f$1;
    public /* synthetic */ Function0 f$2;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        SharedTransitionScope sharedTransitionScope = this.f$0;
        ToolbarViewModel toolbarViewModel = this.f$1;
        Function0 function0 = this.f$2;
        AnimatedContentScope animatedContentScope = (AnimatedContentScope) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Composer composer = (Composer) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1055969894, iIntValue, -1, "com.android.systemui.qs.panels.ui.compose.toolbar.Toolbar.<anonymous>.<anonymous>.<anonymous> (Toolbar.kt:96)");
        }
        if (zBooleanValue) {
            composer.startReplaceGroup(-2058558841);
            ToolbarKt.StandardToolbarLayout(sharedTransitionScope, animatedContentScope, toolbarViewModel, function0, null, composer, (iIntValue << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-2058291280);
            SecurityInfoKt.SecurityInfo(toolbarViewModel.getSecurityInfoViewModel(), false, sharedTransitionScope.sharedElement(Modifier.Companion, sharedTransitionScope.rememberSharedContentState("SecurityInfo", composer, 6), animatedContentScope, SharedTransitionDefaults.INSTANCE.getBoundsTransform(), SharedTransitionScope.PlaceholderSize.Companion.getContentSize(), true, 0.0f, SharedTransitionScopeKt.ParentClip), composer, 48, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
