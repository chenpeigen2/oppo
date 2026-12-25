package com.oplus.systemui.plugins.qs.customize.view.animation.threestage;

import com.oplus.systemui.plugins.qs.customize.view.animation.threestage.ThreeStageIconAlphaSpringAnimator;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ThreeStageIconAlphaSpringAnimator$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ThreeStageIconAlphaSpringAnimator.Companion companion = ThreeStageIconAlphaSpringAnimator.Companion;
        return OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, OliveLinkConnector.SEP_QS_SERVER_NAME, "三段式开关状态切换icon颜色变化", 0.0f, 0.3f, 0.0f, 0.0f, 0.0f, null, null, null, 1008);
    }
}
