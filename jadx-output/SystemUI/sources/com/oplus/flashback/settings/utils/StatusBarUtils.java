package com.oplus.flashback.settings.utils;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import android.view.Window;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class StatusBarUtils {
    public static int getStatusBarHeightValue(Context context) {
        try {
            Resources resources = context.getResources();
            return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
        } catch (Exception e) {
            Log.e("StatusBarUtils", "getStatusBarHeightValue:", e);
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void setDarkStatusIcon(android.app.Activity r6) {
        /*
            boolean r0 = com.coui.appcompat.darkmode.COUIDarkModeUtil.isNightMode(r6)
            android.view.Window r1 = r6.getWindow()
            android.view.View r1 = r1.getDecorView()
            if (r1 != 0) goto Lf
            return
        Lf:
            int r2 = r1.getSystemUiVisibility()
            if (r0 != 0) goto L65
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            android.content.res.Resources$Theme r3 = r6.getTheme()
            r4 = 16842836(0x1010054, float:2.3693793E-38)
            r5 = 1
            r3.resolveAttribute(r4, r0, r5)
            boolean r3 = r0.isColorType()     // Catch: java.lang.Exception -> L4e
            if (r3 == 0) goto L2c
            goto L47
        L2c:
            android.content.res.Resources r6 = r6.getResources()     // Catch: java.lang.Exception -> L4e
            int r0 = r0.resourceId     // Catch: java.lang.Exception -> L4e
            android.graphics.drawable.Drawable r6 = r6.getDrawable(r0)     // Catch: java.lang.Exception -> L4e
            android.graphics.drawable.StateListDrawable r6 = (android.graphics.drawable.StateListDrawable) r6     // Catch: java.lang.Exception -> L4e
            int r0 = r6.getStateCount()     // Catch: java.lang.Exception -> L4e
            if (r0 <= 0) goto L62
            r0 = 0
            android.graphics.drawable.Drawable r6 = r6.getStateDrawable(r0)     // Catch: java.lang.Exception -> L4e
            boolean r6 = r6 instanceof android.graphics.drawable.BitmapDrawable     // Catch: java.lang.Exception -> L4e
            if (r6 == 0) goto L62
        L47:
            boolean r6 = com.oplus.flashback.settings.utils.SettingsUtils.isDefaultTheme()
            if (r6 == 0) goto L65
            goto L62
        L4e:
            r6 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = " getWindowBackground failed. "
            r0.<init>(r3)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "StatusBarUtils"
            android.util.Log.w(r0, r6)
        L62:
            r6 = r2 | 8192(0x2000, float:1.148E-41)
            goto L67
        L65:
            r6 = r2 & (-8193(0xffffffffffffdfff, float:NaN))
        L67:
            r6 = r6 & (-17)
            r1.setSystemUiVisibility(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flashback.settings.utils.StatusBarUtils.setDarkStatusIcon(android.app.Activity):void");
    }

    public static void setNavigationBarColor(Activity activity) {
        Window window = activity.getWindow();
        window.setNavigationBarContrastEnforced(false);
        window.setNavigationBarColor(activity.getResources().getColor(R.color.flash_back_color_navigation_bar));
    }

    public static void setStatusBarTransparentAndBlackFont(Activity activity) {
        Window window = activity.getWindow();
        window.getDecorView().setSystemUiVisibility(1024);
        window.setStatusBarColor(activity.getResources().getColor(R.color.oplus_status_bar_color));
        View decorView = activity.getWindow().getDecorView();
        activity.getWindow().addFlags(Integer.MIN_VALUE);
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
    }
}
