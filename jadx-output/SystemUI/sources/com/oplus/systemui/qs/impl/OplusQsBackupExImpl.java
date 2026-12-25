package com.oplus.systemui.qs.impl;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.android.systemui.qs.OplusQsBackUpEx;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsBackupExImpl extends OplusQsBackUpEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQsBackupExImpl";
    private final Context context;
    private String mCurrentQsTileString;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusQsBackupExImpl(Context context) {
        this.context = context;
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.qs.OplusQsBackUpEx
    public boolean replaceQsTileToNew(int i, String str) {
        this.mCurrentQsTileString = str;
        upgradeQsTile(OplusQsBackUpEx.OLD_IRIS5_TILE, "lris");
        upgradeQsTile(OplusQsBackUpEx.OLD_OSIE_TILE, "osie");
        upgradeQsTile(OplusQsBackUpEx.OLD_DARK_MODE_TILE, "darkmode");
        upgradeQsTile("custom(com.android.settings/com.oplus.settings.feature.display.nightmode.AutoScreenTemperatureTileService)", "autoscreentemperature");
        upgradeQsTile(OplusQsBackUpEx.OLD_INPUT_METHOD_TILE, "inputmethod");
        if (!TextUtils.equals(str, this.mCurrentQsTileString)) {
            return Settings.Secure.putStringForUser(this.context.getContentResolver(), QsSettingsValueProxy.KEY_TILES_SETTING, this.mCurrentQsTileString, i);
        }
        if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid(LogUtil.TAG_QS)) {
            return false;
        }
        Log.d("SystemUi--QuickSettings", "OplusQsBackupExImpl-->qs tile do not need to adjust.");
        return false;
    }

    public final void upgradeQsTile(String str, String str2) {
        String str3 = this.mCurrentQsTileString;
        if (str3 == null || str3.length() == 0) {
            return;
        }
        String str4 = this.mCurrentQsTileString;
        if (str4 != null && StringsKt__StringsKt.indexOf$default((CharSequence) str4, str, 0, false, 6) == -1) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "OplusQsBackupExImpl-->didn't found tile");
                return;
            }
            return;
        }
        String str5 = this.mCurrentQsTileString;
        this.mCurrentQsTileString = str5 != null ? StringsKt__StringsJVMKt.replace(str5, str, str2, false) : null;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusQsBackupExImpl-->qs tile need to adjust, done.");
        }
    }
}
