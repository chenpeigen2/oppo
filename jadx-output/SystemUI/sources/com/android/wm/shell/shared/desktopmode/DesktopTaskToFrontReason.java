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
public final class DesktopTaskToFrontReason implements Parcelable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DesktopTaskToFrontReason[] $VALUES;
    public static final Parcelable.Creator<DesktopTaskToFrontReason> CREATOR;
    public static final Companion Companion;
    public static final DesktopTaskToFrontReason UNKNOWN = new DesktopTaskToFrontReason("UNKNOWN", 0);
    public static final DesktopTaskToFrontReason TASKBAR_TAP = new DesktopTaskToFrontReason("TASKBAR_TAP", 1);
    public static final DesktopTaskToFrontReason ALT_TAB = new DesktopTaskToFrontReason("ALT_TAB", 2);
    public static final DesktopTaskToFrontReason TASKBAR_MANAGE_WINDOW = new DesktopTaskToFrontReason("TASKBAR_MANAGE_WINDOW", 3);

    private static final /* synthetic */ DesktopTaskToFrontReason[] $values() {
        return new DesktopTaskToFrontReason[]{UNKNOWN, TASKBAR_TAP, ALT_TAB, TASKBAR_MANAGE_WINDOW};
    }

    static {
        DesktopTaskToFrontReason[] desktopTaskToFrontReasonArr$values = $values();
        $VALUES = desktopTaskToFrontReasonArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(desktopTaskToFrontReasonArr$values);
        Companion = new Companion(null);
        CREATOR = new Parcelable.Creator<DesktopTaskToFrontReason>() { // from class: com.android.wm.shell.shared.desktopmode.DesktopTaskToFrontReason$Companion$CREATOR$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public DesktopTaskToFrontReason createFromParcel(Parcel parcel) {
                DesktopTaskToFrontReason desktopTaskToFrontReasonValueOf;
                String string = parcel.readString();
                return (string == null || (desktopTaskToFrontReasonValueOf = DesktopTaskToFrontReason.valueOf(string)) == null) ? DesktopTaskToFrontReason.UNKNOWN : desktopTaskToFrontReasonValueOf;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public DesktopTaskToFrontReason[] newArray(int i) {
                return new DesktopTaskToFrontReason[i];
            }
        };
    }

    private DesktopTaskToFrontReason(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DesktopTaskToFrontReason valueOf(String str) {
        return (DesktopTaskToFrontReason) Enum.valueOf(DesktopTaskToFrontReason.class, str);
    }

    public static DesktopTaskToFrontReason[] values() {
        return (DesktopTaskToFrontReason[]) $VALUES.clone();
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
