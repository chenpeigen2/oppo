package com.android.systemui.communal.shared.model;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface CommunalContentSize {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final CommunalContentSize fixedThirdOrResponsiveSize() {
            return toSize(FixedSize.THIRD.getSpan());
        }

        public final CommunalContentSize toSize(int i) {
            return Responsive.m5599boximpl(i);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Deprecated
    public final class FixedSize implements CommunalContentSize {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FixedSize[] $VALUES;
        public static final FixedSize FULL;
        public static final FixedSize HALF;
        public static final FixedSize THIRD;
        private final int span;

        static {
            FixedSize fixedSize = new FixedSize("FULL", 0, 6);
            FULL = fixedSize;
            FixedSize fixedSize2 = new FixedSize("HALF", 1, 3);
            HALF = fixedSize2;
            FixedSize fixedSize3 = new FixedSize("THIRD", 2, 2);
            THIRD = fixedSize3;
            FixedSize[] fixedSizeArr = {fixedSize, fixedSize2, fixedSize3};
            $VALUES = fixedSizeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(fixedSizeArr);
        }

        public FixedSize(String str, int i, int i2) {
            this.span = i2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static FixedSize valueOf(String str) {
            return (FixedSize) Enum.valueOf(FixedSize.class, str);
        }

        public static FixedSize[] values() {
            return (FixedSize[]) $VALUES.clone();
        }

        @Override // com.android.systemui.communal.shared.model.CommunalContentSize
        public int getSpan() {
            return this.span;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Responsive implements CommunalContentSize {
        public int span;

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ Responsive m5599boximpl(int i) {
            Responsive responsive = new Responsive();
            responsive.span = i;
            VarHandle.storeStoreFence();
            return responsive;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof Responsive) && this.span == ((Responsive) obj).span;
        }

        @Override // com.android.systemui.communal.shared.model.CommunalContentSize
        public int getSpan() {
            return this.span;
        }

        public final int hashCode() {
            return Integer.hashCode(this.span);
        }

        public final String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.span, "Responsive(span=", ")");
        }
    }

    int getSpan();
}
