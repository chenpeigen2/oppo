package com.coui.appcompat.poplist;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.coui.appcompat.log.COUILog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIIsolatedPopupListWindow extends COUIPopupListWindow {
    public static final boolean COUI_DEBUG;
    public PopupWindow.OnDismissListener mOnDismissListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DummyAnchorView extends View implements PopupMenuConfigRule {
        public boolean mConfigRuleEnabled;
        public int mPositionX;
        public int mPositionY;

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        public int getBarrierDirection() {
            return -1;
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        public Rect getDisplayFrame() {
            int i = this.mPositionX;
            int i2 = this.mPositionY;
            return new Rect(i, i2, i + 1, i2 + 1);
        }

        @Override // android.view.View
        public final boolean getGlobalVisibleRect(Rect rect, Point point) {
            int x = (int) getX();
            int y = (int) getY();
            int width = getWidth() + x;
            int height = getHeight() + y;
            rect.set(x, y, width, height);
            if (!COUIIsolatedPopupListWindow.COUI_DEBUG) {
                return true;
            }
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("DummyAnchorView getGlobalVisibleRect x ", x, y, " y ", " right ");
            sbM.append(width);
            sbM.append(" bottom ");
            sbM.append(height);
            Log.d("COUIIsolatedPopupList", sbM.toString());
            return true;
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        public Rect getOutsets() {
            return new Rect(0, 0, 0, 0);
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        public boolean getPopupMenuRuleEnabled() {
            return this.mConfigRuleEnabled;
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        public /* bridge */ /* synthetic */ boolean getPopupMenuVerticalRuleEnabled() {
            return super.getPopupMenuVerticalRuleEnabled();
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        public int getType() {
            return 1;
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        public void setPopupMenuRuleEnabled(boolean z) {
            this.mConfigRuleEnabled = z;
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        public /* bridge */ /* synthetic */ void setPopupMenuVerticalRuleEnabled(boolean z) {
            super.setPopupMenuVerticalRuleEnabled(z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DummyRootView extends ViewGroup {
        @Override // android.view.View
        public final boolean getGlobalVisibleRect(Rect rect, Point point) {
            int x = (int) getX();
            int y = (int) getY();
            int width = getWidth() + x;
            int height = getHeight() + y;
            rect.set(x, y, width, height);
            if (!COUIIsolatedPopupListWindow.COUI_DEBUG) {
                return true;
            }
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("DummyRootView getGlobalVisibleRect x ", x, y, " y ", " right ");
            sbM.append(width);
            sbM.append(" bottom ");
            sbM.append(height);
            Log.d("COUIIsolatedPopupList", sbM.toString());
            return true;
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
            if (COUIIsolatedPopupListWindow.COUI_DEBUG) {
                StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("onLayout b ", i, " left ", " top ", z);
                RectList$$ExternalSyntheticOutline0.m(i2, i3, " right ", " bottom ", sbM);
                Fragment$5$$ExternalSyntheticOutline0.m(i4, "COUIIsolatedPopupList", sbM);
            }
        }
    }

    static {
        COUI_DEBUG = COUILog.LOG_DEBUG || Log.isLoggable("COUIIsolatedPopupList", 3);
    }

    public COUIIsolatedPopupListWindow(Context context) {
        super(context);
    }

    public static DummyAnchorView buildDummyAnchor(int i, int i2, Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        int i3 = point.y;
        int i4 = point.x;
        DummyRootView dummyRootView = new DummyRootView(context);
        DummyAnchorView dummyAnchorView = new DummyAnchorView(context);
        dummyAnchorView.mConfigRuleEnabled = true;
        dummyRootView.setRight(i4);
        dummyRootView.setBottom(i3);
        dummyAnchorView.setX(i);
        dummyAnchorView.setY(i2);
        dummyAnchorView.setRight(1);
        dummyAnchorView.setBottom(1);
        if (COUI_DEBUG) {
            ExifInterface$$ExternalSyntheticOutline1.m("buildDummyAnchor x ", i, i2, " y ", "COUIIsolatedPopupList");
        }
        dummyAnchorView.mPositionX = i;
        dummyAnchorView.mPositionY = i2;
        dummyRootView.addView(dummyAnchorView);
        return dummyAnchorView;
    }

    @Override // com.coui.appcompat.poplist.COUIPopupListWindow, android.widget.PopupWindow
    public final void dismiss() {
        try {
            ((WindowManager) getContentView().getContext().getSystemService("window")).removeViewImmediate(getContentView());
        } catch (Exception e) {
            COUILog.e("COUIIsolatedPopupList", "Dismiss exception:" + e.getMessage());
        }
        PopupWindow.OnDismissListener onDismissListener = this.mOnDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void setIsolatedOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
    }
}
