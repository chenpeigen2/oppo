package vendor.pixelworks.hardware.display;

import android.gui.BorderSettings$1$$ExternalSyntheticBUOutline0;
import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LayerBuffer implements Parcelable {
    public static final Parcelable.Creator<LayerBuffer> CREATOR = new AnonymousClass1();
    public int acquireFenceFd;
    public BufferInfo bufferInfo;
    public ColorMetaData colorMetadata;
    public int flags;
    public int height;
    public int releaseFenceFd;
    public int unalignedHeight;
    public int unalignedWidth;
    public int width;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: vendor.pixelworks.hardware.display.LayerBuffer$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            LayerBuffer layerBuffer = new LayerBuffer();
            layerBuffer.width = 0;
            layerBuffer.height = 0;
            layerBuffer.unalignedWidth = 0;
            layerBuffer.unalignedHeight = 0;
            layerBuffer.acquireFenceFd = 0;
            layerBuffer.releaseFenceFd = 0;
            layerBuffer.flags = 0;
            int iDataPosition = parcel.dataPosition();
            int i = parcel.readInt();
            try {
                if (i < 4) {
                    throw new BadParcelableException("Parcelable too small");
                }
                if (parcel.dataPosition() - iDataPosition < i) {
                    layerBuffer.width = parcel.readInt();
                    if (parcel.dataPosition() - iDataPosition < i) {
                        layerBuffer.height = parcel.readInt();
                        if (parcel.dataPosition() - iDataPosition < i) {
                            layerBuffer.unalignedWidth = parcel.readInt();
                            if (parcel.dataPosition() - iDataPosition < i) {
                                layerBuffer.unalignedHeight = parcel.readInt();
                                if (parcel.dataPosition() - iDataPosition < i) {
                                    layerBuffer.colorMetadata = (ColorMetaData) parcel.readTypedObject(ColorMetaData.CREATOR);
                                    if (parcel.dataPosition() - iDataPosition < i) {
                                        layerBuffer.acquireFenceFd = parcel.readInt();
                                        if (parcel.dataPosition() - iDataPosition < i) {
                                            layerBuffer.releaseFenceFd = parcel.readInt();
                                            if (parcel.dataPosition() - iDataPosition < i) {
                                                layerBuffer.flags = parcel.readInt();
                                                if (parcel.dataPosition() - iDataPosition < i) {
                                                    layerBuffer.bufferInfo = (BufferInfo) parcel.readTypedObject(BufferInfo.CREATOR);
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
                parcel.setDataPosition(iDataPosition + i);
                return layerBuffer;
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
            return new LayerBuffer[i];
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
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeInt(this.unalignedWidth);
        parcel.writeInt(this.unalignedHeight);
        parcel.writeTypedObject(this.colorMetadata, i);
        parcel.writeInt(this.acquireFenceFd);
        parcel.writeInt(this.releaseFenceFd);
        parcel.writeInt(this.flags);
        parcel.writeTypedObject(this.bufferInfo, i);
        int iDataPosition2 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition2 - iDataPosition);
        parcel.setDataPosition(iDataPosition2);
    }
}
