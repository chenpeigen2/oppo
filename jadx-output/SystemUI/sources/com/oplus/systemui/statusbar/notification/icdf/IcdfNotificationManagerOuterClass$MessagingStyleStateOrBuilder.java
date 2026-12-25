package com.oplus.systemui.statusbar.notification.icdf;

import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.StringValue;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IcdfNotificationManagerOuterClass$MessagingStyleStateOrBuilder extends MessageLiteOrBuilder {
    StringValue getConversationTitle();

    int getHistoricMessagesCount();

    List<IcdfNotificationManagerOuterClass$IcdfMessage> getHistoricMessagesList();

    int getMessagesCount();

    List<IcdfNotificationManagerOuterClass$IcdfMessage> getMessagesList();

    IcdfNotificationManagerOuterClass$IcdfPerson getPerson();
}
