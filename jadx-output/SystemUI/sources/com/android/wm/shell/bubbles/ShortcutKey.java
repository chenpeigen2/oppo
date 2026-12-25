package com.android.wm.shell.bubbles;

import androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ShortcutKey {
    private final String pkg;
    private final int userId;

    public ShortcutKey(int i, String str) {
        this.userId = i;
        this.pkg = str;
    }

    public static /* synthetic */ ShortcutKey copy$default(ShortcutKey shortcutKey, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = shortcutKey.userId;
        }
        if ((i2 & 2) != 0) {
            str = shortcutKey.pkg;
        }
        return shortcutKey.copy(i, str);
    }

    public final int component1() {
        return this.userId;
    }

    public final String component2() {
        return this.pkg;
    }

    public final ShortcutKey copy(int i, String str) {
        return new ShortcutKey(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortcutKey)) {
            return false;
        }
        ShortcutKey shortcutKey = (ShortcutKey) obj;
        return this.userId == shortcutKey.userId && Intrinsics.areEqual(this.pkg, shortcutKey.pkg);
    }

    public final String getPkg() {
        return this.pkg;
    }

    public final int getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return this.pkg.hashCode() + (Integer.hashCode(this.userId) * 31);
    }

    public String toString() {
        return MediaControllerImplLegacy$$ExternalSyntheticOutline0.m(this.userId, "ShortcutKey(userId=", ", pkg=", this.pkg, ")");
    }
}
