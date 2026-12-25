package com.oplus.onehanded.utils;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemProperties;
import android.util.Log;
import android.view.RoundedCorner;
import com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OneHandedDeviceInfoUtils {
    private static String TAG = "OneHandedDeviceInfoUtils";

    public static float getDeviceCornerRadius(Context context, float f) throws Resources.NotFoundException {
        float dimension;
        RoundedCorner roundedCorner;
        int radius;
        try {
            String str = SystemProperties.get("ro.oplus.display.rc.size", (String) null);
            if (str == null || str.trim().isEmpty()) {
                if (context.getDisplay() != null && (roundedCorner = context.getDisplay().getRoundedCorner(0)) != null) {
                    radius = roundedCorner.getRadius();
                    dimension = radius;
                }
                dimension = 0.0f;
            } else {
                String[] strArrSplit = str.split(",");
                if (strArrSplit != null && strArrSplit.length > 0) {
                    radius = Integer.parseInt(strArrSplit[0]) - 16;
                    dimension = radius;
                }
                dimension = 0.0f;
            }
            if (dimension == 0.0f) {
                dimension = context.getResources().getDimension(R.dimen.one_handed_rounded_corner_radius);
            }
        } catch (Exception e) {
            Log.e(TAG, "getDeviceCornerRadius() fail: " + e);
            dimension = context.getResources().getDimension(R.dimen.one_handed_rounded_corner_radius);
        }
        return dimension != 0.0f ? dimension : f;
    }

    public static float getDeviceCornerRadius(Resources resources) {
        try {
            String str = SystemProperties.get("ro.oplus.display.rc.size", (String) null);
            if (str != null) {
                String[] strArrSplit = str.split(",");
                if (strArrSplit == null || strArrSplit.length <= 0) {
                    return 0.0f;
                }
                return Integer.parseInt(strArrSplit[0]) - 16;
            }
            return resources.getDimension(R.dimen.one_handed_rounded_corner_radius);
        } catch (Exception e) {
            PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("getDeviceCornerRadius() fail: ", TAG, e);
            return resources.getDimension(R.dimen.one_handed_rounded_corner_radius);
        }
    }
}
