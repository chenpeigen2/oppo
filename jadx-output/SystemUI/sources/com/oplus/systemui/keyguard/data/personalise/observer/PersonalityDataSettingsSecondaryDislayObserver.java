package com.oplus.systemui.keyguard.data.personalise.observer;

import android.content.Context;
import android.net.Uri;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.settings.UserFileManager;
import com.oplus.systemui.util.SettingsStyleDataUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.observer.AbstractObserver;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PersonalityDataSettingsSecondaryDislayObserver extends AbstractObserver implements IPersonalityDataRecorder {
    public static final Companion Companion = new Companion();
    public static final String KEYGUARD_STYLE_PERSONALITY_DATA_SECONDARY_DISPLAY_KEY = "keyguard_style_personality_data_secondary_dislay";
    public static final String KEY_SECONDARY_PERSONALITY_DATA_STATE = "keyguard_style_personality_data_secondary_display_state";
    private static final String TAG = "PersonalityDataSettingsSecondaryDislayObserver";
    private final Context context;
    private String data;
    private final UserFileManager userFileManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final void savePersonalityDataSecondaryDisplay(Context context, String str, UserFileManager userFileManager, Integer num) {
            SettingsStyleDataUtil.saveStyleDataFile(context, str, userFileManager, num, true);
        }
    }

    public PersonalityDataSettingsSecondaryDislayObserver(Context context, UserFileManager userFileManager) {
        this.context = context;
        this.userFileManager = userFileManager;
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
        return KEY_SECONDARY_PERSONALITY_DATA_STATE;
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
        this.data = SettingsStyleDataUtil.loadStyleDataFile(this.userFileManager, true);
    }
}
