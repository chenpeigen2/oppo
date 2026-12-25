package com.oplus.systemui.notification.headsup.windowframe;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class HeadsUpCOUItouchMotionAnimator$childSizeChangeListener$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ HeadsUpCOUItouchMotionAnimator this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i4 - i2;
        int i10 = i8 - i6;
        if (i3 - i == i7 - i5 && i9 == i10) {
            return;
        }
        HeadsUpCOUItouchMotionAnimator headsUpCOUItouchMotionAnimator = this.this$0;
        view.getClass();
        headsUpCOUItouchMotionAnimator.updateTouchMotionAnimatorSize(view);
        this.this$0.onTransformApplied.invoke();
    }
}
