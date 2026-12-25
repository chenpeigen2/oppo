package com.oplus.systemui.statusbar.notification.icdf;

import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.StringValue;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IcdfNotificationManagerOuterClass$InboxStyleStateOrBuilder extends MessageLiteOrBuilder {
    StringValue getExpandedSummaryText();

    StringValue getExpandedTitle();

    int getInboxLinesCount();

    List<StringValue> getInboxLinesList();
}
