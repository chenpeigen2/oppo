package com.android.wm.shell.shared.compat;

import android.app.ActivityManager;
import android.app.WindowConfiguration;
import android.graphics.Point;
import android.graphics.Rect;
import android.gui.BorderSettings$1$$ExternalSyntheticBUOutline0;
import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.SurfaceControl;
import android.window.WindowAnimationState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class AnimatedSurface implements Parcelable {
    public static final Parcelable.Creator<AnimatedSurface> CREATOR = new Parcelable.Creator<AnimatedSurface>() { // from class: com.android.wm.shell.shared.compat.AnimatedSurface.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AnimatedSurface createFromParcel(Parcel parcel) {
            AnimatedSurface animatedSurface = new AnimatedSurface();
            animatedSurface.readFromParcel(parcel);
            return animatedSurface;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AnimatedSurface[] newArray(int i) {
            return new AnimatedSurface[i];
        }
    };
    public Rect contentInsets;
    public WindowAnimationState endState;
    public SurfaceControl leash;
    public Rect localBounds;
    public int mode;
    public Point position;
    public Rect screenSpaceBounds;
    public Rect startBounds;
    public SurfaceControl startLeash;
    public WindowAnimationState startState;
    public ActivityManager.RunningTaskInfo taskInfo;
    public WindowConfiguration windowConfiguration;
    public int backgroundColor = 0;
    public boolean isTranslucent = false;
    public int rotationChange = 0;
    public int taskId = 0;
    public int windowType = 0;
    public boolean willShowImeOnTarget = false;
    public boolean isNotInRecents = false;
    public boolean allowEnterPip = false;
    public int order = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public @interface Mode {
        public static final int CLOSING = 0;
        public static final int OPENING = 1;
        public static final int OTHER = 2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return describeContents(this.windowConfiguration) | describeContents(this.leash) | describeContents(this.startLeash) | describeContents(this.startState) | describeContents(this.endState) | describeContents(this.taskInfo) | describeContents(this.screenSpaceBounds) | describeContents(this.localBounds) | describeContents(this.startBounds) | describeContents(this.contentInsets) | describeContents(this.position);
    }

    public final void readFromParcel(Parcel parcel) {
        int iDataPosition = parcel.dataPosition();
        int i = parcel.readInt();
        try {
            if (i < 4) {
                throw new BadParcelableException("Parcelable too small");
            }
            if (parcel.dataPosition() - iDataPosition < i) {
                Parcelable.Creator creator = SurfaceControl.CREATOR;
                this.leash = (SurfaceControl) parcel.readTypedObject(creator);
                if (parcel.dataPosition() - iDataPosition < i) {
                    this.startLeash = (SurfaceControl) parcel.readTypedObject(creator);
                    if (parcel.dataPosition() - iDataPosition < i) {
                        Parcelable.Creator<WindowAnimationState> creator2 = WindowAnimationState.CREATOR;
                        this.startState = (WindowAnimationState) parcel.readTypedObject(creator2);
                        if (parcel.dataPosition() - iDataPosition < i) {
                            this.endState = (WindowAnimationState) parcel.readTypedObject(creator2);
                            if (parcel.dataPosition() - iDataPosition < i) {
                                this.backgroundColor = parcel.readInt();
                                if (parcel.dataPosition() - iDataPosition < i) {
                                    this.isTranslucent = parcel.readBoolean();
                                    if (parcel.dataPosition() - iDataPosition < i) {
                                        this.taskInfo = (ActivityManager.RunningTaskInfo) parcel.readTypedObject(ActivityManager.RunningTaskInfo.CREATOR);
                                        if (parcel.dataPosition() - iDataPosition < i) {
                                            this.mode = parcel.readInt();
                                            if (parcel.dataPosition() - iDataPosition < i) {
                                                Parcelable.Creator creator3 = Rect.CREATOR;
                                                this.screenSpaceBounds = (Rect) parcel.readTypedObject(creator3);
                                                if (parcel.dataPosition() - iDataPosition < i) {
                                                    this.localBounds = (Rect) parcel.readTypedObject(creator3);
                                                    if (parcel.dataPosition() - iDataPosition < i) {
                                                        this.startBounds = (Rect) parcel.readTypedObject(creator3);
                                                        if (parcel.dataPosition() - iDataPosition < i) {
                                                            this.contentInsets = (Rect) parcel.readTypedObject(creator3);
                                                            if (parcel.dataPosition() - iDataPosition < i) {
                                                                this.position = (Point) parcel.readTypedObject(Point.CREATOR);
                                                                if (parcel.dataPosition() - iDataPosition < i) {
                                                                    this.rotationChange = parcel.readInt();
                                                                    if (parcel.dataPosition() - iDataPosition < i) {
                                                                        this.windowConfiguration = (WindowConfiguration) parcel.readTypedObject(WindowConfiguration.CREATOR);
                                                                        if (parcel.dataPosition() - iDataPosition < i) {
                                                                            this.taskId = parcel.readInt();
                                                                            if (parcel.dataPosition() - iDataPosition < i) {
                                                                                this.windowType = parcel.readInt();
                                                                                if (parcel.dataPosition() - iDataPosition < i) {
                                                                                    this.willShowImeOnTarget = parcel.readBoolean();
                                                                                    if (parcel.dataPosition() - iDataPosition < i) {
                                                                                        this.isNotInRecents = parcel.readBoolean();
                                                                                        if (parcel.dataPosition() - iDataPosition < i) {
                                                                                            this.allowEnterPip = parcel.readBoolean();
                                                                                            if (parcel.dataPosition() - iDataPosition < i) {
                                                                                                this.order = parcel.readInt();
                                                                                                if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                                                    BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                                                    return;
                                                                                                }
                                                                                            } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                                                BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                                                return;
                                                                                            }
                                                                                        } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                                            BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                                            return;
                                                                                        }
                                                                                    } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                                        BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                                        return;
                                                                                    }
                                                                                } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                                    BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                                    return;
                                                                                }
                                                                            } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                                BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                                return;
                                                                            }
                                                                        } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                            BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                            return;
                                                                        }
                                                                    } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                        BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                        return;
                                                                    }
                                                                } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                    BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                    return;
                                                                }
                                                            } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                                BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                                return;
                                                            }
                                                        } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                            BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                            return;
                                                        }
                                                    } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                        BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                        return;
                                                    }
                                                } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                    BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                    return;
                                                }
                                            } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                                BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                                return;
                                            }
                                        } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                            BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                            return;
                                        }
                                    } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                        BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                        return;
                                    }
                                } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                    BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                    return;
                                }
                            } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                                return;
                            }
                        } else if (iDataPosition > Integer.MAX_VALUE - i) {
                            BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                            return;
                        }
                    } else if (iDataPosition > Integer.MAX_VALUE - i) {
                        BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                        return;
                    }
                } else if (iDataPosition > Integer.MAX_VALUE - i) {
                    BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                    return;
                }
            } else if (iDataPosition > Integer.MAX_VALUE - i) {
                BorderSettings$1$$ExternalSyntheticBUOutline0.m();
                return;
            }
            parcel.setDataPosition(iDataPosition + i);
        } catch (Throwable th) {
            if (iDataPosition > Integer.MAX_VALUE - i) {
                BorderSettings$1$$ExternalSyntheticBUOutline0.m();
            } else {
                parcel.setDataPosition(iDataPosition + i);
                throw th;
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(0);
        parcel.writeTypedObject(this.leash, i);
        parcel.writeTypedObject(this.startLeash, i);
        parcel.writeTypedObject(this.startState, i);
        parcel.writeTypedObject(this.endState, i);
        parcel.writeInt(this.backgroundColor);
        parcel.writeBoolean(this.isTranslucent);
        parcel.writeTypedObject(this.taskInfo, i);
        parcel.writeInt(this.mode);
        parcel.writeTypedObject(this.screenSpaceBounds, i);
        parcel.writeTypedObject(this.localBounds, i);
        parcel.writeTypedObject(this.startBounds, i);
        parcel.writeTypedObject(this.contentInsets, i);
        parcel.writeTypedObject(this.position, i);
        parcel.writeInt(this.rotationChange);
        parcel.writeTypedObject(this.windowConfiguration, i);
        parcel.writeInt(this.taskId);
        parcel.writeInt(this.windowType);
        parcel.writeBoolean(this.willShowImeOnTarget);
        parcel.writeBoolean(this.isNotInRecents);
        parcel.writeBoolean(this.allowEnterPip);
        parcel.writeInt(this.order);
        int iDataPosition2 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition2 - iDataPosition);
        parcel.setDataPosition(iDataPosition2);
    }

    private int describeContents(Object obj) {
        if (obj != null && (obj instanceof Parcelable)) {
            return ((Parcelable) obj).describeContents();
        }
        return 0;
    }
}
