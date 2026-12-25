package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model;

import android.content.ComponentName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ItemInfoKey {
    private final ComponentName componentName;
    public final int mHashCode;
    private String shortcutId;
    public final int user;

    public ItemInfoKey(ComponentName componentName, Integer num, String str) {
        this.shortcutId = "";
        if (componentName == null || num == null) {
            throw null;
        }
        this.componentName = componentName;
        this.user = num.intValue();
        if (str == null) {
            this.mHashCode = Arrays.hashCode(new Object[]{componentName, num});
        } else {
            this.shortcutId = str;
            this.mHashCode = Arrays.hashCode(new Object[]{componentName, num, str});
        }
    }

    public boolean equals(Object obj) {
        ItemInfoKey itemInfoKey = obj instanceof ItemInfoKey ? (ItemInfoKey) obj : null;
        return itemInfoKey != null && Intrinsics.areEqual(itemInfoKey.componentName, this.componentName) && itemInfoKey.user == this.user && Intrinsics.areEqual(itemInfoKey.shortcutId, this.shortcutId);
    }

    public final ComponentName getComponentName() {
        return this.componentName;
    }

    public final String getShortcutId() {
        return this.shortcutId;
    }

    public final int getUser() {
        return this.user;
    }

    public final int hashCode() {
        return this.mHashCode;
    }

    public final void setShortcutId(String str) {
        this.shortcutId = str;
    }

    public String toString() {
        return this.componentName.flattenToString() + "#" + this.user + "#" + this.shortcutId;
    }
}
