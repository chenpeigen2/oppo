package com.oplus.systemui.statusbar.notification.icdf;

import com.google.protobuf.BoolValue;
import com.google.protobuf.Int32Value;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.StringValue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IcdfNotificationManagerOuterClass$IcdfNotificationOrBuilder extends MessageLiteOrBuilder {
    BoolValue getBannerShow();

    IcdfNotificationManagerOuterClass$ContractedChild getContractedChild();

    IcdfNotificationManagerOuterClass$ExpandedChild getExpandedChild();

    IcdfNotificationManagerOuterClass$GroupState getGroupState();

    IcdfNotificationManagerOuterClass$HeaderView getHeaderView();

    BoolValue getIsCustomContent();

    BoolValue getIsVerification();

    StringValue getKey();

    Int32Value getNotificationLevel();

    BoolValue getOnGoing();

    BoolValue getPinned();

    StringValue getPkgName();

    Int32Value getUserIdentifier();
}
