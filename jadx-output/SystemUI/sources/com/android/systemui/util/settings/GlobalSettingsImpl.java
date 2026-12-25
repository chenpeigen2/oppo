package com.android.systemui.util.settings;

import android.annotation.NonNull;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.provider.Settings;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class GlobalSettingsImpl implements GlobalSettings {
    public final ContentResolver mContentResolver;
    public final CoroutineScope mSettingsScope;

    public GlobalSettingsImpl(ContentResolver contentResolver, CoroutineScope coroutineScope) {
        this.mContentResolver = contentResolver;
        this.mSettingsScope = coroutineScope;
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ Object executeOnSettingsScopeDispatcher(String str, Function0 function0, Continuation continuation) {
        return super.executeOnSettingsScopeDispatcher(str, function0, continuation);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ boolean getBool(String str) {
        return super.getBool(str);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    @NonNull
    public ContentResolver getContentResolver() {
        return this.mContentResolver;
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ float getFloat(String str) {
        return super.getFloat(str);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ int getInt(String str) {
        return super.getInt(str);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ long getLong(String str) {
        return super.getLong(str);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    @NonNull
    public CoroutineScope getSettingsScope() {
        return this.mSettingsScope;
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public final String getString(String str) {
        return Settings.Global.getString(this.mContentResolver, str);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public final Uri getUriFor(String str) {
        return Settings.Global.getUriFor(str);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ boolean putBool(String str, boolean z) {
        return super.putBool(str, z);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ boolean putFloat(String str, float f) {
        return super.putFloat(str, f);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ boolean putInt(String str, int i) {
        return super.putInt(str, i);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ boolean putLong(String str, long j) {
        return super.putLong(str, j);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public final boolean putString(String str, String str2) {
        return Settings.Global.putString(this.mContentResolver, str, str2);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ Object registerContentObserver(Uri uri, ContentObserver contentObserver, Continuation continuation) {
        return super.registerContentObserver(uri, contentObserver, continuation);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ Job registerContentObserverAsync(Uri uri, ContentObserver contentObserver) {
        return super.registerContentObserverAsync(uri, contentObserver);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ void registerContentObserverSync(Uri uri, ContentObserver contentObserver) {
        super.registerContentObserverSync(uri, contentObserver);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ Object unregisterContentObserver(ContentObserver contentObserver, Continuation continuation) {
        return super.unregisterContentObserver(contentObserver, continuation);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ Job unregisterContentObserverAsync(ContentObserver contentObserver) {
        return super.unregisterContentObserverAsync(contentObserver);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ void unregisterContentObserverSync(ContentObserver contentObserver) {
        super.unregisterContentObserverSync(contentObserver);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ void registerContentObserverSync(Uri uri, boolean z, ContentObserver contentObserver) {
        super.registerContentObserverSync(uri, z, contentObserver);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ boolean getBool(String str, boolean z) {
        return super.getBool(str, z);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ float getFloat(String str, float f) {
        return super.getFloat(str, f);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ int getInt(String str, int i) {
        return super.getInt(str, i);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ long getLong(String str, long j) {
        return super.getLong(str, j);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ Object registerContentObserver(Uri uri, boolean z, ContentObserver contentObserver, Continuation continuation) {
        return super.registerContentObserver(uri, z, contentObserver, continuation);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ Job registerContentObserverAsync(Uri uri, ContentObserver contentObserver, Runnable runnable) {
        return super.registerContentObserverAsync(uri, contentObserver, runnable);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ void registerContentObserverSync(String str, ContentObserver contentObserver) {
        super.registerContentObserverSync(str, contentObserver);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ Object registerContentObserver(String str, ContentObserver contentObserver, Continuation continuation) {
        return super.registerContentObserver(str, contentObserver, continuation);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ Job registerContentObserverAsync(Uri uri, boolean z, ContentObserver contentObserver) {
        return super.registerContentObserverAsync(uri, z, contentObserver);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ void registerContentObserverSync(String str, boolean z, ContentObserver contentObserver) {
        super.registerContentObserverSync(str, z, contentObserver);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public final boolean putString(String str, String str2, String str3, boolean z) {
        return Settings.Global.putString(this.mContentResolver, str, str2, str3, z);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ Object registerContentObserver(String str, boolean z, ContentObserver contentObserver, Continuation continuation) {
        return super.registerContentObserver(str, z, contentObserver, continuation);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ Job registerContentObserverAsync(Uri uri, boolean z, ContentObserver contentObserver, Runnable runnable) {
        return super.registerContentObserverAsync(uri, z, contentObserver, runnable);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ Job registerContentObserverAsync(String str, ContentObserver contentObserver) {
        return super.registerContentObserverAsync(str, contentObserver);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ Job registerContentObserverAsync(String str, ContentObserver contentObserver, Runnable runnable) {
        return super.registerContentObserverAsync(str, contentObserver, runnable);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ Job registerContentObserverAsync(String str, boolean z, ContentObserver contentObserver) {
        return super.registerContentObserverAsync(str, z, contentObserver);
    }

    @Override // com.android.systemui.util.settings.GlobalSettings, com.android.systemui.util.settings.SettingsProxy
    public /* bridge */ /* synthetic */ Job registerContentObserverAsync(String str, boolean z, ContentObserver contentObserver, Runnable runnable) {
        return super.registerContentObserverAsync(str, z, contentObserver, runnable);
    }
}
