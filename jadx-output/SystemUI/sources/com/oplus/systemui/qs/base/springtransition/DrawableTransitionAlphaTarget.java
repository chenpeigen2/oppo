package com.oplus.systemui.qs.base.springtransition;

import com.oplus.systemui.qs.base.res.drawable.TileTransitionDrawable;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DrawableTransitionAlphaTarget implements IIntTarget {
    private final WeakReference<TileTransitionDrawable> drawableWeakRef;

    public DrawableTransitionAlphaTarget(TileTransitionDrawable tileTransitionDrawable) {
        this.drawableWeakRef = new WeakReference<>(tileTransitionDrawable);
    }

    @Override // com.oplus.systemui.qs.base.springtransition.IIntTarget
    public int get() {
        TileTransitionDrawable tileTransitionDrawable = this.drawableWeakRef.get();
        if (tileTransitionDrawable != null) {
            return tileTransitionDrawable.getTransitionAlpha();
        }
        return 255;
    }

    @Override // com.oplus.systemui.qs.base.springtransition.IIntTarget
    public void set(int i) {
        TileTransitionDrawable tileTransitionDrawable = this.drawableWeakRef.get();
        if (tileTransitionDrawable != null) {
            tileTransitionDrawable.setTransitionAlpha(i);
        }
    }
}
