package vendor.pixelworks.hardware.display;

import android.gui.BorderSettings$1$$ExternalSyntheticBUOutline0;
import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ColorMetaData implements Parcelable {
    public static final Parcelable.Creator<ColorMetaData> CREATOR = new AnonymousClass1();
    public int colorPrimaries;
    public int dynamicMetaDataLen;
    public byte[] dynamicMetaDataPayload;
    public boolean dynamicMetaDataValid;
    public boolean lightLevelSEIEnabled;
    public int maxContentLightLevel;
    public int minPicAverageLightLevel;
    public int range;
    public int transfer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: vendor.pixelworks.hardware.display.ColorMetaData$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ColorMetaData colorMetaData = new ColorMetaData();
            colorMetaData.colorPrimaries = 0;
            colorMetaData.range = 0;
            colorMetaData.transfer = 0;
            colorMetaData.lightLevelSEIEnabled = false;
            colorMetaData.maxContentLightLevel = 0;
            colorMetaData.minPicAverageLightLevel = 0;
            colorMetaData.dynamicMetaDataValid = false;
            colorMetaData.dynamicMetaDataLen = 0;
            int iDataPosition = parcel.dataPosition();
            int i = parcel.readInt();
            try {
                if (i < 4) {
                    throw new BadParcelableException("Parcelable too small");
                }
                if (parcel.dataPosition() - iDataPosition < i) {
                    colorMetaData.colorPrimaries = parcel.readInt();
                    if (parcel.dataPosition() - iDataPosition < i) {
                        colorMetaData.range = parcel.readInt();
                        if (parcel.dataPosition() - iDataPosition < i) {
                            colorMetaData.transfer = parcel.readInt();
                            if (parcel.dataPosition() - iDataPosition < i) {
                                colorMetaData.lightLevelSEIEnabled = parcel.readBoolean();
                                if (parcel.dataPosition() - iDataPosition < i) {
                                    colorMetaData.maxContentLightLevel = parcel.readInt();
                                    if (parcel.dataPosition() - iDataPosition < i) {
                                        colorMetaData.minPicAverageLightLevel = parcel.readInt();
                                        if (parcel.dataPosition() - iDataPosition < i) {
                                            colorMetaData.dynamicMetaDataValid = parcel.readBoolean();
                                            if (parcel.dataPosition() - iDataPosition < i) {
                                                colorMetaData.dynamicMetaDataLen = parcel.readInt();
                                                if (parcel.dataPosition() - iDataPosition < i) {
                                                    colorMetaData.dynamicMetaDataPayload = parcel.createByteArray();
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
                return colorMetaData;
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
            return new ColorMetaData[i];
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
        parcel.writeInt(this.colorPrimaries);
        parcel.writeInt(this.range);
        parcel.writeInt(this.transfer);
        parcel.writeBoolean(this.lightLevelSEIEnabled);
        parcel.writeInt(this.maxContentLightLevel);
        parcel.writeInt(this.minPicAverageLightLevel);
        parcel.writeBoolean(this.dynamicMetaDataValid);
        parcel.writeInt(this.dynamicMetaDataLen);
        parcel.writeByteArray(this.dynamicMetaDataPayload);
        int iDataPosition2 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition2 - iDataPosition);
        parcel.setDataPosition(iDataPosition2);
    }
}
