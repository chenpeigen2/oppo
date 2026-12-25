package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed;

import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty;
import com.oplus.systemui.plugins.qs.customize.view.deformation.DeformationFrameLayout;
import com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView;
import com.oplus.systemui.qs.base.res.drawable.TileTransitionDrawable;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.outline.PathCornerDrawable;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TileFixedBackgroundColorShareTransitionProperty extends TileFixedShareTransitionProperty {
    public static final Companion Companion = new Companion();
    private static final String TAG = "TileFixedBackgroundColorShareTransitionProperty";
    public float curFraction;
    private TileFixedShareTransitionProperty.SpringAnimParam springAnimParam;
    private final Lazy springAnimation$delegate;
    private final PathCornerDrawable tileDrawable;
    private final OplusQSResizeableTileView tileView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static COUISpringAnimation $r8$lambda$17pXl4diKyXcgoaQToPC6GuqY5A(TileFixedBackgroundColorShareTransitionProperty tileFixedBackgroundColorShareTransitionProperty) {
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimation = tileFixedBackgroundColorShareTransitionProperty.createSpringAnimation("开关固定形变背景渐变动画", tileFixedBackgroundColorShareTransitionProperty.springAnimParam.getValue(), 0.0f, 0.3f, OliveLinkConnector.SEP_QS_SERVER_NAME);
        TileFixedBackgroundColorShareTransitionProperty$springAnimation$2$1$1 tileFixedBackgroundColorShareTransitionProperty$springAnimation$2$1$1 = new TileFixedBackgroundColorShareTransitionProperty$springAnimation$2$1$1();
        tileFixedBackgroundColorShareTransitionProperty$springAnimation$2$1$1.this$0 = tileFixedBackgroundColorShareTransitionProperty;
        VarHandle.storeStoreFence();
        cOUISpringAnimationCreateSpringAnimation.addUpdateListener(tileFixedBackgroundColorShareTransitionProperty$springAnimation$2$1$1);
        return cOUISpringAnimationCreateSpringAnimation;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TileFixedBackgroundColorShareTransitionProperty(ViewGroup viewGroup, int i) {
        Float fValueOf = Float.valueOf(0.0f);
        super(viewGroup, i, fValueOf, fValueOf);
        OplusQSResizeableTileView oplusQSResizeableTileView = viewGroup instanceof OplusQSResizeableTileView ? (OplusQSResizeableTileView) viewGroup : null;
        this.tileView = oplusQSResizeableTileView;
        Object backgroundDrawable = oplusQSResizeableTileView != null ? oplusQSResizeableTileView.getBackgroundDrawable() : null;
        this.tileDrawable = backgroundDrawable instanceof PathCornerDrawable ? (PathCornerDrawable) backgroundDrawable : null;
        this.springAnimParam = new TileFixedShareTransitionProperty.SpringAnimParam();
        TileFixedBackgroundColorShareTransitionProperty$$ExternalSyntheticLambda0 tileFixedBackgroundColorShareTransitionProperty$$ExternalSyntheticLambda0 = new TileFixedBackgroundColorShareTransitionProperty$$ExternalSyntheticLambda0();
        tileFixedBackgroundColorShareTransitionProperty$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.springAnimation$delegate = LazyKt__LazyJVMKt.lazy(tileFixedBackgroundColorShareTransitionProperty$$ExternalSyntheticLambda0);
    }

    private final COUISpringAnimation getSpringAnimation() {
        return (COUISpringAnimation) this.springAnimation$delegate.getValue();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty, com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void captureValues(List<? extends ViewGroup> list) throws NoSuchFieldException {
        super.captureValues(list);
        getValuesOfDiffState().clear();
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ViewGroup viewGroup = (ViewGroup) it.next();
            OplusQSResizeableTileView oplusQSResizeableTileView = viewGroup instanceof OplusQSResizeableTileView ? (OplusQSResizeableTileView) viewGroup : null;
            HashMap<WeakReference<ViewGroup>, Object> valuesOfDiffState = getValuesOfDiffState();
            WeakReference<ViewGroup> weakReference = new WeakReference<>(viewGroup);
            if (Intrinsics.areEqual(oplusQSResizeableTileView != null ? oplusQSResizeableTileView.getTileViewSize() : null, TileFixedShareTransitionProperty.Companion.getSIZE_1X1())) {
                f = 1.0f;
            }
            valuesOfDiffState.put(weakReference, Float.valueOf(f));
        }
        this.springAnimParam.setValue(Intrinsics.areEqual(getCurSpanSize(), TileFixedShareTransitionProperty.Companion.getSIZE_1X1()) ? 1.0f : 0.0f);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty
    public TileFixedShareTransitionProperty createShareTransitionCopy(ViewGroup viewGroup) {
        TileFixedBackgroundColorShareTransitionProperty tileFixedBackgroundColorShareTransitionProperty = new TileFixedBackgroundColorShareTransitionProperty(viewGroup, getSharedElementId());
        TileFixedShareTransitionProperty.SpringAnimParam springAnimParam = this.springAnimParam;
        tileFixedBackgroundColorShareTransitionProperty.springAnimParam = springAnimParam.copy(springAnimParam.value, springAnimParam.velocity, Intrinsics.areEqual(DeformationFrameLayout.Companion.getSize(viewGroup), TileFixedShareTransitionProperty.Companion.getSIZE_1X1()) ? 0.0f : 1.0f);
        if (this.springAnimParam.getValue() == tileFixedBackgroundColorShareTransitionProperty.springAnimParam.getFinalPosition()) {
            return tileFixedBackgroundColorShareTransitionProperty;
        }
        COUISpringAnimation springAnimation = tileFixedBackgroundColorShareTransitionProperty.getSpringAnimation();
        springAnimation.setStartValue(tileFixedBackgroundColorShareTransitionProperty.springAnimParam.getValue());
        springAnimation.setStartVelocity(tileFixedBackgroundColorShareTransitionProperty.springAnimParam.getVelocity());
        springAnimation.animateToFinalPosition(tileFixedBackgroundColorShareTransitionProperty.springAnimParam.getFinalPosition());
        return tileFixedBackgroundColorShareTransitionProperty;
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public Float getValue(View view) {
        return Float.valueOf(this.curFraction);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty
    public final void initPreView() {
        SpanSize curSpanSize = getCurSpanSize();
        TileFixedShareTransitionProperty.Companion companion = TileFixedShareTransitionProperty.Companion;
        if (Intrinsics.areEqual(curSpanSize, companion.getSIZE_1X1())) {
            setValue(Float.valueOf(0.0f));
        } else if (Intrinsics.areEqual(getCurSpanSize(), companion.getSIZE_2X1())) {
            setValue(Float.valueOf(1.0f));
        }
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final void onTransitionEnd(boolean z) throws NoSuchFieldException {
        super.onTransitionEnd(false);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "TileFixedBackgroundColorShareTransitionProperty-->".concat("onTransitionEnd cancelled=false, isCreateSpringAnimation=" + this.isCreateSpringAnimation + ", tileDrawable=" + this.tileDrawable));
        }
        if (this.isCreateSpringAnimation) {
            getSpringAnimation().cancel();
        }
        ViewGroup targetViewHost = getTargetViewHost();
        if (targetViewHost != null) {
            ShareTransitionProperty.Companion.clearIdCache(targetViewHost, getSharedElementId());
        }
        PathCornerDrawable pathCornerDrawable = this.tileDrawable;
        if (pathCornerDrawable != null) {
            pathCornerDrawable.setDeformFraction(null);
        }
    }

    public void setValue(View view, float f) {
        this.curFraction = f;
        Drawable background = view.getBackground();
        TileTransitionDrawable tileTransitionDrawable = background instanceof TileTransitionDrawable ? (TileTransitionDrawable) background : null;
        if (tileTransitionDrawable != null) {
            tileTransitionDrawable.setDeformFraction(Float.valueOf(this.springAnimParam.getValue()));
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty
    public final void startTransition(float f, float f2, Object obj, Object obj2) {
        ((Number) obj).floatValue();
        ((Number) obj2).floatValue();
        float f3 = Intrinsics.areEqual(getCurSpanSize(), TileFixedShareTransitionProperty.Companion.getSIZE_1X1()) ? 0.0f : 1.0f;
        this.springAnimParam.setFinalPosition(f3);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("startTransition finalPosition = ", f3, "TileFixedBackgroundColorShareTransitionProperty-->", "SystemUi--QuickSettings");
        }
        getSpringAnimation().animateToFinalPosition(f3);
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final /* bridge */ /* synthetic */ void setValue(View view, Object obj) {
        setValue(view, ((Number) obj).floatValue());
    }
}
