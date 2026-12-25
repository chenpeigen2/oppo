package com.android.wm.shell.compatui;

import android.annotation.NonNull;
import android.app.TaskInfo;
import android.content.Context;
import android.content.SharedPreferences;
import android.provider.DeviceConfig;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.shared.annotations.ShellMainThread;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes4.dex */
public class CompatUIConfiguration implements DeviceConfig.OnPropertiesChangedListener {
    private static final String COMPAT_UI_SHARED_PREFERENCES = "dont_show_restart_dialog";
    private static final boolean DEFAULT_VALUE_ENABLE_LETTERBOX_REACHABILITY_EDUCATION = true;
    private static final boolean DEFAULT_VALUE_ENABLE_LETTERBOX_RESTART_DIALOG = true;
    private static final String HAS_SEEN_HORIZONTAL_REACHABILITY_EDUCATION_KEY_PREFIX = "has_seen_horizontal_reachability_education";
    private static final String HAS_SEEN_LETTERBOX_EDUCATION_SHARED_PREFERENCES = "has_seen_letterbox_education";
    private static final String HAS_SEEN_VERTICAL_REACHABILITY_EDUCATION_KEY_PREFIX = "has_seen_vertical_reachability_education";
    private static final String KEY_ENABLE_LETTERBOX_REACHABILITY_EDUCATION = "enable_letterbox_education_for_reachability";
    private static final String KEY_ENABLE_LETTERBOX_RESTART_DIALOG = "enable_letterbox_restart_confirmation_dialog";
    private static final int MAX_PERCENTAGE_VAL = 100;
    private final SharedPreferences mCompatUISharedPreferences;
    private final int mHideSizeCompatRestartButtonTolerance;
    private boolean mIsReachabilityEducationEnabled;
    private boolean mIsReachabilityEducationOverrideEnabled;
    private boolean mIsRestartButtonConfigEnabled;
    private boolean mIsRestartDialogEnabled;
    private boolean mIsRestartDialogOverrideEnabled;
    private final SharedPreferences mLetterboxEduSharedPreferences;
    private boolean mIsLetterboxRestartDialogAllowed = DeviceConfig.getBoolean("window_manager", KEY_ENABLE_LETTERBOX_RESTART_DIALOG, true);
    private boolean mIsLetterboxReachabilityEducationAllowed = DeviceConfig.getBoolean("window_manager", KEY_ENABLE_LETTERBOX_REACHABILITY_EDUCATION, true);

    public CompatUIConfiguration(Context context, @ShellMainThread ShellExecutor shellExecutor) {
        this.mIsRestartDialogEnabled = context.getResources().getBoolean(R.bool.config_letterboxIsRestartDialogEnabled);
        this.mIsRestartButtonConfigEnabled = context.getResources().getBoolean(R.bool.config_isSizeCompatRestartButtonEnabled);
        this.mIsReachabilityEducationEnabled = context.getResources().getBoolean(R.bool.config_letterboxIsReachabilityEducationEnabled);
        this.mHideSizeCompatRestartButtonTolerance = getHideSizeCompatRestartButtonTolerance(context.getResources().getInteger(R.integer.config_letterboxRestartButtonHideTolerance));
        DeviceConfig.addOnPropertiesChangedListener("app_compat", shellExecutor, this);
        this.mCompatUISharedPreferences = context.getSharedPreferences(getCompatUISharedPreferenceName(), 0);
        this.mLetterboxEduSharedPreferences = context.getSharedPreferences(getHasSeenLetterboxEducationSharedPreferencedName(), 0);
    }

    private String dontShowAgainRestartKey(int i, String str) {
        return PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(i, str, "@");
    }

    private static String dontShowLetterboxEduKey(int i) {
        return String.valueOf(i);
    }

    private int getHideSizeCompatRestartButtonTolerance(int i) {
        if (i < 0 || i > 100) {
            return 100;
        }
        return i;
    }

    private static String hasSeenHorizontalReachabilityEduKey(int i) {
        return ListPopupWindow$$ExternalSyntheticOutline0.m(i, "has_seen_horizontal_reachability_education@");
    }

    private static String hasSeenVerticalReachabilityEduKey(int i) {
        return ListPopupWindow$$ExternalSyntheticOutline0.m(i, "has_seen_vertical_reachability_education@");
    }

