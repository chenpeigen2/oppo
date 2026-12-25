package com.android.keyguard.widget;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LockscreenWidget implements Parcelable {
    public static final Parcelable.Creator<LockscreenWidget> CREATOR = new AnonymousClass1();
    public String contentId;
    public RenderLockscreenWidget renderLockscreenWidget;
    public String spaceName;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.widget.LockscreenWidget$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            LockscreenWidget lockscreenWidget = new LockscreenWidget();
            lockscreenWidget.contentId = parcel.readString();
            lockscreenWidget.renderLockscreenWidget = (RenderLockscreenWidget) parcel.readParcelable(RenderLockscreenWidget.class.getClassLoader());
            lockscreenWidget.spaceName = parcel.readString();
            return lockscreenWidget;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new LockscreenWidget[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.contentId);
        parcel.writeParcelable(this.renderLockscreenWidget, i);
        parcel.writeString(this.spaceName);
    }
}
