package com.android.systemui.accessibility;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Size;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WindowMagnificationFrameSizePrefs {
    public final Context mContext;
    public final SharedPreferences mWindowMagnificationSizePreferences;

    public WindowMagnificationFrameSizePrefs(Context context) {
        this.mContext = context;
        this.mWindowMagnificationSizePreferences = context.getSharedPreferences("window_magnification_preferences", 0);
    }

    private String getKey() {
        return String.valueOf(this.mContext.getResources().getConfiguration().smallestScreenWidthDp);
    }

    public int getIndexForCurrentDensity() {
        String string = this.mWindowMagnificationSizePreferences.getString(getKey(), null);
        if (string == null) {
            return 2;
        }
        try {
            return WindowMagnificationFrameSpec.deserialize(string).getIndex();
        } catch (NumberFormatException unused) {
            return 2;
        }
    }

    public Size getSizeForCurrentDensity() {
        return WindowMagnificationFrameSpec.deserialize(this.mWindowMagnificationSizePreferences.getString(getKey(), null)).getSize();
    }

    public final boolean isPreferenceSavedForCurrentDensity() {
        return this.mWindowMagnificationSizePreferences.contains(getKey());
    }

    public final void saveIndexAndSizeForCurrentDensity(int i, Size size) {
        this.mWindowMagnificationSizePreferences.edit().putString(getKey(), WindowMagnificationFrameSpec.serialize(i, size)).apply();
    }
}
