package com.android.systemui.media.controls.shared.model;

import kotlin.text.StringsKt___StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class MediaDataKt {
    public static final String toSimpleInfo(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            return "EMPTY";
        }
        return StringsKt___StringsKt.first(charSequence) + "***";
    }
}
