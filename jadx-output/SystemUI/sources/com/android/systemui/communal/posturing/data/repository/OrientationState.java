package com.android.systemui.communal.posturing.data.repository;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class OrientationState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OrientationState[] $VALUES;
    public static final OrientationState FACE_DOWN;
    public static final OrientationState FACE_UP;
    public static final OrientationState NONE;
    public static final OrientationState POSTURED_BOTTOM_EDGE;
    public static final OrientationState POSTURED_LEFT_EDGE;
    public static final OrientationState POSTURED_RIGHT_EDGE;
    public static final OrientationState POSTURED_TOP_EDGE;

    static {
        OrientationState orientationState = new OrientationState("NONE", 0);
        NONE = orientationState;
        OrientationState orientationState2 = new OrientationState("FACE_UP", 1);
        FACE_UP = orientationState2;
        OrientationState orientationState3 = new OrientationState("FACE_DOWN", 2);
        FACE_DOWN = orientationState3;
        OrientationState orientationState4 = new OrientationState("POSTURED_BOTTOM_EDGE", 3);
        POSTURED_BOTTOM_EDGE = orientationState4;
        OrientationState orientationState5 = new OrientationState("POSTURED_LEFT_EDGE", 4);
        POSTURED_LEFT_EDGE = orientationState5;
        OrientationState orientationState6 = new OrientationState("POSTURED_RIGHT_EDGE", 5);
        POSTURED_RIGHT_EDGE = orientationState6;
        OrientationState orientationState7 = new OrientationState("POSTURED_TOP_EDGE", 6);
        POSTURED_TOP_EDGE = orientationState7;
        OrientationState[] orientationStateArr = {orientationState, orientationState2, orientationState3, orientationState4, orientationState5, orientationState6, orientationState7};
        $VALUES = orientationStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(orientationStateArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static OrientationState valueOf(String str) {
        return (OrientationState) Enum.valueOf(OrientationState.class, str);
    }

    public static OrientationState[] values() {
        return (OrientationState[]) $VALUES.clone();
    }
}
