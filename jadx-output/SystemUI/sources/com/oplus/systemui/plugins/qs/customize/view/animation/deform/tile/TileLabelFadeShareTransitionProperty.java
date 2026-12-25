package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile;

import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileShareTransitionProperty;
import com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TileLabelFadeShareTransitionProperty extends TileShareTransitionProperty {
    private final Map<SpanSize, AnimParam> animParams;
    private TileShareTransitionProperty.SpringAnimParam springAnimParam;
    private final Lazy springAnimation$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimParam {
        public final float alpha;
        private final View child;
        private final OplusQSResizeableTileView hostView;

        public AnimParam(float f, OplusQSResizeableTileView oplusQSResizeableTileView, View view) {
            this.alpha = f;
            this.hostView = oplusQSResizeableTileView;
            this.child = view;
        }

        public final OplusQSResizeableTileView component2() {
            return this.hostView;
        }

        public final View component3() {
            return this.child;
        }

        public final AnimParam copy(float f, OplusQSResizeableTileView oplusQSResizeableTileView, View view) {
            return new AnimParam(f, oplusQSResizeableTileView, view);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AnimParam)) {
                return false;
            }
            AnimParam animParam = (AnimParam) obj;
            return Float.compare(this.alpha, animParam.alpha) == 0 && Intrinsics.areEqual(this.hostView, animParam.hostView) && Intrinsics.areEqual(this.child, animParam.child);
        }

        public final float getAlpha() {
            return this.alpha;
        }

        public final View getChild() {
            return this.child;
        }

        public final OplusQSResizeableTileView getHostView() {
            return this.hostView;
        }

        public final int hashCode() {
            int iHashCode = (this.hostView.hashCode() + (Float.hashCode(this.alpha) * 31)) * 31;
            View view = this.child;
            return iHashCode + (view == null ? 0 : view.hashCode());
        }

        public String toString() {
            return "AnimParam(alpha=" + this.alpha + ", hostView=" + this.hostView + ", child=" + this.child + ")";
        }
    }

    public static COUISpringAnimation $r8$lambda$7hKtVTHKWF3Pl7MAA6EHo6MGU_I(TileLabelFadeShareTransitionProperty tileLabelFadeShareTransitionProperty) {
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimation = tileLabelFadeShareTransitionProperty.createSpringAnimation("开关形变标题显隐动画", tileLabelFadeShareTransitionProperty.springAnimParam.getValue(), OliveLinkConnector.SEP_QS_SERVER_NAME);
        TileLabelFadeShareTransitionProperty$springAnimation$2$1$1 tileLabelFadeShareTransitionProperty$springAnimation$2$1$1 = new TileLabelFadeShareTransitionProperty$springAnimation$2$1$1();
        tileLabelFadeShareTransitionProperty$springAnimation$2$1$1.this$0 = tileLabelFadeShareTransitionProperty;
        VarHandle.storeStoreFence();
        cOUISpringAnimationCreateSpringAnimation.addUpdateListener(tileLabelFadeShareTransitionProperty$springAnimation$2$1$1);
        return cOUISpringAnimationCreateSpringAnimation;
    }

    public TileLabelFadeShareTransitionProperty(ViewGroup viewGroup, int i) {
        super(viewGroup, i, Float.valueOf(0.0f), Float.valueOf(Float.MIN_VALUE));
        this.animParams = new LinkedHashMap();
        this.springAnimParam = new TileShareTransitionProperty.SpringAnimParam();
        TileLabelFadeShareTransitionProperty$$ExternalSyntheticLambda0 tileLabelFadeShareTransitionProperty$$ExternalSyntheticLambda0 = new TileLabelFadeShareTransitionProperty$$ExternalSyntheticLambda0();
        tileLabelFadeShareTransitionProperty$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.springAnimation$delegate = LazyKt__LazyJVMKt.lazy(tileLabelFadeShareTransitionProperty$$ExternalSyntheticLambda0);
    }

    private final COUISpringAnimation getSpringAnimation() {
        return (COUISpringAnimation) this.springAnimation$delegate.getValue();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileShareTransitionProperty, com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void captureValues(List<? extends ViewGroup> list) throws NoSuchFieldException {
        super.captureValues(list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof OplusQSResizeableTileView) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            OplusQSResizeableTileView oplusQSResizeableTileView = (OplusQSResizeableTileView) obj2;
            View viewFindViewByIdUseCache = ShareTransitionProperty.Companion.findViewByIdUseCache(oplusQSResizeableTileView, getSharedElementId(), false);
            this.animParams.put(oplusQSResizeableTileView.getTileViewSize(), new AnimParam(viewFindViewByIdUseCache != null ? viewFindViewByIdUseCache.getTransitionAlpha() : 0.0f, oplusQSResizeableTileView, viewFindViewByIdUseCache));
            if (oplusQSResizeableTileView.equals(getTargetViewHost())) {
                this.springAnimParam.setValue(viewFindViewByIdUseCache != null ? 1.0f : 0.0f);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileShareTransitionProperty
    public TileShareTransitionProperty createShareTransitionCopy(ViewGroup viewGroup) {
        TileLabelFadeShareTransitionProperty tileLabelFadeShareTransitionProperty = new TileLabelFadeShareTransitionProperty(viewGroup, getSharedElementId());
        tileLabelFadeShareTransitionProperty.animParams.putAll(this.animParams);
        TileShareTransitionProperty.SpringAnimParam springAnimParam = this.springAnimParam;
        tileLabelFadeShareTransitionProperty.springAnimParam = springAnimParam.copy(springAnimParam.value, springAnimParam.velocity, springAnimParam.finalPosition);
        tileLabelFadeShareTransitionProperty.setValue(Float.valueOf(this.springAnimParam.getValue()));
        if (this.springAnimParam.getValue() == this.springAnimParam.getFinalPosition()) {
            return tileLabelFadeShareTransitionProperty;
        }
        COUISpringAnimation springAnimation = tileLabelFadeShareTransitionProperty.getSpringAnimation();
        springAnimation.setStartValue(this.springAnimParam.getValue());
        springAnimation.setStartVelocity(this.springAnimParam.getVelocity());
        springAnimation.animateToFinalPosition(this.springAnimParam.getFinalPosition());
        return tileLabelFadeShareTransitionProperty;
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public Float getValue(View view) {
        return Float.valueOf(view.getTransitionAlpha());
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final void onTransitionEnd(boolean z) throws NoSuchFieldException {
        super.onTransitionEnd(false);
        if (this.isCreateSpringAnimation) {
            getSpringAnimation().cancel();
        }
        Iterator<T> it = this.animParams.values().iterator();
        while (it.hasNext()) {
            View child = ((AnimParam) it.next()).getChild();
            if (child != null) {
                child.setVisibility(0);
                child.setTransitionAlpha(1.0f);
            }
        }
        ViewGroup targetViewHost = getTargetViewHost();
        if (targetViewHost != null) {
            ShareTransitionProperty.Companion.clearIdCache(targetViewHost, getSharedElementId());
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileShareTransitionProperty
    public void setProgress(SpanSize spanSize, SpanSize spanSize2, float f, float f2) {
        if (Intrinsics.areEqual(spanSize, spanSize2)) {
            return;
        }
        AnimParam animParam = this.animParams.get(spanSize2);
        View child = animParam != null ? animParam.getChild() : null;
        TileShareTransitionProperty.SpringAnimParam springAnimParam = this.springAnimParam;
        if (child != null) {
            springAnimParam.setFinalPosition(1.0f);
        } else {
            springAnimParam.setFinalPosition(0.0f);
        }
        getSpringAnimation().animateToFinalPosition(this.springAnimParam.getFinalPosition());
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final /* bridge */ /* synthetic */ void setValue(View view, Object obj) {
        setValue(view, ((Number) obj).floatValue());
    }

    public void setValue(View view, float f) {
        view.setVisibility(0);
        view.setTransitionAlpha(f);
    }
}
