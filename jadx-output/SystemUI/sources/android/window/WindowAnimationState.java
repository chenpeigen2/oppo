package android.window;

import android.graphics.PointF;
import android.graphics.RectF;
import android.gui.BorderSettings$1$$ExternalSyntheticBUOutline0;
import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class WindowAnimationState implements Parcelable {
    public static final Parcelable.Creator<WindowAnimationState> CREATOR = new AnonymousClass1();
    public RectF bounds;
    public PointF velocityPxPerMs;
    public long timestamp = 0;
    public float scale = 0.0f;
    public float topLeftRadius = 0.0f;
    public float topRightRadius = 0.0f;
    public float bottomRightRadius = 0.0f;
    public float bottomLeftRadius = 0.0f;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: android.window.WindowAnimationState$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            WindowAnimationState windowAnimationState = new WindowAnimationState();
            int iDataPosition = parcel.dataPosition();
            int i = parcel.readInt();
            try {
                if (i < 4) {
                    throw new BadParcelableException("Parcelable too small");
                }
                if (parcel.dataPosition() - iDataPosition < i) {
                    windowAnimationState.timestamp = parcel.readLong();
                    if (parcel.dataPosition() - iDataPosition < i) {
                        windowAnimationState.bounds = (RectF) parcel.readTypedObject(RectF.CREATOR);
                        if (parcel.dataPosition() - iDataPosition < i) {
                            windowAnimationState.scale = parcel.readFloat();
                            if (parcel.dataPosition() - iDataPosition < i) {
                                windowAnimationState.topLeftRadius = parcel.readFloat();
                                if (parcel.dataPosition() - iDataPosition < i) {
                                    windowAnimationState.topRightRadius = parcel.readFloat();
                                    if (parcel.dataPosition() - iDataPosition < i) {
                                        windowAnimationState.bottomRightRadius = parcel.readFloat();
                                        if (parcel.dataPosition() - iDataPosition < i) {
                                            windowAnimationState.bottomLeftRadius = parcel.readFloat();
                                            if (parcel.dataPosition() - iDataPosition < i) {
                                                windowAnimationState.velocityPxPerMs = (PointF) parcel.readTypedObject(PointF.CREATOR);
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
                parcel.setDataPosition(iDataPosition + i);
                return windowAnimationState;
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
            return new WindowAnimationState[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        RectF rectF = this.bounds;
        int iDescribeContents = rectF == null ? 0 : rectF.describeContents();
        PointF pointF = this.velocityPxPerMs;
        return iDescribeContents | (pointF != null ? pointF.describeContents() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(0);
        parcel.writeLong(this.timestamp);
        parcel.writeTypedObject(this.bounds, i);
        parcel.writeFloat(this.scale);
        parcel.writeFloat(this.topLeftRadius);
        parcel.writeFloat(this.topRightRadius);
        parcel.writeFloat(this.bottomRightRadius);
        parcel.writeFloat(this.bottomLeftRadius);
        parcel.writeTypedObject(this.velocityPxPerMs, i);
        int iDataPosition2 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition2 - iDataPosition);
        parcel.setDataPosition(iDataPosition2);
    }
}
