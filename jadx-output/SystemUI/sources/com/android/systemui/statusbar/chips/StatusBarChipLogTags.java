package com.android.systemui.statusbar.chips;

import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarChipLogTags {
    public static final StatusBarChipLogTags INSTANCE = new StatusBarChipLogTags();

    public final String pad(String str) {
        return StringsKt__StringsKt.padEnd(str, 20, ' ');
    }
}
