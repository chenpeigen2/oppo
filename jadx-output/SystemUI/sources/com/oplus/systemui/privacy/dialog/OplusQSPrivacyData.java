package com.oplus.systemui.privacy.dialog;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import com.android.systemui.R;
import com.oplus.systemui.qs.base.res.BaseQSResPool;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusQSPrivacyData {
    public static final OplusQSPrivacyData INSTANCE = new OplusQSPrivacyData();
    private static final String TAG = "QSPrivacyData";

    public static final Drawable getApplicationIcon(Context context, String str, int i) {
        PackageManager packageManager;
        try {
            if (!TextUtils.isEmpty(str) && (packageManager = context.getPackageManager()) != null) {
                return packageManager.getApplicationInfoAsUser(str, 0, UserHandle.getUserId(i)).loadIcon(packageManager);
            }
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            LogUtil.e$default(LogUtil.TAG_QS, TAG, FileProvider$$ExternalSyntheticOutline0.m("getApplicationLabel e: ", e.getMessage()), null, 8);
            return null;
        }
    }

    public static final Drawable getDrawable(Context context, String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1140935117) {
            if (str.equals("android.permission-group.CAMERA")) {
                return context.getResources().getDrawable(R.drawable.qs_privacy_item_circle_camera, context.getTheme());
            }
            return null;
        }
        if (iHashCode == 828638019) {
            if (str.equals("android.permission-group.LOCATION")) {
                return context.getResources().getDrawable(R.drawable.qs_privacy_item_circle_location, context.getTheme());
            }
            return null;
        }
        if (iHashCode == 1581272376 && str.equals("android.permission-group.MICROPHONE")) {
            return context.getResources().getDrawable(R.drawable.qs_privacy_item_circle_microphone, context.getTheme());
        }
        return null;
    }

    public static final boolean isPrivacyIconNeedUseNightColor(Context context) {
        return !(QsColorUtil.INSTANCE.getEnableSeparateNotificationAndQS() || !ScrimUtil.isLowGaussianLevel(context, false) || OplusDarkModeUtil.isNightMode(context)) || BaseQSResPool.isFluidGlassEnable(context);
    }
}
