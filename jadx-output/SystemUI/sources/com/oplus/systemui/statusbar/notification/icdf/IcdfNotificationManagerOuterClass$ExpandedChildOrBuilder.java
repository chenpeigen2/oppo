package com.oplus.systemui.statusbar.notification.icdf;

import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.StringValue;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IcdfNotificationManagerOuterClass$ExpandedChildOrBuilder extends MessageLiteOrBuilder {
    int getActionsCount();

    List<IcdfNotificationManagerOuterClass$IcdfAction> getActionsList();

    IcdfNotificationManagerOuterClass$BigPictureStyleState getBigPictureStyleState();

    IcdfNotificationManagerOuterClass$BigTextStyleState getBigTextStyleState();

    IcdfNotificationManagerOuterClass$InboxStyleState getInboxStyleState();

    IcdfNotificationManagerOuterClass$MessagingStyleState getMessagingStyleState();

    IcdfNotificationManagerOuterClass$NotificationStyle getNotificationStyle();

    int getNotificationStyleValue();

    int getReplyContentCount();

    List<StringValue> getReplyContentList();
}
