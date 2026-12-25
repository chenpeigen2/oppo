package vendor.pixelworks.hardware.display;

import android.gui.BorderSettings$1$$ExternalSyntheticBUOutline0;
import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BufferInfo implements Parcelable {
    public static final Parcelable.Creator<BufferInfo> CREATOR = new AnonymousClass1();
    public int flags;
    public int format;
    public int frcCounter;
    public int frcEnable;
    public long frcTimestamp;
    public int height;
    public long id;
    public float refreshRate;
    public int[] reserved;
    public int type;
    public int unalignedHeight;
    public int unalignedWidth;
    public int width;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: vendor.pixelworks.hardware.display.BufferInfo$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            BufferInfo bufferInfo = new BufferInfo();
            bufferInfo.id = 0L;
            bufferInfo.format = 0;
            bufferInfo.type = 0;
            bufferInfo.flags = 0;
            bufferInfo.width = 0;
            bufferInfo.height = 0;
            bufferInfo.unalignedWidth = 0;
            bufferInfo.unalignedHeight = 0;
            bufferInfo.refreshRate = 0.0f;
            bufferInfo.frcEnable = 0;
            bufferInfo.frcCounter = 0;
            bufferInfo.frcTimestamp = 0L;
            int iDataPosition = parcel.dataPosition();
            int i = parcel.readInt();
            try {
                if (i < 4) {
                    throw new BadParcelableException("Parcelable too small");
                }
                if (parcel.dataPosition() - iDataPosition < i) {
                    bufferInfo.id = parcel.readLong();
                    if (parcel.dataPosition() - iDataPosition < i) {
                        bufferInfo.format = parcel.readInt();
                        if (parcel.dataPosition() - iDataPosition < i) {
                            bufferInfo.type = parcel.readInt();
                            if (parcel.dataPosition() - iDataPosition < i) {
                                bufferInfo.flags = parcel.readInt();
                                if (parcel.dataPosition() - iDataPosition < i) {
                                    bufferInfo.width = parcel.readInt();
                                    if (parcel.dataPosition() - iDataPosition < i) {
                                        bufferInfo.height = parcel.readInt();
                                        if (parcel.dataPosition() - iDataPosition < i) {
                                            bufferInfo.unalignedWidth = parcel.readInt();
                                            if (parcel.dataPosition() - iDataPosition < i) {
                                                bufferInfo.unalignedHeight = parcel.readInt();
                                                if (parcel.dataPosition() - iDataPosition < i) {
                                                    bufferInfo.refreshRate = parcel.readFloat();
                                                    if (parcel.dataPosition() - iDataPosition < i) {
                                                        bufferInfo.frcEnable = parcel.readInt();
                                                        if (parcel.dataPosition() - iDataPosition < i) {
                                                            bufferInfo.frcCounter = parcel.readInt();
                                                            if (parcel.dataPosition() - iDataPosition < i) {
                                                                bufferInfo.frcTimestamp = parcel.readLong();
                                                                if (parcel.dataPosition() - iDataPosition < i) {
                                                                    bufferInfo.reserved = parcel.createIntArray();
                                                                    if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                        BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                        return null;
                                                                    }
                                                                } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                    BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                    return null;
                                                                }
                                                            } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                return null;
                                                            }
                                                        } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                            BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                            return null;
                                                        }
                                                    } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                        BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                        return null;
                                                    }
                                                } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                    BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                    return null;
                                                }
                                            } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                return null;
                                            }
                                        } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                            BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                            return null;
                                        }
                                    } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                        BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                        return null;
                                    }
                                } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                    BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                    return null;
                                }
                            } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                return null;
                            }
                        } else if (iDataPosition > Integer.MAX_VALUE - i) {
                            BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                            return null;
                        }
                    } else if (iDataPosition > Integer.MAX_VALUE - i) {
                        BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                } else if (iDataPosition > Integer.MAX_VALUE - i) {
                    BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                parcel.setDataPosition(iDataPosition + i);
                return bufferInfo;
            } catch (Throwable th) {
                if (iDataPosition > Integer.MAX_VALUE - i) {
                    BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                parcel.setDataPosition(iDataPosition + i);
                throw th;
            }
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new BufferInfo[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int getStability() {
        return 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(0);
        parcel.writeLong(this.id);
        parcel.writeInt(this.format);
        parcel.writeInt(this.type);
        parcel.writeInt(this.flags);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeInt(this.unalignedWidth);
        parcel.writeInt(this.unalignedHeight);
        parcel.writeFloat(this.refreshRate);
        parcel.writeInt(this.frcEnable);
        parcel.writeInt(this.frcCounter);
        parcel.writeLong(this.frcTimestamp);
        parcel.writeIntArray(this.reserved);
        int iDataPosition2 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition2 - iDataPosition);
        parcel.setDataPosition(iDataPosition2);
    }
}
