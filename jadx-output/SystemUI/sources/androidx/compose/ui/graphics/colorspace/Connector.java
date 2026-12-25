package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class Connector {
    public static final Companion Companion = new Companion();
    private final ColorSpace destination;
    public final int renderIntent;
    private final ColorSpace source;
    private final float[] transform;
    private final ColorSpace transformDestination;
    private final ColorSpace transformSource;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Connector identity$ui_graphics(ColorSpace colorSpace) {
            return new Connector$Companion$identity$1(colorSpace, colorSpace, RenderIntent.Companion.m3202getRelativeuksYyKA());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class RgbConnector extends Connector {
        private final Rgb mDestination;
        private final Rgb mSource;
        private final float[] mTransform;

        public RgbConnector(Rgb rgb, Rgb rgb2, int i) {
            float[] fArrMul3x3;
            super(rgb, rgb2, rgb, rgb2, i, null);
            this.mSource = rgb;
            this.mDestination = rgb2;
            if (ColorSpaceKt.compare(rgb.getWhitePoint(), rgb2.getWhitePoint())) {
                fArrMul3x3 = ColorSpaceKt.mul3x3(rgb2.getInverseTransform$ui_graphics(), rgb.getTransform$ui_graphics());
            } else {
                float[] transform$ui_graphics = rgb.getTransform$ui_graphics();
                float[] inverseTransform$ui_graphics = rgb2.getInverseTransform$ui_graphics();
                float[] xyz$ui_graphics = rgb.getWhitePoint().toXyz$ui_graphics();
                float[] xyz$ui_graphics2 = rgb2.getWhitePoint().toXyz$ui_graphics();
                WhitePoint whitePoint = rgb.getWhitePoint();
                Illuminant illuminant = Illuminant.INSTANCE;
                transform$ui_graphics = ColorSpaceKt.compare(whitePoint, illuminant.getD50()) ? transform$ui_graphics : ColorSpaceKt.mul3x3(ColorSpaceKt.chromaticAdaptation(Adaptation.Companion.getBradford().getTransform$ui_graphics(), xyz$ui_graphics, illuminant.newD50Xyz$ui_graphics()), rgb.getTransform$ui_graphics());
                fArrMul3x3 = ColorSpaceKt.mul3x3(ColorSpaceKt.compare(rgb2.getWhitePoint(), illuminant.getD50()) ? inverseTransform$ui_graphics : ColorSpaceKt.inverse3x3(ColorSpaceKt.mul3x3(ColorSpaceKt.chromaticAdaptation(Adaptation.Companion.getBradford().getTransform$ui_graphics(), xyz$ui_graphics2, illuminant.newD50Xyz$ui_graphics()), rgb2.getTransform$ui_graphics())), i == RenderIntent.Companion.m3200getAbsoluteuksYyKA() ? ColorSpaceKt.mul3x3Diag(new float[]{xyz$ui_graphics[0] / xyz$ui_graphics2[0], xyz$ui_graphics[1] / xyz$ui_graphics2[1], xyz$ui_graphics[2] / xyz$ui_graphics2[2]}, transform$ui_graphics) : transform$ui_graphics);
            }
            this.mTransform = fArrMul3x3;
        }

        @Override // androidx.compose.ui.graphics.colorspace.Connector
        public float[] transform(float[] fArr) {
            fArr[0] = (float) this.mSource.getEotfFunc$ui_graphics().invoke(fArr[0]);
            fArr[1] = (float) this.mSource.getEotfFunc$ui_graphics().invoke(fArr[1]);
            fArr[2] = (float) this.mSource.getEotfFunc$ui_graphics().invoke(fArr[2]);
            ColorSpaceKt.mul3x3Float3(this.mTransform, fArr);
            fArr[0] = (float) this.mDestination.getOetfFunc$ui_graphics().invoke(fArr[0]);
            fArr[1] = (float) this.mDestination.getOetfFunc$ui_graphics().invoke(fArr[1]);
            fArr[2] = (float) this.mDestination.getOetfFunc$ui_graphics().invoke(fArr[2]);
            return fArr;
        }

        @Override // androidx.compose.ui.graphics.colorspace.Connector
        /* renamed from: transformToColor-l2rxGTc$ui_graphics */
        public final long mo3198transformToColorl2rxGTc$ui_graphics(long j) {
            float fM3002getRedimpl = Color.m3002getRedimpl(j);
            float fM3001getGreenimpl = Color.m3001getGreenimpl(j);
            float fM2999getBlueimpl = Color.m2999getBlueimpl(j);
            float fM2998getAlphaimpl = Color.m2998getAlphaimpl(j);
            float fInvoke = (float) this.mSource.getEotfFunc$ui_graphics().invoke(fM3002getRedimpl);
            float fInvoke2 = (float) this.mSource.getEotfFunc$ui_graphics().invoke(fM3001getGreenimpl);
            float fInvoke3 = (float) this.mSource.getEotfFunc$ui_graphics().invoke(fM2999getBlueimpl);
            float[] fArr = this.mTransform;
            return ColorKt.Color((float) this.mDestination.getOetfFunc$ui_graphics().invoke((fArr[6] * fInvoke3) + (fArr[3] * fInvoke2) + (fArr[0] * fInvoke)), (float) this.mDestination.getOetfFunc$ui_graphics().invoke((fArr[7] * fInvoke3) + (fArr[4] * fInvoke2) + (fArr[1] * fInvoke)), (float) this.mDestination.getOetfFunc$ui_graphics().invoke((fArr[8] * fInvoke3) + (fArr[5] * fInvoke2) + (fArr[2] * fInvoke)), fM2998getAlphaimpl, this.mDestination);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Connector(androidx.compose.ui.graphics.colorspace.ColorSpace r11, androidx.compose.ui.graphics.colorspace.ColorSpace r12, int r13) {
        /*
            r10 = this;
            long r0 = r11.m3193getModelxdoWZVw()
            androidx.compose.ui.graphics.colorspace.ColorModel$Companion r2 = androidx.compose.ui.graphics.colorspace.ColorModel.Companion
            long r3 = r2.m3191getRgbxdoWZVw()
            boolean r0 = androidx.compose.ui.graphics.colorspace.ColorModel.m3187equalsimpl0(r0, r3)
            if (r0 == 0) goto L1c
            androidx.compose.ui.graphics.colorspace.Illuminant r0 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = r0.getD50()
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.adapt$default(r11, r0)
            r6 = r0
            goto L1d
        L1c:
            r6 = r11
        L1d:
            long r0 = r12.m3193getModelxdoWZVw()
            long r3 = r2.m3191getRgbxdoWZVw()
            boolean r0 = androidx.compose.ui.graphics.colorspace.ColorModel.m3187equalsimpl0(r0, r3)
            if (r0 == 0) goto L37
            androidx.compose.ui.graphics.colorspace.Illuminant r0 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = r0.getD50()
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.adapt$default(r12, r0)
            r7 = r0
            goto L38
        L37:
            r7 = r12
        L38:
            androidx.compose.ui.graphics.colorspace.Connector$Companion r0 = androidx.compose.ui.graphics.colorspace.Connector.Companion
            r0.getClass()
            androidx.compose.ui.graphics.colorspace.RenderIntent$Companion r0 = androidx.compose.ui.graphics.colorspace.RenderIntent.Companion
            int r0 = r0.m3200getAbsoluteuksYyKA()
            if (r13 != r0) goto Lb0
            long r0 = r11.m3193getModelxdoWZVw()
            long r3 = r2.m3191getRgbxdoWZVw()
            boolean r0 = androidx.compose.ui.graphics.colorspace.ColorModel.m3187equalsimpl0(r0, r3)
            long r3 = r12.m3193getModelxdoWZVw()
            long r1 = r2.m3191getRgbxdoWZVw()
            boolean r1 = androidx.compose.ui.graphics.colorspace.ColorModel.m3187equalsimpl0(r3, r1)
            if (r0 == 0) goto L62
            if (r1 == 0) goto L62
            goto Lb0
        L62:
            if (r0 != 0) goto L66
            if (r1 == 0) goto Lb0
        L66:
            if (r0 == 0) goto L6a
            r2 = r11
            goto L6b
        L6a:
            r2 = r12
        L6b:
            androidx.compose.ui.graphics.colorspace.Rgb r2 = (androidx.compose.ui.graphics.colorspace.Rgb) r2
            if (r0 == 0) goto L78
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = r2.getWhitePoint()
            float[] r0 = r0.toXyz$ui_graphics()
            goto L7e
        L78:
            androidx.compose.ui.graphics.colorspace.Illuminant r0 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
            float[] r0 = r0.getD50Xyz$ui_graphics()
        L7e:
            if (r1 == 0) goto L89
            androidx.compose.ui.graphics.colorspace.WhitePoint r1 = r2.getWhitePoint()
            float[] r1 = r1.toXyz$ui_graphics()
            goto L8f
        L89:
            androidx.compose.ui.graphics.colorspace.Illuminant r1 = androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE
            float[] r1 = r1.getD50Xyz$ui_graphics()
        L8f:
            r2 = 0
            r3 = r0[r2]
            r4 = r1[r2]
            float r3 = r3 / r4
            r4 = 1
            r5 = r0[r4]
            r8 = r1[r4]
            float r5 = r5 / r8
            r8 = 2
            r0 = r0[r8]
            r1 = r1[r8]
            float r0 = r0 / r1
            r1 = 3
            float[] r1 = new float[r1]
            r1[r2] = r3
            r1[r4] = r5
            r1[r8] = r0
        Laa:
            r3 = r10
            r4 = r11
            r5 = r12
            r8 = r13
            r9 = r1
            goto Lb2
        Lb0:
            r1 = 0
            goto Laa
        Lb2:
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.colorspace.Connector.<init>(androidx.compose.ui.graphics.colorspace.ColorSpace, androidx.compose.ui.graphics.colorspace.ColorSpace, int):void");
    }

    public final ColorSpace getDestination() {
        return this.destination;
    }

    /* renamed from: getRenderIntent-uksYyKA, reason: not valid java name */
    public final int m3197getRenderIntentuksYyKA() {
        return this.renderIntent;
    }

    public final ColorSpace getSource() {
        return this.source;
    }

    public float[] transform(float[] fArr) {
        float[] xyz = this.transformSource.toXyz(fArr);
        float[] fArr2 = this.transform;
        if (fArr2 != null) {
            xyz[0] = xyz[0] * fArr2[0];
            xyz[1] = xyz[1] * fArr2[1];
            xyz[2] = xyz[2] * fArr2[2];
        }
        return this.transformDestination.fromXyz(xyz);
    }

    /* renamed from: transformToColor-l2rxGTc$ui_graphics, reason: not valid java name */
    public long mo3198transformToColorl2rxGTc$ui_graphics(long j) {
        float fM3002getRedimpl = Color.m3002getRedimpl(j);
        float fM3001getGreenimpl = Color.m3001getGreenimpl(j);
        float fM2999getBlueimpl = Color.m2999getBlueimpl(j);
        float fM2998getAlphaimpl = Color.m2998getAlphaimpl(j);
        long xy$ui_graphics = this.transformSource.toXy$ui_graphics(fM3002getRedimpl, fM3001getGreenimpl, fM2999getBlueimpl);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (xy$ui_graphics >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (xy$ui_graphics & 4294967295L));
        float z$ui_graphics = this.transformSource.toZ$ui_graphics(fM3002getRedimpl, fM3001getGreenimpl, fM2999getBlueimpl);
        float[] fArr = this.transform;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            z$ui_graphics *= fArr[2];
        }
        float f = fIntBitsToFloat;
        return this.transformDestination.mo3194xyzaToColorJlNiLsg$ui_graphics(f, fIntBitsToFloat2, z$ui_graphics, fM2998getAlphaimpl, this.destination);
    }

    public final float[] transform(float f, float f2, float f3) {
        return transform(new float[]{f, f2, f3});
    }

    public Connector(ColorSpace colorSpace, ColorSpace colorSpace2, ColorSpace colorSpace3, ColorSpace colorSpace4, int i, float[] fArr) {
        this.source = colorSpace;
        this.destination = colorSpace2;
        this.transformSource = colorSpace3;
        this.transformDestination = colorSpace4;
        this.renderIntent = i;
        this.transform = fArr;
    }
}
