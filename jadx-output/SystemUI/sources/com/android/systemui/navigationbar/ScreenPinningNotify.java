package com.android.systemui.navigationbar;

import android.content.Context;
import android.os.SystemClock;
import android.util.Slog;
import android.view.accessibility.AccessibilityManager;
import android.widget.Toast;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ScreenPinningNotify {
    public final Context mContext;
    public long mLastShowToastTime;
    public Toast mLastToast;
    public NavigationBarViewControlEx mNavBarViewControlEx;
    public Toast mPinningEnterExitToast;

    public ScreenPinningNotify(Context context) {
        this.mContext = context;
    }

    private NavigationBarViewControlEx getNavigationBarViewControlEx() {
        if (this.mNavBarViewControlEx == null) {
            this.mNavBarViewControlEx = ((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getNarBarViewControlEx();
        }
        return this.mNavBarViewControlEx;
    }

    public final void makeToastAndShow(int i) {
        Toast toast = this.mPinningEnterExitToast;
        if (toast != null) {
            toast.setText(i);
            this.mPinningEnterExitToast.setDuration(1);
            this.mPinningEnterExitToast.show();
        } else {
            Context context = this.mContext;
            Toast toastMakeText = Toast.makeText(context, context.getString(i), 1);
            toastMakeText.show();
            this.mPinningEnterExitToast = toastMakeText;
        }
    }

    public final void showEscapeToast(boolean z, boolean z2) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.mLastShowToastTime < 1000) {
            Slog.i("ScreenPinningNotify", "Ignore toast since it is requested in very short interval.");
            return;
        }
        Toast toast = this.mLastToast;
        if (toast != null) {
            toast.cancel();
        }
        boolean zIsTouchExplorationEnabled = ((AccessibilityManager) this.mContext.getSystemService("accessibility")).isTouchExplorationEnabled();
        String accessibilityPinningToast = getNavigationBarViewControlEx().getAccessibilityPinningToast();
        if (!zIsTouchExplorationEnabled || z) {
            int i = z ? R.string.screen_pinning_toast_gesture_nav : z2 ? R.string.screen_pinning_toast : R.string.screen_pinning_toast_recents_invisible;
            Context context = this.mContext;
            Toast toastMakeText = Toast.makeText(context, context.getString(i), 1);
            toastMakeText.show();
            this.mLastToast = toastMakeText;
        } else {
            Toast toastMakeText2 = Toast.makeText(this.mContext, accessibilityPinningToast, 1);
            toastMakeText2.show();
            this.mLastToast = toastMakeText2;
        }
        this.mLastShowToastTime = jElapsedRealtime;
    }
}
