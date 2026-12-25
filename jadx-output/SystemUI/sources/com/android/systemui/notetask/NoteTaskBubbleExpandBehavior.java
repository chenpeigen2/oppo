package com.android.systemui.notetask;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NoteTaskBubbleExpandBehavior implements Parcelable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NoteTaskBubbleExpandBehavior[] $VALUES;
    public static final CREATOR CREATOR;
    public static final NoteTaskBubbleExpandBehavior DEFAULT;
    public static final NoteTaskBubbleExpandBehavior KEEP_IF_EXPANDED;

    static {
        NoteTaskBubbleExpandBehavior noteTaskBubbleExpandBehavior = new NoteTaskBubbleExpandBehavior("DEFAULT", 0);
        DEFAULT = noteTaskBubbleExpandBehavior;
        NoteTaskBubbleExpandBehavior noteTaskBubbleExpandBehavior2 = new NoteTaskBubbleExpandBehavior("KEEP_IF_EXPANDED", 1);
        KEEP_IF_EXPANDED = noteTaskBubbleExpandBehavior2;
        NoteTaskBubbleExpandBehavior[] noteTaskBubbleExpandBehaviorArr = {noteTaskBubbleExpandBehavior, noteTaskBubbleExpandBehavior2};
        $VALUES = noteTaskBubbleExpandBehaviorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(noteTaskBubbleExpandBehaviorArr);
        CREATOR = new CREATOR();
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static NoteTaskBubbleExpandBehavior valueOf(String str) {
        return (NoteTaskBubbleExpandBehavior) Enum.valueOf(NoteTaskBubbleExpandBehavior.class, str);
    }

    public static NoteTaskBubbleExpandBehavior[] values() {
        return (NoteTaskBubbleExpandBehavior[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(name());
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CREATOR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public NoteTaskBubbleExpandBehavior createFromParcel(Parcel parcel) {
            String string;
            NoteTaskBubbleExpandBehavior noteTaskBubbleExpandBehaviorValueOf;
            return (parcel == null || (string = parcel.readString()) == null || (noteTaskBubbleExpandBehaviorValueOf = NoteTaskBubbleExpandBehavior.valueOf(string)) == null) ? NoteTaskBubbleExpandBehavior.DEFAULT : noteTaskBubbleExpandBehaviorValueOf;
        }

        @Override // android.os.Parcelable.Creator
        public NoteTaskBubbleExpandBehavior[] newArray(int i) {
            return new NoteTaskBubbleExpandBehavior[i];
        }
    }
}
