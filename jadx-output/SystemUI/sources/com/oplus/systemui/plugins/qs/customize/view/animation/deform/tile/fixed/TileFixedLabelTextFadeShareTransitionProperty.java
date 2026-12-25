package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed;

import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty;
import com.oplus.systemui.plugins.qs.customize.view.deformation.DeformationFrameLayout;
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
public final class TileFixedLabelTextFadeShareTransitionProperty extends TileFixedShareTransitionProperty {
    public static final Companion Companion = new Companion();
    private final Map<SpanSize, AnimParam> animParams;
    private TileFixedShareTransitionProperty.SpringAnimParam springAnimParam;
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* renamed from: $r8$lambda$IwkcU-Pubz6G-HwAm7bM35yV514, reason: not valid java name */
    public static COUISpringAnimation m10378$r8$lambda$IwkcUPubz6GHwAm7bM35yV514(TileFixedLabelTextFadeShareTransitionProperty tileFixedLabelTextFadeShareTransitionProperty) {
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimation = tileFixedLabelTextFadeShareTransitionProperty.createSpringAnimation("开关固定形变文字显隐动画", tileFixedLabelTextFadeShareTransitionProperty.springAnimParam.getValue(), 0.0f, 0.2f, OliveLinkConnector.SEP_QS_SERVER_NAME);
        TileFixedLabelTextFadeShareTransitionProperty$springAnimation$2$1$1 tileFixedLabelTextFadeShareTransitionProperty$springAnimation$2$1$1 = new TileFixedLabelTextFadeShareTransitionProperty$springAnimation$2$1$1();
        tileFixedLabelTextFadeShareTransitionProperty$springAnimation$2$1$1.this$0 = tileFixedLabelTextFadeShareTransitionProperty;
        VarHandle.storeStoreFence();
        cOUISpringAnimationCreateSpringAnimation.addUpdateListener(tileFixedLabelTextFadeShareTransitionProperty$springAnimation$2$1$1);
        return cOUISpringAnimationCreateSpringAnimation;
    }

    public TileFixedLabelTextFadeShareTransitionProperty(ViewGroup viewGroup, int i) {
        super(viewGroup, i, Float.valueOf(0.0f), Float.valueOf(Float.MIN_VALUE));
        this.animParams = new LinkedHashMap();
        this.springAnimParam = new TileFixedShareTransitionProperty.SpringAnimParam();
        TileFixedLabelTextFadeShareTransitionProperty$$ExternalSyntheticLambda0 tileFixedLabelTextFadeShareTransitionProperty$$ExternalSyntheticLambda0 = new TileFixedLabelTextFadeShareTransitionProperty$$ExternalSyntheticLambda0();
        tileFixedLabelTextFadeShareTransitionProperty$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.springAnimation$delegate = LazyKt__LazyJVMKt.lazy(tileFixedLabelTextFadeShareTransitionProperty$$ExternalSyntheticLambda0);
    }

    private final COUISpringAnimation getSpringAnimation() {
        return (COUISpringAnimation) this.springAnimation$delegate.getValue();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty, com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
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
        while (true) {
            float transitionAlpha = 0.0f;
            if (i >= size) {
                break;
            }
            Object obj2 = arrayList.get(i);
            i++;
            OplusQSResizeableTileView oplusQSResizeableTileView = (OplusQSResizeableTileView) obj2;
            View viewFindViewByIdUseCache = ShareTransitionProperty.Companion.findViewByIdUseCache(oplusQSResizeableTileView, getSharedElementId(), false);
            if (viewFindViewByIdUseCache != null) {
                transitionAlpha = viewFindViewByIdUseCache.getTransitionAlpha();
            }
            this.animParams.put(oplusQSResizeableTileView.getTileViewSize(), new AnimParam(transitionAlpha, oplusQSResizeableTileView, viewFindViewByIdUseCache));
        }
        boolean zAreEqual = Intrinsics.areEqual(getCurSpanSize(), TileFixedShareTransitionProperty.Companion.getSIZE_1X1());
        TileFixedShareTransitionProperty.SpringAnimParam springAnimParam = this.springAnimParam;
        if (zAreEqual) {
            springAnimParam.setValue(1.0f);
        } else {
            springAnimParam.setValue(0.0f);
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty
    public TileFixedShareTransitionProperty createShareTransitionCopy(ViewGroup viewGroup) {
        TileFixedLabelTextFadeShareTransitionProperty tileFixedLabelTextFadeShareTransitionProperty = new TileFixedLabelTextFadeShareTransitionProperty(viewGroup, getSharedElementId());
        tileFixedLabelTextFadeShareTransitionProperty.animParams.putAll(this.animParams);
        TileFixedShareTransitionProperty.SpringAnimParam springAnimParam = this.springAnimParam;
        tileFixedLabelTextFadeShareTransitionProperty.springAnimParam = springAnimParam.copy(springAnimParam.value, springAnimParam.velocity, Intrinsics.areEqual(DeformationFrameLayout.Companion.getSize(viewGroup), TileFixedShareTransitionProperty.Companion.getSIZE_1X1()) ? 0.0f : 1.0f);
        tileFixedLabelTextFadeShareTransitionProperty.setValue(Float.valueOf(this.springAnimParam.getValue()));
        if (this.springAnimParam.getValue() == tileFixedLabelTextFadeShareTransitionProperty.springAnimParam.getFinalPosition()) {
            return tileFixedLabelTextFadeShareTransitionProperty;
        }
        COUISpringAnimation springAnimation = tileFixedLabelTextFadeShareTransitionProperty.getSpringAnimation();
        springAnimation.setStartValue(tileFixedLabelTextFadeShareTransitionProperty.springAnimParam.getValue());
        springAnimation.setStartVelocity(tileFixedLabelTextFadeShareTransitionProperty.springAnimParam.getVelocity());
        springAnimation.animateToFinalPosition(tileFixedLabelTextFadeShareTransitionProperty.springAnimParam.getFinalPosition());
        return tileFixedLabelTextFadeShareTransitionProperty;
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public Float getValue(View view) {
        return Float.valueOf(view.getTransitionAlpha());
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty
    public final void initPreView() {
        SpanSize curSpanSize = getCurSpanSize();
        TileFixedShareTransitionProperty.Companion companion = TileFixedShareTransitionProperty.Companion;
        if (Intrinsics.areEqual(curSpanSize, companion.getSIZE_1X1())) {
            setValue(Float.valueOf(1.0f));
        } else if (Intrinsics.areEqual(getCurSpanSize(), companion.getSIZE_2X1())) {
            setValue(Float.valueOf(0.0f));
        }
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

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final /* bridge */ /* synthetic */ void setValue(View view, Object obj) {
        setValue(view, ((Number) obj).floatValue());
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty
    public final void startTransition(float f, float f2, Object obj, Object obj2) {
        ((Number) obj).floatValue();
        float fFloatValue = ((Number) obj2).floatValue();
        if (fFloatValue == 0.0f) {
            getSpringAnimation().setSpring(new COUISpringForce().setBounce(0.0f).setResponse(0.2f));
        } else {
            getSpringAnimation().setSpring(new COUISpringForce().setBounce(0.0f).setResponse(0.4f));
        }
        if (getSpringAnimation().mRunning) {
            getSpringAnimation().cancel();
        }
        this.springAnimParam.setFinalPosition(fFloatValue);
        getSpringAnimation().animateToFinalPosition(this.springAnimParam.getFinalPosition());
    }

    public void setValue(View view, float f) {
        view.setVisibility(0);
        view.setTransitionAlpha(f);
    }
}
