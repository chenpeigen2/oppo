package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile;

import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileRadiusTransitionProperty;
import com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class TileRadiusTransitionProperty$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TileRadiusTransitionProperty f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TileRadiusTransitionProperty tileRadiusTransitionProperty = this.f$0;
        TileRadiusTransitionProperty.Companion companion = TileRadiusTransitionProperty.Companion;
        OplusQSResizeableTileView oplusQSResizeableTileView = (OplusQSResizeableTileView) tileRadiusTransitionProperty.getTargetViewHost();
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimation = tileRadiusTransitionProperty.createSpringAnimation("开关圆角形变动画", 0.0f, OliveLinkConnector.SEP_QS_SERVER_NAME);
        TileRadiusTransitionProperty$springAnimation$2$1$1 tileRadiusTransitionProperty$springAnimation$2$1$1 = new TileRadiusTransitionProperty$springAnimation$2$1$1();
        tileRadiusTransitionProperty$springAnimation$2$1$1.this$0 = tileRadiusTransitionProperty;
        tileRadiusTransitionProperty$springAnimation$2$1$1.$targetView = oplusQSResizeableTileView;
        VarHandle.storeStoreFence();
        cOUISpringAnimationCreateSpringAnimation.addUpdateListener(tileRadiusTransitionProperty$springAnimation$2$1$1);
        return cOUISpringAnimationCreateSpringAnimation;
    }
}
