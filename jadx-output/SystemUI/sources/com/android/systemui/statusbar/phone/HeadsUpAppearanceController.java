package com.android.systemui.statusbar.phone;

import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.DependencyEx;
import com.android.systemui.shade.ShadeHeadsUpTracker;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.statusbar.notification.NotificationWakeUpCoordinator;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationRoundnessManager;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.util.ViewController;
import com.oplus.systemui.notification.NotificationExtFlag;
import com.oplus.systemui.notification.headsup.OplusHeadsUp;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class HeadsUpAppearanceController extends ViewController implements OnHeadsUpChangedListener, NotificationWakeUpCoordinator.WakeUpListener {
    public static final SourceType HEADS_UP = SourceType.from("HeadsUp");
    public static final SourceType PULSING = SourceType.from("Pulsing");

    @VisibleForTesting
    float mAppearFraction;

    @VisibleForTesting
    float mExpandedHeight;
    public final HeadsUpAppearanceControllerEx mExt;
    public final HeadsUpManager mHeadsUpManager;
    public final NotificationRoundnessManager mNotificationRoundnessManager;
    public final PhoneStatusBarTransitions mPhoneStatusBarTransitions;
    public final HeadsUpAppearanceController$$ExternalSyntheticLambda1 mSetExpandedHeight;
    public final HeadsUpAppearanceController$$ExternalSyntheticLambda1 mSetTrackingHeadsUp;
    public final ShadeViewController mShadeViewController;
    public final NotificationStackScrollLayoutController mStackScrollerController;
    public ExpandableNotificationRow mTrackedChild;

    @VisibleForTesting
    public HeadsUpAppearanceController(HeadsUpManager headsUpManager, PhoneStatusBarTransitions phoneStatusBarTransitions, NotificationStackScrollLayoutController notificationStackScrollLayoutController, ShadeViewController shadeViewController, NotificationRoundnessManager notificationRoundnessManager, PhoneStatusBarView phoneStatusBarView, HeadsUpAppearanceControllerEx headsUpAppearanceControllerEx) {
        super(phoneStatusBarView);
        HeadsUpAppearanceController$$ExternalSyntheticLambda1 headsUpAppearanceController$$ExternalSyntheticLambda1 = new HeadsUpAppearanceController$$ExternalSyntheticLambda1(1);
        headsUpAppearanceController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSetTrackingHeadsUp = headsUpAppearanceController$$ExternalSyntheticLambda1;
        HeadsUpAppearanceController$$ExternalSyntheticLambda1 headsUpAppearanceController$$ExternalSyntheticLambda12 = new HeadsUpAppearanceController$$ExternalSyntheticLambda1(0);
        headsUpAppearanceController$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSetExpandedHeight = headsUpAppearanceController$$ExternalSyntheticLambda12;
        this.mNotificationRoundnessManager = notificationRoundnessManager;
        this.mHeadsUpManager = headsUpManager;
        if (NotificationExtFlag.OPLUS_HEADSUP) {
            this.mTrackedChild = ((OplusHeadsUp) DependencyEx.sDependency.getDependency(OplusHeadsUp.class)).getShadeHeadsUpTracker(shadeViewController.getShadeHeadsUpTracker()).getTrackedHeadsUpNotification();
        } else {
            this.mTrackedChild = shadeViewController.getShadeHeadsUpTracker().getTrackedHeadsUpNotification();
        }
        this.mAppearFraction = notificationStackScrollLayoutController.getAppearFraction();
        this.mExpandedHeight = notificationStackScrollLayoutController.getExpandedHeight();
        this.mStackScrollerController = notificationStackScrollLayoutController;
        this.mShadeViewController = shadeViewController;
        notificationStackScrollLayoutController.setHeadsUpAppearanceController(this);
        this.mPhoneStatusBarTransitions = phoneStatusBarTransitions;
        this.mExt = headsUpAppearanceControllerEx;
        headsUpAppearanceControllerEx.initViewController(this);
    }

    private ShadeHeadsUpTracker getShadeHeadsUpTracker() {
        boolean z = NotificationExtFlag.OPLUS_HEADSUP;
        ShadeViewController shadeViewController = this.mShadeViewController;
        return z ? ((OplusHeadsUp) DependencyEx.sDependency.getDependency(OplusHeadsUp.class)).getShadeHeadsUpTracker(shadeViewController.getShadeHeadsUpTracker()) : shadeViewController.getShadeHeadsUpTracker();
    }

    public static void updateHeader(ExpandableNotificationRow expandableNotificationRow) {
        if (NotificationExtFlag.OPLUS_HEADSUP) {
            return;
        }
        expandableNotificationRow.setHeaderVisibleAmount(1.0f);
    }

    @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
    public final void onHeadsUpPinned(NotificationEntry notificationEntry) {
        updateHeader(notificationEntry.getRow());
        updateHeadsUpAndPulsingRoundness(notificationEntry.getRow());
    }

    @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
    public final void onHeadsUpStateChanged(NotificationEntry notificationEntry, boolean z) {
        updateHeadsUpAndPulsingRoundness(notificationEntry.getRow());
        PhoneStatusBarTransitions phoneStatusBarTransitions = this.mPhoneStatusBarTransitions;
        phoneStatusBarTransitions.mIsHeadsUp = z;
        phoneStatusBarTransitions.applyMode(phoneStatusBarTransitions.getMode(), false);
        if (notificationEntry.getRow().mHeadsupDisappearRunning) {
            return;
        }
        this.mExt.onHeadsUpStateChanged(notificationEntry, z);
    }

    @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
    public final void onHeadsUpUnPinned(NotificationEntry notificationEntry) {
        this.mExt.onHeadsUpUnPinned(notificationEntry, this.mTrackedChild);
        updateHeader(notificationEntry.getRow());
        updateHeadsUpAndPulsingRoundness(notificationEntry.getRow());
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        this.mHeadsUpManager.addListener(this);
        getShadeHeadsUpTracker().addTrackingHeadsUpListener(this.mSetTrackingHeadsUp);
        getShadeHeadsUpTracker().setHeadsUpAppearanceController(this);
        this.mStackScrollerController.mView.mExpandedHeightListeners.add(this.mSetExpandedHeight);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mHeadsUpManager.removeListener(this);
        getShadeHeadsUpTracker().removeTrackingHeadsUpListener(this.mSetTrackingHeadsUp);
        getShadeHeadsUpTracker().setHeadsUpAppearanceController(null);
        this.mStackScrollerController.mView.mExpandedHeightListeners.remove(this.mSetExpandedHeight);
    }

    public final void updateHeadsUpAndPulsingRoundness(ExpandableNotificationRow expandableNotificationRow) {
        boolean z = expandableNotificationRow == this.mTrackedChild;
        boolean zIsPinned = expandableNotificationRow.mPinnedStatus.isPinned();
        SourceType sourceType = HEADS_UP;
        HeadsUpAppearanceControllerEx headsUpAppearanceControllerEx = this.mExt;
        if (zIsPinned || expandableNotificationRow.mHeadsupDisappearRunning || z) {
            expandableNotificationRow.requestRoundness(1.0f, 1.0f, sourceType);
            boolean z2 = NotificationExtFlag.OPLUS_HEADSUP;
            if (!z2) {
                headsUpAppearanceControllerEx.updateHeadsUpBlurInternal(expandableNotificationRow, true);
            }
            if (z2) {
                headsUpAppearanceControllerEx.updateBackgroundForGroupState(expandableNotificationRow);
            }
            headsUpAppearanceControllerEx.updateHeadsUpShadowEffect(expandableNotificationRow, true);
        } else {
            expandableNotificationRow.requestRoundnessReset(sourceType);
            boolean z3 = NotificationExtFlag.OPLUS_HEADSUP;
            if (!z3) {
                headsUpAppearanceControllerEx.updateHeadsUpBlurInternal(expandableNotificationRow, false);
            }
            if (z3) {
                headsUpAppearanceControllerEx.updateBackgroundForGroupState(expandableNotificationRow);
            }
            headsUpAppearanceControllerEx.updateHeadsUpShadowEffect(expandableNotificationRow, false);
        }
        if (this.mNotificationRoundnessManager.mRoundForPulsingViews) {
            boolean zShowingPulsing = expandableNotificationRow.showingPulsing();
            SourceType sourceType2 = PULSING;
            if (zShowingPulsing) {
                expandableNotificationRow.requestRoundness(1.0f, 1.0f, sourceType2);
            } else {
                expandableNotificationRow.requestRoundnessReset(sourceType2);
            }
        }
    }
}
