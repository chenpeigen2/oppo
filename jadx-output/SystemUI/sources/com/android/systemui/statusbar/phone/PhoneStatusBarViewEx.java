package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.Pair;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.ScreenDecorations;
import com.android.systemui.statusbar.policy.CallbackController;
import com.android.systemui.util.leak.RotationUtils;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PhoneStatusBarViewEx implements CallbackController {
    public static final Companion Companion = new Companion();
    public static final String TAG = "PhoneStatusBarViewEx";
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Pair<Integer, Integer> cornerCutoutMargins(Rect rect, DisplayCutout displayCutout, Display display) {
            return statusBarCornerCutoutMargins(rect, displayCutout, display, 0, 0);
        }

        public final Pair<Integer, Integer> statusBarCornerCutoutMargins(Rect rect, DisplayCutout displayCutout, Display display, int i, int i2) {
            if (displayCutout != null && display != null) {
                Rect rect2 = new Rect();
                if (i == 0) {
                    ScreenDecorations.DisplayCutoutView.boundsFromDirection(48, rect2, displayCutout);
                } else if (i == 1) {
                    ScreenDecorations.DisplayCutoutView.boundsFromDirection(3, rect2, displayCutout);
                } else {
                    if (i == 2) {
                        return null;
                    }
                    if (i == 3) {
                        ScreenDecorations.DisplayCutoutView.boundsFromDirection(5, rect2, displayCutout);
                    }
                }
                if (i2 >= 0 && rect2.top > i2) {
                    return null;
                }
                if (rect2.left <= 0) {
                    return new Pair<>(Integer.valueOf(rect2.right), 0);
                }
                if (rect2.right >= rect.width()) {
                    return new Pair<>(0, Integer.valueOf(rect.width() - rect2.left));
                }
            }
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface StatusBarContentPaddingChangedListener {
    }

    public PhoneStatusBarViewEx(Context context) {
        this.context = context;
    }

    public static final Pair<Integer, Integer> cornerCutoutMargins(Rect rect, DisplayCutout displayCutout, Display display) {
        return Companion.cornerCutoutMargins(rect, displayCutout, display);
    }

    public static final Pair<Integer, Integer> statusBarCornerCutoutMargins(Rect rect, DisplayCutout displayCutout, Display display, int i, int i2) {
        return Companion.statusBarCornerCutoutMargins(rect, displayCutout, display, i, i2);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public /* synthetic */ void addCallback(Object obj) {
        if (obj == null) {
            addCallback((StatusBarContentPaddingChangedListener) null);
        } else {
            Status$$ExternalSyntheticBUOutline0.m();
        }
    }

    public void cancelRecoverAlphaMsg() {
    }

    public void dump(PrintWriter printWriter, String[] strArr) {
    }

    public final Context getContext() {
        return this.context;
    }

    public int getRoundedCornerPadding() {
        return 0;
    }

    public int getStatusBarPaddingTop(Integer num) {
        Resources resources;
        if (num == null || (resources = RotationUtils.getResourcesForRotation(num.intValue(), this.context)) == null) {
            resources = this.context.getResources();
        }
        return resources.getDimensionPixelSize(R.dimen.status_bar_padding_top);
    }

    public void handleClick(MotionEvent motionEvent) {
    }

    public void handleClockTouch(MotionEvent motionEvent) {
    }

    public void onAttachedToWindow() {
    }

    public void onDetachedFromWindow() {
    }

    public Pair<Integer, Integer> paddingNeededForCutoutAndRoundedCorner(DisplayCutout displayCutout, Pair<Integer, Integer> pair, int i, Context context) {
        if (displayCutout == null) {
            return new Pair<>(Integer.valueOf(i), Integer.valueOf(i));
        }
        int safeInsetLeft = displayCutout.getSafeInsetLeft();
        int safeInsetRight = displayCutout.getSafeInsetRight();
        if (pair != null) {
            Object obj = pair.first;
            obj.getClass();
            int iIntValue = ((Number) obj).intValue();
            if (safeInsetLeft < iIntValue) {
                safeInsetLeft = iIntValue;
            }
            Object obj2 = pair.second;
            obj2.getClass();
            int iIntValue2 = ((Number) obj2).intValue();
            if (safeInsetRight < iIntValue2) {
                safeInsetRight = iIntValue2;
            }
        }
        if (safeInsetLeft < i) {
            safeInsetLeft = i;
        }
        Integer numValueOf = Integer.valueOf(safeInsetLeft);
        if (safeInsetRight >= i) {
            i = safeInsetRight;
        }
        return new Pair<>(numValueOf, Integer.valueOf(i));
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public /* synthetic */ void removeCallback(Object obj) {
        if (obj == null) {
            removeCallback((StatusBarContentPaddingChangedListener) null);
        } else {
            Status$$ExternalSyntheticBUOutline0.m();
        }
    }

    public void setContents(View view) {
    }

    public void setPhoneStatusBarView(PhoneStatusBarView phoneStatusBarView) {
    }

    public boolean shouldRequestLayout() {
        return false;
    }

    public void updateContentsPadding() {
    }

    public boolean updateDisplayParameters$1() {
        return false;
    }

    public boolean updateRTL() {
        return false;
    }

    public void updateSafeInsets(int i, int i2, Rect rect) {
    }

    public void updateStableDisplaySize() {
    }

    public void updateStatusBarMargin(int i, int i2, int i3) {
    }

    public void addCallback(StatusBarContentPaddingChangedListener statusBarContentPaddingChangedListener) {
    }

    public void removeCallback(StatusBarContentPaddingChangedListener statusBarContentPaddingChangedListener) {
    }
}
