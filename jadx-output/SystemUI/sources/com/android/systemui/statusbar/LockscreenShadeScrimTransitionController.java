package com.android.systemui.statusbar;

import android.content.Context;
import android.util.IndentingPrintWriter;
import android.util.MathUtils;
import com.android.systemui.R;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.phone.ScrimController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.SplitShadeStateController;
import dagger.Lazy;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LockscreenShadeScrimTransitionController extends AbstractLockscreenShadeTransitionController {
    private final CoroutineScope backgroundScope;
    public float notificationsScrimDragAmount;
    public float notificationsScrimProgress;
    public int notificationsScrimTransitionDelay;
    public int notificationsScrimTransitionDistance;
    private final Lazy scrimController;
    public float scrimProgress;
    public int scrimTransitionDistance;

    public LockscreenShadeScrimTransitionController(Lazy lazy, Context context, ConfigurationController configurationController, DumpManager dumpManager, SplitShadeStateController splitShadeStateController, ShadeModeInteractor shadeModeInteractor, CoroutineScope coroutineScope) {
        super(context, configurationController, dumpManager, splitShadeStateController, shadeModeInteractor, coroutineScope);
        this.scrimController = lazy;
        this.backgroundScope = coroutineScope;
    }

    @Override // com.android.systemui.statusbar.AbstractLockscreenShadeTransitionController
    public void dump(IndentingPrintWriter indentingPrintWriter) {
        indentingPrintWriter.println("LockscreenShadeScrimTransitionController:");
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("Resources:");
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("scrimTransitionDistance: " + this.scrimTransitionDistance);
        indentingPrintWriter.println("notificationsScrimTransitionDelay: " + this.notificationsScrimTransitionDelay);
        indentingPrintWriter.println("notificationsScrimTransitionDistance: " + this.notificationsScrimTransitionDistance);
        indentingPrintWriter.decreaseIndent();
        indentingPrintWriter.println("State");
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("dragDownAmount: " + getDragDownAmount());
        indentingPrintWriter.println("scrimProgress: " + this.scrimProgress);
        indentingPrintWriter.println("notificationsScrimProgress: " + this.notificationsScrimProgress);
        indentingPrintWriter.println("notificationsScrimDragAmount: " + this.notificationsScrimDragAmount);
    }

    public final float getNotificationsScrimDragAmount() {
        return this.notificationsScrimDragAmount;
    }

    public final float getNotificationsScrimProgress() {
        return this.notificationsScrimProgress;
    }

    public final float getScrimProgress() {
        return this.scrimProgress;
    }

    @Override // com.android.systemui.statusbar.AbstractLockscreenShadeTransitionController
    public final void onDragDownAmountChanged(float f) {
        this.scrimProgress = MathUtils.saturate(f / this.scrimTransitionDistance);
        float f2 = f - this.notificationsScrimTransitionDelay;
        this.notificationsScrimDragAmount = f2;
        this.notificationsScrimProgress = MathUtils.saturate(f2 / this.notificationsScrimTransitionDistance);
        ((ScrimController) this.scrimController.get()).setTransitionToFullShadeProgress(this.scrimProgress, this.notificationsScrimProgress);
    }

    public final void setNotificationsScrimDragAmount(float f) {
        this.notificationsScrimDragAmount = f;
    }

    public final void setNotificationsScrimProgress(float f) {
        this.notificationsScrimProgress = f;
    }

    public final void setScrimProgress(float f) {
        this.scrimProgress = f;
    }

    @Override // com.android.systemui.statusbar.AbstractLockscreenShadeTransitionController
    public final void updateResources() {
        this.scrimTransitionDistance = getContext().getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_scrim_transition_distance);
        this.notificationsScrimTransitionDelay = getContext().getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_notifications_scrim_transition_delay);
        this.notificationsScrimTransitionDistance = getContext().getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_notifications_scrim_transition_distance);
    }
}