    private boolean isReachabilityEducationEnabled() {
        if (this.mIsReachabilityEducationOverrideEnabled) {
            return true;
        }
        return this.mIsReachabilityEducationEnabled && this.mIsLetterboxReachabilityEducationAllowed;
    }

    public String getCompatUISharedPreferenceName() {
        return COMPAT_UI_SHARED_PREFERENCES;
    }

    public int getDefaultHideRestartButtonTolerance() {
        return 100;
    }

    public boolean getHasSeenLetterboxEducation(int i) {
        return this.mLetterboxEduSharedPreferences.getBoolean(dontShowLetterboxEduKey(i), false);
    }

    public String getHasSeenLetterboxEducationSharedPreferencedName() {
        return HAS_SEEN_LETTERBOX_EDUCATION_SHARED_PREFERENCES;
    }

    public boolean hasSeenHorizontalReachabilityEducation(@NonNull TaskInfo taskInfo) {
        return this.mCompatUISharedPreferences.getBoolean(hasSeenHorizontalReachabilityEduKey(taskInfo.userId), false);
    }

    public boolean hasSeenVerticalReachabilityEducation(@NonNull TaskInfo taskInfo) {
        return this.mCompatUISharedPreferences.getBoolean(hasSeenVerticalReachabilityEduKey(taskInfo.userId), false);
    }

    public boolean isRestartButtonConfigEnabled() {
        return this.mIsRestartButtonConfigEnabled;
    }

    public boolean isRestartDialogEnabled() {
        if (this.mIsRestartDialogOverrideEnabled) {
            return true;
        }
        return this.mIsRestartDialogEnabled && this.mIsLetterboxRestartDialogAllowed;
    }

    public void onPropertiesChanged(@NonNull DeviceConfig.Properties properties) {
        if (properties.getKeyset().contains(KEY_ENABLE_LETTERBOX_RESTART_DIALOG)) {
            this.mIsLetterboxRestartDialogAllowed = DeviceConfig.getBoolean("window_manager", KEY_ENABLE_LETTERBOX_RESTART_DIALOG, true);
        }
        if (properties.getKeyset().contains(KEY_ENABLE_LETTERBOX_REACHABILITY_EDUCATION)) {
            this.mIsLetterboxReachabilityEducationAllowed = DeviceConfig.getBoolean("window_manager", KEY_ENABLE_LETTERBOX_REACHABILITY_EDUCATION, true);
        }
    }

    public void setDontShowRestartDialogAgain(TaskInfo taskInfo) {
        this.mCompatUISharedPreferences.edit().putBoolean(dontShowAgainRestartKey(taskInfo.userId, taskInfo.topActivity.getPackageName()), true).apply();
    }

    public void setIsReachabilityEducationOverrideEnabled(boolean z) {
        this.mIsReachabilityEducationOverrideEnabled = z;
    }

    public void setIsRestartDialogOverrideEnabled(boolean z) {
        this.mIsRestartDialogOverrideEnabled = z;
    }

    public void setSeenLetterboxEducation(int i) {
        this.mLetterboxEduSharedPreferences.edit().putBoolean(dontShowLetterboxEduKey(i), true).apply();
    }

    public void setUserHasSeenHorizontalReachabilityEducation(TaskInfo taskInfo) {
        this.mCompatUISharedPreferences.edit().putBoolean(hasSeenHorizontalReachabilityEduKey(taskInfo.userId), true).apply();
    }

    public void setUserHasSeenVerticalReachabilityEducation(TaskInfo taskInfo) {
        this.mCompatUISharedPreferences.edit().putBoolean(hasSeenVerticalReachabilityEduKey(taskInfo.userId), true).apply();
    }

    public boolean shouldShowReachabilityEducation(@NonNull TaskInfo taskInfo) {
        if (isReachabilityEducationEnabled()) {
            return (hasSeenHorizontalReachabilityEducation(taskInfo) && hasSeenVerticalReachabilityEducation(taskInfo)) ? false : true;
        }
        return false;
    }

    public boolean shouldShowRestartDialogAgain(TaskInfo taskInfo) {
        return !this.mCompatUISharedPreferences.getBoolean(dontShowAgainRestartKey(taskInfo.userId, taskInfo.topActivity.getPackageName()), false);
    }

    public int getHideSizeCompatRestartButtonTolerance() {
        return this.mHideSizeCompatRestartButtonTolerance;
    }
}
