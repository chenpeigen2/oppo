package com.android.systemui.motioncues.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.MessageNano;
import com.google.protobuf.nano.WireFormatNano;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MotionBubble extends MessageNano {
    private static volatile MotionBubble[] _emptyArray;
    public float x;
    public float y;

    public MotionBubble() {
        clear();
    }

    public static MotionBubble[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (_emptyArray == null) {
                        _emptyArray = new MotionBubble[0];
                    }
                } finally {
                }
            }
        }
        return _emptyArray;
    }

    public MotionBubble clear() {
        this.x = 0.0f;
        this.y = 0.0f;
        this.cachedSize = -1;
        return this;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (Float.floatToIntBits(this.x) != Float.floatToIntBits(0.0f)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeFloatSize(1, this.x);
        }
        return Float.floatToIntBits(this.y) != Float.floatToIntBits(0.0f) ? CodedOutputByteBufferNano.computeFloatSize(2, this.y) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public MotionBubble mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 13) {
                this.x = codedInputByteBufferNano.readFloat();
            } else if (tag == 21) {
                this.y = codedInputByteBufferNano.readFloat();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                break;
            }
        }
        return this;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        if (Float.floatToIntBits(this.x) != Float.floatToIntBits(0.0f)) {
            codedOutputByteBufferNano.writeFloat(1, this.x);
        }
        if (Float.floatToIntBits(this.y) != Float.floatToIntBits(0.0f)) {
            codedOutputByteBufferNano.writeFloat(2, this.y);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
