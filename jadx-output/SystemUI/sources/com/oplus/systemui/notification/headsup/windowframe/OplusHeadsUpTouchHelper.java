package com.oplus.systemui.notification.headsup.windowframe;

import android.os.RemoteException;
import android.service.notification.StatusBarNotification;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import com.android.internal.statusbar.IStatusBarService;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusHeadsUpTouchHelper implements Gefingerpoken {
    private static final Companion Companion = new Companion();
    private static final String TAG = "OplusHeadsUpTouchHelper";
    private HeadsUpViewControl control;
    private CouiMotionForwarder couiMotionForwarder;
    private final HeadsUpTouchHelper.Callback mCallback;
    private final HeadsUpManager mHeadsUpManager;
    public float mInitialTouchX;
    public float mInitialTouchY;
    private ExpandableNotificationRow mPickedChild;
    private final IStatusBarService mStatusBarService;
    public final float mTouchSlop;
    public boolean mTouchingHeadsUpView;
    public boolean mTrackingHeadsUp;
    public int mTrackingPointer;
    private final VelocityTracker mVelocityTracker = VelocityTracker.obtain();
    private final HeadsUpLayoutController panel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* renamed from: $r8$lambda$Nuqh08Mw0oo9QDT51TsAfiO5-jk, reason: not valid java name */
    public static float m10296$r8$lambda$Nuqh08Mw0oo9QDT51TsAfiO5jk(OplusHeadsUpTouchHelper oplusHeadsUpTouchHelper) {
        oplusHeadsUpTouchHelper.mVelocityTracker.computeCurrentVelocity(1000, 8000.0f);
        return oplusHeadsUpTouchHelper.mVelocityTracker.getYVelocity();
    }

    /* renamed from: $r8$lambda$Uruv-KTTyKZaaAY_YFfwVx9IFUc, reason: not valid java name */
    public static Unit m10297$r8$lambda$UruvKTTyKZaaAY_YFfwVx9IFUc(OplusHeadsUpTouchHelper oplusHeadsUpTouchHelper, View view) {
        if (view instanceof ExpandableNotificationRow) {
            oplusHeadsUpTouchHelper.mHeadsUpManager.setPulled(((ExpandableNotificationRow) view).getEntry(), false);
        }
        return Unit.INSTANCE;
    }

    public OplusHeadsUpTouchHelper(HeadsUpManager headsUpManager, IStatusBarService iStatusBarService, HeadsUpTouchHelper.Callback callback, HeadsUpLayoutController headsUpLayoutController) {
        this.mHeadsUpManager = headsUpManager;
        this.mStatusBarService = iStatusBarService;
        this.mCallback = callback;
        this.panel = headsUpLayoutController;
        this.mTouchSlop = ViewConfiguration.get(callback.getContext()).getScaledTouchSlop();
    }

    public final void cancelCouiSequence() {
        CouiMotionForwarder couiMotionForwarder = this.couiMotionForwarder;
        if (couiMotionForwarder != null) {
            ((HeadsUpCOUItouchMotionAnimator$couiMotionForwarder$1) couiMotionForwarder).forwardCancel();
        }
    }

    public final void endMotion(String str) {
        this.mTrackingPointer = -1;
        this.mPickedChild = null;
        this.mTouchingHeadsUpView = false;
    }

    public final HeadsUpViewControl getControl() {
        return this.control;
    }

    public final CouiMotionForwarder getCouiMotionForwarder() {
        return this.couiMotionForwarder;
    }

    public final HeadsUpTouchHelper.Callback getMCallback() {
        return this.mCallback;
    }

    public final boolean getMTouchingHeadsUpView() {
        return this.mTouchingHeadsUpView;
    }

    public final HeadsUpLayoutController getPanel() {
        return this.panel;
    }

    @Override // com.android.systemui.Gefingerpoken
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        String key;
        StatusBarNotification sbn;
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
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked == 2) {
                        float f = y - this.mInitialTouchY;
                        if (this.mTouchingHeadsUpView) {
                            double d = f;
                            if (Math.abs(d) > this.mTouchSlop && Math.abs(d) > Math.abs(x - this.mInitialTouchX)) {
                                setTrackingHeadsUp(true);
                                this.mInitialTouchX = x;
                                this.mInitialTouchY = y;
                                HeadsUpViewControl headsUpViewControl = this.control;
                                if (headsUpViewControl != null) {
                                    ((OplusHeadsUpAnimator) headsUpViewControl).onStartDrag();
                                }
                                ExpandableNotificationRow expandableNotificationRow = this.mPickedChild;
                                if (expandableNotificationRow != null) {
                                    this.mHeadsUpManager.unpinAllExceptPickedChild(true, expandableNotificationRow.getEntry());
                                    this.mHeadsUpManager.setPulled(expandableNotificationRow.getEntry(), true);
                                }
                                try {
                                    this.mStatusBarService.clearNotificationEffects();
                                } catch (RemoteException unused) {
                                }
                                endMotion(null);
                                return true;
                            }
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
                ExpandableNotificationRow expandableNotificationRow2 = this.mPickedChild;
                if (expandableNotificationRow2 != null && this.mTouchingHeadsUpView) {
                    HeadsUpManager headsUpManager = this.mHeadsUpManager;
                    NotificationEntry entry = expandableNotificationRow2.getEntry();
                    if (entry == null || (sbn = entry.getSbn()) == null || (key = sbn.getKey()) == null) {
                        key = "";
                    }
                    if (headsUpManager.shouldSwallowClick(key)) {
                        endMotion(null);
                        return true;
                    }
                }
                endMotion(null);
                return false;
            }
            cancelCouiSequence();
            this.mInitialTouchY = y;
            this.mInitialTouchX = x;
            setTrackingHeadsUp(false);
            ExpandableView childAtRawPosition = this.mCallback.getChildAtRawPosition(x, y);
            this.mTouchingHeadsUpView = false;
            if (childAtRawPosition == null) {
                NotificationEntry topEntry = this.mHeadsUpManager.getTopEntry();
                if (topEntry != null && topEntry.isRowPinned()) {
                    this.mPickedChild = topEntry.getRow();
                    this.mTouchingHeadsUpView = true;
                    return false;
                }
            } else if (childAtRawPosition instanceof ExpandableNotificationRow) {
                this.mPickedChild = (ExpandableNotificationRow) childAtRawPosition;
                this.mTouchingHeadsUpView = true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x001d, code lost:
    
        if (r0 != 4) goto L22;
     */
    @Override // com.android.systemui.Gefingerpoken
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            boolean r0 = r6.mTrackingHeadsUp
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.oplus.systemui.notification.headsup.windowframe.CouiMotionForwarder r0 = r6.couiMotionForwarder
            if (r0 == 0) goto Lf
            com.oplus.systemui.notification.headsup.windowframe.HeadsUpCOUItouchMotionAnimator$couiMotionForwarder$1 r0 = (com.oplus.systemui.notification.headsup.windowframe.HeadsUpCOUItouchMotionAnimator$couiMotionForwarder$1) r0
            r0.forwardMotionEvent(r7)
        Lf:
            int r0 = r7.getActionMasked()
            r2 = 1
            if (r0 == r2) goto L42
            r3 = 2
            if (r0 == r3) goto L20
            r3 = 3
            if (r0 == r3) goto L42
            r3 = 4
            if (r0 == r3) goto L42
            goto L41
        L20:
            float r0 = r7.getY()
            float r1 = r6.mInitialTouchY
            float r0 = r0 - r1
            android.view.VelocityTracker r1 = r6.mVelocityTracker
            r1.addMovement(r7)
            com.oplus.systemui.notification.headsup.windowframe.CouiMotionForwarder r7 = r6.couiMotionForwarder
            if (r7 != 0) goto L41
            com.oplus.systemui.notification.headsup.windowframe.HeadsUpViewControl r7 = r6.control
            if (r7 == 0) goto L41
            com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpTouchHelper$$ExternalSyntheticLambda0 r1 = new com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpTouchHelper$$ExternalSyntheticLambda0
            r1.<init>()
            r1.f$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.onY(r0, r1)
        L41:
            return r2
        L42:
            android.view.VelocityTracker r0 = r6.mVelocityTracker
            r0.addMovement(r7)
            android.view.VelocityTracker r0 = r6.mVelocityTracker
            r3 = 1000(0x3e8, float:1.401E-42)
            r4 = 1165623296(0x457a0000, float:4000.0)
            r0.computeCurrentVelocity(r3, r4)
            float r7 = r7.getY()
            float r0 = r6.mInitialTouchY
            float r7 = r7 - r0
            com.oplus.systemui.notification.headsup.windowframe.HeadsUpViewControl r0 = r6.control
            r3 = 0
            if (r0 == 0) goto L75
            android.view.VelocityTracker r4 = r6.mVelocityTracker
            float r4 = r4.getYVelocity()
            com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpTouchHelper$$ExternalSyntheticLambda1 r5 = new com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpTouchHelper$$ExternalSyntheticLambda1
            r5.<init>()
            r5.f$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            boolean r7 = r0.onEndDrag(r7, r4, r5)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            goto L76
        L75:
            r7 = r3
        L76:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r7 == 0) goto L9f
            boolean r7 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r7 == 0) goto L93
            java.lang.String r7 = "Notification"
            boolean r7 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r7)
            if (r7 == 0) goto L93
            java.lang.String r7 = "SystemUi--Notification"
            java.lang.String r0 = "OplusHeadsUpTouchHelper-->onTouchEvent:isDismiss."
            android.util.Log.d(r7, r0)
        L93:
            com.android.systemui.statusbar.notification.headsup.HeadsUpManager r7 = r6.mHeadsUpManager
            r7.snooze()
            com.android.systemui.statusbar.notification.headsup.HeadsUpManager r7 = r6.mHeadsUpManager
            java.lang.String r0 = "OplusHeadsUpTouchHelper.onTouchEvent"
            r7.releaseAllImmediately(r0)
        L9f:
            android.view.VelocityTracker r7 = r6.mVelocityTracker
            r7.clear()
            r6.endMotion(r3)
            r6.setTrackingHeadsUp(r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpTouchHelper.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void resetDrag() {
        HeadsUpViewControl headsUpViewControl = this.control;
        if (headsUpViewControl != null) {
            ((OplusHeadsUpAnimator) headsUpViewControl).resetDrag();
        }
    }

    public final void setControl(HeadsUpViewControl headsUpViewControl) {
        OplusHeadsUpTouchHelper$syncDragYCallback$1$1 oplusHeadsUpTouchHelper$syncDragYCallback$1$1;
        this.control = headsUpViewControl;
        CouiMotionForwarder couiMotionForwarder = this.couiMotionForwarder;
        if (couiMotionForwarder != null) {
            if (headsUpViewControl != null) {
                oplusHeadsUpTouchHelper$syncDragYCallback$1$1 = new OplusHeadsUpTouchHelper$syncDragYCallback$1$1();
                oplusHeadsUpTouchHelper$syncDragYCallback$1$1.$it = headsUpViewControl;
                VarHandle.storeStoreFence();
            } else {
                oplusHeadsUpTouchHelper$syncDragYCallback$1$1 = null;
            }
            ((HeadsUpCOUItouchMotionAnimator$couiMotionForwarder$1) couiMotionForwarder).setDragYCallback(oplusHeadsUpTouchHelper$syncDragYCallback$1$1);
        }
    }

    public final void setCouiMotionForwarder(CouiMotionForwarder couiMotionForwarder) {
        OplusHeadsUpTouchHelper$syncDragYCallback$1$1 oplusHeadsUpTouchHelper$syncDragYCallback$1$1;
        this.couiMotionForwarder = couiMotionForwarder;
        HeadsUpViewControl headsUpViewControl = this.control;
        if (couiMotionForwarder != null) {
            if (headsUpViewControl != null) {
                oplusHeadsUpTouchHelper$syncDragYCallback$1$1 = new OplusHeadsUpTouchHelper$syncDragYCallback$1$1();
                oplusHeadsUpTouchHelper$syncDragYCallback$1$1.$it = headsUpViewControl;
                VarHandle.storeStoreFence();
            } else {
                oplusHeadsUpTouchHelper$syncDragYCallback$1$1 = null;
            }
            ((HeadsUpCOUItouchMotionAnimator$couiMotionForwarder$1) couiMotionForwarder).setDragYCallback(oplusHeadsUpTouchHelper$syncDragYCallback$1$1);
        }
    }

    public final void setMTouchingHeadsUpView(boolean z) {
        this.mTouchingHeadsUpView = z;
    }

    public void setTrackingHeadsUp(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("setTrackingHeadsUp:", "OplusHeadsUpTouchHelper-->", "SystemUi--Notification", z);
        }
        this.mTrackingHeadsUp = z;
        this.mHeadsUpManager.setTrackingHeadsUp(z);
        this.panel.setTrackedHeadsUp(z ? this.mPickedChild : null, "OplusHeadsUpTouchHelper.isTrackingHeadsUp");
    }
}
