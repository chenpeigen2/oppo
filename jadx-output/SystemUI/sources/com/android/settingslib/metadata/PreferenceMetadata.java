package com.android.settingslib.metadata;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.android.settingslib.metadata.preferencesapi.preconditions.PreconditionStability;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface PreferenceMetadata {
    default boolean allowBackup(Context context) {
        return ((AsyncPreferenceMetadata) this).isPersistent(context);
    }

    default String[] dependencies(Context context) {
        return new String[0];
    }

    default Bundle extras(Context context) {
        return null;
    }

    default String getBindingKey() {
        return ((AsyncPreferenceMetadata) this).getKey();
    }

    default String getEnabledDescription() {
        return null;
    }

    default PreconditionStability getEnabledStability() {
        return PreconditionStability.STABLE_UNTIL_APK_UPDATE;
    }

    default int getIcon() {
        return 0;
    }

    default boolean getIndexable() {
        return true;
    }

    String getKey();

    default int getKeywords() {
        return 0;
    }

    int getPurpose();

    default int getSensitivityLevel() {
        return 0;
    }

    default int getSummary() {
        return 0;
    }

    default int getTitle() {
        return 0;
    }

    default Intent intent(Context context) {
        return null;
    }

    default boolean isEnabled(Context context) {
        return true;
    }

    default boolean isPersistent(Context context) {
        return false;
    }

    default String[] tags(Context context) {
        return new String[0];
    }
}
