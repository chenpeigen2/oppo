package com.coui.appcompat.uiutil;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import com.coui.appcompat.log.COUILog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class FollowHandManager {
    public static Rect sAnchorRectInWindow;
    public static Rect sDecorViewRectInWindow;
    public static Rect sLimitRectInWindow;
    public static final int[] sWindowLocationOnScreen = new int[2];
    public static final int[] sTouchPosition = new int[2];
    public static final Point sClickLocationInWindow = new Point();
    public static Rect sPaddingRect = new Rect();
    public static Rect sMarginRect = new Rect();
    public static final int[] sAnchorLocationInWindow = new int[2];

    public static Point calculatePosition(int i, int i2, Context context) {
        if (sAnchorRectInWindow == null) {
            Log.e("FollowHandManager", "The AnchorRectInWindow is null");
            return null;
        }
        Point point = new Point();
        Point point2 = sClickLocationInWindow;
        int i3 = point2.x - (i / 2);
        int i4 = ifSetOffset() ? point2.y : sAnchorRectInWindow.bottom;
        int i5 = ifSetOffset() ? point2.y : sAnchorRectInWindow.top;
        int boundaryBottomInWindow = getBoundaryBottomInWindow() - i4;
        Rect rect = sMarginRect;
        int i6 = rect.top;
        int i7 = rect.bottom;
        if (boundaryBottomInWindow < i2 + i6 + i7) {
            i4 = (i5 - i2) - i7;
        } else if (i6 + i4 + i2 < getBoundaryBottomInWindow()) {
            i4 += sMarginRect.top;
        }
        point.set(Math.max(getBoundaryLeftInWindow() + sMarginRect.left, Math.min(i3, (getBoundaryRightInWindow() - sMarginRect.right) - i)), Math.max(getBoundaryTopInWindow() + sMarginRect.top, i4));
        return point;
    }

    public static Rect getAnchorRectInWindow() {
        return sAnchorRectInWindow;
    }

    public static int getBoundaryBottomInWindow() {
        Rect rect = sDecorViewRectInWindow;
        if (rect == null) {
            COUILog.e("FollowHandManager", "The sDecorViewRectInWindow is null, must calling init() first");
            return 0;
        }
        Rect rect2 = sLimitRectInWindow;
        return (rect2 != null ? rect2.bottom : rect.bottom) - sPaddingRect.bottom;
    }

    public static int getBoundaryLeftInWindow() {
        Rect rect = sDecorViewRectInWindow;
        if (rect == null) {
            COUILog.e("FollowHandManager", "The sDecorViewRectInWindow is null, must calling init() first");
            return 0;
        }
        Rect rect2 = sLimitRectInWindow;
        return (rect2 != null ? rect2.left : rect.left) + sPaddingRect.left;
    }

    public static int getBoundaryRightInWindow() {
        Rect rect = sDecorViewRectInWindow;
        if (rect == null) {
            COUILog.e("FollowHandManager", "The sDecorViewRectInWindow is null, must calling init() first");
            return 0;
        }
        Rect rect2 = sLimitRectInWindow;
        return (rect2 != null ? rect2.right : rect.right) - sPaddingRect.right;
    }

    public static int getBoundaryTopInWindow() {
        Rect rect = sDecorViewRectInWindow;
        if (rect == null) {
            COUILog.e("FollowHandManager", "The sDecorViewRectInWindow is null, must calling init() first");
            return 0;
        }
        Rect rect2 = sLimitRectInWindow;
        return (rect2 != null ? rect2.top : rect.top) + sPaddingRect.top;
    }

    public static int getClickPositionXInWindow() {
        if (ifSetOffset()) {
            return sTouchPosition[0] + sAnchorLocationInWindow[0];
        }
        Rect rect = sAnchorRectInWindow;
        if (rect != null) {
            return rect.centerX();
        }
        COUILog.e("FollowHandManager", "The AnchorRectInWindow is null, must calling init() first");
        return 0;
    }

    public static int getClickPositionYInWindow() {
        if (ifSetOffset()) {
            return sTouchPosition[1] + sAnchorLocationInWindow[1];
        }
        Rect rect = sAnchorRectInWindow;
        if (rect != null) {
            return rect.centerY();
        }
        COUILog.e("FollowHandManager", "The AnchorRectInWindow is null, must calling init() first");
        return 0;
    }

    public static Rect getDecorViewRectInWindow() {
        return sDecorViewRectInWindow;
    }

    public static Rect getLimitRectInWindow() {
        return sLimitRectInWindow;
    }

    public static Rect getMarginRect() {
        return sMarginRect;
    }

    public static Rect getPaddingRect() {
        return sPaddingRect;
    }

    public static int[] getWindowLocationOnScreen() {
        return sWindowLocationOnScreen;
    }

    public static boolean ifSetOffset() {
        int[] iArr = sTouchPosition;
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    public static boolean ifWidthDpIsFullScreen(Context context) {
        double d = context.getResources().getConfiguration().screenWidthDp;
        double d2 = UIUtil.getScreenSize(context).x / context.getResources().getDisplayMetrics().density;
        return d == Math.floor(d2) || d == Math.ceil(d2);
    }

    public static void init(View view, int i, int i2) {
        DisplayCutout displayCutout;
        int[] iArr = sTouchPosition;
        iArr[0] = 0;
        iArr[1] = 0;
        setLimitRectInWindow(null);
        sPaddingRect.set(0, 0, 0, 0);
        sMarginRect.set(0, 0, 0, 0);
        if (i != 0 || i2 != 0) {
            iArr[0] = i;
            iArr[1] = i2;
        }
        int[] iArr2 = new int[2];
        sDecorViewRectInWindow = new Rect();
        sAnchorRectInWindow = new Rect();
        view.getWindowVisibleDisplayFrame(sDecorViewRectInWindow);
        view.getGlobalVisibleRect(sAnchorRectInWindow);
        Rect rect = new Rect();
        view.getRootView().getGlobalVisibleRect(rect);
        view.getRootView().getLocationOnScreen(iArr2);
        rect.offset(iArr2[0], iArr2[1]);
        Rect rect2 = sDecorViewRectInWindow;
        rect2.left = Math.max(rect2.left, rect.left);
        Rect rect3 = sDecorViewRectInWindow;
        rect3.top = Math.max(rect3.top, rect.top);
        Rect rect4 = sDecorViewRectInWindow;
        rect4.right = Math.min(rect4.right, rect.right);
        Rect rect5 = sDecorViewRectInWindow;
        rect5.bottom = Math.min(rect5.bottom, rect.bottom);
        view.getRootView().getLocationOnScreen(iArr2);
        int i3 = iArr2[0];
        int i4 = iArr2[1];
        view.getRootView().getLocationInWindow(iArr2);
        int i5 = iArr2[0];
        int i6 = iArr2[1];
        int i7 = i3 - i5;
        int[] iArr3 = sWindowLocationOnScreen;
        iArr3[0] = i7;
        int i8 = i4 - i6;
        iArr3[1] = i8;
        sDecorViewRectInWindow.offset(-i7, -i8);
        view.getLocationInWindow(sAnchorLocationInWindow);
        Point point = sClickLocationInWindow;
        point.x = getClickPositionXInWindow();
        point.y = getClickPositionYInWindow();
        if (view.getRootWindowInsets() == null || (displayCutout = view.getRootWindowInsets().getDisplayCutout()) == null) {
            return;
        }
        for (Rect rect6 : displayCutout.getBoundingRects()) {
            int i9 = rect6.top;
            if (i9 == 0) {
                Rect rect7 = sDecorViewRectInWindow;
                rect7.top = Math.max(rect7.top, rect6.bottom);
            } else {
                int i10 = rect6.bottom;
                Rect rect8 = sDecorViewRectInWindow;
                int i11 = rect8.bottom;
                if (i10 == i11) {
                    rect8.bottom = Math.min(i11, i9);
                } else {
                    int i12 = rect6.left;
                    if (i12 == 0) {
                        rect8.left = Math.max(rect8.left, rect6.right);
                    } else {
                        int i13 = rect6.right;
                        int i14 = rect8.right;
                        if (i13 == i14) {
                            rect8.right = Math.min(i14, i12);
                        }
                    }
                }
            }
        }
    }

    public static void setLimitRectInWindow(Rect rect) {
        sLimitRectInWindow = rect;
    }

    public static void setMargin(Rect rect) {
        sMarginRect = rect;
    }

    public static void setPadding(Rect rect) {
        sPaddingRect = rect;
    }
}
