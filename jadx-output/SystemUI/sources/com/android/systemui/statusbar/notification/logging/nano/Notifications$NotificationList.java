package com.android.systemui.statusbar.notification.logging.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.MessageNano;
import com.google.protobuf.nano.WireFormatNano;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class Notifications$NotificationList extends MessageNano {
    public Notifications$Notification[] notifications;

    public Notifications$NotificationList() {
        clear();
    }

    public Notifications$NotificationList clear() {
        this.notifications = Notifications$Notification.emptyArray();
        this.cachedSize = -1;
        return this;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        Notifications$Notification[] notifications$NotificationArr = this.notifications;
        if (notifications$NotificationArr != null && notifications$NotificationArr.length > 0) {
            int i = 0;
            while (true) {
                Notifications$Notification[] notifications$NotificationArr2 = this.notifications;
                if (i >= notifications$NotificationArr2.length) {
                    break;
                }
                Notifications$Notification notifications$Notification = notifications$NotificationArr2[i];
                if (notifications$Notification != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, notifications$Notification) + iComputeSerializedSize;
                }
                i++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public Notifications$NotificationList mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                Notifications$Notification[] notifications$NotificationArr = this.notifications;
                int length = notifications$NotificationArr == null ? 0 : notifications$NotificationArr.length;
                int i = repeatedFieldArrayLength + length;
                Notifications$Notification[] notifications$NotificationArr2 = new Notifications$Notification[i];
                if (length != 0) {
                    System.arraycopy(notifications$NotificationArr, 0, notifications$NotificationArr2, 0, length);
                }
                while (length < i - 1) {
                    Notifications$Notification notifications$Notification = new Notifications$Notification();
                    notifications$NotificationArr2[length] = notifications$Notification;
                    codedInputByteBufferNano.readMessage(notifications$Notification);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                Notifications$Notification notifications$Notification2 = new Notifications$Notification();
                notifications$NotificationArr2[length] = notifications$Notification2;
                codedInputByteBufferNano.readMessage(notifications$Notification2);
                this.notifications = notifications$NotificationArr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                break;
            }
        }
        return this;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        Notifications$Notification[] notifications$NotificationArr = this.notifications;
        if (notifications$NotificationArr != null && notifications$NotificationArr.length > 0) {
            int i = 0;
            while (true) {
                Notifications$Notification[] notifications$NotificationArr2 = this.notifications;
                if (i >= notifications$NotificationArr2.length) {
                    break;
                }
                Notifications$Notification notifications$Notification = notifications$NotificationArr2[i];
                if (notifications$Notification != null) {
                    codedOutputByteBufferNano.writeMessage(1, notifications$Notification);
                }
                i++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
