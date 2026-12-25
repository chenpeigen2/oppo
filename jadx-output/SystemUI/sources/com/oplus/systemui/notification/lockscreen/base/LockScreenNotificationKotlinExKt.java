package com.oplus.systemui.notification.lockscreen.base;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.plugins.custom.CustomRowEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.oplus.systemui.notification.lockscreen.config.CapsuleDebug;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class LockScreenNotificationKotlinExKt {
    public static final String getLogKey(ExpandableView expandableView) {
        if (expandableView instanceof ExpandableNotificationRow) {
            return ((ExpandableNotificationRow) expandableView).getKey();
        }
        if (!(expandableView instanceof OplusCustomRow)) {
            return expandableView.toString();
        }
        CustomRowEntry entry = ((OplusCustomRow) expandableView).getEntry();
        if (entry != null) {
            return entry.getKey();
        }
        return null;
    }

    public static final void logAnimProgress(String str, Function0 function0) {
        if (CapsuleDebug.INSTANCE.getLogSwitchItemViewUpdate() && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
            String str2 = (String) function0.invoke();
            if (str2 == null) {
                str2 = "";
            }
            ExifInterface$$ExternalSyntheticOutline1.m(sbM16m, str2, "SystemUi--Notification");
        }
    }

    public static final void logCapsule(String str, Function0 function0) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
            String str2 = (String) function0.invoke();
            if (str2 == null) {
                str2 = "";
            }
            ExifInterface$$ExternalSyntheticOutline1.m(sbM16m, str2, "SystemUi--Notification");
        }
    }

    public static boolean shouldLogAnimValue$default(float f, float f2) {
        if (Math.abs(f - f2) < 0.1f) {
            return (f == 0.0f || f == 1.0f) && f != f2;
        }
        return true;
    }

    public static final void logCapsule(String str, String str2, Throwable th) {
        LogUtil.d(LogUtil.TAG_NOTIFICATION, str, str2, th);
    }
}
