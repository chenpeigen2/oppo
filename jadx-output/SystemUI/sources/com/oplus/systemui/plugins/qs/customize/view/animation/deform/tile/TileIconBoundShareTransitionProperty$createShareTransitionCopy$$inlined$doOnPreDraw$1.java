package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile;

import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplus.systemui.qs.base.shareanimation.ViewOverlayManagerKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TileIconBoundShareTransitionProperty$createShareTransitionCopy$$inlined$doOnPreDraw$1 implements Runnable {
    public /* synthetic */ TileIconBoundShareTransitionProperty $copied$inlined;
    public /* synthetic */ ViewGroup $newTargetViewHost$inlined;
    public /* synthetic */ TileIconBoundShareTransitionProperty this$0;

    @Override // java.lang.Runnable
    public final void run() {
        View viewFindViewByIdUseCache;
        this.$copied$inlined.tmpRect.set(this.$copied$inlined.curRect);
        TileIconBoundShareTransitionProperty tileIconBoundShareTransitionProperty = this.this$0;
        if (!tileIconBoundShareTransitionProperty.isNestedBoundShare && (viewFindViewByIdUseCache = ShareTransitionProperty.Companion.findViewByIdUseCache(this.$newTargetViewHost$inlined, tileIconBoundShareTransitionProperty.getSharedElementId(), true)) != null) {
            ViewOverlayManagerKt.minusBoundsDiff(viewFindViewByIdUseCache, this.$copied$inlined.tmpRect);
        }
        TileIconBoundShareTransitionProperty tileIconBoundShareTransitionProperty2 = this.$copied$inlined;
        tileIconBoundShareTransitionProperty2.setValue(tileIconBoundShareTransitionProperty2.tmpRect);
    }
}
