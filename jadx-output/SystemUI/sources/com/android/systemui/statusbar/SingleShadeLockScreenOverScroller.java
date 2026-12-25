package com.android.systemui.statusbar;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.MathUtils;
import com.android.app.animation.Interpolators;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SingleShadeLockScreenOverScroller implements LockScreenShadeOverScroller {
    private final Context context;
    public float expansionDragDownAmount;
    public int maxOverScrollAmount;
    private final NotificationStackScrollLayoutController nsslController;
    private final SysuiStatusBarStateController statusBarStateController;
    public int totalDistanceForFullShadeTransition;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.SingleShadeLockScreenOverScroller$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ SingleShadeLockScreenOverScroller this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            this.this$0.updateResources();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        SingleShadeLockScreenOverScroller create(NotificationStackScrollLayoutController notificationStackScrollLayoutController);
    }

    public SingleShadeLockScreenOverScroller(ConfigurationController configurationController, Context context, SysuiStatusBarStateController sysuiStatusBarStateController, NotificationStackScrollLayoutController notificationStackScrollLayoutController) {
        this.context = context;
        this.statusBarStateController = sysuiStatusBarStateController;
        this.nsslController = notificationStackScrollLayoutController;
        updateResources();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        configurationController.addCallback(anonymousClass1);
    }

    @Override // com.android.systemui.statusbar.LockScreenShadeOverScroller
    public float getExpansionDragDownAmount() {
        return this.expansionDragDownAmount;
    }

    @Override // com.android.systemui.statusbar.LockScreenShadeOverScroller
    public void setExpansionDragDownAmount(float f) {
        float overshootInterpolation;
        if (f == this.expansionDragDownAmount) {
            return;
        }
        this.expansionDragDownAmount = f;
        if (this.statusBarStateController.getState() == 1) {
            float height = this.nsslController.getHeight();
            overshootInterpolation = Interpolators.getOvershootInterpolation(MathUtils.saturate(getExpansionDragDownAmount() / height), this.totalDistanceForFullShadeTransition / height) * this.maxOverScrollAmount;
        } else {
            overshootInterpolation = 0.0f;
        }
        this.nsslController.setOverScrollAmount((int) overshootInterpolation);
    }

    public final void updateResources() {
        Resources resources = this.context.getResources();
        this.totalDistanceForFullShadeTransition = resources.getDimensionPixelSize(R.dimen.lockscreen_shade_qs_transition_distance);
        this.maxOverScrollAmount = resources.getDimensionPixelSize(R.dimen.lockscreen_shade_max_over_scroll_amount);
    }
}
