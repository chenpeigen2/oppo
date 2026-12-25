package com.android.systemui.util.settings;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface GlobalSettings extends SettingsProxy {
    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Object executeOnSettingsScopeDispatcher(String str, Function0 function0, Continuation continuation) {
        return super.executeOnSettingsScopeDispatcher(str, function0, continuation);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default boolean getBool(String str) {
        return super.getBool(str);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* synthetic */ ContentResolver getContentResolver();

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default float getFloat(String str) {
        return super.getFloat(str);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default int getInt(String str) {
        return super.getInt(str);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default long getLong(String str) {
        return super.getLong(str);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* synthetic */ CoroutineScope getSettingsScope();

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* synthetic */ String getString(String str);

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* synthetic */ Uri getUriFor(String str);

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default boolean putBool(String str, boolean z) {
        return super.putBool(str, z);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default boolean putFloat(String str, float f) {
        return super.putFloat(str, f);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default boolean putInt(String str, int i) {
        return super.putInt(str, i);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default boolean putLong(String str, long j) {
        return super.putLong(str, j);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* synthetic */ boolean putString(String str, String str2);

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* synthetic */ boolean putString(String str, String str2, String str3, boolean z);

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Object registerContentObserver(Uri uri, ContentObserver contentObserver, Continuation continuation) {
        return super.registerContentObserver(uri, contentObserver, continuation);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverAsync(Uri uri, ContentObserver contentObserver) {
        return super.registerContentObserverAsync(uri, contentObserver);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default void registerContentObserverSync(Uri uri, ContentObserver contentObserver) {
        super.registerContentObserverSync(uri, contentObserver);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Object unregisterContentObserver(ContentObserver contentObserver, Continuation continuation) {
        return super.unregisterContentObserver(contentObserver, continuation);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job unregisterContentObserverAsync(ContentObserver contentObserver) {
        return super.unregisterContentObserverAsync(contentObserver);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default void unregisterContentObserverSync(ContentObserver contentObserver) {
        super.unregisterContentObserverSync(contentObserver);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default void registerContentObserverSync(Uri uri, boolean z, ContentObserver contentObserver) {
        super.registerContentObserverSync(uri, z, contentObserver);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default boolean getBool(String str, boolean z) {
        return super.getBool(str, z);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default float getFloat(String str, float f) {
        return super.getFloat(str, f);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default int getInt(String str, int i) {
        return super.getInt(str, i);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default long getLong(String str, long j) {
        return super.getLong(str, j);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Object registerContentObserver(Uri uri, boolean z, ContentObserver contentObserver, Continuation continuation) {
        return super.registerContentObserver(uri, z, contentObserver, continuation);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverAsync(Uri uri, ContentObserver contentObserver, Runnable runnable) {
        return super.registerContentObserverAsync(uri, contentObserver, runnable);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default void registerContentObserverSync(String str, ContentObserver contentObserver) {
        super.registerContentObserverSync(str, contentObserver);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Object registerContentObserver(String str, ContentObserver contentObserver, Continuation continuation) {
        return super.registerContentObserver(str, contentObserver, continuation);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverAsync(Uri uri, boolean z, ContentObserver contentObserver) {
        return super.registerContentObserverAsync(uri, z, contentObserver);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default void registerContentObserverSync(String str, boolean z, ContentObserver contentObserver) {
        super.registerContentObserverSync(str, z, contentObserver);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Object registerContentObserver(String str, boolean z, ContentObserver contentObserver, Continuation continuation) {
        return super.registerContentObserver(str, z, contentObserver, continuation);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverAsync(Uri uri, boolean z, ContentObserver contentObserver, Runnable runnable) {
        return super.registerContentObserverAsync(uri, z, contentObserver, runnable);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverAsync(String str, ContentObserver contentObserver) {
        return super.registerContentObserverAsync(str, contentObserver);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverAsync(String str, ContentObserver contentObserver, Runnable runnable) {
        return super.registerContentObserverAsync(str, contentObserver, runnable);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverAsync(String str, boolean z, ContentObserver contentObserver) {
        return super.registerContentObserverAsync(str, z, contentObserver);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverAsync(String str, boolean z, ContentObserver contentObserver, Runnable runnable) {
        return super.registerContentObserverAsync(str, z, contentObserver, runnable);
    }
}
