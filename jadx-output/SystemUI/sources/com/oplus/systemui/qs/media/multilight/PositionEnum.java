package com.oplus.systemui.qs.media.multilight;

import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PositionEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PositionEnum[] $VALUES;
    public static final PositionEnum BOTTOM;
    public static final Companion Companion;
    public static final PositionEnum DEFAULT;
    public static final PositionEnum LEFT;
    public static final PositionEnum RIGHT;
    public static final PositionEnum SPECIFIED;
    public static final PositionEnum TOP;
    private final int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
        public final PositionEnum fromMultiLightValue(int i) {
            return (i == PositionEnum.LEFT.getValue() || i == PositionEnum.TOP.getValue() || i == PositionEnum.RIGHT.getValue() || i == PositionEnum.BOTTOM.getValue()) ? fromProtocolValue(i) : PositionEnum.DEFAULT;
        }

        public final PositionEnum fromProtocolValue(int i) {
            Object next;
            Iterator<E> it = PositionEnum.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((PositionEnum) next).getValue() == i) {
                    break;
                }
            }
            PositionEnum positionEnum = (PositionEnum) next;
            return positionEnum == null ? PositionEnum.DEFAULT : positionEnum;
        }
    }

    static {
        PositionEnum positionEnum = new PositionEnum("DEFAULT", 0, -1);
        DEFAULT = positionEnum;
        PositionEnum positionEnum2 = new PositionEnum("LEFT", 1, 0);
        LEFT = positionEnum2;
        PositionEnum positionEnum3 = new PositionEnum("TOP", 2, 1);
        TOP = positionEnum3;
        PositionEnum positionEnum4 = new PositionEnum("RIGHT", 3, 2);
        RIGHT = positionEnum4;
        PositionEnum positionEnum5 = new PositionEnum("BOTTOM", 4, 3);
        BOTTOM = positionEnum5;
        PositionEnum positionEnum6 = new PositionEnum("SPECIFIED", 5, 4);
        SPECIFIED = positionEnum6;
        PositionEnum[] positionEnumArr = {positionEnum, positionEnum2, positionEnum3, positionEnum4, positionEnum5, positionEnum6};
        $VALUES = positionEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(positionEnumArr);
        Companion = new Companion();
    }

    public PositionEnum(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PositionEnum valueOf(String str) {
        return (PositionEnum) Enum.valueOf(PositionEnum.class, str);
    }

    public static PositionEnum[] values() {
        return (PositionEnum[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
