package com.android.systemui.accessibility.floatingmenu;

import android.text.TextUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Position {
    public static final TextUtils.SimpleStringSplitter sStringCommaSplitter = new TextUtils.SimpleStringSplitter(',');
    public float mPercentageX;
    public float mPercentageY;

    public Position(float f, float f2) {
        this.mPercentageX = f;
        this.mPercentageY = f2;
    }

    public float getPercentageX() {
        return this.mPercentageX;
    }

    public float getPercentageY() {
        return this.mPercentageY;
    }

    public final String toString() {
        return this.mPercentageX + ", " + this.mPercentageY;
    }
}
