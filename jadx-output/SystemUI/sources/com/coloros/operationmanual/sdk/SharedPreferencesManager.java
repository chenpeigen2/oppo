package com.coloros.operationmanual.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashSet;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SharedPreferencesManager {
    public static final Companion Companion = new Companion();
    private static final String PREFERENCES_FILE_NAME = "sentTagList";
    private final SharedPreferences sharedPreferences;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SharedPreferencesManager(Context context) {
        this.sharedPreferences = context.getSharedPreferences(PREFERENCES_FILE_NAME, 0);
    }

    public final Set<String> getStringSet(String str) {
        Set<String> stringSet = this.sharedPreferences.getStringSet(str, new HashSet());
        return stringSet == null ? SetsKt__SetsKt.emptySet() : stringSet;
    }

    public final void storeStringSet(String str, Set<String> set) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putStringSet(str, set);
        editorEdit.apply();
    }
}
