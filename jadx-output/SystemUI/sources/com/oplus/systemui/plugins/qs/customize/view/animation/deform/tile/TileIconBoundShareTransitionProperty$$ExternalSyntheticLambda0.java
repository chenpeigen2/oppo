package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile;

import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileIconBoundShareTransitionProperty;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class TileIconBoundShareTransitionProperty$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TileIconBoundShareTransitionProperty f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TileIconBoundShareTransitionProperty tileIconBoundShareTransitionProperty = this.f$0;
        int i = this.f$1;
        TileIconBoundShareTransitionProperty.Companion companion = TileIconBoundShareTransitionProperty.Companion;
        ViewGroup targetViewHost = tileIconBoundShareTransitionProperty.getTargetViewHost();
        View viewFindViewByIdUseCache = targetViewHost != null ? ShareTransitionProperty.Companion.findViewByIdUseCache(targetViewHost, i, true) : null;
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimation = tileIconBoundShareTransitionProperty.createSpringAnimation("开关形变图标背景缩放位移动画", 0.0f, OliveLinkConnector.SEP_QS_SERVER_NAME);
        cOUISpringAnimationCreateSpringAnimation.setMinimumVisibleChange(0.002f);
        TileIconBoundShareTransitionProperty$springAnimation$2$1$1 tileIconBoundShareTransitionProperty$springAnimation$2$1$1 = new TileIconBoundShareTransitionProperty$springAnimation$2$1$1();
        tileIconBoundShareTransitionProperty$springAnimation$2$1$1.this$0 = tileIconBoundShareTransitionProperty;
        tileIconBoundShareTransitionProperty$springAnimation$2$1$1.$child = viewFindViewByIdUseCache;
        VarHandle.storeStoreFence();
        cOUISpringAnimationCreateSpringAnimation.addUpdateListener(tileIconBoundShareTransitionProperty$springAnimation$2$1$1);
        return cOUISpringAnimationCreateSpringAnimation;
    }
}
