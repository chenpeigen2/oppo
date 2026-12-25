package com.oplus.systemui.aod.bitmoji.download.item;

import android.content.Context;
import android.content.SharedPreferences;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class Avatar {
    public static final Companion Companion = new Companion();
    public static final String KEY_AVATAR = "avatar";
    public boolean mNeedsUpdate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public final void setNeedsUpdate(boolean z) {
        this.mNeedsUpdate = z;
    }

    public String toString() {
        return KeyguardLogger$$ExternalSyntheticOutline0.m("needsUpdate: ", this.mNeedsUpdate);
    }

    public final void writeToFile(Context context) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        if (context == null || (sharedPreferences = context.getSharedPreferences("bitmoji_info_prefs", 0)) == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutBoolean = editorEdit.putBoolean(KEY_AVATAR, this.mNeedsUpdate)) == null) {
            return;
        }
        editorPutBoolean.commit();
    }
}
