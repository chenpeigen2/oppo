package androidx.compose.ui.text.font;

import androidx.compose.ui.text.internal.InlineClassHelperKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class DeviceFontFamilyName {
    /* renamed from: constructor-impl, reason: not valid java name */
    public static String m4258constructorimpl(String str) {
        if (!(str.length() > 0)) {
            InlineClassHelperKt.throwIllegalArgumentException("name may not be empty");
        }
        return str;
    }
}
