package com.android.systemui.statusbar.events;

import android.graphics.Rect;
import android.widget.FrameLayout;
import androidx.core.animation.ValueAnimator;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsChangedListener;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SystemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1 implements StatusBarContentInsetsChangedListener {
    public /* synthetic */ SystemEventChipAnimationControllerImpl this$0;

    @Override // com.android.systemui.statusbar.layout.StatusBarContentInsetsChangedListener
    public final void onStatusBarContentInsetsChanged() {
        SystemEventChipAnimationControllerImpl systemEventChipAnimationControllerImpl = this.this$0;
        Rect statusBarContentAreaForCurrentRotation = systemEventChipAnimationControllerImpl.contentInsetsProvider.getStatusBarContentAreaForCurrentRotation();
        FrameLayout frameLayout = systemEventChipAnimationControllerImpl.animationWindowView;
        if (frameLayout == null) {
            frameLayout = null;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        layoutParams.height = statusBarContentAreaForCurrentRotation.height();
        FrameLayout frameLayout2 = systemEventChipAnimationControllerImpl.animationWindowView;
        (frameLayout2 != null ? frameLayout2 : null).setLayoutParams(layoutParams);
        BackgroundAnimatableView backgroundAnimatableView = systemEventChipAnimationControllerImpl.currentAnimatedView;
        if (backgroundAnimatableView != null) {
            systemEventChipAnimationControllerImpl.updateChipBounds(backgroundAnimatableView, statusBarContentAreaForCurrentRotation);
            ValueAnimator duration = ValueAnimator.ofInt(0, 1).setDuration(0L);
            SystemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1$onStatusBarContentInsetsChanged$1$1 systemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1$onStatusBarContentInsetsChanged$1$1 = new SystemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1$onStatusBarContentInsetsChanged$1$1();
            systemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1$onStatusBarContentInsetsChanged$1$1.this$0 = systemEventChipAnimationControllerImpl;
            VarHandle.storeStoreFence();
            duration.addUpdateListener(systemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1$onStatusBarContentInsetsChanged$1$1);
            duration.start();
        }
    }
}
