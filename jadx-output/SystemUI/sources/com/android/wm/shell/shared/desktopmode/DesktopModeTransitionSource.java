package com.android.wm.shell.shared.desktopmode;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopModeTransitionSource implements Parcelable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DesktopModeTransitionSource[] $VALUES;
    public static final Parcelable.Creator<DesktopModeTransitionSource> CREATOR;
    public static final Companion Companion;
    public static final DesktopModeTransitionSource ADB_COMMAND = new DesktopModeTransitionSource("ADB_COMMAND", 0);
    public static final DesktopModeTransitionSource TASK_DRAG = new DesktopModeTransitionSource("TASK_DRAG", 1);
    public static final DesktopModeTransitionSource OVERVIEW_TASK_MENU = new DesktopModeTransitionSource("OVERVIEW_TASK_MENU", 2);
    public static final DesktopModeTransitionSource APP_HANDLE_MENU_BUTTON = new DesktopModeTransitionSource("APP_HANDLE_MENU_BUTTON", 3);
    public static final DesktopModeTransitionSource KEYBOARD_SHORTCUT = new DesktopModeTransitionSource("KEYBOARD_SHORTCUT", 4);
    public static final DesktopModeTransitionSource RECENTS = new DesktopModeTransitionSource("RECENTS", 5);
    public static final DesktopModeTransitionSource TASKBAR = new DesktopModeTransitionSource("TASKBAR", 6);
    public static final DesktopModeTransitionSource LAYER_SWITCH = new DesktopModeTransitionSource("LAYER_SWITCH", 7);
    public static final DesktopModeTransitionSource FULLSCREEN_HEADER = new DesktopModeTransitionSource("FULLSCREEN_HEADER", 8);
    public static final DesktopModeTransitionSource UNKNOWN = new DesktopModeTransitionSource("UNKNOWN", 9);

    private static final /* synthetic */ DesktopModeTransitionSource[] $values() {
        return new DesktopModeTransitionSource[]{ADB_COMMAND, TASK_DRAG, OVERVIEW_TASK_MENU, APP_HANDLE_MENU_BUTTON, KEYBOARD_SHORTCUT, RECENTS, TASKBAR, LAYER_SWITCH, FULLSCREEN_HEADER, UNKNOWN};
    }

    static {
        DesktopModeTransitionSource[] desktopModeTransitionSourceArr$values = $values();
        $VALUES = desktopModeTransitionSourceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(desktopModeTransitionSourceArr$values);
        Companion = new Companion(null);
        CREATOR = new Parcelable.Creator<DesktopModeTransitionSource>() { // from class: com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource$Companion$CREATOR$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public DesktopModeTransitionSource createFromParcel(Parcel parcel) {
                DesktopModeTransitionSource desktopModeTransitionSourceValueOf;
                String string = parcel.readString();
                return (string == null || (desktopModeTransitionSourceValueOf = DesktopModeTransitionSource.valueOf(string)) == null) ? DesktopModeTransitionSource.UNKNOWN : desktopModeTransitionSourceValueOf;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public DesktopModeTransitionSource[] newArray(int i) {
                return new DesktopModeTransitionSource[i];
            }
        };
    }

    private DesktopModeTransitionSource(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DesktopModeTransitionSource valueOf(String str) {
        return (DesktopModeTransitionSource) Enum.valueOf(DesktopModeTransitionSource.class, str);
    }

    public static DesktopModeTransitionSource[] values() {
        return (DesktopModeTransitionSource[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(name());
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
