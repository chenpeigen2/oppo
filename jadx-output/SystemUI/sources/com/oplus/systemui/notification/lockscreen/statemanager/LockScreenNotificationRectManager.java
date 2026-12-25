package com.oplus.systemui.notification.lockscreen.statemanager;

import android.util.Log;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.shared.model.ClockSize;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.stack.StackCardControl;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;
import com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.ListIterator;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LockScreenNotificationRectManager {
    public static final Companion Companion = new Companion();
    private static final String TAG = "LockScreenNotificationRectManager";
    private final Lazy ambientState;
    private final Lazy biometricAuthController;
    private final Lazy lockScreenExtStateController;
    private final Lazy npvc;
    private final Lazy nssl;
    private final Lazy nsslExt;
    private final Lazy nsslc;
    private final Lazy oplusKeyguardClockViewModel;
    public boolean rectMayChangeNextFrame;
    private final Lazy stackCardControl;
    public int expectedHeight = -1;
    private final kotlin.Lazy tmpVisibleExpandableView$delegate = LazyKt__LazyJVMKt.lazy(new LockScreenNotificationRectManager$$ExternalSyntheticLambda0());
    public int currHighFingerprintIconTop = -1;
    public int nextRequestedBasedHighFingerprintIconTop = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationRectManager$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass2 implements StatusBarStateController.StateListener {
        public /* synthetic */ LockScreenNotificationRectManager this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            if (i == 0) {
                this.this$0.getTmpVisibleExpandableView().clear();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public LockScreenNotificationRectManager(Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7, Lazy lazy8, Lazy lazy9, SysuiStatusBarStateController sysuiStatusBarStateController) {
        this.npvc = lazy;
        this.lockScreenExtStateController = lazy2;
        this.ambientState = lazy3;
        this.nsslc = lazy4;
        this.oplusKeyguardClockViewModel = lazy5;
        this.stackCardControl = lazy6;
        this.biometricAuthController = lazy7;
        this.nssl = lazy8;
        this.nsslExt = lazy9;
        LockScreenNotificationExtStateManager lockScreenNotificationExtStateManager = (LockScreenNotificationExtStateManager) lazy2.get();
        LockScreenNotificationRectManager$$ExternalSyntheticLambda1 lockScreenNotificationRectManager$$ExternalSyntheticLambda1 = new LockScreenNotificationRectManager$$ExternalSyntheticLambda1();
        lockScreenNotificationRectManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        lockScreenNotificationExtStateManager.setOnExtStateChanged(lockScreenNotificationRectManager$$ExternalSyntheticLambda1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        sysuiStatusBarStateController.addCallback(anonymousClass2);
    }

    private final int getHighFingerprintIconTop() {
        return (((NotificationPanelViewController) this.npvc.get()).getView().getContext().getResources().getConfiguration().windowConfiguration.getBounds().height() - KeyguardFingerprintUtils.INSTANCE.getIconMarginBottom()) - 87;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ExpandableView> getTmpVisibleExpandableView() {
        return (List) this.tmpVisibleExpandableView$delegate.getValue();
    }

    private final void setNextRequestedBasedHighFingerprintIconTop(int i) {
        if (this.nextRequestedBasedHighFingerprintIconTop != i) {
            if (this.currHighFingerprintIconTop != i) {
                ILockScreenExtStateController.Companion companion = ILockScreenExtStateController.Companion;
                int newState = ((ILockScreenExtStateController.ExtStateEvent) ((LockScreenNotificationExtStateManager) this.lockScreenExtStateController.get()).getExtStateEvent().getValue()).getNewState();
                companion.getClass();
                if (newState == 0 || newState == 3) {
                    int i2 = this.nextRequestedBasedHighFingerprintIconTop;
                    NotificationStackScrollLayout notificationStackScrollLayout = (NotificationStackScrollLayout) this.nssl.get();
                    LockScreenNotificationRectManager$requestHeight$2 lockScreenNotificationRectManager$requestHeight$2 = new LockScreenNotificationRectManager$requestHeight$2(1);
                    lockScreenNotificationRectManager$requestHeight$2.$newExpectedHeight = i2;
                    lockScreenNotificationRectManager$requestHeight$2.this$0 = this;
                    VarHandle.storeStoreFence();
                    notificationStackScrollLayout.postOnAnimation(lockScreenNotificationRectManager$requestHeight$2);
                }
            }
            this.nextRequestedBasedHighFingerprintIconTop = i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void tryRequestNewHeight$default(LockScreenNotificationRectManager lockScreenNotificationRectManager, List list, int i) {
        int newState = ((ILockScreenExtStateController.ExtStateEvent) ((LockScreenNotificationExtStateManager) lockScreenNotificationRectManager.lockScreenExtStateController.get()).getExtStateEvent().getValue()).getNewState();
        if ((i & 2) != 0) {
            list = null;
        }
        lockScreenNotificationRectManager.tryRequestNewHeight(newState, list);
    }

    public final int calculateAllExpandedHeight(int i, int i2, List list) {
        int i3;
        if (i2 <= 0 || i < 0 || (i3 = i + i2) > list.size()) {
            return 0;
        }
        if (1 == i2) {
            return ((ExpandableView) list.get(i)).getViewState().height;
        }
        int paddingBetweenElements = ((StackCardControl) this.stackCardControl.get()).getPaddingBetweenElements() * (i2 - 1);
        while (i < i3) {
            paddingBetweenElements += ((ExpandableView) list.get(i)).getViewState().height;
            i++;
        }
        return paddingBetweenElements;
    }

    public final int getCurrHighFingerprintIconTop() {
        return this.currHighFingerprintIconTop;
    }

    public final boolean getRectMayChangeNextFrame() {
        return this.rectMayChangeNextFrame;
    }

    public final boolean isMinClock() {
        return ((OplusKeyguardClockViewModel.ClockSizeState) ((OplusKeyguardClockViewModel) this.oplusKeyguardClockViewModel.get()).getClockSizeStateFlow().getValue()).getClockSize() == ClockSize.SMALL && !((OplusKeyguardClockViewModel.ClockSizeState) ((OplusKeyguardClockViewModel) this.oplusKeyguardClockViewModel.get()).getClockSizeStateFlow().getValue()).getSuppressSmallSizeDeliver();
    }

    public final boolean needAvoidFingerprint() {
        OplusBiometricAuthController oplusBiometricAuthController = (OplusBiometricAuthController) this.biometricAuthController.get();
        return oplusBiometricAuthController.isNeedNotificationOverlayFingerPrint() && oplusBiometricAuthController.getFpType(true) == 2 && FingerSwitchHelper.Companion.getInstance(((NotificationStackScrollLayout) this.nssl.get()).getContext()).isFingerprintUnlockEnable();
    }

    public final void tryRequestNewHeight(int i, List<? extends ExpandableView> list) {
        int iNextIndex;
        int iMax;
        int i2;
        int i3;
        int iNextIndex2;
        int i4 = 0;
        this.rectMayChangeNextFrame = false;
        if (i != 0) {
            if (i == 1 || i == 2) {
                this.expectedHeight = -1;
                getTmpVisibleExpandableView().clear();
                if (list != null) {
                    getTmpVisibleExpandableView().addAll(list);
                    return;
                }
                return;
            }
            if (i != 3) {
                return;
            }
        }
        this.currHighFingerprintIconTop = this.nextRequestedBasedHighFingerprintIconTop;
        if (list != null) {
            getTmpVisibleExpandableView().clear();
            getTmpVisibleExpandableView().addAll(list);
        } else if (getTmpVisibleExpandableView().isEmpty()) {
            return;
        }
        ILockScreenExtStateController.Companion.getClass();
        if (i == 0) {
            List<ExpandableView> tmpVisibleExpandableView = getTmpVisibleExpandableView();
            ListIterator<ExpandableView> listIterator = tmpVisibleExpandableView.listIterator(tmpVisibleExpandableView.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex2 = -1;
                    break;
                } else if (listIterator.previous() instanceof OplusCustomRow) {
                    iNextIndex2 = listIterator.nextIndex();
                    break;
                }
            }
            int i5 = -1 == iNextIndex2 ? 0 : iNextIndex2 + 1;
            int iCalculateAllExpandedHeight = calculateAllExpandedHeight(0, i5, tmpVisibleExpandableView);
            int iCalculateAllExpandedHeight2 = calculateAllExpandedHeight(i5, tmpVisibleExpandableView.size() - i5, tmpVisibleExpandableView);
            int paddingBetweenElements = (i5 <= 0 || i5 >= tmpVisibleExpandableView.size()) ? 0 : ((StackCardControl) this.stackCardControl.get()).getPaddingBetweenElements();
            if (i5 <= 0 || !needAvoidFingerprint()) {
                setNextRequestedBasedHighFingerprintIconTop(-1);
                iMax = iCalculateAllExpandedHeight + paddingBetweenElements + iCalculateAllExpandedHeight2;
            } else {
                setNextRequestedBasedHighFingerprintIconTop(getHighFingerprintIconTop());
                int iHeight = ((NotificationPanelViewController) this.npvc.get()).getView().getResources().getConfiguration().windowConfiguration.getBounds().height() - ((NotificationPanelViewController) this.npvc.get()).getExt().getKeyguardNotificationBottomPadding();
                int gapBetweenSeedlingCardAndFingerprint = ((StackCardControl) this.stackCardControl.get()).getGapBetweenSeedlingCardAndFingerprint();
                iMax = Math.max(iCalculateAllExpandedHeight2 - (gapBetweenSeedlingCardAndFingerprint - paddingBetweenElements), iHeight - getHighFingerprintIconTop()) + iCalculateAllExpandedHeight + gapBetweenSeedlingCardAndFingerprint;
            }
        } else {
            List<ExpandableView> tmpVisibleExpandableView2 = getTmpVisibleExpandableView();
            ListIterator<ExpandableView> listIterator2 = tmpVisibleExpandableView2.listIterator(tmpVisibleExpandableView2.size());
            while (true) {
                if (!listIterator2.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                } else if (listIterator2.previous() instanceof OplusCustomRow) {
                    iNextIndex = listIterator2.nextIndex();
                    break;
                }
            }
            int i6 = -1 == iNextIndex ? 0 : iNextIndex + 1;
            int iCalculateAllExpandedHeight3 = calculateAllExpandedHeight(0, i6, tmpVisibleExpandableView2);
            int size = tmpVisibleExpandableView2.size() - i6;
            int firstStackedVisibleHeight = (size <= 0 || i6 < 0 || i6 + size > tmpVisibleExpandableView2.size()) ? 0 : 1 == size ? tmpVisibleExpandableView2.get(i6).getViewState().height : 2 == size ? tmpVisibleExpandableView2.get(i6).getViewState().height + ((StackCardControl) this.stackCardControl.get()).getFirstStackedVisibleHeight() : ((StackCardControl) this.stackCardControl.get()).getSecondStackedVisibleHeight() + ((StackCardControl) this.stackCardControl.get()).getFirstStackedVisibleHeight() + tmpVisibleExpandableView2.get(i6).getViewState().height;
            int paddingBetweenElements2 = (i6 <= 0 || i6 >= tmpVisibleExpandableView2.size()) ? 0 : ((StackCardControl) this.stackCardControl.get()).getPaddingBetweenElements();
            if (i6 <= 0 || !needAvoidFingerprint()) {
                setNextRequestedBasedHighFingerprintIconTop(-1);
                iMax = iCalculateAllExpandedHeight3 + paddingBetweenElements2 + firstStackedVisibleHeight;
            } else {
                setNextRequestedBasedHighFingerprintIconTop(getHighFingerprintIconTop());
                int iHeight2 = ((NotificationPanelViewController) this.npvc.get()).getView().getResources().getConfiguration().windowConfiguration.getBounds().height() - ((NotificationPanelViewController) this.npvc.get()).getExt().getKeyguardNotificationBottomPadding();
                int gapBetweenSeedlingCardAndFingerprint2 = ((StackCardControl) this.stackCardControl.get()).getGapBetweenSeedlingCardAndFingerprint();
                iMax = Math.max(firstStackedVisibleHeight - (gapBetweenSeedlingCardAndFingerprint2 - paddingBetweenElements2), iHeight2 - getHighFingerprintIconTop()) + iCalculateAllExpandedHeight3 + gapBetweenSeedlingCardAndFingerprint2;
            }
        }
        if (iMax < 0 || (i2 = this.expectedHeight) == iMax) {
            return;
        }
        boolean z = -1 == i2;
        float lockscreenNotificationDisplayHeight = ((NotificationStackScrollLayoutExtImpl) ((NotificationStackScrollLayoutExt) this.nsslExt.get())).getLockscreenNotificationDisplayHeight(false);
        if (!z) {
            float f = iMax;
            z = (f < lockscreenNotificationDisplayHeight || !isMinClock()) && (iMax <= (i3 = this.expectedHeight) || f > lockscreenNotificationDisplayHeight) && (iMax >= i3 || f <= lockscreenNotificationDisplayHeight);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            int i7 = this.expectedHeight;
            boolean zIsMinClock = isMinClock();
            int newState = ((ILockScreenExtStateController.ExtStateEvent) ((LockScreenNotificationExtStateManager) this.lockScreenExtStateController.get()).getExtStateEvent().getValue()).getNewState();
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("[requestHeight] newExpectedHeight=", iMax, i7, ",lastExpectedHeight=", ", currDisplayHeight=");
            sbM.append(lockscreenNotificationDisplayHeight);
            sbM.append(",isMinClock=");
            sbM.append(zIsMinClock);
            sbM.append(",needReLocationClock=");
            sbM.append(z);
            sbM.append(",extState=");
            sbM.append(newState);
            Log.d("SystemUi--Notification", "LockScreenNotificationRectManager-->".concat(sbM.toString()));
        }
        if (!z) {
            NotificationPanelViewController notificationPanelViewController = (NotificationPanelViewController) this.npvc.get();
            notificationPanelViewController.mExt.onNotificationExpectedHeightChanged(iMax);
            notificationPanelViewController.positionClockAndNotifications(true);
            this.expectedHeight = iMax;
            return;
        }
        this.rectMayChangeNextFrame = true;
        NotificationStackScrollLayout notificationStackScrollLayout = (NotificationStackScrollLayout) this.nssl.get();
        LockScreenNotificationRectManager$requestHeight$2 lockScreenNotificationRectManager$requestHeight$2 = new LockScreenNotificationRectManager$requestHeight$2(i4);
        lockScreenNotificationRectManager$requestHeight$2.this$0 = this;
        lockScreenNotificationRectManager$requestHeight$2.$newExpectedHeight = iMax;
        VarHandle.storeStoreFence();
        notificationStackScrollLayout.postOnAnimation(lockScreenNotificationRectManager$requestHeight$2);
    }
}
