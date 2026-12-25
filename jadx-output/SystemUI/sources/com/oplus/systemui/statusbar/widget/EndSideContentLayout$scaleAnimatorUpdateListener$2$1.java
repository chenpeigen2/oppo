package com.oplus.systemui.statusbar.widget;

import android.animation.ValueAnimator;
import com.oplus.systemui.statusbar.seeding.ScaleChangedListener;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class EndSideContentLayout$scaleAnimatorUpdateListener$2$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ EndSideContentLayout this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float scaleX = this.this$0.getScaleX();
        List<ScaleChangedListener> scaleChangedListeners = this.this$0.getScaleChangedListeners();
        if (scaleChangedListeners != null) {
            Iterator<T> it = scaleChangedListeners.iterator();
            while (it.hasNext()) {
                ((ScaleChangedListener) it.next()).onScaleChanged(scaleX);
            }
        }
    }
}
