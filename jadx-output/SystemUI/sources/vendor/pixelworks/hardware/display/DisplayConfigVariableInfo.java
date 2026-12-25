package vendor.pixelworks.hardware.display;

import android.gui.BorderSettings$1$$ExternalSyntheticBUOutline0;
import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DisplayConfigVariableInfo implements Parcelable {
    public static final Parcelable.Creator<DisplayConfigVariableInfo> CREATOR = new AnonymousClass1();
    public int config;
    public int fps;
    public boolean isYuv;
    public int[] reserved;
    public boolean smartPanel;
    public boolean valid;
    public long vsyncPeriodNs;
    public float xDpi;
    public int xPixels;
    public float yDpi;
    public int yPixels;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: vendor.pixelworks.hardware.display.DisplayConfigVariableInfo$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            DisplayConfigVariableInfo displayConfigVariableInfo = new DisplayConfigVariableInfo();
            displayConfigVariableInfo.valid = false;
            displayConfigVariableInfo.xPixels = 0;
            displayConfigVariableInfo.yPixels = 0;
            displayConfigVariableInfo.xDpi = 0.0f;
            displayConfigVariableInfo.yDpi = 0.0f;
            displayConfigVariableInfo.fps = 0;
            displayConfigVariableInfo.vsyncPeriodNs = 0L;
            displayConfigVariableInfo.isYuv = false;
            displayConfigVariableInfo.smartPanel = false;
            displayConfigVariableInfo.config = 0;
            int iDataPosition = parcel.dataPosition();
            int i = parcel.readInt();
            try {
                if (i < 4) {
                    throw new BadParcelableException("Parcelable too small");
                }
                if (parcel.dataPosition() - iDataPosition < i) {
                    displayConfigVariableInfo.valid = parcel.readBoolean();
                    if (parcel.dataPosition() - iDataPosition < i) {
                        displayConfigVariableInfo.xPixels = parcel.readInt();
                        if (parcel.dataPosition() - iDataPosition < i) {
                            displayConfigVariableInfo.yPixels = parcel.readInt();
                            if (parcel.dataPosition() - iDataPosition < i) {
                                displayConfigVariableInfo.xDpi = parcel.readFloat();
                                if (parcel.dataPosition() - iDataPosition < i) {
                                    displayConfigVariableInfo.yDpi = parcel.readFloat();
                                    if (parcel.dataPosition() - iDataPosition < i) {
                                        displayConfigVariableInfo.fps = parcel.readInt();
                                        if (parcel.dataPosition() - iDataPosition < i) {
                                            displayConfigVariableInfo.vsyncPeriodNs = parcel.readLong();
                                            if (parcel.dataPosition() - iDataPosition < i) {
                                                displayConfigVariableInfo.isYuv = parcel.readBoolean();
                                                if (parcel.dataPosition() - iDataPosition < i) {
                                                    displayConfigVariableInfo.smartPanel = parcel.readBoolean();
                                                    if (parcel.dataPosition() - iDataPosition < i) {
                                                        displayConfigVariableInfo.config = parcel.readInt();
                                                        if (parcel.dataPosition() - iDataPosition < i) {
                                                            displayConfigVariableInfo.reserved = parcel.createIntArray();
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
                parcel.setDataPosition(iDataPosition + i);
                return displayConfigVariableInfo;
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
            return new DisplayConfigVariableInfo[i];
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
        parcel.writeBoolean(this.valid);
        parcel.writeInt(this.xPixels);
        parcel.writeInt(this.yPixels);
        parcel.writeFloat(this.xDpi);
        parcel.writeFloat(this.yDpi);
        parcel.writeInt(this.fps);
        parcel.writeLong(this.vsyncPeriodNs);
        parcel.writeBoolean(this.isYuv);
        parcel.writeBoolean(this.smartPanel);
        parcel.writeInt(this.config);
        parcel.writeIntArray(this.reserved);
        int iDataPosition2 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition2 - iDataPosition);
        parcel.setDataPosition(iDataPosition2);
    }
}
