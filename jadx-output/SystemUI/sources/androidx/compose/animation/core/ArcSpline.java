package androidx.compose.animation.core;

import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ArcSpline {
    private final Arc[][] arcs;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Arc {
        public final float arcDistance;
        public final float arcVelocity;
        public final float ellipseA;
        public final float ellipseB;
        public final float ellipseCenterX;
        public final float ellipseCenterY;
        public final boolean isLinear;
        private final float[] lut;
        public final float oneOverDeltaTime;
        public final float time1;
        public final float time2;
        public float tmpCosAngle;
        public float tmpSinAngle;
        public final float vertical;
        public final float x1;
        public final float x2;
        public final float y1;
        public final float y2;

        public Arc(int i, float f, float f2, float f3, float f4, float f5, float f6) {
            boolean z;
            boolean z2;
            float[] fArr;
            float fHypot;
            float f7 = f3;
            this.time1 = f;
            this.time2 = f2;
            this.x1 = f7;
            this.y1 = f4;
            this.x2 = f5;
            this.y2 = f6;
            float f8 = f5 - f7;
            float f9 = f6 - f4;
            boolean z3 = i == 1 || (i == 4 ? f9 > 0.0f : !(i != 5 || f9 >= 0.0f));
            float f10 = z3 ? -1.0f : 1.0f;
            this.vertical = f10;
            float f11 = 1.0f / (f2 - f);
            this.oneOverDeltaTime = f11;
            float[] fArr2 = new float[101];
            this.lut = fArr2;
            boolean z4 = i == 3;
            if (z4 || Math.abs(f8) < 0.001f || Math.abs(f9) < 0.001f) {
                float fHypot2 = (float) Math.hypot(f9, f8);
                this.arcDistance = fHypot2;
                this.arcVelocity = fHypot2 * f11;
                this.ellipseCenterX = f8 * f11;
                this.ellipseCenterY = f9 * f11;
                this.ellipseA = Float.NaN;
                this.ellipseB = Float.NaN;
                z = true;
            } else {
                this.ellipseA = f8 * f10;
                this.ellipseB = f9 * (-f10);
                this.ellipseCenterX = z3 ? f5 : f7;
                this.ellipseCenterY = z3 ? f4 : f6;
                float f12 = f4 - f6;
                float[] fArr3 = ArcSplineKt.OurPercentCache;
                int length = fArr3.length - 1;
                float f13 = length;
                if (1 <= length) {
                    float f14 = f12;
                    int i2 = 1;
                    fHypot = 0.0f;
                    float f15 = 0.0f;
                    while (true) {
                        fArr = fArr2;
                        double d = (float) (((i2 * 90.0d) / length) * 0.017453292519943295d);
                        float fSin = ((float) Math.sin(d)) * f8;
                        float fCos = ((float) Math.cos(d)) * f12;
                        z2 = z4;
                        fHypot += (float) Math.hypot(fSin - f15, fCos - f14);
                        fArr3[i2] = fHypot;
                        if (i2 == length) {
                            break;
                        }
                        i2++;
                        z4 = z2;
                        f14 = fCos;
                        f15 = fSin;
                        fArr2 = fArr;
                    }
                } else {
                    z2 = z4;
                    fArr = fArr2;
                    fHypot = 0.0f;
                }
                this.arcDistance = fHypot;
                if (1 <= length) {
                    int i3 = 1;
                    while (true) {
                        fArr3[i3] = fArr3[i3] / fHypot;
                        if (i3 == length) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                for (int i4 = 0; i4 < 101; i4++) {
                    float f16 = i4 / 100.0f;
                    int iBinarySearch = ArraysKt___ArraysJvmKt.binarySearch(fArr3, f16, 0, fArr3.length);
                    if (iBinarySearch >= 0) {
                        fArr[i4] = iBinarySearch / f13;
                    } else if (iBinarySearch == -1) {
                        fArr[i4] = 0.0f;
                    } else {
                        int i5 = -iBinarySearch;
                        int i6 = i5 - 2;
                        float f17 = i6;
                        float f18 = fArr3[i6];
                        fArr[i4] = (((f16 - f18) / (fArr3[i5 - 1] - f18)) + f17) / f13;
                    }
                }
                this.arcVelocity = this.arcDistance * this.oneOverDeltaTime;
                z = z2;
            }
            this.isLinear = z;
        }

        public final float calcDX() {
            float f = this.ellipseA * this.tmpCosAngle;
            return f * this.vertical * (this.arcVelocity / ((float) Math.hypot(f, (-this.ellipseB) * this.tmpSinAngle)));
        }

        public final float calcDY() {
            float f = this.ellipseA * this.tmpCosAngle;
            float f2 = (-this.ellipseB) * this.tmpSinAngle;
            return f2 * this.vertical * (this.arcVelocity / ((float) Math.hypot(f, f2)));
        }

        public final float getLinearDX$animation_core() {
            return this.ellipseCenterX;
        }

        public final float getLinearDY$animation_core() {
            return this.ellipseCenterY;
        }

        public final float getTime1() {
            return this.time1;
        }

        public final float getTime2() {
            return this.time2;
        }

        public final void setPoint(float f) {
            float f2 = (this.vertical == -1.0f ? this.time2 - f : f - this.time1) * this.oneOverDeltaTime;
            float fM = 0.0f;
            if (f2 > 0.0f) {
                fM = 1.0f;
                if (f2 < 1.0f) {
                    float f3 = f2 * 100.0f;
                    int i = (int) f3;
                    float[] fArr = this.lut;
                    float f4 = fArr[i];
                    fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(fArr[i + 1], f4, f3 - i, f4);
                }
            }
            double d = fM * 1.5707964f;
            this.tmpSinAngle = (float) Math.sin(d);
            this.tmpCosAngle = (float) Math.cos(d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0024 A[PHI: r9
  0x0024: PHI (r9v1 int) = (r9v0 int), (r9v3 int), (r9v4 int) binds: [B:5:0x0014, B:10:0x001d, B:12:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ArcSpline(int[] r23, float[] r24, float[][] r25) {
        /*
            r22 = this;
            r0 = r24
            r22.<init>()
            int r1 = r0.length
            r2 = 1
            int r1 = r1 - r2
            androidx.compose.animation.core.ArcSpline$Arc[][] r3 = new androidx.compose.animation.core.ArcSpline.Arc[r1][]
            r4 = 0
            r6 = r2
            r7 = r6
            r5 = r4
        Le:
            if (r5 >= r1) goto L73
            r8 = r23[r5]
            r9 = 3
            r10 = 2
            if (r8 == 0) goto L24
            if (r8 == r2) goto L2d
            if (r8 == r10) goto L2b
            if (r8 == r9) goto L26
            r9 = 4
            if (r8 == r9) goto L24
            r9 = 5
            if (r8 == r9) goto L24
            r12 = r7
            goto L2f
        L24:
            r12 = r9
            goto L2f
        L26:
            if (r6 != r2) goto L2d
            goto L2b
        L29:
            r12 = r6
            goto L2f
        L2b:
            r6 = r10
            goto L29
        L2d:
            r6 = r2
            goto L29
        L2f:
            r7 = r25[r5]
            int r8 = r5 + 1
            r9 = r25[r8]
            r13 = r0[r5]
            r14 = r0[r8]
            int r11 = r7.length
            int r11 = r11 / r10
            int r15 = r7.length
            int r15 = r15 % r10
            int r10 = r15 + r11
            androidx.compose.animation.core.ArcSpline$Arc[] r11 = new androidx.compose.animation.core.ArcSpline.Arc[r10]
            r15 = r4
        L42:
            if (r15 >= r10) goto L6c
            int r16 = r15 * 2
            r17 = r11
            androidx.compose.animation.core.ArcSpline$Arc r11 = new androidx.compose.animation.core.ArcSpline$Arc
            r18 = r15
            r15 = r7[r16]
            int r19 = r16 + 1
            r20 = r16
            r16 = r7[r19]
            r20 = r9[r20]
            r19 = r9[r19]
            r21 = r19
            r19 = r17
            r17 = r20
            r20 = r18
            r18 = r21
            r11.<init>(r12, r13, r14, r15, r16, r17, r18)
            r19[r20] = r11
            int r15 = r20 + 1
            r11 = r19
            goto L42
        L6c:
            r19 = r11
            r3[r5] = r19
            r5 = r8
            r7 = r12
            goto Le
        L73:
            r5 = r22
            r5.arcs = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.ArcSpline.<init>(int[], float[], float[][]):void");
    }

    public final void getPos(float f, float[] fArr) {
        Arc[][] arcArr = this.arcs;
        int length = arcArr.length - 1;
        int i = 0;
        float time1 = arcArr[0][0].getTime1();
        float time2 = arcArr[length][0].getTime2();
        int length2 = fArr.length;
        if (f < time1 || f > time2) {
            if (f > time2) {
                time1 = time2;
            } else {
                length = 0;
            }
            float f2 = f - time1;
            int i2 = 0;
            while (i < length2 - 1) {
                Arc arc = arcArr[length][i2];
                boolean z = arc.isLinear;
                float f3 = arc.ellipseCenterY;
                float f4 = arc.ellipseCenterX;
                if (z) {
                    float f5 = arc.time1;
                    float f6 = arc.oneOverDeltaTime;
                    float f7 = arc.x1;
                    fArr[i] = (f4 * f2) + DrawerArrowDrawable$$ExternalSyntheticOutline0.m(arc.x2, f7, (time1 - f5) * f6, f7);
                    float f8 = arc.y1;
                    fArr[i + 1] = (f3 * f2) + DrawerArrowDrawable$$ExternalSyntheticOutline0.m(arc.y2, f8, (time1 - f5) * f6, f8);
                } else {
                    arc.setPoint(time1);
                    fArr[i] = (arc.calcDX() * f2) + (arc.ellipseA * arc.tmpSinAngle) + f4;
                    fArr[i + 1] = (arc.calcDY() * f2) + (arc.ellipseB * arc.tmpCosAngle) + f3;
                }
                i += 2;
                i2++;
            }
            return;
        }
        boolean z2 = false;
        for (Arc[] arcArr2 : arcArr) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < length2 - 1) {
                Arc arc2 = arcArr2[i4];
                if (f <= arc2.getTime2()) {
                    if (arc2.isLinear) {
                        float f9 = arc2.time1;
                        float f10 = arc2.oneOverDeltaTime;
                        float f11 = arc2.x1;
                        fArr[i3] = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(arc2.x2, f11, (f - f9) * f10, f11);
                        float f12 = (f - f9) * f10;
                        float f13 = arc2.y1;
                        fArr[i3 + 1] = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(arc2.y2, f13, f12, f13);
                    } else {
                        arc2.setPoint(f);
                        fArr[i3] = (arc2.ellipseA * arc2.tmpSinAngle) + arc2.ellipseCenterX;
                        fArr[i3 + 1] = (arc2.ellipseB * arc2.tmpCosAngle) + arc2.ellipseCenterY;
                    }
                    z2 = true;
                }
                i3 += 2;
                i4++;
            }
            if (z2) {
                return;
            }
        }
    }

    public final void getSlope(float f, float[] fArr) {
        Arc[][] arcArr = this.arcs;
        float time1 = arcArr[0][0].getTime1();
        float time2 = arcArr[arcArr.length - 1][0].getTime2();
        if (f < time1) {
            f = time1;
        }
        if (f <= time2) {
            time2 = f;
        }
        int length = fArr.length;
        boolean z = false;
        for (Arc[] arcArr2 : arcArr) {
            int i = 0;
            int i2 = 0;
            while (i < length - 1) {
                Arc arc = arcArr2[i2];
                if (time2 <= arc.getTime2()) {
                    if (arc.isLinear) {
                        fArr[i] = arc.ellipseCenterX;
                        fArr[i + 1] = arc.ellipseCenterY;
                    } else {
                        arc.setPoint(time2);
                        fArr[i] = arc.calcDX();
                        fArr[i + 1] = arc.calcDY();
                    }
                    z = true;
                }
                i += 2;
                i2++;
            }
            if (z) {
                return;
            }
        }
    }
}
