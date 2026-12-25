package com.coui.appcompat.poplist;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.coui.appcompat.log.COUILog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PopupMenuDomain {
    public static final boolean COUI_DEBUG;
    public Rect mAnchor;
    public Rect mAnchorOutsets;
    public View mAnchorView;
    public float mLastPathAnchorX;
    public float mLastPathAnchorY;
    public Rect mMainMenu;
    public boolean mMainMenuCenterAlign;
    public int mMainMenuPopupSide;
    public Rect mMainMenuRelocated;
    public float mPathAnchorAutoPaddingOverride;
    public int mPathAnchorMode;
    public int mPathAnchorModeOverride;
    public Rect mPopup;
    public int mResolvedPathAnchorSlot;
    public Rect mSubMenu;
    public Rect mSubMenuAnchor;
    public Rect mWindow;
    public Rect mWindowBarriers;

    static {
        COUI_DEBUG = COUILog.LOG_DEBUG || Log.isLoggable("PopupMenuDomain", 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void computeMainMenuPopupPathAnchorOffset(float r10, int r11, float r12, int r13, float[] r14) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.poplist.PopupMenuDomain.computeMainMenuPopupPathAnchorOffset(float, int, float, int, float[]):void");
    }

    public final void dump() {
        Log.d("PopupMenuDomain", "mWindow = " + this.mWindow + " mAnchor = " + this.mAnchor + " mAnchorOutsets = " + this.mAnchorOutsets + " mWindowBarriers = " + this.mWindowBarriers + " mMainMenu = " + this.mMainMenu + " mMainMenuRelocated = " + this.mMainMenuRelocated + " mSubMenu = " + this.mSubMenu + " mSubMenuAnchor = " + this.mSubMenuAnchor + " mGlobalOffsetX = 0 mGlobalOffsetY = 0");
    }

    public final void getAnchorRealRect(Rect rect) {
        Rect rect2 = this.mAnchor;
        int i = rect2.left;
        Rect rect3 = this.mAnchorOutsets;
        rect.set(i - rect3.left, rect2.top - rect3.top, rect2.right + rect3.right, rect2.bottom + rect3.bottom);
    }

    public final void getAvailableRect(Rect rect) {
        Rect rect2 = this.mWindow;
        int i = rect2.left;
        Rect rect3 = this.mWindowBarriers;
        rect.set(i + rect3.left, rect2.top + rect3.top, rect2.right - rect3.right, rect2.bottom - rect3.bottom);
        if (COUI_DEBUG) {
            StringBuilder sb = new StringBuilder("PopupMenuDomain getAvailableRect mWindow.left ");
            sb.append(this.mWindow.left);
            sb.append(" mWindowBarriers.left ");
            sb.append(this.mWindowBarriers.left);
            sb.append(" mWindow.top ");
            sb.append(this.mWindow.top);
            sb.append(" mWindowBarriers.top ");
            sb.append(this.mWindowBarriers.top);
            sb.append(" mWindow.right ");
            sb.append(this.mWindow.right);
            sb.append(" mWindowBarriers.right ");
            sb.append(this.mWindowBarriers.right);
            sb.append(" mWindow.bottom ");
            sb.append(this.mWindow.bottom);
            sb.append(" mWindowBarriers.bottom ");
            Fragment$5$$ExternalSyntheticOutline0.m(this.mWindowBarriers.bottom, "PopupMenuDomain", sb);
        }
    }

    public int getAvailableRectHeight() {
        Rect rect = this.mWindow;
        int i = rect.bottom;
        Rect rect2 = this.mWindowBarriers;
        return (i - rect2.bottom) - (rect.top + rect2.top);
    }

    public int getAvailableRectWidth() {
        Rect rect = this.mWindow;
        int i = rect.right;
        Rect rect2 = this.mWindowBarriers;
        return (i - rect2.right) - (rect.left + rect2.left);
    }

    public int getMainMenuEnterPivotX() {
        return this.mMainMenuCenterAlign ? this.mMainMenu.centerX() - this.mMainMenu.left : (this.mPathAnchorMode != 1 || this.mResolvedPathAnchorSlot == 1 || this.mMainMenu.isEmpty()) ? Math.min(Math.max(this.mAnchor.centerX() - this.mMainMenu.left, 0), this.mMainMenu.width()) : Math.round(Math.min(Math.max(this.mLastPathAnchorX - this.mMainMenu.left, 0.0f), this.mMainMenu.width()));
    }

    public int getMainMenuEnterPivotY() {
        if (this.mMainMenuCenterAlign) {
            return this.mMainMenu.centerY() - this.mMainMenu.top;
        }
        int resolvedMainMenuPopupSide = getResolvedMainMenuPopupSide();
        if (this.mPathAnchorMode == 1 && this.mResolvedPathAnchorSlot != 1 && !this.mMainMenu.isEmpty() && (resolvedMainMenuPopupSide == 3 || resolvedMainMenuPopupSide == 4)) {
            return Math.round(Math.min(Math.max(this.mLastPathAnchorY - this.mMainMenu.top, 0.0f), this.mMainMenu.height()));
        }
        if (this.mMainMenu.centerY() > this.mAnchor.centerY()) {
            return 0;
        }
        return this.mMainMenu.height();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getMainMenuHorizontalAlignment() {
        /*
            r7 = this;
            android.graphics.Rect r0 = r7.mMainMenu
            boolean r0 = r0.isEmpty()
            com.coui.appcompat.poplist.MenuRotationHelper$PhysicalHAlign r1 = com.coui.appcompat.poplist.MenuRotationHelper$PhysicalHAlign.CENTER
            if (r0 == 0) goto Lb
            goto L42
        Lb:
            boolean r0 = r7.mMainMenuCenterAlign
            if (r0 == 0) goto L10
            goto L42
        L10:
            android.graphics.Rect r0 = r7.mAnchor
            int r0 = r0.centerX()
            android.graphics.Rect r2 = r7.mMainMenu
            int r2 = r2.centerX()
            android.graphics.Rect r3 = r7.mWindow
            int r4 = r3.left
            android.graphics.Rect r5 = r7.mWindowBarriers
            int r6 = r5.left
            int r4 = r4 + r6
            int r3 = r3.right
            int r5 = r5.right
            int r3 = r3 - r5
            android.graphics.Rect r7 = r7.mMainMenu
            int r5 = r7.left
            com.coui.appcompat.poplist.MenuRotationHelper$PhysicalHAlign r6 = com.coui.appcompat.poplist.MenuRotationHelper$PhysicalHAlign.LEFT
            if (r5 != r4) goto L34
        L32:
            r1 = r6
            goto L42
        L34:
            int r7 = r7.right
            com.coui.appcompat.poplist.MenuRotationHelper$PhysicalHAlign r4 = com.coui.appcompat.poplist.MenuRotationHelper$PhysicalHAlign.RIGHT
            if (r7 != r3) goto L3c
        L3a:
            r1 = r4
            goto L42
        L3c:
            if (r2 != r0) goto L3f
            goto L42
        L3f:
            if (r2 >= r0) goto L3a
            goto L32
        L42:
            int r7 = r1.ordinal()
            if (r7 == 0) goto L4e
            r0 = 2
            if (r7 == r0) goto L4d
            r7 = 1
            return r7
        L4d:
            return r0
        L4e:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.poplist.PopupMenuDomain.getMainMenuHorizontalAlignment():int");
    }

    public int getResolvedMainMenuPopupSide() {
        int i = this.mMainMenuPopupSide;
        return i != 0 ? i : isMainMenuBelowAnchor() ? 2 : 1;
    }

    public int getSubMenuEnterPivotX() {
        Rect rect = this.mSubMenu;
        if (rect.left > this.mMainMenu.left) {
            return 0;
        }
        return rect.width();
    }

    public int getSubMenuEnterPivotY() {
        return this.mSubMenuAnchor.centerY() - this.mSubMenu.top;
    }

    public final boolean isMainMenuBelowAnchor() {
        return !this.mMainMenu.isEmpty() && this.mMainMenu.centerY() > this.mAnchor.centerY();
    }

    public final float resolveTangentCoordOnHorizontalEdge(float f, boolean z, int i) {
        Rect rect = this.mAnchor;
        float f2 = z ? rect.right : rect.left;
        float f3 = z ? rect.left : rect.right;
        float fCenterX = rect.centerX();
        if (i == 0) {
            fCenterX = f2 + f;
        } else if (i == 2) {
            fCenterX = f3 - f;
        }
        return Math.max(Math.min(f2, f3), Math.min(Math.max(f2, f3), fCenterX));
    }

    public void setMainMenuPopupSide(int i) {
        if (i == 0 || i == 1 || i == 2 || i == 3 || i == 4) {
            this.mMainMenuPopupSide = i;
            return;
        }
        COUILog.w("PopupMenuDomain", "setMainMenuPopupSide: unsupported side " + i + "; ignored");
    }

    public void setPathAnchorAutoModeEnabled(boolean z) {
        this.mPathAnchorModeOverride = z ? 1 : 0;
    }

    public void setPathAnchorAutoPadding(float f) {
        float fMax = 0.0f;
        if (!Float.isNaN(f) && !Float.isInfinite(f)) {
            fMax = Math.max(0.0f, f);
        }
        this.mPathAnchorAutoPaddingOverride = fMax;
    }
}
