package com.oplus.systemui.keyguard.data.personalise.observer;

import android.content.Context;
import android.net.Uri;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.AbstractObserver;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LunarSwitchObserver extends AbstractObserver {
    public static final Companion Companion = new Companion();
    public static final String KEY_IS_SHOW_LUNAR_CALENDAR = "key_is_show_lunar_calendar";
    public static final String LUNAR_SWITCH_OFF = "false";
    public static final String LUNAR_SWITCH_ON = "true";
    private static final String TAG = "LunarSwitchObserver";
    private final Context context;
    private String data = "false";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String getLunarSwitchState(Context context) {
            String systemStringValue = MultiUserContentHelper.Companion.getSystemStringValue(context, LunarSwitchObserver.KEY_IS_SHOW_LUNAR_CALENDAR, KeyguardUpdateMonitor.getCurrentUser());
            return systemStringValue == null ? "false" : systemStringValue;
        }

        public final void resetLunarSwitch(Context context) {
            MultiUserContentHelper.Companion.setSystemStringValue(context, LunarSwitchObserver.KEY_IS_SHOW_LUNAR_CALENDAR, "false", KeyguardUpdateMonitor.getCurrentUser());
        }
    }

    public LunarSwitchObserver(Context context) {
        this.context = context;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Context getContext() {
        return this.context;
    }

    public final String getData() {
        return this.data;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return KEY_IS_SHOW_LUNAR_CALENDAR;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toSystemUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        String lunarSwitchState;
        KgdLogUtil.w(TAG, "onChange: selfChange=" + z + " userid=" + KeyguardUpdateMonitor.getCurrentUser());
        Context context = getContext();
        if (context == null || (lunarSwitchState = Companion.getLunarSwitchState(context)) == null) {
            KgdLogUtil.w(TAG, "onChange: Context is null!");
            lunarSwitchState = "false";
        }
        this.data = lunarSwitchState;
        super.onChange(z);
    }
}
