package com.android.systemui.qs.nano;

import com.android.systemui.util.nano.ComponentNameProto;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.MessageNano;
import com.google.protobuf.nano.WireFormatNano;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QsTileState extends MessageNano {
    private static volatile QsTileState[] _emptyArray;
    private Object identifier_;
    private Object optionalBooleanState_;
    private Object optionalLabel_;
    private Object optionalSecondaryLabel_;
    public int state;
    private int identifierCase_ = 0;
    private int optionalBooleanStateCase_ = 0;
    private int optionalLabelCase_ = 0;
    private int optionalSecondaryLabelCase_ = 0;

    public QsTileState() {
        clear();
    }

    public static QsTileState[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (_emptyArray == null) {
                        _emptyArray = new QsTileState[0];
                    }
                } finally {
                }
            }
        }
        return _emptyArray;
    }

    public QsTileState clear() {
        this.state = 0;
        clearIdentifier();
        clearOptionalBooleanState();
        clearOptionalLabel();
        clearOptionalSecondaryLabel();
        this.cachedSize = -1;
        return this;
    }

    public QsTileState clearIdentifier() {
        this.identifierCase_ = 0;
        this.identifier_ = null;
        return this;
    }

    public QsTileState clearOptionalBooleanState() {
        this.optionalBooleanStateCase_ = 0;
        this.optionalBooleanState_ = null;
        return this;
    }

    public QsTileState clearOptionalLabel() {
        this.optionalLabelCase_ = 0;
        this.optionalLabel_ = null;
        return this;
    }

    public QsTileState clearOptionalSecondaryLabel() {
        this.optionalSecondaryLabelCase_ = 0;
        this.optionalSecondaryLabel_ = null;
        return this;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (this.identifierCase_ == 1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, (String) this.identifier_);
        }
        if (this.identifierCase_ == 2) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, (MessageNano) this.identifier_);
        }
        int i = this.state;
        if (i != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i);
        }
        if (this.optionalBooleanStateCase_ == 4) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(4, ((Boolean) this.optionalBooleanState_).booleanValue());
        }
        if (this.optionalLabelCase_ == 5) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(5, (String) this.optionalLabel_);
        }
        return this.optionalSecondaryLabelCase_ == 6 ? CodedOutputByteBufferNano.computeStringSize(6, (String) this.optionalSecondaryLabel_) + iComputeSerializedSize : iComputeSerializedSize;
    }

    public boolean getBooleanState() {
        if (this.optionalBooleanStateCase_ == 4) {
            return ((Boolean) this.optionalBooleanState_).booleanValue();
        }
        return false;
    }

    public ComponentNameProto getComponentName() {
        if (this.identifierCase_ == 2) {
            return (ComponentNameProto) this.identifier_;
        }
        return null;
    }

    public int getIdentifierCase() {
        return this.identifierCase_;
    }

    public String getLabel() {
        return this.optionalLabelCase_ == 5 ? (String) this.optionalLabel_ : "";
    }

    public int getOptionalBooleanStateCase() {
        return this.optionalBooleanStateCase_;
    }

    public int getOptionalLabelCase() {
        return this.optionalLabelCase_;
    }

    public int getOptionalSecondaryLabelCase() {
        return this.optionalSecondaryLabelCase_;
    }

    public String getSecondaryLabel() {
        return this.optionalSecondaryLabelCase_ == 6 ? (String) this.optionalSecondaryLabel_ : "";
    }

    public String getSpec() {
        return this.identifierCase_ == 1 ? (String) this.identifier_ : "";
    }

    @Override // com.google.protobuf.nano.MessageNano
    public QsTileState mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.identifier_ = codedInputByteBufferNano.readString();
                this.identifierCase_ = 1;
            } else if (tag == 18) {
                if (this.identifierCase_ != 2) {
                    this.identifier_ = new ComponentNameProto();
                }
                codedInputByteBufferNano.readMessage((MessageNano) this.identifier_);
                this.identifierCase_ = 2;
            } else if (tag == 24) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2) {
                    this.state = int32;
                }
            } else if (tag == 32) {
                this.optionalBooleanState_ = Boolean.valueOf(codedInputByteBufferNano.readBool());
                this.optionalBooleanStateCase_ = 4;
            } else if (tag == 42) {
                this.optionalLabel_ = codedInputByteBufferNano.readString();
                this.optionalLabelCase_ = 5;
            } else if (tag == 50) {
                this.optionalSecondaryLabel_ = codedInputByteBufferNano.readString();
                this.optionalSecondaryLabelCase_ = 6;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                break;
            }
        }
        return this;
    }

    public QsTileState setBooleanState(boolean z) {
        this.optionalBooleanStateCase_ = 4;
        this.optionalBooleanState_ = Boolean.valueOf(z);
        return this;
    }

    public QsTileState setComponentName(ComponentNameProto componentNameProto) {
        componentNameProto.getClass();
        this.identifierCase_ = 2;
        this.identifier_ = componentNameProto;
        return this;
    }

    public QsTileState setLabel(String str) {
        this.optionalLabelCase_ = 5;
        this.optionalLabel_ = str;
        return this;
    }

    public QsTileState setSecondaryLabel(String str) {
        this.optionalSecondaryLabelCase_ = 6;
        this.optionalSecondaryLabel_ = str;
        return this;
    }

    public QsTileState setSpec(String str) {
        this.identifierCase_ = 1;
        this.identifier_ = str;
        return this;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws CodedOutputByteBufferNano.OutOfSpaceException {
        if (this.identifierCase_ == 1) {
            codedOutputByteBufferNano.writeString(1, (String) this.identifier_);
        }
        if (this.identifierCase_ == 2) {
            codedOutputByteBufferNano.writeMessage(2, (MessageNano) this.identifier_);
        }
        int i = this.state;
        if (i != 0) {
            codedOutputByteBufferNano.writeInt32(3, i);
        }
        if (this.optionalBooleanStateCase_ == 4) {
            codedOutputByteBufferNano.writeBool(4, ((Boolean) this.optionalBooleanState_).booleanValue());
        }
        if (this.optionalLabelCase_ == 5) {
            codedOutputByteBufferNano.writeString(5, (String) this.optionalLabel_);
        }
        if (this.optionalSecondaryLabelCase_ == 6) {
            codedOutputByteBufferNano.writeString(6, (String) this.optionalSecondaryLabel_);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
