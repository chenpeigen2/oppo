package vendor.pixelworks.hardware.display;

import android.gui.BorderSettings$1$$ExternalSyntheticBUOutline0;
import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ContentSamples implements Parcelable {
    public static final Parcelable.Creator<ContentSamples> CREATOR = new AnonymousClass1();
    public int result = 0;
    public long[] samples0;
    public long[] samples1;
    public long[] samples2;
    public long[] samples3;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: vendor.pixelworks.hardware.display.ContentSamples$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ContentSamples contentSamples = new ContentSamples();
            int iDataPosition = parcel.dataPosition();
            int i = parcel.readInt();
            try {
                if (i < 4) {
                    throw new BadParcelableException("Parcelable too small");
                }
                if (parcel.dataPosition() - iDataPosition < i) {
                    contentSamples.result = parcel.readInt();
                    if (parcel.dataPosition() - iDataPosition < i) {
                        contentSamples.samples0 = parcel.createLongArray();
                        if (parcel.dataPosition() - iDataPosition < i) {
                            contentSamples.samples1 = parcel.createLongArray();
                            if (parcel.dataPosition() - iDataPosition < i) {
                                contentSamples.samples2 = parcel.createLongArray();
                                if (parcel.dataPosition() - iDataPosition < i) {
                                    contentSamples.samples3 = parcel.createLongArray();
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
                parcel.setDataPosition(iDataPosition + i);
                return contentSamples;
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
            return new ContentSamples[i];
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
        parcel.writeInt(this.result);
        parcel.writeLongArray(this.samples0);
        parcel.writeLongArray(this.samples1);
        parcel.writeLongArray(this.samples2);
        parcel.writeLongArray(this.samples3);
        int iDataPosition2 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition2 - iDataPosition);
        parcel.setDataPosition(iDataPosition2);
    }
}
