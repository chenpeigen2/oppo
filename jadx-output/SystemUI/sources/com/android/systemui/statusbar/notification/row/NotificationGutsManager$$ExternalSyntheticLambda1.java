package com.android.systemui.statusbar.notification.row;

import android.animation.Animator;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.ViewAnimationUtils;
import com.android.app.animation.Interpolators;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.statusbar.notification.collection.coordinator.GutsCoordinator$mGutsListener$1;
import com.android.systemui.statusbar.notification.collection.render.NotifGutsViewListener;
import com.android.systemui.statusbar.notification.row.NotificationGuts;
import com.android.systemui.statusbar.policy.RemoteInputView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationGutsManager$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationGutsManager f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;

    public /* synthetic */ NotificationGutsManager$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                NotificationGutsManager notificationGutsManager = this.f$0;
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) this.f$1;
                NotificationGuts notificationGuts = (NotificationGuts) this.f$2;
                int i = this.f$3;
                int i2 = this.f$4;
                if (expandableNotificationRow.getWindowToken() == null) {
                    Log.e("NotificationGutsManager", "Trying to show notification guts in post(), but not attached to window");
                    break;
                } else {
                    notificationGuts.setVisibility(0);
                    boolean z = notificationGutsManager.mStatusBarStateController.getState() == 1 && !notificationGutsManager.mAccessibilityManager.isTouchExplorationEnabled();
                    NotificationGutsManager$$ExternalSyntheticLambda13 notificationGutsManager$$ExternalSyntheticLambda13 = new NotificationGutsManager$$ExternalSyntheticLambda13();
                    notificationGutsManager$$ExternalSyntheticLambda13.f$0 = expandableNotificationRow;
                    VarHandle.storeStoreFence();
                    if (notificationGuts.isAttachedToWindow()) {
                        float fHypot = (float) Math.hypot(Math.max(notificationGuts.getWidth() - i, i), Math.max(notificationGuts.getHeight() - i2, i2));
                        notificationGuts.setAlpha(1.0f);
                        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(notificationGuts, i, i2, 0.0f, fHypot);
                        animatorCreateCircularReveal.setDuration(360L);
                        animatorCreateCircularReveal.setInterpolator(Interpolators.LINEAR_OUT_SLOW_IN);
                        NotificationGuts.AnimateOpenListener animateOpenListener = new NotificationGuts.AnimateOpenListener();
                        animateOpenListener.mOnAnimationEnd = notificationGutsManager$$ExternalSyntheticLambda13;
                        VarHandle.storeStoreFence();
                        animatorCreateCircularReveal.addListener(animateOpenListener);
                        animatorCreateCircularReveal.start();
                    } else {
                        Log.w("NotificationGuts", "Failed to animate guts open");
                    }
                    notificationGuts.setExposed(true, z);
                    NotifGutsViewListener notifGutsViewListener = notificationGutsManager.mGutsListener;
                    if (notifGutsViewListener != null) {
                        ((GutsCoordinator$mGutsListener$1) notifGutsViewListener).onGutsOpen(expandableNotificationRow.getEntryAdapter(), notificationGuts);
                    }
                    for (NotificationContentView notificationContentView : expandableNotificationRow.mLayouts) {
                        RemoteInputView remoteInputView = notificationContentView.mHeadsUpRemoteInput;
                        if (remoteInputView != null) {
                            RemoteInputView.RemoteEditText remoteEditText = remoteInputView.mEditText;
                            int i3 = RemoteInputView.RemoteEditText.$r8$clinit;
                            remoteEditText.defocusIfNeeded(false);
                        }
                        RemoteInputView remoteInputView2 = notificationContentView.mExpandedRemoteInput;
                        if (remoteInputView2 != null) {
                            RemoteInputView.RemoteEditText remoteEditText2 = remoteInputView2.mEditText;
                            int i4 = RemoteInputView.RemoteEditText.$r8$clinit;
                            remoteEditText2.defocusIfNeeded(false);
                        }
                    }
                    notificationGutsManager.mListContainer.onHeightChanged(expandableNotificationRow, true, "NGM.openGutsInternal");
                    expandableNotificationRow.getEntryAdapter().setInlineControlsShown(true);
                    break;
                }
                break;
            case 1:
                NotificationGutsManager notificationGutsManager2 = this.f$0;
                View view = (View) this.f$1;
                int i5 = this.f$3;
                int i6 = this.f$4;
                NotificationMenuRowPlugin.MenuItem menuItem = (NotificationMenuRowPlugin.MenuItem) this.f$2;
                Handler handler = notificationGutsManager2.mMainHandler;
                NotificationGutsManager$$ExternalSyntheticLambda1 notificationGutsManager$$ExternalSyntheticLambda1 = new NotificationGutsManager$$ExternalSyntheticLambda1(2);
                notificationGutsManager$$ExternalSyntheticLambda1.f$0 = notificationGutsManager2;
                notificationGutsManager$$ExternalSyntheticLambda1.f$1 = view;
                notificationGutsManager$$ExternalSyntheticLambda1.f$3 = i5;
                notificationGutsManager$$ExternalSyntheticLambda1.f$4 = i6;
                notificationGutsManager$$ExternalSyntheticLambda1.f$2 = menuItem;
                VarHandle.storeStoreFence();
                handler.post(notificationGutsManager$$ExternalSyntheticLambda1);
                break;
            default:
                this.f$0.openGutsInternal((View) this.f$1, this.f$3, this.f$4, (NotificationMenuRowPlugin.MenuItem) this.f$2);
                break;
        }
    }
}
