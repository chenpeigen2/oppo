package com.android.wm.shell.windowdecor.viewholder;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AppHandleIdentifier implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);
    private final int displayId;
    private final Rect rect;
    private final int taskId;
    private final AppHandleWindowingMode windowingMode;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AppHandleWindowingMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AppHandleWindowingMode[] $VALUES;
        public static final AppHandleWindowingMode APP_HANDLE_WINDOWING_MODE_SPLIT_SCREEN = new AppHandleWindowingMode("APP_HANDLE_WINDOWING_MODE_SPLIT_SCREEN", 0);
        public static final AppHandleWindowingMode APP_HANDLE_WINDOWING_MODE_BUBBLE = new AppHandleWindowingMode("APP_HANDLE_WINDOWING_MODE_BUBBLE", 1);
        public static final AppHandleWindowingMode APP_HANDLE_WINDOWING_MODE_FULLSCREEN = new AppHandleWindowingMode("APP_HANDLE_WINDOWING_MODE_FULLSCREEN", 2);

        private static final /* synthetic */ AppHandleWindowingMode[] $values() {
            return new AppHandleWindowingMode[]{APP_HANDLE_WINDOWING_MODE_SPLIT_SCREEN, APP_HANDLE_WINDOWING_MODE_BUBBLE, APP_HANDLE_WINDOWING_MODE_FULLSCREEN};
        }

        static {
            AppHandleWindowingMode[] appHandleWindowingModeArr$values = $values();
            $VALUES = appHandleWindowingModeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(appHandleWindowingModeArr$values);
        }

        private AppHandleWindowingMode(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static AppHandleWindowingMode valueOf(String str) {
            return (AppHandleWindowingMode) Enum.valueOf(AppHandleWindowingMode.class, str);
        }

        public static AppHandleWindowingMode[] values() {
            return (AppHandleWindowingMode[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppHandleIdentifier(Parcel parcel) {
        Rect rect = (Rect) parcel.readTypedObject(Rect.CREATOR);
        rect = rect == null ? new Rect() : rect;
        int i = parcel.readInt();
        int i2 = parcel.readInt();
        String string = parcel.readString();
        this(rect, i, i2, AppHandleWindowingMode.valueOf(string == null ? "APP_HANDLE_WINDOWING_MODE_FULLSCREEN" : string));
    }

    public static /* synthetic */ AppHandleIdentifier copy$default(AppHandleIdentifier appHandleIdentifier, Rect rect, int i, int i2, AppHandleWindowingMode appHandleWindowingMode, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            rect = appHandleIdentifier.rect;
        }
        if ((i3 & 2) != 0) {
            i = appHandleIdentifier.displayId;
        }
        if ((i3 & 4) != 0) {
            i2 = appHandleIdentifier.taskId;
        }
        if ((i3 & 8) != 0) {
            appHandleWindowingMode = appHandleIdentifier.windowingMode;
        }
        return appHandleIdentifier.copy(rect, i, i2, appHandleWindowingMode);
    }

    public final Rect component1() {
        return this.rect;
    }

    public final int component2() {
        return this.displayId;
    }

    public final int component3() {
        return this.taskId;
    }

    public final AppHandleWindowingMode component4() {
        return this.windowingMode;
    }

    public final AppHandleIdentifier copy(Rect rect, int i, int i2, AppHandleWindowingMode appHandleWindowingMode) {
        return new AppHandleIdentifier(rect, i, i2, appHandleWindowingMode);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppHandleIdentifier)) {
            return false;
        }
        AppHandleIdentifier appHandleIdentifier = (AppHandleIdentifier) obj;
        return Intrinsics.areEqual(this.rect, appHandleIdentifier.rect) && this.displayId == appHandleIdentifier.displayId && this.taskId == appHandleIdentifier.taskId && this.windowingMode == appHandleIdentifier.windowingMode;
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final Rect getRect() {
        return this.rect;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public final AppHandleWindowingMode getWindowingMode() {
        return this.windowingMode;
    }

    public int hashCode() {
        return this.windowingMode.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.taskId, MonoSpline$$ExternalSyntheticOutline0.m(this.displayId, this.rect.hashCode() * 31, 31), 31);
    }

    public String toString() {
        return "AppHandleIdentifier(rect=" + this.rect + ", displayId=" + this.displayId + ", taskId=" + this.taskId + ", windowingMode=" + this.windowingMode + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedObject(this.rect, i);
        parcel.writeInt(this.displayId);
        parcel.writeInt(this.taskId);
        parcel.writeString(this.windowingMode.name());
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CREATOR implements Parcelable.Creator<AppHandleIdentifier> {
        public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AppHandleIdentifier createFromParcel(Parcel parcel) {
            return new AppHandleIdentifier(parcel);
        }

        private CREATOR() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AppHandleIdentifier[] newArray(int i) {
            return new AppHandleIdentifier[i];
        }
    }

    public AppHandleIdentifier(Rect rect, int i, int i2, AppHandleWindowingMode appHandleWindowingMode) {
        this.rect = rect;
        this.displayId = i;
        this.taskId = i2;
        this.windowingMode = appHandleWindowingMode;
    }
}
