package com.android.systemui.screenrecord.data.repository;

import android.content.Context;
import android.content.SharedPreferences;
import com.android.systemui.clock.domain.interactor.ClockInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenRecordingPreferenceRepository {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String SHARED_PREFERENCES_NAME = "com.android.systemui.screenrecord";

    @Deprecated
    public static final String STORED_SHOW_SECONDS_VALUE = "stored_show_seconds_value";

    @Deprecated
    public static final String STORED_SHOW_TAPS_VALUE = "stored_show_taps_value";

    @Deprecated
    public static final String UPDATE_SHOW_SECONDS = "update_show_seconds";

    @Deprecated
    public static final String UPDATE_SHOW_TAPS = "update_show_taps";
    private final Function0 getSharedPreferences;
    private final Function1 secureSettingsGetInt;
    private final Function2 secureSettingsPutInt;
    private final Lazy sharedPreferences$delegate;
    private final Function1 systemSettingsGetInt;
    private final Function2 systemSettingsPutInt;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* renamed from: $r8$lambda$BOkVA1-AHrGf9CneyK4CG1OYLXs, reason: not valid java name */
    public static SharedPreferences m6627$r8$lambda$BOkVA1AHrGf9CneyK4CG1OYLXs(ScreenRecordingPreferenceRepository screenRecordingPreferenceRepository) {
        return (SharedPreferences) screenRecordingPreferenceRepository.getSharedPreferences.invoke();
    }

    public ScreenRecordingPreferenceRepository(Context context) {
        int i = 1;
        ScreenRecordingPreferenceRepository$$ExternalSyntheticLambda0 screenRecordingPreferenceRepository$$ExternalSyntheticLambda0 = new ScreenRecordingPreferenceRepository$$ExternalSyntheticLambda0(i);
        screenRecordingPreferenceRepository$$ExternalSyntheticLambda0.f$0 = context;
        VarHandle.storeStoreFence();
        ScreenRecordingPreferenceRepository$$ExternalSyntheticLambda2 screenRecordingPreferenceRepository$$ExternalSyntheticLambda2 = new ScreenRecordingPreferenceRepository$$ExternalSyntheticLambda2(0);
        screenRecordingPreferenceRepository$$ExternalSyntheticLambda2.f$0 = context;
        VarHandle.storeStoreFence();
        ScreenRecordingPreferenceRepository$$ExternalSyntheticLambda3 screenRecordingPreferenceRepository$$ExternalSyntheticLambda3 = new ScreenRecordingPreferenceRepository$$ExternalSyntheticLambda3(0);
        screenRecordingPreferenceRepository$$ExternalSyntheticLambda3.f$0 = context;
        VarHandle.storeStoreFence();
        ScreenRecordingPreferenceRepository$$ExternalSyntheticLambda2 screenRecordingPreferenceRepository$$ExternalSyntheticLambda22 = new ScreenRecordingPreferenceRepository$$ExternalSyntheticLambda2(i);
        screenRecordingPreferenceRepository$$ExternalSyntheticLambda22.f$0 = context;
        VarHandle.storeStoreFence();
        ScreenRecordingPreferenceRepository$$ExternalSyntheticLambda3 screenRecordingPreferenceRepository$$ExternalSyntheticLambda32 = new ScreenRecordingPreferenceRepository$$ExternalSyntheticLambda3(1);
        screenRecordingPreferenceRepository$$ExternalSyntheticLambda32.f$0 = context;
        VarHandle.storeStoreFence();
        this(screenRecordingPreferenceRepository$$ExternalSyntheticLambda0, screenRecordingPreferenceRepository$$ExternalSyntheticLambda2, screenRecordingPreferenceRepository$$ExternalSyntheticLambda3, screenRecordingPreferenceRepository$$ExternalSyntheticLambda22, screenRecordingPreferenceRepository$$ExternalSyntheticLambda32);
    }

    private final SharedPreferences getSharedPreferences() {
        return (SharedPreferences) this.sharedPreferences$delegate.getValue();
    }

    private final boolean getShowSeconds() {
        return ((Number) this.secureSettingsGetInt.invoke(ClockInteractor.CLOCK_SECONDS_TUNER_KEY)).intValue() != 0;
    }

    private final boolean getShowTaps() {
        return ((Number) this.systemSettingsGetInt.invoke("show_touches")).intValue() != 0;
    }

    private final void setShowSeconds(boolean z) {
        this.secureSettingsPutInt.invoke(ClockInteractor.CLOCK_SECONDS_TUNER_KEY, Integer.valueOf(z ? 1 : 0));
    }

    private final void setShowTaps(boolean z) {
        this.systemSettingsPutInt.invoke("show_touches", Integer.valueOf(z ? 1 : 0));
    }

    public final ScreenRecordingPreferenceRepository maybeRestoreSetting() {
        if (getSharedPreferences().getBoolean(UPDATE_SHOW_TAPS, false)) {
            setShowTaps(getSharedPreferences().getBoolean(STORED_SHOW_TAPS_VALUE, false));
            SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
            editorEdit.putBoolean(UPDATE_SHOW_TAPS, false);
            editorEdit.apply();
        }
        if (getSharedPreferences().getBoolean(UPDATE_SHOW_SECONDS, false)) {
            setShowSeconds(getSharedPreferences().getBoolean(STORED_SHOW_SECONDS_VALUE, false));
            SharedPreferences.Editor editorEdit2 = getSharedPreferences().edit();
            editorEdit2.putBoolean(UPDATE_SHOW_SECONDS, false);
            editorEdit2.apply();
        }
        return this;
    }

    public final void setShouldShowSeconds(boolean z) {
        boolean z2 = getSharedPreferences().getBoolean(UPDATE_SHOW_SECONDS, false);
        boolean showSeconds = getShowSeconds();
        setShowSeconds(z);
        if (z2 || z == showSeconds) {
            return;
        }
        SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
        editorEdit.putBoolean(STORED_SHOW_SECONDS_VALUE, showSeconds);
        editorEdit.putBoolean(UPDATE_SHOW_SECONDS, true);
        editorEdit.apply();
    }

    public final void setShouldShowTaps(boolean z) {
        boolean showTaps = getShowTaps();
        setShowTaps(z);
        if (getSharedPreferences().getBoolean(UPDATE_SHOW_TAPS, false) || z == showTaps) {
            return;
        }
        SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
        editorEdit.putBoolean(STORED_SHOW_TAPS_VALUE, showTaps);
        editorEdit.putBoolean(UPDATE_SHOW_TAPS, true);
        editorEdit.apply();
    }

    public ScreenRecordingPreferenceRepository(Function0 function0, Function2 function2, Function1 function1, Function2 function22, Function1 function12) {
        this.getSharedPreferences = function0;
        this.secureSettingsPutInt = function2;
        this.secureSettingsGetInt = function1;
        this.systemSettingsPutInt = function22;
        this.systemSettingsGetInt = function12;
        ScreenRecordingPreferenceRepository$$ExternalSyntheticLambda0 screenRecordingPreferenceRepository$$ExternalSyntheticLambda0 = new ScreenRecordingPreferenceRepository$$ExternalSyntheticLambda0(0);
        screenRecordingPreferenceRepository$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.sharedPreferences$delegate = LazyKt__LazyJVMKt.lazy(screenRecordingPreferenceRepository$$ExternalSyntheticLambda0);
    }
}
