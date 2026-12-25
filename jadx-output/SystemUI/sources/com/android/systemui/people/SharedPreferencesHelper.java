package com.android.systemui.people;

import android.content.SharedPreferences;
import com.android.systemui.people.widget.PeopleTileKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SharedPreferencesHelper {
    public static void setPeopleTileKey(SharedPreferences sharedPreferences, PeopleTileKey peopleTileKey) {
        String shortcutId = peopleTileKey.getShortcutId();
        int userId = peopleTileKey.getUserId();
        String packageName = peopleTileKey.getPackageName();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("shortcut_id", shortcutId);
        editorEdit.putInt("user_id", userId);
        editorEdit.putString("package_name", packageName);
        editorEdit.apply();
    }
}
