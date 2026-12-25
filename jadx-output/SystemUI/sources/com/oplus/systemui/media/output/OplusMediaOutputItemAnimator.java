package com.oplus.systemui.media.output;

import android.view.View;
import com.oplus.systemui.qs.base.widget.recyclerview.AbsOplusItemAnimator;
import com.oplus.systemui.qs.base.widget.recyclerview.OplusItemSpringAnimationHolder;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.olivelink.Spring;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputItemAnimator extends AbsOplusItemAnimator {
    public static final Companion Companion = new Companion();
    private final Spring addRemoveConfig;
    private final Spring moveConfig;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusMediaOutputItemAnimator() {
        OliveLinkConnector oliveLinkConnector = OliveLinkConnector.INSTANCE;
        this.moveConfig = OliveLinkConnector.safeSpring$default(oliveLinkConnector, OliveLinkConnector.SEP_QS_SERVER_NAME, "MediaOutput 位移动画", 0.2f, 0.45f, 0.0f, 0.0f, 0.0f, null, null, null, 1008);
        this.addRemoveConfig = OliveLinkConnector.safeSpring$default(oliveLinkConnector, OliveLinkConnector.SEP_QS_SERVER_NAME, "MediaOutput 添加/删除变化动画", 0.0f, 0.3f, 0.0f, 0.0f, 0.0f, null, null, null, 1008);
    }

    @Override // com.oplus.systemui.qs.base.widget.recyclerview.AbsOplusItemAnimator
    public OplusItemSpringAnimationHolder createAddAnimationHolder(View view) {
        OplusItemSpringAnimationHolder oplusItemSpringAnimationHolderCreateSpringAnimationHolder = OplusItemSpringAnimationHolder.Companion.createSpringAnimationHolder(view);
        oplusItemSpringAnimationHolderCreateSpringAnimationHolder.createAlphaAnimation(new OplusItemSpringAnimationHolder.AnimationConfig(Float.valueOf(0.0f), 1.0f, this.addRemoveConfig));
        return oplusItemSpringAnimationHolderCreateSpringAnimationHolder;
    }

    @Override // com.oplus.systemui.qs.base.widget.recyclerview.AbsOplusItemAnimator
    public OplusItemSpringAnimationHolder createChangeAnimationHolder(View view) {
        OplusItemSpringAnimationHolder oplusItemSpringAnimationHolderCreateSpringAnimationHolder = OplusItemSpringAnimationHolder.Companion.createSpringAnimationHolder(view);
        oplusItemSpringAnimationHolderCreateSpringAnimationHolder.createAlphaAnimation(new OplusItemSpringAnimationHolder.AnimationConfig(Float.valueOf(1.0f), 1.0f, this.addRemoveConfig));
        return oplusItemSpringAnimationHolderCreateSpringAnimationHolder;
    }

    @Override // com.oplus.systemui.qs.base.widget.recyclerview.AbsOplusItemAnimator
    public OplusItemSpringAnimationHolder createMoveAnimationHolder(View view, boolean z, boolean z2, int i, int i2) {
        OplusItemSpringAnimationHolder oplusItemSpringAnimationHolderCreateSpringAnimationHolder = OplusItemSpringAnimationHolder.Companion.createSpringAnimationHolder(view);
        if (i != 0) {
            oplusItemSpringAnimationHolderCreateSpringAnimationHolder.createTranslationXAnimation(new OplusItemSpringAnimationHolder.AnimationConfig(this.moveConfig));
        }
        if (i2 != 0) {
            oplusItemSpringAnimationHolderCreateSpringAnimationHolder.createTranslationYAnimation(new OplusItemSpringAnimationHolder.AnimationConfig(this.moveConfig));
        }
        return oplusItemSpringAnimationHolderCreateSpringAnimationHolder;
    }

    @Override // com.oplus.systemui.qs.base.widget.recyclerview.AbsOplusItemAnimator
    public OplusItemSpringAnimationHolder createRemoveAnimationHolder(View view) {
        OplusItemSpringAnimationHolder oplusItemSpringAnimationHolderCreateSpringAnimationHolder = OplusItemSpringAnimationHolder.Companion.createSpringAnimationHolder(view);
        oplusItemSpringAnimationHolderCreateSpringAnimationHolder.createAlphaAnimation(new OplusItemSpringAnimationHolder.AnimationConfig(this.addRemoveConfig));
        return oplusItemSpringAnimationHolderCreateSpringAnimationHolder;
    }
}
