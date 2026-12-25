package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.OneShotPreDrawListener;
import com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplusos.systemui.common.model.SpanSize;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TileLabelBoundShareTransitionProperty extends TileShareTransitionProperty {
    private final Rect curRect;
    public int fixedBottomMargin;
    private final Rect hostRect;
    public int maxTop;

    public TileLabelBoundShareTransitionProperty(ViewGroup viewGroup, int i) {
        super(viewGroup, i, new Rect(), new Rect());
        this.hostRect = new Rect();
        this.curRect = new Rect();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileShareTransitionProperty, com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void captureValues(List<? extends ViewGroup> list) throws NoSuchFieldException {
        super.captureValues(list);
        for (Map.Entry<WeakReference<ViewGroup>, Object> entry : getValuesOfDiffState().entrySet()) {
            OplusQSResizeableTileView tileViewHost = getTileViewHost(TileShareTransitionProperty.Companion.getSIZE_2X2());
            if (Intrinsics.areEqual(entry.getKey().get(), tileViewHost) && tileViewHost != null) {
                this.fixedBottomMargin = (tileViewHost.getHeight() - ((Rect) entry.getValue()).top) - ((Rect) entry.getValue()).height();
                this.curRect.set((Rect) entry.getValue());
                this.maxTop = ((Rect) entry.getValue()).top;
            }
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileShareTransitionProperty
    public TileShareTransitionProperty createShareTransitionCopy(ViewGroup viewGroup) {
        TileLabelBoundShareTransitionProperty tileLabelBoundShareTransitionProperty = new TileLabelBoundShareTransitionProperty(viewGroup, getSharedElementId());
        tileLabelBoundShareTransitionProperty.fixedBottomMargin = this.fixedBottomMargin;
        tileLabelBoundShareTransitionProperty.hostRect.set(this.hostRect);
        tileLabelBoundShareTransitionProperty.curRect.set(this.curRect);
        tileLabelBoundShareTransitionProperty.maxTop = this.maxTop;
        TileLabelBoundShareTransitionProperty$createShareTransitionCopy$$inlined$doOnPreDraw$1 tileLabelBoundShareTransitionProperty$createShareTransitionCopy$$inlined$doOnPreDraw$1 = new TileLabelBoundShareTransitionProperty$createShareTransitionCopy$$inlined$doOnPreDraw$1();
        tileLabelBoundShareTransitionProperty$createShareTransitionCopy$$inlined$doOnPreDraw$1.$copied$inlined = tileLabelBoundShareTransitionProperty;
        VarHandle.storeStoreFence();
        OneShotPreDrawListener.add(viewGroup, tileLabelBoundShareTransitionProperty$createShareTransitionCopy$$inlined$doOnPreDraw$1);
        return tileLabelBoundShareTransitionProperty;
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public Rect getValue(View view) {
        Rect rect = new Rect();
        rect.left = view.getLeft();
        rect.top = view.getTop();
        rect.right = view.getRight();
        rect.bottom = view.getBottom();
        return rect;
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final void onTransitionEnd(boolean z) throws NoSuchFieldException {
        super.onTransitionEnd(false);
        ViewGroup targetViewHost = getTargetViewHost();
        if (targetViewHost != null) {
            ShareTransitionProperty.Companion companion = ShareTransitionProperty.Companion;
            if (companion.findViewByIdUseCache(targetViewHost, getSharedElementId(), false) != null) {
                setValue(getValueFrom(targetViewHost));
            }
            companion.clearIdCache(targetViewHost, getSharedElementId());
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileShareTransitionProperty
    public void setProgress(SpanSize spanSize, SpanSize spanSize2, float f, float f2) {
        ViewGroup targetViewHost;
        if (!TileShareTransitionProperty.Companion.getDEFORM_PROGRESS_RANGE().contains(Float.valueOf(f2)) || (targetViewHost = getTargetViewHost()) == null) {
            return;
        }
        this.hostRect.set(targetViewHost.getLeft(), targetViewHost.getTop(), targetViewHost.getRight(), targetViewHost.getBottom());
        int iHeight = this.curRect.height();
        int iHeight2 = (this.hostRect.height() - iHeight) - this.fixedBottomMargin;
        int i = this.maxTop;
        if (iHeight2 > i) {
            iHeight2 = i;
        }
        Rect rect = this.curRect;
        rect.top = iHeight2;
        rect.bottom = iHeight2 + iHeight;
        setValue(rect);
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void setValue(View view, Rect rect) {
        view.setLeftTopRightBottom(rect.left, rect.top, rect.right, rect.bottom);
    }
}
