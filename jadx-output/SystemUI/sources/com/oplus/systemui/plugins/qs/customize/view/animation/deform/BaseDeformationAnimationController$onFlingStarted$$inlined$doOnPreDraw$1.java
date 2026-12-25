package com.oplus.systemui.plugins.qs.customize.view.animation.deform;

import android.graphics.Rect;
import com.oplus.posteffect.BlurDrawable;
import com.oplusos.systemui.common.util.ReflectionUtils;
import java.util.List;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BaseDeformationAnimationController$onFlingStarted$$inlined$doOnPreDraw$1 implements Runnable {
    public /* synthetic */ List $blurDrawableMapper$inlined;

    @Override // java.lang.Runnable
    public final void run() throws NoSuchFieldException {
        for (Pair pair : this.$blurDrawableMapper$inlined) {
            Object value = ReflectionUtils.getValue(BlurDrawable.class, pair.getSecond(), "curPosition");
            Rect rect = value instanceof Rect ? (Rect) value : null;
            Object value2 = ReflectionUtils.getValue(BlurDrawable.class, pair.getFirst(), "curPosition");
            Rect rect2 = value2 instanceof Rect ? (Rect) value2 : null;
            if (rect2 != null && rect != null) {
                rect.top = rect2.top;
                rect.left = rect2.left;
                rect.right = rect2.right;
                rect.bottom = rect2.bottom;
            }
            ReflectionUtils.setValue(BlurDrawable.class, pair.getSecond(), "matrixDirty", Boolean.TRUE);
        }
    }
}
