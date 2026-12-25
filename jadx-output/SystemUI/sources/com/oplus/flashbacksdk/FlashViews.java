package com.oplus.flashbacksdk;

import android.content.pm.ApplicationInfo;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FlashViews implements Parcelable {
    public static final int GONE = 8;
    public static final int INVISIBLE = 4;
    public static final int LAYOUT_BUTTON = 2;
    public static final int LAYOUT_BUTTON_TWO = 3;
    public static final int LAYOUT_DEFAULT = 1;
    public static final int LAYOUT_IMAGE_BUTTON_THREE = 4;
    public static final int LAYOUT_IMAGE_BUTTON_TWO = 5;
    public static final int LAYOUT_MEDIA = 6;
    public static final int LAYOUT_MEDIA_WITH_BUTTON = 7;
    public static final int LAYOUT_MEDIA_WITH_IMAGE = 8;
    public static final int LAYOUT_SIMPLE = 0;
    public static final int LAYOUT_UNDEFINE = -1;
    public static final int VIEW_BUTTON_CENTER = 1;
    public static final int VIEW_BUTTON_LEFT = 0;
    public static final int VIEW_BUTTON_RIGHT = 2;
    public static final int VIEW_IMAGEVIEW_LARGE = 4;
    public static final int VIEW_IMAGEVIEW_SMALL = 3;
    public static final int VIEW_TEXTVIEW_CONTENT = 6;
    public static final int VIEW_TEXTVIEW_TITLE = 5;
    public static final int VISIBLE = 0;
    public static final int WIN_BACKGROUND_COLOR = 7;
    private ApplicationInfo mApplicationInfo;
    private int mLayoutId;
    private String mTag;
    private int mTarget;
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<FlashViews> CREATOR = new Parcelable.Creator<FlashViews>() { // from class: com.oplus.flashbacksdk.FlashViews$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FlashViews createFromParcel(Parcel parcel) {
            return new FlashViews(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FlashViews[] newArray(int i) {
            return new FlashViews[i];
        }
    };

    public FlashViews(Parcel parcel) {
        this.mTarget = Integer.MAX_VALUE;
        this.mTag = Tag.COMMON;
        this.mLayoutId = parcel.readInt();
        this.mApplicationInfo = (ApplicationInfo) ApplicationInfo.CREATOR.createFromParcel(parcel);
        this.mTarget = Target.INSTANCE.validParameter(parcel.readInt());
        String string = parcel.readString();
        if (string != null) {
            this.mTag = string;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final ApplicationInfo getApplicationInfo() {
        return this.mApplicationInfo;
    }

    public final int getLayoutId() {
        return this.mLayoutId;
    }

    public final String getTag() {
        return this.mTag;
    }

    public final int getTarget() {
        return this.mTarget;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (parcel != null) {
            parcel.writeInt(this.mLayoutId);
            this.mApplicationInfo.writeToParcel(parcel, i);
            parcel.writeInt(this.mTarget);
            parcel.writeString(this.mTag);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        @Retention(RetentionPolicy.SOURCE)
        public @interface ButtonId {
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        @Retention(RetentionPolicy.SOURCE)
        public @interface ImageViewId {
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        @Retention(RetentionPolicy.SOURCE)
        public @interface LayoutType {
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        @Retention(RetentionPolicy.SOURCE)
        public @interface TextViewId {
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        @Retention(RetentionPolicy.SOURCE)
        public @interface ViewId {
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        @Retention(RetentionPolicy.SOURCE)
        public @interface Visibility {
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public FlashViews(ApplicationInfo applicationInfo, int i, int i2, String str) {
        this.mApplicationInfo = applicationInfo;
        this.mLayoutId = i;
        this.mTarget = i2;
        this.mTag = str;
    }
}
