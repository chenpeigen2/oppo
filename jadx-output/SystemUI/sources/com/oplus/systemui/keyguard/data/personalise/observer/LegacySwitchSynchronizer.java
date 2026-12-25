package com.oplus.systemui.keyguard.data.personalise.observer;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.android.systemui.settings.UserFileManagerImpl;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LegacySwitchSynchronizer {
    public static final Companion Companion = new Companion();
    private static final String INSPIRATION_THEME_PROVIDER_AUTHORITY = "com.oplus.wallpapers.InspirationThemeProvider";
    private static final String SYNCHRONIZE_METHOD_NAME = "lock_clock_backup_settings";
    private static final String TAG = "LegacySwitchSynchronizer";
    private final Context context;
    private final Lazy personalityDataListenerData$delegate;
    private final Lazy personalityDataListenerDataSecondaryDisplay$delegate;
    private final UserFileManagerImpl userFileManager;
    private String lunarEnable = "";
    public int landClockEnable = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static PersonalityDataSettingsSecondaryDislayObserver $r8$lambda$ADxiPSpcCaXwGt0hRTAC7o8DDbM(LegacySwitchSynchronizer legacySwitchSynchronizer) {
        PersonalityDataSettingsSecondaryDislayObserver personalityDataSettingsSecondaryDislayObserver = new PersonalityDataSettingsSecondaryDislayObserver(legacySwitchSynchronizer.context, legacySwitchSynchronizer.userFileManager);
        personalityDataSettingsSecondaryDislayObserver.readContentValue$3();
        return personalityDataSettingsSecondaryDislayObserver;
    }

    public static PersonalityDataSettingsObserver $r8$lambda$uxZIioyKrjJtQrh0cillG2BoNeI(LegacySwitchSynchronizer legacySwitchSynchronizer) {
        PersonalityDataSettingsObserver personalityDataSettingsObserver = new PersonalityDataSettingsObserver(legacySwitchSynchronizer.context, legacySwitchSynchronizer.userFileManager);
        personalityDataSettingsObserver.readContentValue$3();
        return personalityDataSettingsObserver;
    }

    public LegacySwitchSynchronizer(Context context, UserFileManagerImpl userFileManagerImpl) {
        this.context = context;
        this.userFileManager = userFileManagerImpl;
        LegacySwitchSynchronizer$$ExternalSyntheticLambda0 legacySwitchSynchronizer$$ExternalSyntheticLambda0 = new LegacySwitchSynchronizer$$ExternalSyntheticLambda0(0);
        legacySwitchSynchronizer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.personalityDataListenerData$delegate = LazyKt__LazyJVMKt.lazy(legacySwitchSynchronizer$$ExternalSyntheticLambda0);
        LegacySwitchSynchronizer$$ExternalSyntheticLambda0 legacySwitchSynchronizer$$ExternalSyntheticLambda02 = new LegacySwitchSynchronizer$$ExternalSyntheticLambda0(1);
        legacySwitchSynchronizer$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.personalityDataListenerDataSecondaryDisplay$delegate = LazyKt__LazyJVMKt.lazy(legacySwitchSynchronizer$$ExternalSyntheticLambda02);
    }

    private final PersonalityDataSettingsObserver getPersonalityDataListenerData() {
        return (PersonalityDataSettingsObserver) this.personalityDataListenerData$delegate.getValue();
    }

    private final PersonalityDataSettingsSecondaryDislayObserver getPersonalityDataListenerDataSecondaryDisplay() {
        return (PersonalityDataSettingsSecondaryDislayObserver) this.personalityDataListenerDataSecondaryDisplay$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String createNewData(java.lang.String r29) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.data.personalise.observer.LegacySwitchSynchronizer.createNewData(java.lang.String):java.lang.String");
    }

    public final Context getContext() {
        return this.context;
    }

    public final void lunchSynchronizing(String str, int i) {
        Object objM10817constructorimpl;
        KgdLogUtil.i(TAG, "lunchSynchronizing start");
        this.lunarEnable = str;
        this.landClockEnable = i;
        if (str.length() <= 0 && i == -1) {
            return;
        }
        Bundle bundle = new Bundle();
        String strCreateNewData = createNewData(getPersonalityDataListenerData().getData());
        KeyguardVFXController$$ExternalSyntheticOutline0.m("notifyLunarAndDirectionDataChanged: newData ", strCreateNewData, TAG);
        bundle.putString("key_lock_clock_backup_settings", strCreateNewData);
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isFoldDevice()) {
            String strCreateNewData2 = createNewData(getPersonalityDataListenerDataSecondaryDisplay().getData());
            KeyguardVFXController$$ExternalSyntheticOutline0.m("notifyLunarAndDirectionDataChanged: newDataSecondaryDisplay ", strCreateNewData2, TAG);
            bundle.putString("key_lock_clock_backup_settings_secondary_display", strCreateNewData2);
        }
        try {
            KgdLogUtil.i(TAG, "notifyLunarAndDirectionDataChanged: " + this.context.getContentResolver().call(Uri.parse("content://com.oplus.wallpapers.InspirationThemeProvider"), SYNCHRONIZE_METHOD_NAME, (String) null, bundle));
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            KgdLogUtil.i(TAG, "notifyLunarAndDirectionDataChanged: " + thM10818exceptionOrNullimpl);
        }
        KgdLogUtil.i(TAG, "notifyLunarAndDirectionDataChanged: end");
    }
}
