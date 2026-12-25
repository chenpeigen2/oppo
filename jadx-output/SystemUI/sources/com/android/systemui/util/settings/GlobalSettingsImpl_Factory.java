package com.android.systemui.util.settings;

import android.content.ContentResolver;
import dagger.internal.Factory;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class GlobalSettingsImpl_Factory implements Factory {
    public static GlobalSettingsImpl newInstance(ContentResolver contentResolver, CoroutineScope coroutineScope) {
        return new GlobalSettingsImpl(contentResolver, coroutineScope);
    }
}
