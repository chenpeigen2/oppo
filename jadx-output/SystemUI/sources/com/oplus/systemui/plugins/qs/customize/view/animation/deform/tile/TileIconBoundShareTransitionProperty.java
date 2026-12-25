package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.OneShotPreDrawListener;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileShareTransitionProperty;
import com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplus.systemui.qs.base.shareanimation.ViewOverlayManager;
import com.oplus.systemui.qs.base.shareanimation.ViewOverlayManagerKt;
import com.oplusos.systemui.common.model.SpanSize;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.function.BiFunction;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TileIconBoundShareTransitionProperty extends TileShareTransitionProperty {
    public static final Companion Companion = new Companion();
    private final Rect curRect;
    private final Rect endRect;
    public final boolean isNestedBoundShare;
    private TileShareTransitionProperty.SpringAnimParam springAnimParam;
    private final Lazy springAnimation$delegate;
    private final Rect startRect;
    private final Rect tmpRect;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileIconBoundShareTransitionProperty$captureValues$1, reason: invalid class name */
    public final class AnonymousClass1 implements BiFunction {
        public /* synthetic */ TileIconBoundShareTransitionProperty this$0;

        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) throws NoSuchFieldException {
            Rect rectApplyBoundsDiff;
            Rect rect = (Rect) obj2;
            ViewGroup viewGroup = (ViewGroup) ((WeakReference) obj).get();
            if (viewGroup != null) {
                View viewFindViewByIdUseCache = ShareTransitionProperty.Companion.findViewByIdUseCache(viewGroup, this.this$0.getSharedElementId(), false);
                if (viewFindViewByIdUseCache != null) {
                    ViewOverlayManager.INSTANCE.captureBoundsInHost(viewFindViewByIdUseCache, viewGroup);
                    rectApplyBoundsDiff = ViewOverlayManagerKt.applyBoundsDiff(viewFindViewByIdUseCache, rect);
                } else {
                    rectApplyBoundsDiff = rect;
                }
                if (rectApplyBoundsDiff != null) {
                    return rectApplyBoundsDiff;
                }
            }
            return rect;
        }
    }

    public TileIconBoundShareTransitionProperty(ViewGroup viewGroup, int i, boolean z) {
        super(viewGroup, i, new Rect(), new Rect());
        this.isNestedBoundShare = z;
        this.startRect = new Rect();
        this.endRect = new Rect();
        this.curRect = new Rect();
        this.springAnimParam = new TileShareTransitionProperty.SpringAnimParam();
        this.tmpRect = new Rect();
        TileIconBoundShareTransitionProperty$$ExternalSyntheticLambda0 tileIconBoundShareTransitionProperty$$ExternalSyntheticLambda0 = new TileIconBoundShareTransitionProperty$$ExternalSyntheticLambda0();
        tileIconBoundShareTransitionProperty$$ExternalSyntheticLambda0.f$0 = this;
        tileIconBoundShareTransitionProperty$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        this.springAnimation$delegate = LazyKt__LazyJVMKt.lazy(tileIconBoundShareTransitionProperty$$ExternalSyntheticLambda0);
    }

    private final COUISpringAnimation getSpringAnimation() {
        return (COUISpringAnimation) this.springAnimation$delegate.getValue();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileShareTransitionProperty, com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void captureValues(List<? extends ViewGroup> list) throws NoSuchFieldException {
        Rect rect;
        super.captureValues(list);
        if (!this.isNestedBoundShare) {
            HashMap<WeakReference<ViewGroup>, Object> valuesOfDiffState = getValuesOfDiffState();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            valuesOfDiffState.replaceAll(anonymousClass1);
        }
        OplusQSResizeableTileView tileViewHost = getTileViewHost(getCurSpanSize());
        if (tileViewHost == null || (rect = (Rect) getValueFrom(tileViewHost)) == null) {
            return;
        }
        this.startRect.set(rect);
        this.curRect.set(rect);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileShareTransitionProperty
    public TileShareTransitionProperty createShareTransitionCopy(ViewGroup viewGroup) {
        TileIconBoundShareTransitionProperty tileIconBoundShareTransitionProperty = new TileIconBoundShareTransitionProperty(viewGroup, getSharedElementId(), this.isNestedBoundShare);
        tileIconBoundShareTransitionProperty.startRect.set(this.startRect);
        tileIconBoundShareTransitionProperty.endRect.set(this.endRect);
        tileIconBoundShareTransitionProperty.curRect.set(this.curRect);
        TileShareTransitionProperty.SpringAnimParam springAnimParam = this.springAnimParam;
        tileIconBoundShareTransitionProperty.springAnimParam = springAnimParam.copy(springAnimParam.value, springAnimParam.velocity, springAnimParam.finalPosition);
        if (this.springAnimParam.getValue() != this.springAnimParam.getFinalPosition()) {
            COUISpringAnimation springAnimation = tileIconBoundShareTransitionProperty.getSpringAnimation();
            springAnimation.setStartValue(this.springAnimParam.getValue());
            springAnimation.setStartVelocity(this.springAnimParam.getVelocity());
            springAnimation.animateToFinalPosition(this.springAnimParam.getFinalPosition());
        }
        TileIconBoundShareTransitionProperty$createShareTransitionCopy$$inlined$doOnPreDraw$1 tileIconBoundShareTransitionProperty$createShareTransitionCopy$$inlined$doOnPreDraw$1 = new TileIconBoundShareTransitionProperty$createShareTransitionCopy$$inlined$doOnPreDraw$1();
        tileIconBoundShareTransitionProperty$createShareTransitionCopy$$inlined$doOnPreDraw$1.$copied$inlined = tileIconBoundShareTransitionProperty;
        tileIconBoundShareTransitionProperty$createShareTransitionCopy$$inlined$doOnPreDraw$1.this$0 = this;
        tileIconBoundShareTransitionProperty$createShareTransitionCopy$$inlined$doOnPreDraw$1.$newTargetViewHost$inlined = viewGroup;
        VarHandle.storeStoreFence();
        OneShotPreDrawListener.add(viewGroup, tileIconBoundShareTransitionProperty$createShareTransitionCopy$$inlined$doOnPreDraw$1);
        return tileIconBoundShareTransitionProperty;
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public Rect getValue(View view) {
        Rect rect = new Rect();
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        return rect;
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final void onTransitionEnd(boolean z) throws NoSuchFieldException {
        View viewFindViewByIdUseCache;
        super.onTransitionEnd(false);
        if (this.isCreateSpringAnimation) {
            getSpringAnimation().cancel();
        }
        ViewGroup targetViewHost = getTargetViewHost();
        if (targetViewHost != null) {
            this.tmpRect.set((Rect) getValueFrom(targetViewHost));
            if (!this.isNestedBoundShare && (viewFindViewByIdUseCache = ShareTransitionProperty.Companion.findViewByIdUseCache(targetViewHost, getSharedElementId(), true)) != null) {
                ViewOverlayManagerKt.minusBoundsDiff(viewFindViewByIdUseCache, this.tmpRect);
            }
            setValue(this.tmpRect);
            ShareTransitionProperty.Companion.clearIdCache(targetViewHost, getSharedElementId());
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileShareTransitionProperty
    public void setProgress(SpanSize spanSize, SpanSize spanSize2, float f, float f2) {
        if (Intrinsics.areEqual(spanSize, spanSize2)) {
            return;
        }
        OplusQSResizeableTileView tileViewHost = getTileViewHost(spanSize2);
        if (tileViewHost != null) {
            this.endRect.set((Rect) getValueFrom(tileViewHost));
        }
        if (this.springAnimParam.getValue() == 1.0f) {
            this.startRect.set(this.endRect);
            this.endRect.set(this.curRect);
            this.springAnimParam.setFinalPosition(0.0f);
        } else if (this.springAnimParam.getValue() >= 0.5f) {
            Rect rect = this.tmpRect;
            rect.left = MathKt.roundToInt((this.curRect.left - ((1.0f - this.springAnimParam.getValue()) * this.endRect.left)) / this.springAnimParam.getValue());
            rect.top = MathKt.roundToInt((this.curRect.top - ((1.0f - this.springAnimParam.getValue()) * this.endRect.top)) / this.springAnimParam.getValue());
            rect.right = MathKt.roundToInt((this.curRect.right - ((1.0f - this.springAnimParam.getValue()) * this.endRect.right)) / this.springAnimParam.getValue());
            rect.bottom = MathKt.roundToInt((this.curRect.bottom - ((1.0f - this.springAnimParam.getValue()) * this.endRect.bottom)) / this.springAnimParam.getValue());
            this.startRect.set(this.endRect);
            this.endRect.set(this.tmpRect);
            this.springAnimParam.setFinalPosition(0.0f);
        } else {
            float value = this.springAnimParam.getValue();
            Rect rect2 = this.startRect;
            if (value > 0.0f) {
                rect2.left = MathKt.roundToInt((this.curRect.left - (this.springAnimParam.getValue() * this.endRect.left)) / (1.0f - this.springAnimParam.getValue()));
                rect2.top = MathKt.roundToInt((this.curRect.top - (this.springAnimParam.getValue() * this.endRect.top)) / (1.0f - this.springAnimParam.getValue()));
                rect2.right = MathKt.roundToInt((this.curRect.right - (this.springAnimParam.getValue() * this.endRect.right)) / (1.0f - this.springAnimParam.getValue()));
                rect2.bottom = MathKt.roundToInt((this.curRect.bottom - (this.springAnimParam.getValue() * this.endRect.bottom)) / (1.0f - this.springAnimParam.getValue()));
                this.springAnimParam.setFinalPosition(1.0f);
            } else {
                rect2.set(this.curRect);
                this.springAnimParam.setFinalPosition(1.0f);
            }
        }
        getSpringAnimation().animateToFinalPosition(this.springAnimParam.getFinalPosition());
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void setValue(View view, Rect rect) {
        view.setLeftTopRightBottom(rect.left, rect.top, rect.right, rect.bottom);
    }
}
