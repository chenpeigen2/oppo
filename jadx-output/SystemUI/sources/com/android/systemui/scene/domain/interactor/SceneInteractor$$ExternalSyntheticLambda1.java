package com.android.systemui.scene.domain.interactor;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SceneInteractor$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SceneInteractor f$0;

    public /* synthetic */ SceneInteractor$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        SceneInteractor sceneInteractor = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(SceneInteractor.$r8$lambda$D_krOZMZRKyhU6LmHxND4UgagXk(sceneInteractor));
            case 1:
                return Boolean.valueOf(sceneInteractor.isVisible());
            case 2:
                return Boolean.valueOf(sceneInteractor.repository.isRemoteUserInputOngoing());
            case 3:
                return Boolean.valueOf(sceneInteractor.repository.isSceneContainerUserInputOngoing());
            default:
                return sceneInteractor.getTransitionState().getCurrentOverlays();
        }
    }
}
