package com.android.systemui.dump.nano;

import com.android.systemui.motioncues.nano.MotionCueState;
import com.android.systemui.qs.nano.QsTileState;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.MessageNano;
import com.google.protobuf.nano.WireFormatNano;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SystemUIProtoDump extends MessageNano {
    public MotionCueState motionCueState;
    public QsTileState[] tiles;

    public SystemUIProtoDump() {
        clear();
    }

    public SystemUIProtoDump clear() {
        this.tiles = QsTileState.emptyArray();
        this.motionCueState = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        QsTileState[] qsTileStateArr = this.tiles;
        if (qsTileStateArr != null && qsTileStateArr.length > 0) {
            int i = 0;
            while (true) {
                QsTileState[] qsTileStateArr2 = this.tiles;
                if (i >= qsTileStateArr2.length) {
                    break;
                }
                QsTileState qsTileState = qsTileStateArr2[i];
                if (qsTileState != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, qsTileState) + iComputeSerializedSize;
                }
                i++;
            }
        }
        MotionCueState motionCueState = this.motionCueState;
        return motionCueState != null ? CodedOutputByteBufferNano.computeMessageSize(2, motionCueState) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public SystemUIProtoDump mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                QsTileState[] qsTileStateArr = this.tiles;
                int length = qsTileStateArr == null ? 0 : qsTileStateArr.length;
                int i = repeatedFieldArrayLength + length;
                QsTileState[] qsTileStateArr2 = new QsTileState[i];
                if (length != 0) {
                    System.arraycopy(qsTileStateArr, 0, qsTileStateArr2, 0, length);
                }
                while (length < i - 1) {
                    QsTileState qsTileState = new QsTileState();
                    qsTileStateArr2[length] = qsTileState;
                    codedInputByteBufferNano.readMessage(qsTileState);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                QsTileState qsTileState2 = new QsTileState();
                qsTileStateArr2[length] = qsTileState2;
                codedInputByteBufferNano.readMessage(qsTileState2);
                this.tiles = qsTileStateArr2;
            } else if (tag == 18) {
                if (this.motionCueState == null) {
                    this.motionCueState = new MotionCueState();
                }
                codedInputByteBufferNano.readMessage(this.motionCueState);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                break;
            }
        }
        return this;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        QsTileState[] qsTileStateArr = this.tiles;
        if (qsTileStateArr != null && qsTileStateArr.length > 0) {
            int i = 0;
            while (true) {
                QsTileState[] qsTileStateArr2 = this.tiles;
                if (i >= qsTileStateArr2.length) {
                    break;
                }
                QsTileState qsTileState = qsTileStateArr2[i];
                if (qsTileState != null) {
                    codedOutputByteBufferNano.writeMessage(1, qsTileState);
                }
                i++;
            }
        }
        MotionCueState motionCueState = this.motionCueState;
        if (motionCueState != null) {
            codedOutputByteBufferNano.writeMessage(2, motionCueState);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
