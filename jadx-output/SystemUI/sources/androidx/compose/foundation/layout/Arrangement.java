package androidx.compose.foundation.layout;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ClickableElement$$ExternalSyntheticOutline0;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class Arrangement {
    private static final HorizontalOrVertical Center;
    private static final HorizontalOrVertical SpaceAround;
    private static final HorizontalOrVertical SpaceBetween;
    private static final HorizontalOrVertical SpaceEvenly;
    public static final Arrangement INSTANCE = new Arrangement();
    private static final Horizontal Start = new Arrangement$Start$1();
    private static final Horizontal End = new Arrangement$End$1();
    private static final Vertical Top = new Arrangement$Top$1();
    private static final Vertical Bottom = new Arrangement$Bottom$1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Horizontal {
        void arrange(Density density, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2);

        /* renamed from: getSpacing-D9Ej5fM */
        default float mo390getSpacingD9Ej5fM() {
            return Dp.m4514constructorimpl(0.0f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public interface HorizontalOrVertical extends Horizontal, Vertical {
        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
        /* synthetic */ void arrange(Density density, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2);

        @Override // androidx.compose.foundation.layout.Arrangement.Vertical
        /* synthetic */ void arrange(Density density, int i, int[] iArr, int[] iArr2);

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
        /* renamed from: getSpacing-D9Ej5fM */
        default float mo390getSpacingD9Ej5fM() {
            return Dp.m4514constructorimpl(0.0f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public interface SpacingAlignmentCalculator {
        int align(int i, LayoutDirection layoutDirection);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public interface Vertical {
        void arrange(Density density, int i, int[] iArr, int[] iArr2);

        /* renamed from: getSpacing-D9Ej5fM */
        default float mo390getSpacingD9Ej5fM() {
            return Dp.m4514constructorimpl(0.0f);
        }
    }

    static {
        Arrangement$Center$1 arrangement$Center$1 = new Arrangement$Center$1();
        arrangement$Center$1.spacing = Dp.m4514constructorimpl(0.0f);
        VarHandle.storeStoreFence();
        Center = arrangement$Center$1;
        Arrangement$SpaceEvenly$1 arrangement$SpaceEvenly$1 = new Arrangement$SpaceEvenly$1();
        arrangement$SpaceEvenly$1.spacing = Dp.m4514constructorimpl(0.0f);
        VarHandle.storeStoreFence();
        SpaceEvenly = arrangement$SpaceEvenly$1;
        Arrangement$SpaceBetween$1 arrangement$SpaceBetween$1 = new Arrangement$SpaceBetween$1();
        arrangement$SpaceBetween$1.spacing = Dp.m4514constructorimpl(0.0f);
        VarHandle.storeStoreFence();
        SpaceBetween = arrangement$SpaceBetween$1;
        Arrangement$SpaceAround$1 arrangement$SpaceAround$1 = new Arrangement$SpaceAround$1();
        arrangement$SpaceAround$1.spacing = Dp.m4514constructorimpl(0.0f);
        VarHandle.storeStoreFence();
        SpaceAround = arrangement$SpaceAround$1;
    }

    public static /* synthetic */ void getBottom$annotations() {
    }

    public static /* synthetic */ void getCenter$annotations() {
    }

    public static /* synthetic */ void getEnd$annotations() {
    }

    public static /* synthetic */ void getSpaceAround$annotations() {
    }

    public static /* synthetic */ void getSpaceBetween$annotations() {
    }

    public static /* synthetic */ void getSpaceEvenly$annotations() {
    }

    public static /* synthetic */ void getStart$annotations() {
    }

    public static /* synthetic */ void getTop$annotations() {
    }

    public final Vertical aligned(Alignment.Vertical vertical) {
        float fM4514constructorimpl = Dp.m4514constructorimpl(0.0f);
        Arrangement$$ExternalSyntheticLambda1 arrangement$$ExternalSyntheticLambda1 = new Arrangement$$ExternalSyntheticLambda1(1);
        arrangement$$ExternalSyntheticLambda1.f$0 = vertical;
        VarHandle.storeStoreFence();
        return new SpacedAligned(fM4514constructorimpl, false, arrangement$$ExternalSyntheticLambda1);
    }

    public final Vertical getBottom() {
        return Bottom;
    }

    public final HorizontalOrVertical getCenter() {
        return Center;
    }

    public final Horizontal getEnd() {
        return End;
    }

    public final HorizontalOrVertical getSpaceAround() {
        return SpaceAround;
    }

    public final HorizontalOrVertical getSpaceBetween() {
        return SpaceBetween;
    }

    public final HorizontalOrVertical getSpaceEvenly() {
        return SpaceEvenly;
    }

    public final Horizontal getStart() {
        return Start;
    }

    public final Vertical getTop() {
        return Top;
    }

    public final void placeCenter$foundation_layout(int i, int[] iArr, int[] iArr2, boolean z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float f = (i - i3) / 2.0f;
        if (!z) {
            int length = iArr.length;
            int i5 = 0;
            while (i2 < length) {
                int i6 = iArr[i2];
                iArr2[i5] = Math.round(f);
                f += i6;
                i2++;
                i5++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i7 = iArr[length2];
            iArr2[length2] = Math.round(f);
            f += i7;
        }
    }

    public final void placeLeftOrTop$foundation_layout(int[] iArr, int[] iArr2, boolean z) {
        int i = 0;
        if (!z) {
            int length = iArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i < length) {
                int i4 = iArr[i];
                iArr2[i2] = i3;
                i3 += i4;
                i++;
                i2++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i5 = iArr[length2];
            iArr2[length2] = i;
            i += i5;
        }
    }

    public final void placeRightOrBottom$foundation_layout(int i, int[] iArr, int[] iArr2, boolean z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        int i5 = i - i3;
        if (!z) {
            int length = iArr.length;
            int i6 = 0;
            while (i2 < length) {
                int i7 = iArr[i2];
                iArr2[i6] = i5;
                i5 += i7;
                i2++;
                i6++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i8 = iArr[length2];
            iArr2[length2] = i5;
            i5 += i8;
        }
    }

    public final void placeSpaceAround$foundation_layout(int i, int[] iArr, int[] iArr2, boolean z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float length = !(iArr.length == 0) ? (i - i3) / iArr.length : 0.0f;
        float f = length / 2.0f;
        if (z) {
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i5 = iArr[length2];
                iArr2[length2] = Math.round(f);
                f += i5 + length;
            }
            return;
        }
        int length3 = iArr.length;
        int i6 = 0;
        while (i2 < length3) {
            int i7 = iArr[i2];
            iArr2[i6] = Math.round(f);
            f += i7 + length;
            i2++;
            i6++;
        }
    }

    public final void placeSpaceBetween$foundation_layout(int i, int[] iArr, int[] iArr2, boolean z) {
        if (iArr.length == 0) {
            return;
        }
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float fMax = (i - i3) / Math.max(ArraysKt___ArraysKt.getLastIndex(iArr), 1);
        float f = (z && iArr.length == 1) ? fMax : 0.0f;
        if (z) {
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i5 = iArr[length];
                iArr2[length] = Math.round(f);
                f += i5 + fMax;
            }
            return;
        }
        int length2 = iArr.length;
        int i6 = 0;
        while (i2 < length2) {
            int i7 = iArr[i2];
            iArr2[i6] = Math.round(f);
            f += i7 + fMax;
            i2++;
            i6++;
        }
    }

    public final void placeSpaceEvenly$foundation_layout(int i, int[] iArr, int[] iArr2, boolean z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float length = (i - i3) / (iArr.length + 1);
        if (z) {
            float f = length;
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i5 = iArr[length2];
                iArr2[length2] = Math.round(f);
                f += i5 + length;
            }
            return;
        }
        int length3 = iArr.length;
        float f2 = length;
        int i6 = 0;
        while (i2 < length3) {
            int i7 = iArr[i2];
            iArr2[i6] = Math.round(f2);
            f2 += i7 + length;
            i2++;
            i6++;
        }
    }

    /* renamed from: spacedBy-0680j_4, reason: not valid java name */
    public final HorizontalOrVertical m384spacedBy0680j_4(float f) {
        return new SpacedAligned(f, true, new Arrangement$$ExternalSyntheticLambda4());
    }

    /* renamed from: spacedBy-D5KLDUw, reason: not valid java name */
    public final Horizontal m385spacedByD5KLDUw(float f, Alignment.Horizontal horizontal) {
        Arrangement$$ExternalSyntheticLambda0 arrangement$$ExternalSyntheticLambda0 = new Arrangement$$ExternalSyntheticLambda0(0);
        arrangement$$ExternalSyntheticLambda0.f$0 = horizontal;
        VarHandle.storeStoreFence();
        return new SpacedAligned(f, true, arrangement$$ExternalSyntheticLambda0);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class Absolute {
        public static final Absolute INSTANCE = new Absolute();
        private static final Horizontal Left = new Arrangement$Absolute$Left$1();
        private static final Horizontal Center = new Arrangement$Absolute$Center$1();
        private static final Horizontal Right = new Arrangement$Absolute$Right$1();
        private static final Horizontal SpaceBetween = new Arrangement$Absolute$SpaceBetween$1();
        private static final Horizontal SpaceEvenly = new Arrangement$Absolute$SpaceEvenly$1();
        private static final Horizontal SpaceAround = new Arrangement$Absolute$SpaceAround$1();

        public static /* synthetic */ void getCenter$annotations() {
        }

        public static /* synthetic */ void getLeft$annotations() {
        }

        public static /* synthetic */ void getRight$annotations() {
        }

        public static /* synthetic */ void getSpaceAround$annotations() {
        }

        public static /* synthetic */ void getSpaceBetween$annotations() {
        }

        public static /* synthetic */ void getSpaceEvenly$annotations() {
        }

        public final Horizontal aligned(Alignment.Horizontal horizontal) {
            float fM4514constructorimpl = Dp.m4514constructorimpl(0.0f);
            Arrangement$$ExternalSyntheticLambda0 arrangement$$ExternalSyntheticLambda0 = new Arrangement$$ExternalSyntheticLambda0(2);
            arrangement$$ExternalSyntheticLambda0.f$0 = horizontal;
            VarHandle.storeStoreFence();
            return new SpacedAligned(fM4514constructorimpl, false, arrangement$$ExternalSyntheticLambda0);
        }

        public final Horizontal getCenter() {
            return Center;
        }

        public final Horizontal getLeft() {
            return Left;
        }

        public final Horizontal getRight() {
            return Right;
        }

        public final Horizontal getSpaceAround() {
            return SpaceAround;
        }

        public final Horizontal getSpaceBetween() {
            return SpaceBetween;
        }

        public final Horizontal getSpaceEvenly() {
            return SpaceEvenly;
        }

        /* renamed from: spacedBy-0680j_4, reason: not valid java name */
        public final HorizontalOrVertical m387spacedBy0680j_4(float f) {
            return new SpacedAligned(f, false, null);
        }

        /* renamed from: spacedBy-D5KLDUw, reason: not valid java name */
        public final Horizontal m388spacedByD5KLDUw(float f, Alignment.Horizontal horizontal) {
            Arrangement$$ExternalSyntheticLambda0 arrangement$$ExternalSyntheticLambda0 = new Arrangement$$ExternalSyntheticLambda0(3);
            arrangement$$ExternalSyntheticLambda0.f$0 = horizontal;
            VarHandle.storeStoreFence();
            return new SpacedAligned(f, false, arrangement$$ExternalSyntheticLambda0);
        }

        /* renamed from: spacedBy-D5KLDUw, reason: not valid java name */
        public final Vertical m389spacedByD5KLDUw(float f, Alignment.Vertical vertical) {
            Arrangement$$ExternalSyntheticLambda1 arrangement$$ExternalSyntheticLambda1 = new Arrangement$$ExternalSyntheticLambda1(2);
            arrangement$$ExternalSyntheticLambda1.f$0 = vertical;
            VarHandle.storeStoreFence();
            return new SpacedAligned(f, false, arrangement$$ExternalSyntheticLambda1);
        }
    }

    /* renamed from: spacedBy-D5KLDUw, reason: not valid java name */
    public final Vertical m386spacedByD5KLDUw(float f, Alignment.Vertical vertical) {
        Arrangement$$ExternalSyntheticLambda1 arrangement$$ExternalSyntheticLambda1 = new Arrangement$$ExternalSyntheticLambda1(0);
        arrangement$$ExternalSyntheticLambda1.f$0 = vertical;
        VarHandle.storeStoreFence();
        return new SpacedAligned(f, false, arrangement$$ExternalSyntheticLambda1);
    }

    public final Horizontal aligned(Alignment.Horizontal horizontal) {
        float fM4514constructorimpl = Dp.m4514constructorimpl(0.0f);
        Arrangement$$ExternalSyntheticLambda0 arrangement$$ExternalSyntheticLambda0 = new Arrangement$$ExternalSyntheticLambda0(1);
        arrangement$$ExternalSyntheticLambda0.f$0 = horizontal;
        VarHandle.storeStoreFence();
        return new SpacedAligned(fM4514constructorimpl, true, arrangement$$ExternalSyntheticLambda0);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class SpacedAligned implements HorizontalOrVertical {
        private final SpacingAlignmentCalculator alignment;
        public final boolean rtlMirror;
        public final float space;
        public final float spacing;

        public SpacedAligned(float f, boolean z, SpacingAlignmentCalculator spacingAlignmentCalculator) {
            this.space = f;
            this.rtlMirror = z;
            this.alignment = spacingAlignmentCalculator;
            this.spacing = f;
        }

        @Override // androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical, androidx.compose.foundation.layout.Arrangement.Horizontal
        public void arrange(Density density, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
            int i2;
            if (iArr.length == 0) {
                return;
            }
            int iMo233roundToPx0680j_4 = density.mo233roundToPx0680j_4(this.space);
            boolean z = this.rtlMirror && layoutDirection == LayoutDirection.Rtl;
            if (z) {
                int length = iArr.length;
                int i3 = 0;
                int iMin = 0;
                int i4 = 0;
                while (i3 < length) {
                    int iMax = Math.max(0, i - iArr[i3]);
                    iArr2[i4] = iMax;
                    iMin = Math.min(iMo233roundToPx0680j_4, iMax);
                    i = iArr2[i4] - iMin;
                    i3++;
                    i4++;
                }
                i2 = i + iMin;
            } else {
                int length2 = iArr.length;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                while (i5 < length2) {
                    int i9 = iArr[i5];
                    int iMin2 = Math.min(i6, i - i9);
                    iArr2[i8] = iMin2;
                    int iMin3 = Math.min(iMo233roundToPx0680j_4, (i - iMin2) - i9);
                    int i10 = iArr2[i8] + i9 + iMin3;
                    i5++;
                    i7 = iMin3;
                    i6 = i10;
                    i8++;
                }
                i2 = i - (i6 - i7);
            }
            SpacingAlignmentCalculator spacingAlignmentCalculator = this.alignment;
            if (spacingAlignmentCalculator == null || i2 <= 0) {
                return;
            }
            int iAlign = spacingAlignmentCalculator.align(i2, layoutDirection);
            if (z) {
                iAlign -= i2;
            }
            if (iAlign != 0) {
                int length3 = iArr2.length;
                for (int i11 = 0; i11 < length3; i11++) {
                    iArr2[i11] = iArr2[i11] + iAlign;
                }
            }
        }

        public final SpacingAlignmentCalculator component3() {
            return this.alignment;
        }

        /* renamed from: copy-8Feqmps, reason: not valid java name */
        public final SpacedAligned m391copy8Feqmps(float f, boolean z, SpacingAlignmentCalculator spacingAlignmentCalculator) {
            return new SpacedAligned(f, z, spacingAlignmentCalculator);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SpacedAligned)) {
                return false;
            }
            SpacedAligned spacedAligned = (SpacedAligned) obj;
            return Dp.m4515equalsimpl0(this.space, spacedAligned.space) && this.rtlMirror == spacedAligned.rtlMirror && Intrinsics.areEqual(this.alignment, spacedAligned.alignment);
        }

        public final SpacingAlignmentCalculator getAlignment() {
            return this.alignment;
        }

        public final boolean getRtlMirror() {
            return this.rtlMirror;
        }

        /* renamed from: getSpace-D9Ej5fM, reason: not valid java name */
        public final float m392getSpaceD9Ej5fM() {
            return this.space;
        }

        @Override // androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical, androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
        /* renamed from: getSpacing-D9Ej5fM */
        public float mo390getSpacingD9Ej5fM() {
            return this.spacing;
        }

        public final int hashCode() {
            Dp.Companion companion = Dp.Companion;
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(Float.hashCode(this.space) * 31, 31, this.rtlMirror);
            SpacingAlignmentCalculator spacingAlignmentCalculator = this.alignment;
            return iM + (spacingAlignmentCalculator == null ? 0 : spacingAlignmentCalculator.hashCode());
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.rtlMirror ? "" : "Absolute");
            sb.append("Arrangement#spacedAligned(");
            ClickableElement$$ExternalSyntheticOutline0.m(this.space, ", ", sb);
            sb.append(this.alignment);
            sb.append(')');
            return sb.toString();
        }

        @Override // androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical, androidx.compose.foundation.layout.Arrangement.Vertical
        public void arrange(Density density, int i, int[] iArr, int[] iArr2) {
            arrange(density, i, iArr, LayoutDirection.Ltr, iArr2);
        }
    }
}
