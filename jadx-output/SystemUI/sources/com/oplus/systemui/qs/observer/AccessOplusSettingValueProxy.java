package com.oplus.systemui.qs.observer;

import android.content.Context;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class AccessOplusSettingValueProxy extends AbsSettingsValueProxy {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int getAccessOplusSettingValue(Context context) {
            return AbsSettingsValueProxy.Companion.getSystemIntValue(context, QsSettingsValueProxy.KEY_PERSIST_SYS_ACCESS_FLAG, -1);
        }
    }

    public static final int getAccessOplusSettingValue(Context context) {
        return Companion.getAccessOplusSettingValue(context);
    }
}
