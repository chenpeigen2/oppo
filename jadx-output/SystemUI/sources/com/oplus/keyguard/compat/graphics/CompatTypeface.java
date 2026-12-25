package com.oplus.keyguard.compat.graphics;

import android.graphics.Typeface;
import com.oplus.keyguard.compat.AndroidCompat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CompatTypeface {
    public static final String DEFAULT_FAMILY;
    public static final CompatTypeface INSTANCE = new CompatTypeface();

    static {
        AndroidCompat.INSTANCE.getClass();
        Typeface typeface = Typeface.DEFAULT;
        DEFAULT_FAMILY = typeface != null ? typeface.getSystemFontFamilyName() : null;
    }
}
