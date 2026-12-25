package com.android.wm.shell.shared.bubbles.logging;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class EntryPoint implements Parcelable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EntryPoint[] $VALUES;
    public static final Parcelable.Creator<EntryPoint> CREATOR;
    public static final EntryPoint TASKBAR_ICON_MENU = new EntryPoint("TASKBAR_ICON_MENU", 0);
    public static final EntryPoint LAUNCHER_ICON_MENU = new EntryPoint("LAUNCHER_ICON_MENU", 1);
    public static final EntryPoint ALL_APPS_ICON_MENU = new EntryPoint("ALL_APPS_ICON_MENU", 2);
    public static final EntryPoint HOTSEAT_ICON_MENU = new EntryPoint("HOTSEAT_ICON_MENU", 3);
    public static final EntryPoint TASKBAR_ICON_DRAG = new EntryPoint("TASKBAR_ICON_DRAG", 4);
    public static final EntryPoint ALL_APPS_ICON_DRAG = new EntryPoint("ALL_APPS_ICON_DRAG", 5);
    public static final EntryPoint NOTIFICATION = new EntryPoint("NOTIFICATION", 6);
    public static final EntryPoint NOTIFICATION_BUBBLE_BUTTON = new EntryPoint("NOTIFICATION_BUBBLE_BUTTON", 7);

    private static final /* synthetic */ EntryPoint[] $values() {
        return new EntryPoint[]{TASKBAR_ICON_MENU, LAUNCHER_ICON_MENU, ALL_APPS_ICON_MENU, HOTSEAT_ICON_MENU, TASKBAR_ICON_DRAG, ALL_APPS_ICON_DRAG, NOTIFICATION, NOTIFICATION_BUBBLE_BUTTON};
    }

    static {
        EntryPoint[] entryPointArr$values = $values();
        $VALUES = entryPointArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(entryPointArr$values);
        CREATOR = new Parcelable.Creator<EntryPoint>() { // from class: com.android.wm.shell.shared.bubbles.logging.EntryPoint.Creator
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EntryPoint createFromParcel(Parcel parcel) {
                return EntryPoint.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EntryPoint[] newArray(int i) {
                return new EntryPoint[i];
            }
        };
    }

    private EntryPoint(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static EntryPoint valueOf(String str) {
        return (EntryPoint) Enum.valueOf(EntryPoint.class, str);
    }

    public static EntryPoint[] values() {
        return (EntryPoint[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(name());
    }
}
