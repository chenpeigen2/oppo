package com.oplus.systemui.flashlight.nightlight;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusNightLightTimeUtils {
    public static final OplusNightLightTimeUtils INSTANCE = new OplusNightLightTimeUtils();
    private static final String TAG = "OplusNightLightTimeUtils";

    public static final long getTimeFromCalendarInDay() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m(" getTimeFromCalendarInDay(): hour:", Calendar.getInstance().get(11), Calendar.getInstance().get(12), "  minute:", "OplusNightLightTimeUtils-->"));
        }
        return (Calendar.getInstance().get(12) * 60000) + (Calendar.getInstance().get(11) * 3600000);
    }

    public static final String getTimeText(long j) {
        StringBuilder sb = new StringBuilder();
        int i = (int) (j / 3600000);
        if (i >= 10) {
            sb.append(String.format(Locale.getDefault(), "%d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1)));
            sb.append(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
        } else {
            sb.append(String.format(Locale.getDefault(), "%d", Arrays.copyOf(new Object[]{0}, 1)));
            sb.append(String.format(Locale.getDefault(), "%d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1)));
            sb.append(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
        }
        int i2 = (int) ((j / 60000) % 60);
        if (i2 >= 10) {
            sb.append(String.format(Locale.getDefault(), "%d", Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1)));
        } else {
            sb.append(String.format(Locale.getDefault(), "%d", Arrays.copyOf(new Object[]{0}, 1)));
            sb.append(String.format(Locale.getDefault(), "%d", Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1)));
        }
        ExifInterface$$ExternalSyntheticOutline1.m("hour:", i, i2, ", minute:", TAG);
        return sb.toString();
    }
}
