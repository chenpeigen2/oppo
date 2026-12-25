package com.oplus.systemui.statusbar.notification.icdf;

import com.google.protobuf.BoolValue;
import com.google.protobuf.BytesValue;
import com.google.protobuf.Int64Value;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.StringValue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IcdfNotificationManagerOuterClass$HeaderViewOrBuilder extends MessageLiteOrBuilder {
    StringValue getHeaderText();

    StringValue getHeaderTextSecondary();

    StringValue getLabel();

    BoolValue getShowWhen();

    BytesValue getSmallIcon();

    Int64Value getWhen();
}
