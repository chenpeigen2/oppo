package com.android.systemui.surfaceeffects.view.ripple;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MultiRippleController {
    public static final Companion Companion = new Companion();
    private final MultiRippleView multipleRippleView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getMAX_RIPPLE_NUMBER$annotations() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.surfaceeffects.view.ripple.MultiRippleController$play$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ RippleAnimation $rippleAnimation;
        public /* synthetic */ MultiRippleController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.multipleRippleView.getRipples().remove(this.$rippleAnimation);
        }
    }

    public MultiRippleController(MultiRippleView multiRippleView) {
        this.multipleRippleView = multiRippleView;
    }

    public final void play(RippleAnimation rippleAnimation) {
        if (this.multipleRippleView.getRipples().size() >= 10) {
            return;
        }
        this.multipleRippleView.getRipples().add(rippleAnimation);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$rippleAnimation = rippleAnimation;
        VarHandle.storeStoreFence();
        rippleAnimation.play(anonymousClass1);
        this.multipleRippleView.invalidate();
    }

    public final void updateColor(int i) {
        ArrayList<RippleAnimation> ripples = this.multipleRippleView.getRipples();
        int size = ripples.size();
        int i2 = 0;
        while (i2 < size) {
            RippleAnimation rippleAnimation = ripples.get(i2);
            i2++;
            rippleAnimation.updateColor(i);
        }
    }
}
