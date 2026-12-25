package com.oplus.keyguard.config;

import com.oplus.keyguard.CommonConstants;
import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ClockStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ClockStyle[] $VALUES;
    public static final Companion Companion;
    private final int index;
    public static final ClockStyle UNDEFINE = new ClockStyle("UNDEFINE", 0, -1);
    public static final ClockStyle CENTER_HORIZONTAL_SINGLE_CLOCK = new ClockStyle("CENTER_HORIZONTAL_SINGLE_CLOCK", 1, 0);
    public static final ClockStyle START_VERTICAL_SINGLE_CLOCK = new ClockStyle("START_VERTICAL_SINGLE_CLOCK", 2, 1);
    public static final ClockStyle START_HORIZONTAL_SINGLE_CLOCK = new ClockStyle("START_HORIZONTAL_SINGLE_CLOCK", 3, 2);
    public static final ClockStyle END_VERTICAL_SINGLE_CLOCK = new ClockStyle("END_VERTICAL_SINGLE_CLOCK", 4, 3);
    public static final ClockStyle END_HORIZONTAL_SINGLE_CLOCK = new ClockStyle("END_HORIZONTAL_SINGLE_CLOCK", 5, 4);
    public static final ClockStyle HORIZONTAL_DUAL_CLOCK = new ClockStyle("HORIZONTAL_DUAL_CLOCK", 6, 5);
    public static final ClockStyle VERTICAL_DUAL_CLOCK = new ClockStyle("VERTICAL_DUAL_CLOCK", 7, 6);
    public static final ClockStyle CENTER_VERTICAL_SINGLE_CLOCK = new ClockStyle("CENTER_VERTICAL_SINGLE_CLOCK", 8, 7);

    private static final /* synthetic */ ClockStyle[] $values() {
        return new ClockStyle[]{UNDEFINE, CENTER_HORIZONTAL_SINGLE_CLOCK, START_VERTICAL_SINGLE_CLOCK, START_HORIZONTAL_SINGLE_CLOCK, END_VERTICAL_SINGLE_CLOCK, END_HORIZONTAL_SINGLE_CLOCK, HORIZONTAL_DUAL_CLOCK, VERTICAL_DUAL_CLOCK, CENTER_VERTICAL_SINGLE_CLOCK};
    }

    static {
        ClockStyle[] clockStyleArr$values = $values();
        $VALUES = clockStyleArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(clockStyleArr$values);
        Companion = new Companion(null);
    }

    private ClockStyle(String str, int i, int i2) {
        this.index = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ClockStyle valueOf(String str) {
        return (ClockStyle) Enum.valueOf(ClockStyle.class, str);
    }

    public static ClockStyle[] values() {
        return (ClockStyle[]) $VALUES.clone();
    }

    public final int getIndex() {
        return this.index;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ClockStyle get(int i) {
            Object next;
            Iterator<E> it = ClockStyle.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((ClockStyle) next).getIndex() == i) {
                    break;
                }
            }
            ClockStyle clockStyle = (ClockStyle) next;
            return clockStyle == null ? CommonConstants.INSTANCE.getDEFAULT_CLOCK_STYLE() : clockStyle;
        }

        private Companion() {
        }
    }
}
