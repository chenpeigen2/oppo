package com.android.systemui.qs.ui.composable;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionLayoutScope;
import com.android.systemui.qs.ui.composable.QuickSettingsScene;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsSceneKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ QuickSettingsSceneContentViewModel f$0;
    public /* synthetic */ ShadeHeaderViewModel f$1;
    public /* synthetic */ ContentScope f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        QuickSettingsSceneContentViewModel quickSettingsSceneContentViewModel = this.f$0;
        ShadeHeaderViewModel shadeHeaderViewModel = this.f$1;
        ContentScope contentScope = this.f$2;
        SceneTransitionLayoutScope sceneTransitionLayoutScope = (SceneTransitionLayoutScope) obj;
        QuickSettingsScene.Companion.InternalScenes internalScenes = QuickSettingsScene.Companion.InternalScenes.INSTANCE;
        SceneKey qs = internalScenes.getQS();
        QuickSettingsSceneKt$$ExternalSyntheticLambda6 quickSettingsSceneKt$$ExternalSyntheticLambda6 = new QuickSettingsSceneKt$$ExternalSyntheticLambda6(0);
        quickSettingsSceneKt$$ExternalSyntheticLambda6.f$0 = quickSettingsSceneContentViewModel;
        quickSettingsSceneKt$$ExternalSyntheticLambda6.f$1 = shadeHeaderViewModel;
        quickSettingsSceneKt$$ExternalSyntheticLambda6.f$2 = contentScope;
        VarHandle.storeStoreFence();
        SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, qs, null, ComposableLambdaKt.composableLambdaInstance(607199993, true, quickSettingsSceneKt$$ExternalSyntheticLambda6), 14);
        SceneKey edit = internalScenes.getEdit();
        QuickSettingsSceneKt$$ExternalSyntheticLambda7 quickSettingsSceneKt$$ExternalSyntheticLambda7 = new QuickSettingsSceneKt$$ExternalSyntheticLambda7();
        quickSettingsSceneKt$$ExternalSyntheticLambda7.f$0 = quickSettingsSceneContentViewModel;
        quickSettingsSceneKt$$ExternalSyntheticLambda7.f$1 = shadeHeaderViewModel;
        VarHandle.storeStoreFence();
        SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, edit, null, ComposableLambdaKt.composableLambdaInstance(362415664, true, quickSettingsSceneKt$$ExternalSyntheticLambda7), 14);
        return Unit.INSTANCE;
    }
}
