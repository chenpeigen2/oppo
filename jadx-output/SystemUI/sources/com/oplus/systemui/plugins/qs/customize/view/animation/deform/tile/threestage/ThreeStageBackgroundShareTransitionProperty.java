package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage;

import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView;
import com.oplus.systemui.qs.base.res.drawable.TileTransitionDrawable;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.outline.PathCornerDrawable;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ThreeStageBackgroundShareTransitionProperty extends ThreeStageShareTransitionProperty {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ThreeStageBackgroundShareTransitionProperty";
    public float curFraction;
    private final SpanSize oneXOneSpanSize;
    private final PathCornerDrawable tileDrawable;
    private final OplusQSResizeableTileView tileView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ThreeStageBackgroundShareTransitionProperty(ViewGroup viewGroup, int i) {
        Float fValueOf = Float.valueOf(0.0f);
        super(viewGroup, i, fValueOf, fValueOf);
        OplusQSResizeableTileView oplusQSResizeableTileView = viewGroup instanceof OplusQSResizeableTileView ? (OplusQSResizeableTileView) viewGroup : null;
        this.tileView = oplusQSResizeableTileView;
        Object backgroundDrawable = oplusQSResizeableTileView != null ? oplusQSResizeableTileView.getBackgroundDrawable() : null;
        this.tileDrawable = backgroundDrawable instanceof PathCornerDrawable ? (PathCornerDrawable) backgroundDrawable : null;
        this.oneXOneSpanSize = SpanCache.INSTANCE.spanSize(1, 1);
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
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
            if (Intrinsics.areEqual(oplusQSResizeableTileView != null ? oplusQSResizeableTileView.getTileViewSize() : null, this.oneXOneSpanSize)) {
                f = 1.0f;
            }
            valuesOfDiffState.put(weakReference, Float.valueOf(f));
        }
        getSpringAnimParam().setValue(Intrinsics.areEqual(getCurEndSpanSize(), this.oneXOneSpanSize) ? 1.0f : 0.0f);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageShareTransitionProperty
    public ThreeStageShareTransitionProperty createShareTransitionCopy(ViewGroup viewGroup) {
        return new ThreeStageBackgroundShareTransitionProperty(viewGroup, getSharedElementId());
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public Float getValue(View view) {
        return Float.valueOf(this.curFraction);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageShareTransitionProperty
    public final void onAnimateUpdate(float f) {
        getSpringAnimParam().setValue(f);
        setValue(Float.valueOf(f));
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageShareTransitionProperty, com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final void onTransitionEnd(boolean z) throws NoSuchFieldException {
        super.onTransitionEnd(false);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "ThreeStageBackgroundShareTransitionProperty-->".concat("onTransitionEnd cancelled=false, tileDrawable=" + this.tileDrawable));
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
            tileTransitionDrawable.setDeformFraction(Float.valueOf(getSpringAnimParam().getValue()));
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageShareTransitionProperty
    public final void startTransition(Object obj, Object obj2) {
        ((Number) obj).floatValue();
        ((Number) obj2).floatValue();
        float value = getSpringAnimParam().getValue();
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimation$default = ThreeStageShareTransitionProperty.createSpringAnimation$default(this, "三段式开关形变背景颜色动画", 0.3f, 0.0f, value, 12);
        getSpringAnimParam().setStartValue(value);
        float f = Intrinsics.areEqual(getCurEndSpanSize(), this.oneXOneSpanSize) ? 0.0f : 1.0f;
        getSpringAnimParam().setEndValue(f);
        cOUISpringAnimationCreateSpringAnimation$default.animateToFinalPosition(f);
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final /* bridge */ /* synthetic */ void setValue(View view, Object obj) {
        setValue(view, ((Number) obj).floatValue());
    }
}
