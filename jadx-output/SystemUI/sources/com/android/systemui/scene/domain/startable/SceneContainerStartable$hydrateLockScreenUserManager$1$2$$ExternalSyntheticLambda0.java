package com.android.systemui.scene.domain.startable;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SceneContainerStartable$hydrateLockScreenUserManager$1$2$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SceneContainerStartable f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SceneContainerStartable sceneContainerStartable = this.f$0;
        return Boolean.valueOf(!SceneContainerStartable.access$onOrLeavingKeyguard(sceneContainerStartable) || SceneContainerStartable.access$onNotifShadeOverlay(sceneContainerStartable));
    }
}
