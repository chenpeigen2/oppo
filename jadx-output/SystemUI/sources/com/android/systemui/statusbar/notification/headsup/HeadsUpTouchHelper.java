package com.android.systemui.statusbar.notification.headsup;

import android.content.Context;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class HeadsUpTouchHelper implements Gefingerpoken {
    public final Callback mCallback;
    public boolean mCollapseSnoozes;
    public final HeadsUpManager mHeadsUpManager;
    public float mInitialTouchX;
    public float mInitialTouchY;
    public final HeadsUpNotificationViewController mPanel;
    public ExpandableNotificationRow mPickedChild;
    public String mPickedReason;
    public final IStatusBarService mStatusBarService;
    public final float mTouchSlop;
    public boolean mTouchingHeadsUpView;
    public boolean mTrackingHeadsUp;
    public int mTrackingPointer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
        ExpandableView getChildAtRawPosition(float f, float f2);

        Context getContext();

        boolean isExpanded();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface HeadsUpNotificationViewController {
        int getSplitStatusBarHeight();

        void setHeadsUpDraggingStartingHeight(int i);

        void setNoticesClick(boolean z);

        void setTrackedHeadsUp(ExpandableNotificationRow expandableNotificationRow, String str);

        void setTrackingHeadsUpGroupBehaviorChild(boolean z);

        void startExpand(float f, float f2, float f3);
    }

    public HeadsUpTouchHelper(HeadsUpManager headsUpManager, IStatusBarService iStatusBarService, Callback callback, HeadsUpNotificationViewController headsUpNotificationViewController) {
        this.mHeadsUpManager = headsUpManager;
        this.mStatusBarService = iStatusBarService;
        this.mCallback = callback;
        this.mPanel = headsUpNotificationViewController;
        this.mTouchSlop = ViewConfiguration.get(callback.getContext()).getScaledTouchSlop();
    }

    public final void endMotion() {
        this.mTrackingPointer = -1;
        this.mPickedChild = null;
        this.mPickedReason = "endMotion";
        this.mTouchingHeadsUpView = false;
    }

    public boolean isTrackingHeadsUp() {
        return this.mTrackingHeadsUp;
    }

    public void notifyFling(boolean z) {
        if (z && this.mCollapseSnoozes) {
            this.mHeadsUpManager.snooze();
        }
        this.mCollapseSnoozes = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.Gefingerpoken
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        NotificationEntry topEntry;
        int pointerId;
        if (this.mTouchingHeadsUpView || motionEvent.getActionMasked() == 0) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.mTrackingPointer);
            if (iFindPointerIndex < 0) {
                this.mTrackingPointer = motionEvent.getPointerId(0);
                iFindPointerIndex = 0;
            }
            float x = motionEvent.getX(iFindPointerIndex);
            float y = motionEvent.getY(iFindPointerIndex);
            int actionMasked = motionEvent.getActionMasked();
            HeadsUpManager headsUpManager = this.mHeadsUpManager;
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked == 2) {
                        float f = y - this.mInitialTouchY;
                        Object[] objArr = Math.abs(f) > this.mTouchSlop;
                        Object[] objArr2 = Math.abs(f) > Math.abs(x - this.mInitialTouchX);
                        if (this.mTouchingHeadsUpView && objArr != false && objArr2 != false) {
                            setTrackingHeadsUp("Intercept MOVE", true);
                            this.mCollapseSnoozes = f < 0.0f;
                            this.mInitialTouchX = x;
                            this.mInitialTouchY = y;
                            int translationY = (int) (this.mPickedChild.getTranslationY() + this.mPickedChild.getActualHeight());
                            HeadsUpNotificationViewController headsUpNotificationViewController = this.mPanel;
                            headsUpNotificationViewController.setHeadsUpDraggingStartingHeight(translationY);
                            headsUpNotificationViewController.startExpand(x, y, translationY);
                            headsUpManager.unpinAll(true, "HeadsUpTouchHelper.onInterceptTouchEvent");
                            try {
                                this.mStatusBarService.clearNotificationEffects();
                            } catch (RemoteException unused) {
                            }
                            endMotion();
                            return true;
                        }
                    } else if (actionMasked != 3) {
                        if (actionMasked == 6 && this.mTrackingPointer == (pointerId = motionEvent.getPointerId(motionEvent.getActionIndex()))) {
                            int i = motionEvent.getPointerId(0) != pointerId ? 0 : 1;
                            this.mTrackingPointer = motionEvent.getPointerId(i);
                            this.mInitialTouchX = motionEvent.getX(i);
                            this.mInitialTouchY = motionEvent.getY(i);
                            return false;
                        }
                    }
                }
                if (motionEvent.getActionMasked() != 3) {
                    motionEvent.getActionMasked();
                }
                ExpandableNotificationRow expandableNotificationRow = this.mPickedChild;
                if (expandableNotificationRow != null && this.mTouchingHeadsUpView && headsUpManager.shouldSwallowClick(expandableNotificationRow.getKey())) {
                    endMotion();
                    return true;
                }
                endMotion();
                return false;
            }
            this.mInitialTouchY = y;
            this.mInitialTouchX = x;
            setTrackingHeadsUp("Intercept DOWN ", false);
            Callback callback = this.mCallback;
            ExpandableView childAtRawPosition = callback.getChildAtRawPosition(x, y);
            this.mTouchingHeadsUpView = false;
            if (childAtRawPosition instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow2 = (ExpandableNotificationRow) childAtRawPosition;
                boolean z = !callback.isExpanded() && expandableNotificationRow2.mIsHeadsUp && expandableNotificationRow2.mPinnedStatus.isPinned();
                this.mTouchingHeadsUpView = z;
                if (z) {
                    this.mPickedChild = expandableNotificationRow2;
                    this.mPickedReason = "Intercept DOWN on HUN";
                    return false;
                }
            } else if (childAtRawPosition == null && !callback.isExpanded() && (topEntry = headsUpManager.getTopEntry()) != null && topEntry.isRowPinned()) {
                this.mPickedChild = topEntry.getRow();
                this.mPickedReason = "Intercept DOWN outside HUN";
                this.mTouchingHeadsUpView = true;
            }
        }
        return false;
    }

    @Override // com.android.systemui.Gefingerpoken
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.mTrackingHeadsUp) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        if (motionEvent.getActionMasked() != 3) {
            motionEvent.getActionMasked();
        }
        endMotion();
        setTrackingHeadsUp(" Touch UP swipe complete", false);
        return true;
    }

    public final void setTrackingHeadsUp(String str, boolean z) {
        this.mTrackingHeadsUp = z;
        this.mHeadsUpManager.setTrackingHeadsUp(z);
        ExpandableNotificationRow expandableNotificationRow = z ? this.mPickedChild : null;
        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, " lastPickedBecause: ");
        sbM16m.append(this.mPickedReason);
        this.mPanel.setTrackedHeadsUp(expandableNotificationRow, sbM16m.toString());
    }
}
