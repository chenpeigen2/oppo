package vendor.pixelworks.hardware.display;

import android.gui.BorderSettings$1$$ExternalSyntheticBUOutline0;
import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class Layer implements Parcelable {
    public static final Parcelable.Creator<Layer> CREATOR = new AnonymousClass1();
    public int composition;
    public LayerRect dstRect;
    public LayerBuffer inputBuffer;
    public int layerFlags;
    public int planeAlpha;
    public int[] reserved;
    public LayerTransform transform;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: vendor.pixelworks.hardware.display.Layer$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            Layer layer = new Layer();
            layer.composition = 0;
            layer.planeAlpha = 0;
            layer.layerFlags = 0;
            int iDataPosition = parcel.dataPosition();
            int i = parcel.readInt();
            try {
                if (i < 4) {
                    throw new BadParcelableException("Parcelable too small");
                }
                if (parcel.dataPosition() - iDataPosition < i) {
                    layer.inputBuffer = (LayerBuffer) parcel.readTypedObject(LayerBuffer.CREATOR);
                    if (parcel.dataPosition() - iDataPosition < i) {
                        layer.composition = parcel.readInt();
                        if (parcel.dataPosition() - iDataPosition < i) {
                            layer.dstRect = (LayerRect) parcel.readTypedObject(LayerRect.CREATOR);
                            if (parcel.dataPosition() - iDataPosition < i) {
                                layer.transform = (LayerTransform) parcel.readTypedObject(LayerTransform.CREATOR);
                                if (parcel.dataPosition() - iDataPosition < i) {
                                    layer.planeAlpha = parcel.readInt();
                                    if (parcel.dataPosition() - iDataPosition < i) {
                                        layer.layerFlags = parcel.readInt();
                                        if (parcel.dataPosition() - iDataPosition < i) {
                                            layer.reserved = parcel.createIntArray();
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
                parcel.setDataPosition(iDataPosition + i);
                return layer;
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
            return new Layer[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        LayerBuffer layerBuffer = this.inputBuffer;
        if (layerBuffer == null) {
            return 0;
        }
        return layerBuffer.describeContents();
    }

    public final int getStability() {
        return 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(0);
        parcel.writeTypedObject(this.inputBuffer, i);
        parcel.writeInt(this.composition);
        parcel.writeTypedObject(this.dstRect, i);
        parcel.writeTypedObject(this.transform, i);
        parcel.writeInt(this.planeAlpha);
        parcel.writeInt(this.layerFlags);
        parcel.writeIntArray(this.reserved);
        int iDataPosition2 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition2 - iDataPosition);
        parcel.setDataPosition(iDataPosition2);
    }
}
