package com.android.systemui.keyguard.ui.composable;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.AnimateSharedAsStateKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.qs.shared.ui.QuickSettings$SharedValues;
import com.android.systemui.scene.shared.model.TransitionKeys;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class LockscreenSceneKt {
    public static final void LockscreenScene(ContentScope contentScope, Lazy lazy, Modifier modifier, Composer composer, int i) {
        int i2;
        ContentScope contentScope2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1026715640);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(lazy) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1026715640, i2, -1, "com.android.systemui.keyguard.ui.composable.LockscreenScene (LockscreenScene.kt:73)");
            }
            TransitionState.Transition currentTransition = contentScope.getLayoutState().getCurrentTransition();
            int i3 = i2 & 14;
            AnimateSharedAsStateKt.animateContentFloatAsState(contentScope, Intrinsics.areEqual(currentTransition != null ? currentTransition.getKey() : null, TransitionKeys.INSTANCE.getToAlwaysOnDisplay()) ? 1.0f : QuickSettings$SharedValues.SquishinessValues.INSTANCE.getLockscreenSceneStarting(), QuickSettings$SharedValues.INSTANCE.getTilesSquishiness(), false, composerStartRestartGroup, i3 | 384, 4);
            ((LockscreenContent) lazy.get()).Content(contentScope, SizeKt.fillMaxSize$default(modifier, 0.0f, 1, null), composerStartRestartGroup, i3, 0);
            contentScope2 = contentScope;
            composer2 = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            contentScope2 = contentScope;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            LockscreenSceneKt$$ExternalSyntheticLambda0 lockscreenSceneKt$$ExternalSyntheticLambda0 = new LockscreenSceneKt$$ExternalSyntheticLambda0();
            lockscreenSceneKt$$ExternalSyntheticLambda0.f$0 = contentScope2;
            lockscreenSceneKt$$ExternalSyntheticLambda0.f$1 = lazy;
            lockscreenSceneKt$$ExternalSyntheticLambda0.f$2 = modifier;
            lockscreenSceneKt$$ExternalSyntheticLambda0.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(lockscreenSceneKt$$ExternalSyntheticLambda0);
        }
    }
}
