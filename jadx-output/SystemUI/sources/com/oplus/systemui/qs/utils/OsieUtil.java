package com.oplus.systemui.qs.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.Log;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OsieUtil {
    public static final OsieUtil INSTANCE = new OsieUtil();
    private static final String KEY_PROVIDER_OSIE = "customize_multimedia_osie";
    private static final String PROPERT_OSIE_ON = "1";
    private static final String PROPERT_OSIE_SWITCH = "persist.sys.dpp.state";
    private static final String TAG = "OsieUtil";

    public static final boolean isOsieSwitch(Context context) {
        Object objM10817constructorimpl;
        int i = Settings.Secure.getInt(context.getContentResolver(), KEY_PROVIDER_OSIE, -1);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "isOsieSwitch: dppStateFromProvider: ", "OsieUtil-->", "SystemUi--QuickSettings");
        }
        int i2 = 1;
        if (i != -1) {
            return 1 == i;
        }
        String str = SystemProperties.get(PROPERT_OSIE_SWITCH, "");
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("isOsieSwitch: dppState: ", str, "OsieUtil-->", "SystemUi--QuickSettings");
        }
        if (str.length() == 0) {
            Settings.Secure.putIntForUser(context.getContentResolver(), KEY_PROVIDER_OSIE, 0, 0);
            return false;
        }
        try {
            int i3 = Integer.parseInt(str);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "OsieUtil-->".concat("isOsieSwitch: state: " + i3));
            }
            ContentResolver contentResolver = context.getContentResolver();
            if (i3 != 1) {
                i2 = 0;
            }
            Settings.Secure.putIntForUser(contentResolver, KEY_PROVIDER_OSIE, i2, 0);
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf("1".equals(str)));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = bool;
        }
        return ((Boolean) objM10817constructorimpl).booleanValue();
    }
}
