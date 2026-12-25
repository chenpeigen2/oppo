package com.oplus.systemui.keyguard.data.personalise.observer;

import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.AbstractObserver;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardStyleClockEnabledSettingsObserver extends AbstractObserver implements IPersonalityDataRecorder {
    public static final Companion Companion = new Companion();
    private static final String KEY_KEYGUARD_STYLE_CLOCK_ENABLED = "keyguard_style_clock_enabled";
    private static final String TAG = "KeyguardStyleClockEnabl";
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final void saveKeyguardStyleClockSwitch(Context context, int i) {
            Settings.System.putIntForUser(context.getContentResolver(), KeyguardStyleClockEnabledSettingsObserver.KEY_KEYGUARD_STYLE_CLOCK_ENABLED, i, KeyguardUpdateMonitor.getCurrentUser());
        }
    }

    public KeyguardStyleClockEnabledSettingsObserver(Context context) {
        this.context = context;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Context getContext() {
        return this.context;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return KEY_KEYGUARD_STYLE_CLOCK_ENABLED;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toSystemUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        readContentValue$3();
        super.onChange(z);
    }

    @Override // com.oplus.systemui.keyguard.data.personalise.observer.IPersonalityDataRecorder
    public final void readContentValue$3() {
        Context context = getContext();
        if (context != null) {
            MultiUserContentHelper.Companion.getSystemIntValue(context, getKey(), 1, KeyguardUpdateMonitor.getCurrentUser());
        } else {
            KgdLogUtil.w(TAG, "onChange: Context is null!");
        }
    }
}
