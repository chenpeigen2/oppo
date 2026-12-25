package com.android.systemui.keyguard;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Slog;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.internal.policy.IKeyguardStateCallback;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.JankUtils;
import com.heytap.accessory.constant.AFConstants;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda11 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ KeyguardViewMediator$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                KeyguardViewMediator keyguardViewMediator = (KeyguardViewMediator) this.f$0;
                boolean z = this.f$1;
                KeyguardUpdateMonitor keyguardUpdateMonitor = keyguardViewMediator.mUpdateMonitor;
                KeyguardStateController keyguardStateController = keyguardViewMediator.mKeyguardStateController;
                OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx = keyguardViewMediator.mOplusKeyguardViewMediator;
                JankUtils.gfxSceneEnd(keyguardViewMediator.mContext, 30, 31, 32, 131, AFConstants.DEVICE_BOND_STATE_NONE);
                boolean zIsInteractive = keyguardViewMediator.mPM.isInteractive();
                boolean z2 = zIsInteractive && oplusKeyguardViewMediatorEx.getHasStartedGoingToSleepAfterKeyguardExitAnim() && keyguardViewMediator.isSecure(keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId());
                if (!zIsInteractive || z2) {
                    StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("exitKeyguardAndFinishSurfaceBehindRemoteAnimation#postAfterTraversal: mPM.isInteractive()=", " isKeyguardGoingAway=", zIsInteractive);
                    sbM.append(keyguardUpdateMonitor.mKeyguardGoingAway);
                    sbM.append(" mPendingLock=");
                    sbM.append(keyguardViewMediator.mPendingLock);
                    sbM.append(". One of these being false means we re-locked the device during unlock. Do not proceed to finish keyguard exit and unlock.");
                    Log.e("KeyguardViewMediator", sbM.toString());
                    keyguardViewMediator.doKeyguardLocked(null, true);
                    keyguardViewMediator.finishSurfaceBehindRemoteAnimation(true);
                    keyguardViewMediator.setShowingLocked("exitKeyguardAndFinishSurfaceBehindRemoteAnimation - relocked", true, true);
                    oplusKeyguardViewMediatorEx.composeKeyguardForRelock("exitKeyguardAndFinishSurfaceBehindRemoteAnimation - relocked");
                    break;
                } else if (keyguardViewMediator.mIsKeyguardExitAnimationCanceled) {
                    Log.d("KeyguardViewMediator", "Ignoring exitKeyguardAndFinishSurfaceBehindRemoteAnimation. mIsKeyguardExitAnimationCanceled==true");
                    keyguardViewMediator.finishSurfaceBehindRemoteAnimation(true);
                    keyguardViewMediator.setShowingLocked("exitKeyguardAndFinishSurfaceBehindRemoteAnimation - canceled", true, true);
                    oplusKeyguardViewMediatorEx.composeKeyguardForRelock("exitKeyguardAndFinishSurfaceBehindRemoteAnimation - canceled");
                    break;
                } else {
                    keyguardViewMediator.onKeyguardExitFinished("exitKeyguardAndFinishSurfaceBehindRemoteAnimation");
                    KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
                    if (keyguardStateControllerImpl.mDismissingFromTouch || z) {
                        Log.d("KeyguardViewMediator", "onKeyguardExitRemoteAnimationFinished#hideKeyguardViewAfterRemoteAnimation");
                        ((KeyguardUnlockAnimationController) keyguardViewMediator.mKeyguardUnlockAnimationControllerLazy.get()).hideKeyguardViewAfterRemoteAnimation();
                    } else {
                        Log.d("KeyguardViewMediator", "skip hideKeyguardViewAfterRemoteAnimation dismissFromSwipe=" + keyguardStateControllerImpl.mDismissingFromTouch + " wasShowing=" + z);
                    }
                    keyguardViewMediator.finishSurfaceBehindRemoteAnimation(false);
                    keyguardUpdateMonitor.mHandler.sendEmptyMessage(346);
                    break;
                }
                break;
            case 1:
                KeyguardViewMediator keyguardViewMediator2 = (KeyguardViewMediator) this.f$0;
                boolean z3 = this.f$1;
                StringBuilder sbM2 = RowView$$ExternalSyntheticOutline0.m("notifyDefaultDisplayCallbacks showing:", ", getCurrentUser():", z3);
                SelectedUserInteractor selectedUserInteractor = keyguardViewMediator2.mSelectedUserInteractor;
                sbM2.append(selectedUserInteractor.getSelectedUserId());
                KgdLogUtil.i("KeyguardViewMediator", sbM2.toString());
                for (int size = keyguardViewMediator2.mKeyguardStateCallbacks.size() - 1; size >= 0; size--) {
                    IKeyguardStateCallback iKeyguardStateCallback = (IKeyguardStateCallback) keyguardViewMediator2.mKeyguardStateCallbacks.get(size);
                    try {
                        iKeyguardStateCallback.onShowingStateChanged(z3, selectedUserInteractor.getSelectedUserId());
                    } catch (RemoteException e) {
                        Slog.w("KeyguardViewMediator", "Failed to call onShowingStateChanged", e);
                        if (e instanceof DeadObjectException) {
                            keyguardViewMediator2.mKeyguardStateCallbacks.remove(iKeyguardStateCallback);
                        }
                    }
                }
                break;
            default:
                ((KeyguardViewMediator.AnonymousClass10) this.f$0).lambda$onAnimationStart$2(this.f$1);
                break;
        }
    }
}
