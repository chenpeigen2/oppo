package com.android.systemui.util;

import android.graphics.drawable.Drawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LockScreenNotificationIconData {
    private Drawable icon;
    private String key;
    private String packageName;
    public int size;

    public LockScreenNotificationIconData(String str, String str2, Drawable drawable, int i) {
        this.key = str;
        this.packageName = str2;
        this.icon = drawable;
        this.size = i;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int getSize() {
        return this.size;
    }

    public final void setIcon(Drawable drawable) {
        this.icon = drawable;
    }

    public final void setKey(String str) {
        this.key = str;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setSize(int i) {
        this.size = i;
    }
}
