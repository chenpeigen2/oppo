package com.android.systemui.shade.ui.composable;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionLayoutScope;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModel;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel;
import com.android.systemui.shade.ui.composable.ShadeScene;
import com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeSceneKt$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ ShadeSceneContentViewModel f$1;
    public /* synthetic */ FooterActionsViewModel f$2;
    public /* synthetic */ QuickSettingsContainerViewModel f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ContentScope contentScope = this.f$0;
        ShadeSceneContentViewModel shadeSceneContentViewModel = this.f$1;
        FooterActionsViewModel footerActionsViewModel = this.f$2;
        QuickSettingsContainerViewModel quickSettingsContainerViewModel = this.f$3;
        SceneTransitionLayoutScope sceneTransitionLayoutScope = (SceneTransitionLayoutScope) obj;
        ShadeScene.Companion.SplitShadeInternalScenes splitShadeInternalScenes = ShadeScene.Companion.SplitShadeInternalScenes.INSTANCE;
        SceneKey qs = splitShadeInternalScenes.getQS();
        ShadeSceneKt$$ExternalSyntheticLambda25 shadeSceneKt$$ExternalSyntheticLambda25 = new ShadeSceneKt$$ExternalSyntheticLambda25(0);
        shadeSceneKt$$ExternalSyntheticLambda25.f$0 = contentScope;
        shadeSceneKt$$ExternalSyntheticLambda25.f$1 = shadeSceneContentViewModel;
        shadeSceneKt$$ExternalSyntheticLambda25.f$2 = footerActionsViewModel;
        shadeSceneKt$$ExternalSyntheticLambda25.f$3 = quickSettingsContainerViewModel;
        VarHandle.storeStoreFence();
        SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, qs, null, ComposableLambdaKt.composableLambdaInstance(761214579, true, shadeSceneKt$$ExternalSyntheticLambda25), 14);
        SceneKey edit = splitShadeInternalScenes.getEdit();
        ShadeSceneKt$$ExternalSyntheticLambda26 shadeSceneKt$$ExternalSyntheticLambda26 = new ShadeSceneKt$$ExternalSyntheticLambda26();
        shadeSceneKt$$ExternalSyntheticLambda26.f$0 = quickSettingsContainerViewModel;
        VarHandle.storeStoreFence();
        SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, edit, null, ComposableLambdaKt.composableLambdaInstance(-1315088790, true, shadeSceneKt$$ExternalSyntheticLambda26), 14);
        return Unit.INSTANCE;
    }
}
