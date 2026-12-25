package com.coui.component.responsiveui.span;

import com.coui.component.responsiveui.unit.Dp;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SpanUtil {
    public static final Companion Companion = new Companion(null);
    private static final Dp DEFAULT_BASE_WIDTH = new Dp(360.0f);
    public static final int DEFAULT_COLUMNS_PER_SPAN = 4;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public static /* synthetic */ float calculateGapBetweenSpans$default(Companion companion, int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
            if ((i6 & 16) != 0) {
                i5 = 1;
            }
            return companion.calculateGapBetweenSpans(i, i2, i3, i4, i5);
        }

        public static /* synthetic */ int calculateSpanCount$default(Companion companion, Dp dp, int i, Dp dp2, int i2, int i3, Object obj) {
            if ((i3 & 8) != 0) {
                i2 = i;
            }
            return companion.calculateSpanCount(dp, i, dp2, i2);
        }

        public final float calculateGapBetweenSpans(int i, int i2, int i3, int i4, int i5) {
            if (i2 <= 1) {
                Path$$ExternalSyntheticBUOutline0.m("spanCounts must be greater than 1");
                return 0.0f;
            }
            if (i5 < 0) {
                Path$$ExternalSyntheticBUOutline0.m("minGap must be equal or greater than 0");
                return 0.0f;
            }
            float f = ((i - (i4 * 2)) - (i3 * i2)) / (i2 - 1.0f);
            float f2 = i5;
            return f < f2 ? f2 : f;
        }

        public final int calculateSpanCount(int i, int i2) {
            if (i <= 0) {
                Path$$ExternalSyntheticBUOutline0.m("totalColumns must be positive");
                return 0;
            }
            if (i2 <= 0) {
                Path$$ExternalSyntheticBUOutline0.m("columnsPerSpan must be positive");
                return 0;
            }
            if (i2 <= i) {
                return i / i2;
            }
            Path$$ExternalSyntheticBUOutline0.m("totalColumns must be equal or greater than columnsPerSpan");
            return 0;
        }

        public final Dp getDEFAULT_BASE_WIDTH() {
            return SpanUtil.DEFAULT_BASE_WIDTH;
        }

        public final int calculateSpanCount(Dp dp, int i, Dp dp2, int i2) {
            if (i >= 1) {
                int value = (int) (dp2.div(dp).getValue() * i);
                return value < i2 ? i2 : value;
            }
            Path$$ExternalSyntheticBUOutline0.m("spanCountPerBaseWidth must be equal or greater than 1");
            return 0;
        }
    }
}
