package com.android.systemui.util.settings;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import com.android.systemui.util.settings.SettingsProxy;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface SystemSettings extends UserSettingsProxy {
    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Object executeOnSettingsScopeDispatcher(String str, Function0 function0, Continuation continuation) {
        return super.executeOnSettingsScopeDispatcher(str, function0, continuation);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default boolean getBool(String str) {
        return super.getBool(str);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default boolean getBoolForUser(String str, int i) {
        return super.getBoolForUser(str, i);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* synthetic */ ContentResolver getContentResolver();

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* synthetic */ SettingsProxy.CurrentUserIdProvider getCurrentUserProvider();

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default float getFloat(String str) {
        return super.getFloat(str);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default float getFloatForUser(String str, float f, int i) {
        return super.getFloatForUser(str, f, i);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default int getInt(String str) {
        return super.getInt(str);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default int getIntForUser(String str, int i) {
        return super.getIntForUser(str, i);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default long getLong(String str) {
        return super.getLong(str);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default long getLongForUser(String str, int i) {
        return super.getLongForUser(str, i);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* synthetic */ CoroutineScope getSettingsScope();

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default String getString(String str) {
        return super.getString(str);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* synthetic */ String getStringForUser(String str, int i);

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default String getStringForUser(String str, String str2, int i) {
        return super.getStringForUser(str, str2, i);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* synthetic */ Uri getUriFor(String str);

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default int getUserId() {
        return super.getUserId();
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default boolean putBool(String str, boolean z) {
        return super.putBool(str, z);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default boolean putBoolForUser(String str, boolean z, int i) {
        return super.putBoolForUser(str, z, i);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default boolean putFloat(String str, float f) {
        return super.putFloat(str, f);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default boolean putFloatForUser(String str, float f, int i) {
        return super.putFloatForUser(str, f, i);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default boolean putInt(String str, int i) {
        return super.putInt(str, i);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default boolean putIntForUser(String str, int i, int i2) {
        return super.putIntForUser(str, i, i2);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default boolean putLong(String str, long j) {
        return super.putLong(str, j);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default boolean putLongForUser(String str, long j, int i) {
        return super.putLongForUser(str, j, i);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default boolean putString(String str, String str2) {
        return super.putString(str, str2);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* synthetic */ boolean putString(String str, String str2, String str3, boolean z);

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* synthetic */ boolean putString(String str, String str2, boolean z);

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* synthetic */ boolean putStringForUser(String str, String str2, int i);

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* synthetic */ boolean putStringForUser(String str, String str2, String str3, boolean z, int i, boolean z2);

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Object registerContentObserver(Uri uri, ContentObserver contentObserver, Continuation continuation) {
        return super.registerContentObserver(uri, contentObserver, continuation);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverAsync(Uri uri, ContentObserver contentObserver) {
        return super.registerContentObserverAsync(uri, contentObserver);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default Object registerContentObserverForUser(Uri uri, ContentObserver contentObserver, int i, Continuation continuation) {
        return super.registerContentObserverForUser(uri, contentObserver, i, continuation);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverForUserAsync(Uri uri, ContentObserver contentObserver, int i) {
        return super.registerContentObserverForUserAsync(uri, contentObserver, i);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default void registerContentObserverForUserSync(Uri uri, ContentObserver contentObserver, int i) {
        super.registerContentObserverForUserSync(uri, contentObserver, i);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default void registerContentObserverSync(Uri uri, ContentObserver contentObserver) {
        super.registerContentObserverSync(uri, contentObserver);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default void setUserId(int i) {
        super.setUserId(i);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Object unregisterContentObserver(ContentObserver contentObserver, Continuation continuation) {
        return super.unregisterContentObserver(contentObserver, continuation);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job unregisterContentObserverAsync(ContentObserver contentObserver) {
        return super.unregisterContentObserverAsync(contentObserver);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default void unregisterContentObserverSync(ContentObserver contentObserver) {
        super.unregisterContentObserverSync(contentObserver);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default void registerContentObserverForUserSync(Uri uri, boolean z, ContentObserver contentObserver, int i) {
        super.registerContentObserverForUserSync(uri, z, contentObserver, i);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default void registerContentObserverSync(Uri uri, boolean z, ContentObserver contentObserver) {
        super.registerContentObserverSync(uri, z, contentObserver);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default boolean getBool(String str, boolean z) {
        return super.getBool(str, z);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default boolean getBoolForUser(String str, boolean z, int i) {
        return super.getBoolForUser(str, z, i);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default float getFloat(String str, float f) {
        return super.getFloat(str, f);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default float getFloatForUser(String str, int i) {
        return super.getFloatForUser(str, i);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default int getInt(String str, int i) {
        return super.getInt(str, i);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default int getIntForUser(String str, int i, int i2) {
        return super.getIntForUser(str, i, i2);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default long getLong(String str, long j) {
        return super.getLong(str, j);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default long getLongForUser(String str, long j, int i) {
        return super.getLongForUser(str, j, i);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Object registerContentObserver(Uri uri, boolean z, ContentObserver contentObserver, Continuation continuation) {
        return super.registerContentObserver(uri, z, contentObserver, continuation);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverAsync(Uri uri, ContentObserver contentObserver, Runnable runnable) {
        return super.registerContentObserverAsync(uri, contentObserver, runnable);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default Object registerContentObserverForUser(Uri uri, boolean z, ContentObserver contentObserver, int i, Continuation continuation) {
        return super.registerContentObserverForUser(uri, z, contentObserver, i, continuation);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverForUserAsync(Uri uri, ContentObserver contentObserver, int i, Runnable runnable) {
        return super.registerContentObserverForUserAsync(uri, contentObserver, i, runnable);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default void registerContentObserverForUserSync(String str, ContentObserver contentObserver, int i) {
        super.registerContentObserverForUserSync(str, contentObserver, i);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default void registerContentObserverSync(String str, ContentObserver contentObserver) {
        super.registerContentObserverSync(str, contentObserver);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Object registerContentObserver(String str, ContentObserver contentObserver, Continuation continuation) {
        return super.registerContentObserver(str, contentObserver, continuation);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverAsync(Uri uri, boolean z, ContentObserver contentObserver) {
        return super.registerContentObserverAsync(uri, z, contentObserver);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default Object registerContentObserverForUser(String str, ContentObserver contentObserver, int i, Continuation continuation) {
        return super.registerContentObserverForUser(str, contentObserver, i, continuation);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverForUserAsync(Uri uri, boolean z, ContentObserver contentObserver, int i) {
        return super.registerContentObserverForUserAsync(uri, z, contentObserver, i);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default void registerContentObserverForUserSync(String str, boolean z, ContentObserver contentObserver, int i) {
        super.registerContentObserverForUserSync(str, z, contentObserver, i);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default void registerContentObserverSync(String str, boolean z, ContentObserver contentObserver) {
        super.registerContentObserverSync(str, z, contentObserver);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Object registerContentObserver(String str, boolean z, ContentObserver contentObserver, Continuation continuation) {
        return super.registerContentObserver(str, z, contentObserver, continuation);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverAsync(Uri uri, boolean z, ContentObserver contentObserver, Runnable runnable) {
        return super.registerContentObserverAsync(uri, z, contentObserver, runnable);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default Object registerContentObserverForUser(String str, boolean z, ContentObserver contentObserver, int i, Continuation continuation) {
        return super.registerContentObserverForUser(str, z, contentObserver, i, continuation);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverForUserAsync(String str, ContentObserver contentObserver, int i) {
        return super.registerContentObserverForUserAsync(str, contentObserver, i);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverAsync(String str, ContentObserver contentObserver) {
        return super.registerContentObserverAsync(str, contentObserver);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    /* bridge */ /* synthetic */ default void registerContentObserverForUserAsync(String str, boolean z, ContentObserver contentObserver, int i) {
        super.registerContentObserverForUserAsync(str, z, contentObserver, i);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverAsync(String str, ContentObserver contentObserver, Runnable runnable) {
        return super.registerContentObserverAsync(str, contentObserver, runnable);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverAsync(String str, boolean z, ContentObserver contentObserver) {
        return super.registerContentObserverAsync(str, z, contentObserver);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy, com.android.systemui.util.settings.SettingsProxy
    /* bridge */ /* synthetic */ default Job registerContentObserverAsync(String str, boolean z, ContentObserver contentObserver, Runnable runnable) {
        return super.registerContentObserverAsync(str, z, contentObserver, runnable);
    }
}
