package com.android.systemui.scene.ui.composable;

import android.content.res.Resources;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.android.systemui.R;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SceneContainerPreloadedResourcesKt {
    private static final ProvidableCompositionLocal<SceneContainerPreloadedResources> LocalSceneContainerPreloadedResources = CompositionLocalKt.staticCompositionLocalOf(new SceneContainerPreloadedResourcesKt$$ExternalSyntheticLambda1());

    public static final void WithSceneContainerPreloadedResources(Function2 function2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1168009905);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1168009905, i2, -1, "com.android.systemui.scene.ui.composable.WithSceneContainerPreloadedResources (SceneContainerPreloadedResources.kt:92)");
            }
            CompositionLocalKt.CompositionLocalProvider(LocalSceneContainerPreloadedResources.provides(rememberSceneContainerPreloadedResources(composerStartRestartGroup, 0)), function2, composerStartRestartGroup, ((i2 << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SceneContainerPreloadedResourcesKt$$ExternalSyntheticLambda0 sceneContainerPreloadedResourcesKt$$ExternalSyntheticLambda0 = new SceneContainerPreloadedResourcesKt$$ExternalSyntheticLambda0();
            sceneContainerPreloadedResourcesKt$$ExternalSyntheticLambda0.f$0 = function2;
            sceneContainerPreloadedResourcesKt$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(sceneContainerPreloadedResourcesKt$$ExternalSyntheticLambda0);
        }
    }

    public static final ProvidableCompositionLocal<SceneContainerPreloadedResources> getLocalSceneContainerPreloadedResources() {
        return LocalSceneContainerPreloadedResources;
    }

    public static final SceneContainerPreloadedResources rememberSceneContainerPreloadedResources(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(860201837, i, -1, "com.android.systemui.scene.ui.composable.rememberSceneContainerPreloadedResources (SceneContainerPreloadedResources.kt:72)");
        }
        State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(Boolean.valueOf(((Resources) composer.consume(AndroidCompositionLocals_androidKt.getLocalResources())).getBoolean(R.bool.config_isFullWidthShade)), composer, 0);
        Object objRememberedValue = composer.rememberedValue();
        Object obj = objRememberedValue;
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            SceneContainerPreloadedResourcesKt$rememberSceneContainerPreloadedResources$1$1 sceneContainerPreloadedResourcesKt$rememberSceneContainerPreloadedResources$1$1 = new SceneContainerPreloadedResourcesKt$rememberSceneContainerPreloadedResources$1$1();
            sceneContainerPreloadedResourcesKt$rememberSceneContainerPreloadedResources$1$1.$isFullWidthShade$delegate = stateRememberUpdatedState;
            VarHandle.storeStoreFence();
            composer.updateRememberedValue(sceneContainerPreloadedResourcesKt$rememberSceneContainerPreloadedResources$1$1);
            obj = sceneContainerPreloadedResourcesKt$rememberSceneContainerPreloadedResources$1$1;
        }
        SceneContainerPreloadedResourcesKt$rememberSceneContainerPreloadedResources$1$1 sceneContainerPreloadedResourcesKt$rememberSceneContainerPreloadedResources$1$12 = (SceneContainerPreloadedResourcesKt$rememberSceneContainerPreloadedResources$1$1) obj;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return sceneContainerPreloadedResourcesKt$rememberSceneContainerPreloadedResources$1$12;
    }
}
