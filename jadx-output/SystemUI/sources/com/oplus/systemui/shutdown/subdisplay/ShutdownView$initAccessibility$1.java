package com.oplus.systemui.shutdown.subdisplay;

import android.graphics.Rect;
import com.android.internal.widget.OplusViewExplorerByTouchHelper;
import com.oplus.systemui.shutdown.OplusGlobalActionsDialogSubDisplay;
import com.oplus.systemui.shutdown.subdisplay.ShutdownView;
import com.oplus.systemui.shutdown.subdisplay.ShutdownWindowView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ShutdownView$initAccessibility$1 implements OplusViewExplorerByTouchHelper.OplusViewTalkBalkInteraction {
    public /* synthetic */ ShutdownView this$0;

    public CharSequence getClassName() {
        return "android.widget.Button";
    }

    public int getCurrentPosition() {
        return -2;
    }

    public int getDisablePosition() {
        return -2;
    }

    public final void getItemBounds(int i, Rect rect) {
        if (rect != null) {
            ShutdownView shutdownView = this.this$0;
            if (i == 0) {
                rect.set((int) shutdownView.getHandleRectF().left, (int) shutdownView.getHandleRectF().top, (int) shutdownView.getHandleRectF().right, (int) shutdownView.getHandleRectF().bottom);
            } else if (i == 1) {
                rect.set(shutdownView.getCancelRect());
            } else {
                if (i != 2) {
                    return;
                }
                rect.set((int) shutdownView.getEmergencyBarRectF().left, (int) shutdownView.getEmergencyBarRectF().top, (int) shutdownView.getEmergencyBarRectF().right, (int) shutdownView.getEmergencyBarRectF().bottom);
            }
        }
    }

    public int getItemCounts() {
        return 3;
    }

    public final CharSequence getItemDescription(int i) {
        if (i != 0) {
            return i != 1 ? i != 2 ? ShutdownView$initAccessibility$1.class.getSimpleName() : this.this$0.emergencyText : this.this$0.cancelText;
        }
        String str = this.this$0.accessContent;
        if (str == null) {
            return null;
        }
        return str;
    }

    public final int getVirtualViewAt(float f, float f2) {
        if (this.this$0.handleRectF.contains(f, f2)) {
            return 0;
        }
        if (this.this$0.emergencyBarRectF.contains(f, f2)) {
            return 2;
        }
        return this.this$0.getCancelRect().contains((int) f, (int) f2) ? 1 : -1;
    }

    public final void performAction(int i, int i2, boolean z) {
        ShutdownView.OperationListener operationListener = this.this$0.operationListener;
        if (operationListener != null) {
            ShutdownView shutdownView = this.this$0;
            if (i == 1) {
                ShutdownWindowView.OnCancelListener onCancelListener = ((ShutdownWindowView$onRebootListener$1) operationListener).this$0.onCancelListener;
                if (onCancelListener != null) {
                    ((OplusGlobalActionsDialogSubDisplay) onCancelListener).dismissDialog();
                    return;
                }
                return;
            }
            if (i != 2) {
                return;
            }
            ((ShutdownWindowView$onRebootListener$1) operationListener).emergency();
            OplusViewExplorerByTouchHelper oplusViewExplorerByTouchHelper = shutdownView.touchHelper;
            if (oplusViewExplorerByTouchHelper != null) {
                oplusViewExplorerByTouchHelper.sendEventForVirtualView(2, 1);
            }
        }
    }
}
