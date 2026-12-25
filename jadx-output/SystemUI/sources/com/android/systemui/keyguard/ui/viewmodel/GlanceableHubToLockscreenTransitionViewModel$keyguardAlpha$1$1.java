package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GlanceableHubToLockscreenTransitionViewModel$keyguardAlpha$1$1 implements Function1 {
    public /* synthetic */ CommunalSceneInteractor $communalSceneInteractor;
    public /* synthetic */ boolean $willRotate;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        if (this.$willRotate) {
            return Float.valueOf(!((Boolean) this.$communalSceneInteractor.getRotatedToPortrait().getValue()).booleanValue() ? 0.0f : 1.0f);
        }
        return Float.valueOf(fFloatValue);
    }
}
