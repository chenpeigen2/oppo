package com.android.keyguard.widget;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RenderLockscreenWidget implements Parcelable {
    public static final Parcelable.Creator<RenderLockscreenWidget> CREATOR = new AnonymousClass1();
    public HashMap imgUrls;
    public RemoteViews widget;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.widget.RenderLockscreenWidget$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            RenderLockscreenWidget renderLockscreenWidget = new RenderLockscreenWidget();
            renderLockscreenWidget.widget = (RemoteViews) parcel.readParcelable(RemoteViews.class.getClassLoader());
            renderLockscreenWidget.imgUrls = (HashMap) parcel.readSerializable();
            return renderLockscreenWidget;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new RenderLockscreenWidget[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.widget, i);
        parcel.writeSerializable(this.imgUrls);
    }
}
