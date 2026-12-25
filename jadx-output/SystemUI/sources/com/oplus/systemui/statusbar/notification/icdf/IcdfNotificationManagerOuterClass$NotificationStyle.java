package com.oplus.systemui.statusbar.notification.icdf;

import com.google.protobuf.Internal;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public enum IcdfNotificationManagerOuterClass$NotificationStyle implements Internal.EnumLite {
    DEFAULT(0),
    BIG_PICTURE_STYLE(1),
    BIG_TEXT_STYLE(2),
    INBOX_STYLE(3),
    MEDIA_STYLE(4),
    MESSAGING_STYLE(5),
    DECORATED_CUSTOM_VIEW_STYLE(6),
    CUSTOM_VIEW_STYLE(7),
    UNRECOGNIZED(-1);

    private final int value;

    IcdfNotificationManagerOuterClass$NotificationStyle(int i) {
        this.value = i;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        Path$$ExternalSyntheticBUOutline0.m("Can't get the number of an unknown enum value.");
        return 0;
    }
}
