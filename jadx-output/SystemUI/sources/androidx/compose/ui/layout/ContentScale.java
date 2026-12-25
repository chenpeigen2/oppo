package androidx.compose.ui.layout;

import androidx.compose.ui.layout.ScaleFactor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface ContentScale {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        private static final ContentScale Crop;
        private static final ContentScale FillBounds;
        private static final ContentScale FillHeight;
        private static final ContentScale FillWidth;
        private static final ContentScale Fit;
        private static final ContentScale Inside;
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final FixedScale None = new FixedScale(1.0f);

        static {
            final int i = 1;
            Crop = new ContentScale() { // from class: androidx.compose.ui.layout.ContentScale$Companion$Fit$1
                @Override // androidx.compose.ui.layout.ContentScale
                /* renamed from: computeScaleFactor-H7hwNQA */
                public final long mo3823computeScaleFactorH7hwNQA(long j, long j2) {
                    switch (i) {
                        case 0:
                            float fMin = Math.min(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
                            long jFloatToRawIntBits = (Float.floatToRawIntBits(fMin) << 32) | (Float.floatToRawIntBits(fMin) & 4294967295L);
                            ScaleFactor.Companion companion = ScaleFactor.Companion;
                            return jFloatToRawIntBits;
                        case 1:
                            float fMax = Math.max(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
                            long jFloatToRawIntBits2 = (Float.floatToRawIntBits(fMax) << 32) | (Float.floatToRawIntBits(fMax) & 4294967295L);
                            ScaleFactor.Companion companion2 = ScaleFactor.Companion;
                            return jFloatToRawIntBits2;
                        case 2:
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L));
                            long jFloatToRawIntBits3 = (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
                            ScaleFactor.Companion companion3 = ScaleFactor.Companion;
                            return jFloatToRawIntBits3;
                        case 3:
                            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L));
                            long jFloatToRawIntBits4 = (Float.floatToRawIntBits(fIntBitsToFloat3) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat3) & 4294967295L);
                            ScaleFactor.Companion companion4 = ScaleFactor.Companion;
                            return jFloatToRawIntBits4;
                        case 4:
                            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
                            long jFloatToRawIntBits5 = (Float.floatToRawIntBits(fIntBitsToFloat4) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat4) & 4294967295L);
                            ScaleFactor.Companion companion5 = ScaleFactor.Companion;
                            return jFloatToRawIntBits5;
                        default:
                            if (Float.intBitsToFloat((int) (j >> 32)) <= Float.intBitsToFloat((int) (j2 >> 32)) && Float.intBitsToFloat((int) (j & 4294967295L)) <= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
                                long jFloatToRawIntBits6 = (Float.floatToRawIntBits(1.0f) << 32) | (Float.floatToRawIntBits(1.0f) & 4294967295L);
                                ScaleFactor.Companion companion6 = ScaleFactor.Companion;
                                return jFloatToRawIntBits6;
                            }
                            float fMin2 = Math.min(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
                            long jFloatToRawIntBits7 = (Float.floatToRawIntBits(fMin2) << 32) | (Float.floatToRawIntBits(fMin2) & 4294967295L);
                            ScaleFactor.Companion companion7 = ScaleFactor.Companion;
                            return jFloatToRawIntBits7;
                    }
                }
            };
            final int i2 = 0;
            Fit = new ContentScale() { // from class: androidx.compose.ui.layout.ContentScale$Companion$Fit$1
                @Override // androidx.compose.ui.layout.ContentScale
                /* renamed from: computeScaleFactor-H7hwNQA */
                public final long mo3823computeScaleFactorH7hwNQA(long j, long j2) {
                    switch (i2) {
                        case 0:
                            float fMin = Math.min(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
                            long jFloatToRawIntBits = (Float.floatToRawIntBits(fMin) << 32) | (Float.floatToRawIntBits(fMin) & 4294967295L);
                            ScaleFactor.Companion companion = ScaleFactor.Companion;
                            return jFloatToRawIntBits;
                        case 1:
                            float fMax = Math.max(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
                            long jFloatToRawIntBits2 = (Float.floatToRawIntBits(fMax) << 32) | (Float.floatToRawIntBits(fMax) & 4294967295L);
                            ScaleFactor.Companion companion2 = ScaleFactor.Companion;
                            return jFloatToRawIntBits2;
                        case 2:
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L));
                            long jFloatToRawIntBits3 = (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
                            ScaleFactor.Companion companion3 = ScaleFactor.Companion;
                            return jFloatToRawIntBits3;
                        case 3:
                            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L));
                            long jFloatToRawIntBits4 = (Float.floatToRawIntBits(fIntBitsToFloat3) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat3) & 4294967295L);
                            ScaleFactor.Companion companion4 = ScaleFactor.Companion;
                            return jFloatToRawIntBits4;
                        case 4:
                            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
                            long jFloatToRawIntBits5 = (Float.floatToRawIntBits(fIntBitsToFloat4) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat4) & 4294967295L);
                            ScaleFactor.Companion companion5 = ScaleFactor.Companion;
                            return jFloatToRawIntBits5;
                        default:
                            if (Float.intBitsToFloat((int) (j >> 32)) <= Float.intBitsToFloat((int) (j2 >> 32)) && Float.intBitsToFloat((int) (j & 4294967295L)) <= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
                                long jFloatToRawIntBits6 = (Float.floatToRawIntBits(1.0f) << 32) | (Float.floatToRawIntBits(1.0f) & 4294967295L);
                                ScaleFactor.Companion companion6 = ScaleFactor.Companion;
                                return jFloatToRawIntBits6;
                            }
                            float fMin2 = Math.min(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
                            long jFloatToRawIntBits7 = (Float.floatToRawIntBits(fMin2) << 32) | (Float.floatToRawIntBits(fMin2) & 4294967295L);
                            ScaleFactor.Companion companion7 = ScaleFactor.Companion;
                            return jFloatToRawIntBits7;
                    }
                }
            };
            final int i3 = 3;
            FillHeight = new ContentScale() { // from class: androidx.compose.ui.layout.ContentScale$Companion$Fit$1
                @Override // androidx.compose.ui.layout.ContentScale
                /* renamed from: computeScaleFactor-H7hwNQA */
                public final long mo3823computeScaleFactorH7hwNQA(long j, long j2) {
                    switch (i3) {
                        case 0:
                            float fMin = Math.min(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
                            long jFloatToRawIntBits = (Float.floatToRawIntBits(fMin) << 32) | (Float.floatToRawIntBits(fMin) & 4294967295L);
                            ScaleFactor.Companion companion = ScaleFactor.Companion;
                            return jFloatToRawIntBits;
                        case 1:
                            float fMax = Math.max(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
                            long jFloatToRawIntBits2 = (Float.floatToRawIntBits(fMax) << 32) | (Float.floatToRawIntBits(fMax) & 4294967295L);
                            ScaleFactor.Companion companion2 = ScaleFactor.Companion;
                            return jFloatToRawIntBits2;
                        case 2:
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L));
                            long jFloatToRawIntBits3 = (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
                            ScaleFactor.Companion companion3 = ScaleFactor.Companion;
                            return jFloatToRawIntBits3;
                        case 3:
                            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L));
                            long jFloatToRawIntBits4 = (Float.floatToRawIntBits(fIntBitsToFloat3) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat3) & 4294967295L);
                            ScaleFactor.Companion companion4 = ScaleFactor.Companion;
                            return jFloatToRawIntBits4;
                        case 4:
                            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
                            long jFloatToRawIntBits5 = (Float.floatToRawIntBits(fIntBitsToFloat4) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat4) & 4294967295L);
                            ScaleFactor.Companion companion5 = ScaleFactor.Companion;
                            return jFloatToRawIntBits5;
                        default:
                            if (Float.intBitsToFloat((int) (j >> 32)) <= Float.intBitsToFloat((int) (j2 >> 32)) && Float.intBitsToFloat((int) (j & 4294967295L)) <= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
                                long jFloatToRawIntBits6 = (Float.floatToRawIntBits(1.0f) << 32) | (Float.floatToRawIntBits(1.0f) & 4294967295L);
                                ScaleFactor.Companion companion6 = ScaleFactor.Companion;
                                return jFloatToRawIntBits6;
                            }
                            float fMin2 = Math.min(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
                            long jFloatToRawIntBits7 = (Float.floatToRawIntBits(fMin2) << 32) | (Float.floatToRawIntBits(fMin2) & 4294967295L);
                            ScaleFactor.Companion companion7 = ScaleFactor.Companion;
                            return jFloatToRawIntBits7;
                    }
                }
            };
            final int i4 = 4;
            FillWidth = new ContentScale() { // from class: androidx.compose.ui.layout.ContentScale$Companion$Fit$1
                @Override // androidx.compose.ui.layout.ContentScale
                /* renamed from: computeScaleFactor-H7hwNQA */
                public final long mo3823computeScaleFactorH7hwNQA(long j, long j2) {
                    switch (i4) {
                        case 0:
                            float fMin = Math.min(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
                            long jFloatToRawIntBits = (Float.floatToRawIntBits(fMin) << 32) | (Float.floatToRawIntBits(fMin) & 4294967295L);
                            ScaleFactor.Companion companion = ScaleFactor.Companion;
                            return jFloatToRawIntBits;
                        case 1:
                            float fMax = Math.max(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
                            long jFloatToRawIntBits2 = (Float.floatToRawIntBits(fMax) << 32) | (Float.floatToRawIntBits(fMax) & 4294967295L);
                            ScaleFactor.Companion companion2 = ScaleFactor.Companion;
                            return jFloatToRawIntBits2;
                        case 2:
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L));
                            long jFloatToRawIntBits3 = (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
                            ScaleFactor.Companion companion3 = ScaleFactor.Companion;
                            return jFloatToRawIntBits3;
                        case 3:
                            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L));
                            long jFloatToRawIntBits4 = (Float.floatToRawIntBits(fIntBitsToFloat3) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat3) & 4294967295L);
                            ScaleFactor.Companion companion4 = ScaleFactor.Companion;
                            return jFloatToRawIntBits4;
                        case 4:
                            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
                            long jFloatToRawIntBits5 = (Float.floatToRawIntBits(fIntBitsToFloat4) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat4) & 4294967295L);
                            ScaleFactor.Companion companion5 = ScaleFactor.Companion;
                            return jFloatToRawIntBits5;
                        default:
                            if (Float.intBitsToFloat((int) (j >> 32)) <= Float.intBitsToFloat((int) (j2 >> 32)) && Float.intBitsToFloat((int) (j & 4294967295L)) <= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
                                long jFloatToRawIntBits6 = (Float.floatToRawIntBits(1.0f) << 32) | (Float.floatToRawIntBits(1.0f) & 4294967295L);
                                ScaleFactor.Companion companion6 = ScaleFactor.Companion;
                                return jFloatToRawIntBits6;
                            }
                            float fMin2 = Math.min(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
                            long jFloatToRawIntBits7 = (Float.floatToRawIntBits(fMin2) << 32) | (Float.floatToRawIntBits(fMin2) & 4294967295L);
                            ScaleFactor.Companion companion7 = ScaleFactor.Companion;
                            return jFloatToRawIntBits7;
                    }
                }
            };
            final int i5 = 5;
            Inside = new ContentScale() { // from class: androidx.compose.ui.layout.ContentScale$Companion$Fit$1
                @Override // androidx.compose.ui.layout.ContentScale
                /* renamed from: computeScaleFactor-H7hwNQA */
                public final long mo3823computeScaleFactorH7hwNQA(long j, long j2) {
                    switch (i5) {
                        case 0:
                            float fMin = Math.min(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
                            long jFloatToRawIntBits = (Float.floatToRawIntBits(fMin) << 32) | (Float.floatToRawIntBits(fMin) & 4294967295L);
                            ScaleFactor.Companion companion = ScaleFactor.Companion;
                            return jFloatToRawIntBits;
                        case 1:
                            float fMax = Math.max(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
                            long jFloatToRawIntBits2 = (Float.floatToRawIntBits(fMax) << 32) | (Float.floatToRawIntBits(fMax) & 4294967295L);
                            ScaleFactor.Companion companion2 = ScaleFactor.Companion;
                            return jFloatToRawIntBits2;
                        case 2:
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L));
                            long jFloatToRawIntBits3 = (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
                            ScaleFactor.Companion companion3 = ScaleFactor.Companion;
                            return jFloatToRawIntBits3;
                        case 3:
                            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L));
                            long jFloatToRawIntBits4 = (Float.floatToRawIntBits(fIntBitsToFloat3) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat3) & 4294967295L);
                            ScaleFactor.Companion companion4 = ScaleFactor.Companion;
                            return jFloatToRawIntBits4;
                        case 4:
                            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
                            long jFloatToRawIntBits5 = (Float.floatToRawIntBits(fIntBitsToFloat4) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat4) & 4294967295L);
                            ScaleFactor.Companion companion5 = ScaleFactor.Companion;
                            return jFloatToRawIntBits5;
                        default:
                            if (Float.intBitsToFloat((int) (j >> 32)) <= Float.intBitsToFloat((int) (j2 >> 32)) && Float.intBitsToFloat((int) (j & 4294967295L)) <= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
                                long jFloatToRawIntBits6 = (Float.floatToRawIntBits(1.0f) << 32) | (Float.floatToRawIntBits(1.0f) & 4294967295L);
                                ScaleFactor.Companion companion6 = ScaleFactor.Companion;
                                return jFloatToRawIntBits6;
                            }
                            float fMin2 = Math.min(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
                            long jFloatToRawIntBits7 = (Float.floatToRawIntBits(fMin2) << 32) | (Float.floatToRawIntBits(fMin2) & 4294967295L);
                            ScaleFactor.Companion companion7 = ScaleFactor.Companion;
                            return jFloatToRawIntBits7;
                    }
                }
            };
            final int i6 = 2;
            FillBounds = new ContentScale() { // from class: androidx.compose.ui.layout.ContentScale$Companion$Fit$1
                @Override // androidx.compose.ui.layout.ContentScale
                /* renamed from: computeScaleFactor-H7hwNQA */
                public final long mo3823computeScaleFactorH7hwNQA(long j, long j2) {
                    switch (i6) {
                        case 0:
                            float fMin = Math.min(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
                            long jFloatToRawIntBits = (Float.floatToRawIntBits(fMin) << 32) | (Float.floatToRawIntBits(fMin) & 4294967295L);
                            ScaleFactor.Companion companion = ScaleFactor.Companion;
                            return jFloatToRawIntBits;
                        case 1:
                            float fMax = Math.max(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
                            long jFloatToRawIntBits2 = (Float.floatToRawIntBits(fMax) << 32) | (Float.floatToRawIntBits(fMax) & 4294967295L);
                            ScaleFactor.Companion companion2 = ScaleFactor.Companion;
                            return jFloatToRawIntBits2;
                        case 2:
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L));
                            long jFloatToRawIntBits3 = (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
                            ScaleFactor.Companion companion3 = ScaleFactor.Companion;
                            return jFloatToRawIntBits3;
                        case 3:
                            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L));
                            long jFloatToRawIntBits4 = (Float.floatToRawIntBits(fIntBitsToFloat3) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat3) & 4294967295L);
                            ScaleFactor.Companion companion4 = ScaleFactor.Companion;
                            return jFloatToRawIntBits4;
                        case 4:
                            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
                            long jFloatToRawIntBits5 = (Float.floatToRawIntBits(fIntBitsToFloat4) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat4) & 4294967295L);
                            ScaleFactor.Companion companion5 = ScaleFactor.Companion;
                            return jFloatToRawIntBits5;
                        default:
                            if (Float.intBitsToFloat((int) (j >> 32)) <= Float.intBitsToFloat((int) (j2 >> 32)) && Float.intBitsToFloat((int) (j & 4294967295L)) <= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
                                long jFloatToRawIntBits6 = (Float.floatToRawIntBits(1.0f) << 32) | (Float.floatToRawIntBits(1.0f) & 4294967295L);
                                ScaleFactor.Companion companion6 = ScaleFactor.Companion;
                                return jFloatToRawIntBits6;
                            }
                            float fMin2 = Math.min(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
                            long jFloatToRawIntBits7 = (Float.floatToRawIntBits(fMin2) << 32) | (Float.floatToRawIntBits(fMin2) & 4294967295L);
                            ScaleFactor.Companion companion7 = ScaleFactor.Companion;
                            return jFloatToRawIntBits7;
                    }
                }
            };
        }

        public static /* synthetic */ void getCrop$annotations() {
        }

        public static /* synthetic */ void getFillBounds$annotations() {
        }

        public static /* synthetic */ void getFillHeight$annotations() {
        }

        public static /* synthetic */ void getFillWidth$annotations() {
        }

        public static /* synthetic */ void getFit$annotations() {
        }

        public static /* synthetic */ void getInside$annotations() {
        }

        public static /* synthetic */ void getNone$annotations() {
        }

        public final ContentScale getCrop() {
            return Crop;
        }

        public final ContentScale getFillBounds() {
            return FillBounds;
        }

        public final ContentScale getFillHeight() {
            return FillHeight;
        }

        public final ContentScale getFillWidth() {
            return FillWidth;
        }

        public final ContentScale getFit() {
            return Fit;
        }

        public final ContentScale getInside() {
            return Inside;
        }

        public final FixedScale getNone() {
            return None;
        }
    }

    /* renamed from: computeScaleFactor-H7hwNQA, reason: not valid java name */
    long mo3823computeScaleFactorH7hwNQA(long j, long j2);
}
