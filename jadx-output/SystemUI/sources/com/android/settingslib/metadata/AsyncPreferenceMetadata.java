package com.android.settingslib.metadata;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.android.settingslib.metadata.preferencesapi.preconditions.PreconditionStability;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AsyncPreferenceMetadata implements PreferenceMetadata {
    public static final AsyncPreferenceMetadata INSTANCE = new AsyncPreferenceMetadata();

    @Override // com.android.settingslib.metadata.PreferenceMetadata
    public /* bridge */ /* synthetic */ boolean allowBackup(Context context) {
        return super.allowBackup(context);
    }

    @Override // com.android.settingslib.metadata.PreferenceMetadata
    public /* bridge */ /* synthetic */ String[] dependencies(Context context) {
        return super.dependencies(context);
    }

    @Override // com.android.settingslib.metadata.PreferenceMetadata
    public /* bridge */ /* synthetic */ Bundle extras(Context context) {
        return super.extras(context);
    }

    @Override // com.android.settingslib.metadata.PreferenceMetadata
    public /* bridge */ /* synthetic */ String getBindingKey() {
        return super.getBindingKey();
    }

    @Override // com.android.settingslib.metadata.PreferenceMetadata
    public /* bridge */ /* synthetic */ String getEnabledDescription() {
        return super.getEnabledDescription();
    }

    @Override // com.android.settingslib.metadata.PreferenceMetadata
    public /* bridge */ /* synthetic */ PreconditionStability getEnabledStability() {
        return super.getEnabledStability();
    }

    @Override // com.android.settingslib.metadata.PreferenceMetadata
    public /* bridge */ /* synthetic */ int getIcon() {
        return super.getIcon();
    }

    @Override // com.android.settingslib.metadata.PreferenceMetadata
    public /* bridge */ /* synthetic */ boolean getIndexable() {
        return super.getIndexable();
    }

    @Override // com.android.settingslib.metadata.PreferenceMetadata
    public String getKey() {
        return "";
    }

    @Override // com.android.settingslib.metadata.PreferenceMetadata
    public /* bridge */ /* synthetic */ int getKeywords() {
        return super.getKeywords();
    }

    @Override // com.android.settingslib.metadata.PreferenceMetadata
    public int getPurpose() {
        return 0;
    }

    @Override // com.android.settingslib.metadata.PreferenceMetadata
    public /* bridge */ /* synthetic */ int getSensitivityLevel() {
        return super.getSensitivityLevel();
    }

    @Override // com.android.settingslib.metadata.PreferenceMetadata
    public /* bridge */ /* synthetic */ int getSummary() {
        return super.getSummary();
    }

    @Override // com.android.settingslib.metadata.PreferenceMetadata
    public /* bridge */ /* synthetic */ int getTitle() {
        return super.getTitle();
    }

    @Override // com.android.settingslib.metadata.PreferenceMetadata
    public /* bridge */ /* synthetic */ Intent intent(Context context) {
        return super.intent(context);
    }

    @Override // com.android.settingslib.metadata.PreferenceMetadata
    public /* bridge */ /* synthetic */ boolean isEnabled(Context context) {
        return super.isEnabled(context);
    }

    @Override // com.android.settingslib.metadata.PreferenceMetadata
    public /* bridge */ /* synthetic */ boolean isPersistent(Context context) {
        return super.isPersistent(context);
    }

    @Override // com.android.settingslib.metadata.PreferenceMetadata
    public /* bridge */ /* synthetic */ String[] tags(Context context) {
        return super.tags(context);
    }
}
