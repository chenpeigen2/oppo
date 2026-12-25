package com.android.systemui.statusbar.phone;

import android.util.Property;
import android.view.View;
import androidx.core.animation.ObjectAnimator;
import com.android.app.animation.InterpolatorsAndroidX;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusSysIconVisStateApplier {
    public static final Companion Companion = new Companion();
    private static final Property<VisStateIcon, Float> ICON_APPEAR_AMOUNT = new OplusSysIconVisStateApplier$Companion$ICON_APPEAR_AMOUNT$1("iconAppearAmount");
    private Runnable deferredInvisibleRunnable;
    private final VisStateIcon icon;
    private ObjectAnimator iconAppearAnimator;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
    }

    public OplusSysIconVisStateApplier(VisStateIcon visStateIcon) {
        this.icon = visStateIcon;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setVisibleState(boolean z, boolean z2, Runnable runnable, Runnable runnable2) {
        ObjectAnimator objectAnimator = this.iconAppearAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        float f = z ? 1.0f : 0.0f;
        if (ScrimUtil.isBAnimLevel(false) || ScrimUtil.isBPAnimLevel(false) || ScrimUtil.isC3AnimLevel()) {
            Runnable runnable3 = this.deferredInvisibleRunnable;
            if (runnable3 != null) {
                Object obj = this.icon;
                View view = obj instanceof View ? (View) obj : null;
                if (view != null) {
                    view.removeCallbacks(runnable3);
                }
            }
            this.deferredInvisibleRunnable = null;
            VisStateIcon visStateIcon = this.icon;
            if (z) {
                if (visStateIcon.getAppearAmount() != 1.0f) {
                    this.icon.setAppearAmount(1.0f);
                }
                runnable.run();
                return;
            }
            View view2 = visStateIcon instanceof View ? (View) visStateIcon : null;
            if (z2 && view2 != null && visStateIcon.getAppearAmount() != 0.0f) {
                if (this.icon.getAppearAmount() != 1.0f) {
                    this.icon.setAppearAmount(1.0f);
                }
                OplusSysIconVisStateApplier$applyAlphaOnlyAppear$deferred$1 oplusSysIconVisStateApplier$applyAlphaOnlyAppear$deferred$1 = new OplusSysIconVisStateApplier$applyAlphaOnlyAppear$deferred$1();
                oplusSysIconVisStateApplier$applyAlphaOnlyAppear$deferred$1.this$0 = this;
                oplusSysIconVisStateApplier$applyAlphaOnlyAppear$deferred$1.$invisibleRunnable = runnable2;
                VarHandle.storeStoreFence();
                this.deferredInvisibleRunnable = oplusSysIconVisStateApplier$applyAlphaOnlyAppear$deferred$1;
                view2.postDelayed(oplusSysIconVisStateApplier$applyAlphaOnlyAppear$deferred$1, 200L);
                return;
            }
            this.icon.setAppearAmount(0.0f);
        } else if (f != this.icon.getAppearAmount()) {
            if (z2) {
                if (!z) {
                    runnable = null;
                }
                if (z) {
                    runnable2 = null;
                }
                VisStateIcon visStateIcon2 = this.icon;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(visStateIcon2, ICON_APPEAR_AMOUNT, visStateIcon2.getAppearAmount(), f);
                objectAnimatorOfFloat.setInterpolator(InterpolatorsAndroidX.TOUCH_RESPONSE);
                objectAnimatorOfFloat.setDuration(f <= 0.0f ? 333L : 200L);
                OplusSysIconVisStateApplier$setVisibleState$lambda$2$$inlined$doOnStart$1 oplusSysIconVisStateApplier$setVisibleState$lambda$2$$inlined$doOnStart$1 = new OplusSysIconVisStateApplier$setVisibleState$lambda$2$$inlined$doOnStart$1();
                oplusSysIconVisStateApplier$setVisibleState$lambda$2$$inlined$doOnStart$1.$runnableWhenAnimationStart$inlined = runnable;
                VarHandle.storeStoreFence();
                objectAnimatorOfFloat.addListener(oplusSysIconVisStateApplier$setVisibleState$lambda$2$$inlined$doOnStart$1);
                OplusSysIconVisStateApplier$setVisibleState$lambda$2$$inlined$doOnEnd$1 oplusSysIconVisStateApplier$setVisibleState$lambda$2$$inlined$doOnEnd$1 = new OplusSysIconVisStateApplier$setVisibleState$lambda$2$$inlined$doOnEnd$1();
                oplusSysIconVisStateApplier$setVisibleState$lambda$2$$inlined$doOnEnd$1.$runnableWhenAnimationEnd$inlined = runnable2;
                oplusSysIconVisStateApplier$setVisibleState$lambda$2$$inlined$doOnEnd$1.this$0 = this;
                VarHandle.storeStoreFence();
                objectAnimatorOfFloat.addListener(oplusSysIconVisStateApplier$setVisibleState$lambda$2$$inlined$doOnEnd$1);
                objectAnimatorOfFloat.start();
                this.iconAppearAnimator = objectAnimatorOfFloat;
                return;
            }
            this.icon.setAppearAmount(f);
        }
        if (!z) {
            runnable = runnable2;
        }
        runnable.run();
    }
}
