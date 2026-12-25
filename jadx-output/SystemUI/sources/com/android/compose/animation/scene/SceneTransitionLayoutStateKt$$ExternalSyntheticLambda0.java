package com.android.compose.animation.scene;

import com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SceneTransitionLayoutStateKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MutableSceneTransitionLayoutStateImpl.UiDelegate f$0;

    public /* synthetic */ SceneTransitionLayoutStateKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        MutableSceneTransitionLayoutStateImpl.UiDelegate uiDelegate = this.f$0;
        switch (i) {
            case 0:
                return (SceneTransitionLayoutStateKt$MutableSceneTransitionLayoutState$uiDelegate$1) uiDelegate;
            default:
                return (SceneTransitionLayoutStateKt$rememberMutableSceneTransitionLayoutState$uiDelegate$1$1) uiDelegate;
        }
    }
}
