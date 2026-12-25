package com.android.systemui.keyguard.ui.view;

import android.graphics.Rect;
import android.os.DeadObjectException;
import android.util.Log;
import android.view.View;
import com.android.systemui.keyguard.domain.interactor.InWindowLauncherUnlockAnimationInteractor;
import com.android.systemui.keyguard.ui.binder.InWindowLauncherAnimationViewBinder;
import com.android.systemui.keyguard.ui.viewmodel.InWindowLauncherAnimationViewModel;
import com.android.systemui.shared.system.smartspace.ILauncherUnlockAnimationController;
import com.android.systemui.shared.system.smartspace.ISysuiUnlockAnimationController;
import com.android.systemui.shared.system.smartspace.SmartspaceState;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class InWindowLauncherUnlockAnimationManager extends ISysuiUnlockAnimationController.Stub {
    public static final int $stable = 8;
    private final InWindowLauncherUnlockAnimationInteractor interactor;
    private ILauncherUnlockAnimationController launcherAnimationController;
    private View lockscreenSmartspace;
    private Float manualUnlockAmount;
    private boolean preparedForUnlock;
    private final CoroutineScope scope;
    private final InWindowLauncherAnimationViewModel viewModel;

    public InWindowLauncherUnlockAnimationManager(InWindowLauncherUnlockAnimationInteractor inWindowLauncherUnlockAnimationInteractor, InWindowLauncherAnimationViewModel inWindowLauncherAnimationViewModel, CoroutineScope coroutineScope) {
        this.interactor = inWindowLauncherUnlockAnimationInteractor;
        this.viewModel = inWindowLauncherAnimationViewModel;
        this.scope = coroutineScope;
    }

    public static /* synthetic */ void playUnlockAnimation$default(InWindowLauncherUnlockAnimationManager inWindowLauncherUnlockAnimationManager, boolean z, long j, long j2, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 633;
        }
        long j3 = j;
        if ((i & 4) != 0) {
            j2 = 100;
        }
        inWindowLauncherUnlockAnimationManager.playUnlockAnimation(z, j3, j2);
    }

    public final void clearStartedUnlockAnimation() {
        this.interactor.setStartedUnlockAnimation(false);
    }

    public final void ensureUnlockedOrAnimatingUnlocked() {
        boolean z = false;
        boolean z2 = this.preparedForUnlock && !((Boolean) this.interactor.getStartedUnlockAnimation().getValue()).booleanValue();
        Float f = this.manualUnlockAmount;
        if (f != null && !Intrinsics.areEqual(f, 1.0f)) {
            z = true;
        }
        if (z2) {
            Log.e(InWindowLauncherUnlockAnimationManagerKt.TAG, "Called prepareForUnlock(), but not playUnlockAnimation(). Failing-safe by calling setUnlockAmount(1f)");
            setUnlockAmount(1.0f, true);
        } else if (z) {
            Log.e(InWindowLauncherUnlockAnimationManagerKt.TAG, "Unlock has ended, but manual unlock amount != 1f. Failing-safe by calling setUnlockAmount(1f)");
            setUnlockAmount(1.0f, true);
        }
        this.manualUnlockAmount = null;
    }

    public final InWindowLauncherUnlockAnimationInteractor getInteractor() {
        return this.interactor;
    }

    public final View getLockscreenSmartspace() {
        return this.lockscreenSmartspace;
    }

    public final CoroutineScope getScope() {
        return this.scope;
    }

    public final InWindowLauncherAnimationViewModel getViewModel() {
        return this.viewModel;
    }

    @Override // com.android.systemui.shared.system.smartspace.ISysuiUnlockAnimationController
    public void onLauncherSmartspaceStateUpdated(SmartspaceState smartspaceState) {
        this.interactor.setLauncherSmartspaceState(smartspaceState);
    }

    public final void playUnlockAnimation(boolean z, long j, long j2) {
        if (this.preparedForUnlock) {
            try {
                ILauncherUnlockAnimationController iLauncherUnlockAnimationController = this.launcherAnimationController;
                if (iLauncherUnlockAnimationController != null) {
                    iLauncherUnlockAnimationController.playUnlockAnimation(z, j, j2);
                    this.interactor.setStartedUnlockAnimation(true);
                }
            } catch (DeadObjectException e) {
                Log.e(InWindowLauncherUnlockAnimationManagerKt.TAG, "Failed to call launcher.playUnlockAnimation()", e);
            }
        } else {
            Log.e(InWindowLauncherUnlockAnimationManagerKt.TAG, "Attempted to call playUnlockAnimation() before prepareToUnlock().");
        }
        this.preparedForUnlock = false;
    }

    public final void prepareForUnlock() {
        ILauncherUnlockAnimationController iLauncherUnlockAnimationController = this.launcherAnimationController;
        if (iLauncherUnlockAnimationController == null || this.preparedForUnlock) {
            return;
        }
        try {
            iLauncherUnlockAnimationController.prepareForUnlock(false, new Rect(), 0);
            this.preparedForUnlock = true;
            this.manualUnlockAmount = null;
        } catch (DeadObjectException e) {
            Log.e(InWindowLauncherUnlockAnimationManagerKt.TAG, "Failed to call launcher.prepareForUnlock()", e);
        }
    }

    @Override // com.android.systemui.shared.system.smartspace.ISysuiUnlockAnimationController
    public void setLauncherUnlockController(String str, ILauncherUnlockAnimationController iLauncherUnlockAnimationController) {
        this.interactor.setLauncherActivityClass(str);
        this.launcherAnimationController = iLauncherUnlockAnimationController;
        InWindowLauncherAnimationViewBinder.bind(this.viewModel, this, this.scope);
    }

    public final void setLockscreenSmartspace(View view) {
        this.lockscreenSmartspace = view;
    }

    public final void setUnlockAmount(float f, boolean z) {
        this.preparedForUnlock = false;
        ILauncherUnlockAnimationController iLauncherUnlockAnimationController = this.launcherAnimationController;
        if (iLauncherUnlockAnimationController != null) {
            this.manualUnlockAmount = Float.valueOf(f);
            try {
                iLauncherUnlockAnimationController.setUnlockAmount(f, z);
            } catch (DeadObjectException e) {
                Log.e(InWindowLauncherUnlockAnimationManagerKt.TAG, "DeadObjectException in setUnlockAmount(" + f + ", " + z + ")", e);
            }
        }
    }
}
