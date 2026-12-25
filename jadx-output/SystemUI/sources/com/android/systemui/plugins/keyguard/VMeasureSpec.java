package com.android.systemui.plugins.keyguard;

import android.view.View;
import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class VMeasureSpec {
    public static final Companion Companion;
    private static final int UNSPECIFIED;
    private final int spec;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Mode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Mode[] $VALUES;
        private final int value;
        public static final Mode UNSPECIFIED = new Mode("UNSPECIFIED", 0, 0);
        public static final Mode EXACTLY = new Mode("EXACTLY", 1, 1073741824);
        public static final Mode AT_MOST = new Mode("AT_MOST", 2, Integer.MIN_VALUE);

        private static final /* synthetic */ Mode[] $values() {
            return new Mode[]{UNSPECIFIED, EXACTLY, AT_MOST};
        }

        static {
            Mode[] modeArr$values = $values();
            $VALUES = modeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(modeArr$values);
        }

        private Mode(String str, int i, int i2) {
            this.value = i2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Mode valueOf(String str) {
            return (Mode) Enum.valueOf(Mode.class, str);
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    static {
        Companion companion = new Companion(null);
        Companion = companion;
        UNSPECIFIED = companion.m6207unspecifiedb8jBaPM(0);
    }

    private /* synthetic */ VMeasureSpec(int i) {
        this.spec = i;
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ VMeasureSpec m6193boximpl(int i) {
        return new VMeasureSpec(i);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static int m6196constructorimpl(int i, Mode mode) {
        return m6195constructorimpl(i, mode.getValue());
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m6197equalsimpl(int i, Object obj) {
        return (obj instanceof VMeasureSpec) && i == ((VMeasureSpec) obj).m6203unboximpl();
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m6198equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* renamed from: getMode-impl, reason: not valid java name */
    public static final Mode m6199getModeimpl(int i) {
        Object next;
        int mode = View.MeasureSpec.getMode(i);
        Iterator<E> it = Mode.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Mode) next).getValue() == mode) {
                break;
            }
        }
        Mode mode2 = (Mode) next;
        return mode2 == null ? Mode.UNSPECIFIED : mode2;
    }

    /* renamed from: getSize-impl, reason: not valid java name */
    public static final int m6200getSizeimpl(int i) {
        return View.MeasureSpec.getSize(i);
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m6201hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m6202toStringimpl(int i) {
        return "Size=" + m6200getSizeimpl(i) + "; Mode=" + m6199getModeimpl(i);
    }

    public boolean equals(Object obj) {
        return m6197equalsimpl(this.spec, obj);
    }

    public final int getSpec() {
        return this.spec;
    }

    public int hashCode() {
        return m6201hashCodeimpl(this.spec);
    }

    public String toString() {
        return m6202toStringimpl(this.spec);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m6203unboximpl() {
        return this.spec;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: atMost-b8jBaPM, reason: not valid java name */
        public final int m6204atMostb8jBaPM(int i) {
            return VMeasureSpec.m6196constructorimpl(i, Mode.AT_MOST);
        }

        /* renamed from: exactly-b8jBaPM, reason: not valid java name */
        public final int m6205exactlyb8jBaPM(int i) {
            return VMeasureSpec.m6196constructorimpl(i, Mode.EXACTLY);
        }

        /* renamed from: getUNSPECIFIED-2DIzJS0, reason: not valid java name */
        public final int m6206getUNSPECIFIED2DIzJS0() {
            return VMeasureSpec.UNSPECIFIED;
        }

        /* renamed from: unspecified-b8jBaPM, reason: not valid java name */
        public final int m6207unspecifiedb8jBaPM(int i) {
            return VMeasureSpec.m6196constructorimpl(i, Mode.UNSPECIFIED);
        }

        private Companion() {
        }
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static int m6194constructorimpl(int i) {
        return i;
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static int m6195constructorimpl(int i, int i2) {
        return m6194constructorimpl(View.MeasureSpec.makeMeasureSpec(i, i2));
    }
}
