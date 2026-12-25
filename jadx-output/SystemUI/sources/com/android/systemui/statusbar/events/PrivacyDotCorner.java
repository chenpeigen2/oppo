package com.android.systemui.statusbar.events;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PrivacyDotCorner {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PrivacyDotCorner[] $VALUES;
    public static final PrivacyDotCorner BottomLeft;
    public static final PrivacyDotCorner BottomRight;
    public static final PrivacyDotCorner TopLeft;
    public static final PrivacyDotCorner TopRight;
    private final int alignedBound1;
    private final int alignedBound2;
    private final int gravity;
    private final int index;
    private final int innerGravity;
    private final String title;

    static {
        PrivacyDotCorner privacyDotCorner = new PrivacyDotCorner(0, 0, 51, 21, 1, 0, "TopLeft", "TopLeft");
        TopLeft = privacyDotCorner;
        PrivacyDotCorner privacyDotCorner2 = new PrivacyDotCorner(1, 1, 53, 19, 1, 2, "TopRight", "TopRight");
        TopRight = privacyDotCorner2;
        PrivacyDotCorner privacyDotCorner3 = new PrivacyDotCorner(2, 2, 85, 21, 3, 2, "BottomRight", "BottomRight");
        BottomRight = privacyDotCorner3;
        PrivacyDotCorner privacyDotCorner4 = new PrivacyDotCorner(3, 3, 83, 19, 3, 0, "BottomLeft", "BottomLeft");
        BottomLeft = privacyDotCorner4;
        PrivacyDotCorner[] privacyDotCornerArr = {privacyDotCorner, privacyDotCorner2, privacyDotCorner3, privacyDotCorner4};
        $VALUES = privacyDotCornerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(privacyDotCornerArr);
    }

    public PrivacyDotCorner(int i, int i2, int i3, int i4, int i5, int i6, String str, String str2) {
        this.index = i2;
        this.gravity = i3;
        this.innerGravity = i4;
        this.title = str2;
        this.alignedBound1 = i5;
        this.alignedBound2 = i6;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PrivacyDotCorner valueOf(String str) {
        return (PrivacyDotCorner) Enum.valueOf(PrivacyDotCorner.class, str);
    }

    public static PrivacyDotCorner[] values() {
        return (PrivacyDotCorner[]) $VALUES.clone();
    }

    public final int getAlignedBound1() {
        return this.alignedBound1;
    }

    public final int getAlignedBound2() {
        return this.alignedBound2;
    }

    public final int getGravity() {
        return this.gravity;
    }

    public final int getIndex() {
        return this.index;
    }

    public final int getInnerGravity() {
        return this.innerGravity;
    }

    public final String getTitle() {
        return this.title;
    }
}
