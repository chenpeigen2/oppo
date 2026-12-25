package com.android.systemui.decor;

import android.graphics.Color;
import android.graphics.Path;
import android.util.PathParser;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ScreenDecorCommandKt {
    public static final Integer toColorIntOrNull(String str) {
        try {
            return Integer.valueOf(Color.parseColor(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public static final Path toPathOrNull(String str) {
        try {
            return PathParser.createPathFromPathData(str);
        } catch (Exception unused) {
            return null;
        }
    }
}
