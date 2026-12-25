package com.android.systemui.motioncues.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.MessageNano;
import com.google.protobuf.nano.WireFormatNano;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MotionCueState extends MessageNano {
    public int bubbleShapeResId;
    public String clientPackageName;
    public int horizontalSpacingDp;
    public boolean isStarted;
    public int marginSizeDp;
    public MotionBubble[] motionBubbles;
    public String paintColor;
    public int radiusDp;
    public int verticalSpacingDp;

    public MotionCueState() {
        clear();
    }

    public MotionCueState clear() {
        this.isStarted = false;
        this.paintColor = "";
        this.bubbleShapeResId = 0;
        this.horizontalSpacingDp = 0;
        this.verticalSpacingDp = 0;
        this.marginSizeDp = 0;
        this.radiusDp = 0;
        this.motionBubbles = MotionBubble.emptyArray();
        this.clientPackageName = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        boolean z = this.isStarted;
        if (z) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(1, z);
        }
        if (!this.paintColor.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.paintColor);
        }
        int i = this.bubbleShapeResId;
        if (i != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i);
        }
        int i2 = this.horizontalSpacingDp;
        if (i2 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i2);
        }
        int i3 = this.verticalSpacingDp;
        if (i3 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, i3);
        }
        int i4 = this.marginSizeDp;
        if (i4 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(6, i4);
        }
        int i5 = this.radiusDp;
        if (i5 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(7, i5);
        }
        MotionBubble[] motionBubbleArr = this.motionBubbles;
        if (motionBubbleArr != null && motionBubbleArr.length > 0) {
            int i6 = 0;
            while (true) {
                MotionBubble[] motionBubbleArr2 = this.motionBubbles;
                if (i6 >= motionBubbleArr2.length) {
                    break;
                }
                MotionBubble motionBubble = motionBubbleArr2[i6];
                if (motionBubble != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(8, motionBubble) + iComputeSerializedSize;
                }
                i6++;
            }
        }
        return !this.clientPackageName.equals("") ? CodedOutputByteBufferNano.computeStringSize(9, this.clientPackageName) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public MotionCueState mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 8) {
                this.isStarted = codedInputByteBufferNano.readBool();
            } else if (tag == 18) {
                this.paintColor = codedInputByteBufferNano.readString();
            } else if (tag == 24) {
                this.bubbleShapeResId = codedInputByteBufferNano.readInt32();
            } else if (tag == 32) {
                this.horizontalSpacingDp = codedInputByteBufferNano.readInt32();
            } else if (tag == 40) {
                this.verticalSpacingDp = codedInputByteBufferNano.readInt32();
            } else if (tag == 48) {
                this.marginSizeDp = codedInputByteBufferNano.readInt32();
            } else if (tag == 56) {
                this.radiusDp = codedInputByteBufferNano.readInt32();
            } else if (tag == 66) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 66);
                MotionBubble[] motionBubbleArr = this.motionBubbles;
                int length = motionBubbleArr == null ? 0 : motionBubbleArr.length;
                int i = repeatedFieldArrayLength + length;
                MotionBubble[] motionBubbleArr2 = new MotionBubble[i];
                if (length != 0) {
                    System.arraycopy(motionBubbleArr, 0, motionBubbleArr2, 0, length);
                }
                while (length < i - 1) {
                    MotionBubble motionBubble = new MotionBubble();
                    motionBubbleArr2[length] = motionBubble;
                    codedInputByteBufferNano.readMessage(motionBubble);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                MotionBubble motionBubble2 = new MotionBubble();
                motionBubbleArr2[length] = motionBubble2;
                codedInputByteBufferNano.readMessage(motionBubble2);
                this.motionBubbles = motionBubbleArr2;
            } else if (tag == 74) {
                this.clientPackageName = codedInputByteBufferNano.readString();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                break;
            }
        }
        return this;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        boolean z = this.isStarted;
        if (z) {
            codedOutputByteBufferNano.writeBool(1, z);
        }
        if (!this.paintColor.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.paintColor);
        }
        int i = this.bubbleShapeResId;
        if (i != 0) {
            codedOutputByteBufferNano.writeInt32(3, i);
        }
        int i2 = this.horizontalSpacingDp;
        if (i2 != 0) {
            codedOutputByteBufferNano.writeInt32(4, i2);
        }
        int i3 = this.verticalSpacingDp;
        if (i3 != 0) {
            codedOutputByteBufferNano.writeInt32(5, i3);
        }
        int i4 = this.marginSizeDp;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeInt32(6, i4);
        }
        int i5 = this.radiusDp;
        if (i5 != 0) {
            codedOutputByteBufferNano.writeInt32(7, i5);
        }
        MotionBubble[] motionBubbleArr = this.motionBubbles;
        if (motionBubbleArr != null && motionBubbleArr.length > 0) {
            int i6 = 0;
            while (true) {
                MotionBubble[] motionBubbleArr2 = this.motionBubbles;
                if (i6 >= motionBubbleArr2.length) {
                    break;
                }
                MotionBubble motionBubble = motionBubbleArr2[i6];
                if (motionBubble != null) {
                    codedOutputByteBufferNano.writeMessage(8, motionBubble);
                }
                i6++;
            }
        }
        if (!this.clientPackageName.equals("")) {
            codedOutputByteBufferNano.writeString(9, this.clientPackageName);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
