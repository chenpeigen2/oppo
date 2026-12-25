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
public final class KeyguardClockThemeTypeObserver extends AbstractObserver implements IPersonalityDataRecorder {
    public static final Companion Companion = new Companion();
    private static final String KEYGUARD_CLOCK_THEME_TYPE = "keyguard_clock_theme_type";
    private static final String TAG = "KeyguardClockThemeTypeObserver";
    private final Context context;
    private Integer data;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Integer getClockThemeType(Context context) {
            if (context != null) {
                return Integer.valueOf(MultiUserContentHelper.Companion.getSystemIntValue(context, KeyguardClockThemeTypeObserver.KEYGUARD_CLOCK_THEME_TYPE, 0, KeyguardUpdateMonitor.getCurrentUser()));
            }
            return null;
        }

        public final void saveClockThemeType(Context context, int i, int i2) {
            Settings.System.putIntForUser(context.getContentResolver(), KeyguardClockThemeTypeObserver.KEYGUARD_CLOCK_THEME_TYPE, i, i2);
        }
    }

    public KeyguardClockThemeTypeObserver(Context context) {
        this.context = context;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Context getContext() {
        return this.context;
    }

    public final Integer getData() {
        return this.data;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return KEYGUARD_CLOCK_THEME_TYPE;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toSystemUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        KgdLogUtil.w(TAG, "onChange: selfChange=" + z + " userid=" + KeyguardUpdateMonitor.getCurrentUser());
        readContentValue$3();
        super.onChange(z);
    }

    @Override // com.oplus.systemui.keyguard.data.personalise.observer.IPersonalityDataRecorder
    public final void readContentValue$3() {
        this.data = Companion.getClockThemeType(getContext());
    }
}
