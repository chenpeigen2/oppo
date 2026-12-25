package com.android.systemui.screenshot.message;

import android.content.Context;
import android.content.SharedPreferences;
import com.android.systemui.screenshot.message.ProfileMessageController;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ProfileFirstRunSettingsImpl implements ProfileFirstRunSettings {
    public static final Companion Companion = new Companion();
    public static final String PRIVATE_PREFERENCE_KEY = "private_profile_first_run";
    public static final String SHARED_PREFERENCES_NAME = "com.android.systemui.screenshot";
    public static final String WORK_PREFERENCE_KEY = "work_profile_first_run";
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ProfileFirstRunSettingsImpl(Context context) {
        this.context = context;
    }

    @Override // com.android.systemui.screenshot.message.ProfileFirstRunSettings
    public boolean messageAlreadyDismissed(ProfileMessageController.FirstRunProfile firstRunProfile) {
        String str;
        int iOrdinal = firstRunProfile.ordinal();
        if (iOrdinal == 0) {
            str = "work_profile_first_run";
        } else {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return false;
            }
            str = PRIVATE_PREFERENCE_KEY;
        }
        return this.context.getSharedPreferences("com.android.systemui.screenshot", 0).getBoolean(str, false);
    }

    @Override // com.android.systemui.screenshot.message.ProfileFirstRunSettings
    public void onMessageDismissed(ProfileMessageController.FirstRunProfile firstRunProfile) {
        String str;
        int iOrdinal = firstRunProfile.ordinal();
        if (iOrdinal == 0) {
            str = "work_profile_first_run";
        } else {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            str = PRIVATE_PREFERENCE_KEY;
        }
        SharedPreferences.Editor editorEdit = this.context.getSharedPreferences("com.android.systemui.screenshot", 0).edit();
        editorEdit.putBoolean(str, true);
        editorEdit.apply();
    }
}
