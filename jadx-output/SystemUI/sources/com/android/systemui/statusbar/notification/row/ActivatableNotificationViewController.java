package com.android.systemui.statusbar.notification.row;

import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.util.ViewController;
import com.oplus.systemui.notification.row.OplusNotificationClickEffect;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class ActivatableNotificationViewController extends ViewController {
    public final AccessibilityManager mAccessibilityManager;
    public final ExpandableOutlineViewController mExpandableOutlineViewController;
    public final FalsingManager mFalsingManager;
    public final OplusNotificationClickEffect mOplusNotificationClickEffect;
    public final TouchHandler mTouchHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TouchHandler implements Gefingerpoken, View.OnTouchListener {
        public /* synthetic */ ActivatableNotificationViewController this$0;

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (!(this.this$0.mView instanceof ExpandableNotificationRow)) {
                return false;
            }
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                return false;
            }
            ActivatableNotificationViewController activatableNotificationViewController = this.this$0;
            activatableNotificationViewController.mOplusNotificationClickEffect.handleClickAnimation((ExpandableNotificationRow) activatableNotificationViewController.mView, true, false, "REVERT_INTO_NOTIFI_VIEW", null);
            return false;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 1) {
                ((ActivatableNotificationView) this.this$0.mView).setLastActionUpTime(motionEvent.getEventTime());
            }
            if (!this.this$0.mAccessibilityManager.isTouchExplorationEnabled()) {
                if (motionEvent.getAction() == 1) {
                    if (view instanceof ExpandableNotificationRow) {
                        this.this$0.mOplusNotificationClickEffect.handleClickAnimation((ExpandableNotificationRow) view, true, true, "REVERT_ANV_1", null);
                    }
                    return this.this$0.mFalsingManager.isFalseTap(1);
                }
                if (motionEvent.getAction() == 3 && (view instanceof ExpandableNotificationRow)) {
                    this.this$0.mOplusNotificationClickEffect.handleClickAnimation((ExpandableNotificationRow) view, true, false, "REVERT_ANV_2", null);
                }
                if (motionEvent.getAction() == 0 && (view instanceof ExpandableNotificationRow)) {
                    ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
                    if (expandableNotificationRow.mIsSummaryWithChildren && !expandableNotificationRow.isGroupExpanded()) {
                        this.this$0.mOplusNotificationClickEffect.handleClickAnimation(expandableNotificationRow, false, false, "REASON_GROUP_COLLAPSE_TARGET_GROUP_ROW", null);
                        return false;
                    }
                } else if ((motionEvent.getAction() & 255) == 5 && (this.this$0.mView instanceof ExpandableNotificationRow) && ((motionEvent.getAction() & 65280) >> 8) > 0) {
                    ActivatableNotificationViewController activatableNotificationViewController = this.this$0;
                    activatableNotificationViewController.mOplusNotificationClickEffect.handleClickAnimation((ExpandableNotificationRow) activatableNotificationViewController.mView, true, false, "REVERT_INTO_NOTIFI_VIEW", null);
                }
            }
            return false;
        }

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            return false;
        }
    }

    public ActivatableNotificationViewController(ActivatableNotificationView activatableNotificationView, ExpandableOutlineViewController expandableOutlineViewController, AccessibilityManager accessibilityManager, FalsingManager falsingManager, OplusNotificationClickEffect oplusNotificationClickEffect) {
        super(activatableNotificationView);
        TouchHandler touchHandler = new TouchHandler();
        touchHandler.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTouchHandler = touchHandler;
        this.mExpandableOutlineViewController = expandableOutlineViewController;
        this.mAccessibilityManager = accessibilityManager;
        this.mFalsingManager = falsingManager;
        this.mOplusNotificationClickEffect = oplusNotificationClickEffect;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        this.mExpandableOutlineViewController.mExpandableViewController.getClass();
        ActivatableNotificationView activatableNotificationView = (ActivatableNotificationView) this.mView;
        TouchHandler touchHandler = this.mTouchHandler;
        activatableNotificationView.setOnTouchListener(touchHandler);
        ((ActivatableNotificationView) this.mView).setTouchHandler(touchHandler);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
    }
}
