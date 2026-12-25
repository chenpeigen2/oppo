package androidx.compose.ui.graphics.colorspace;

import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.ColorKt;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class Rgb extends ColorSpace {
    public static final Companion Companion = new Companion();
    private static final DoubleFunction DoubleIdentity = new Rgb$$ExternalSyntheticLambda2();
    private final Function1 eotf;
    private final DoubleFunction eotfFunc;
    private final DoubleFunction eotfOrig;
    private final float[] inverseTransform;
    public final boolean isSrgb;
    public final float max;
    public final float min;
    private final Function1 oetf;
    private final DoubleFunction oetfFunc;
    private final DoubleFunction oetfOrig;
    private final float[] primaries;
    private final TransferParameters transferParameters;
    private final float[] transform;
    private final WhitePoint whitePoint;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final WhitePoint access$computeWhitePoint(Companion companion, float[] fArr) {
            companion.getClass();
            float[] fArrMul3x3Float3 = ColorSpaceKt.mul3x3Float3(fArr, new float[]{1.0f, 1.0f, 1.0f});
            float f = fArrMul3x3Float3[0];
            float f2 = fArrMul3x3Float3[1];
            float f3 = f + f2 + fArrMul3x3Float3[2];
            return new WhitePoint(f / f3, f2 / f3);
        }

        public static float area(float[] fArr) {
            if (fArr.length < 6) {
                return 0.0f;
            }
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            float f4 = fArr[3];
            float f5 = fArr[4];
            float f6 = fArr[5];
            float f7 = (((((f3 * f6) + ((f2 * f5) + (f * f4))) - (f4 * f5)) - (f2 * f3)) - (f * f6)) * 0.5f;
            return f7 < 0.0f ? -f7 : f7;
        }

        public final float[] computePrimaries$ui_graphics(float[] fArr) {
            float[] fArrMul3x3Float3 = ColorSpaceKt.mul3x3Float3(fArr, new float[]{1.0f, 0.0f, 0.0f});
            float[] fArrMul3x3Float32 = ColorSpaceKt.mul3x3Float3(fArr, new float[]{0.0f, 1.0f, 0.0f});
            float[] fArrMul3x3Float33 = ColorSpaceKt.mul3x3Float3(fArr, new float[]{0.0f, 0.0f, 1.0f});
            float f = fArrMul3x3Float3[0];
            float f2 = fArrMul3x3Float3[1];
            float f3 = f + f2 + fArrMul3x3Float3[2];
            float f4 = fArrMul3x3Float32[0];
            float f5 = fArrMul3x3Float32[1];
            float f6 = f4 + f5 + fArrMul3x3Float32[2];
            float f7 = fArrMul3x3Float33[0];
            float f8 = fArrMul3x3Float33[1];
            float f9 = f7 + f8 + fArrMul3x3Float33[2];
            return new float[]{f / f3, f2 / f3, f4 / f6, f5 / f6, f7 / f9, f8 / f9};
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0267  */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r46v1 */
    /* JADX WARN: Type inference failed for: r46v2 */
    /* JADX WARN: Type inference failed for: r46v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Rgb(java.lang.String r38, float[] r39, androidx.compose.ui.graphics.colorspace.WhitePoint r40, float[] r41, androidx.compose.ui.graphics.colorspace.DoubleFunction r42, androidx.compose.ui.graphics.colorspace.DoubleFunction r43, float r44, float r45, androidx.compose.ui.graphics.colorspace.TransferParameters r46, int r47) {
        /*
            Method dump skipped, instructions count: 644
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.colorspace.Rgb.<init>(java.lang.String, float[], androidx.compose.ui.graphics.colorspace.WhitePoint, float[], androidx.compose.ui.graphics.colorspace.DoubleFunction, androidx.compose.ui.graphics.colorspace.DoubleFunction, float, float, androidx.compose.ui.graphics.colorspace.TransferParameters, int):void");
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Rgb.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        Rgb rgb = (Rgb) obj;
        if (Float.compare(rgb.min, this.min) != 0 || Float.compare(rgb.max, this.max) != 0 || !Intrinsics.areEqual(this.whitePoint, rgb.whitePoint) || !Arrays.equals(this.primaries, rgb.primaries)) {
            return false;
        }
        TransferParameters transferParameters = this.transferParameters;
        TransferParameters transferParameters2 = rgb.transferParameters;
        if (transferParameters != null) {
            return Intrinsics.areEqual(transferParameters, transferParameters2);
        }
        if (transferParameters2 == null) {
            return true;
        }
        if (Intrinsics.areEqual(this.oetfOrig, rgb.oetfOrig)) {
            return Intrinsics.areEqual(this.eotfOrig, rgb.eotfOrig);
        }
        return false;
    }

    public final float[] fromLinear(float[] fArr) {
        if (fArr.length < 3) {
            return fArr;
        }
        fArr[0] = (float) this.oetfFunc.invoke(fArr[0]);
        fArr[1] = (float) this.oetfFunc.invoke(fArr[1]);
        fArr[2] = (float) this.oetfFunc.invoke(fArr[2]);
        return fArr;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float[] fromXyz(float[] fArr) {
        ColorSpaceKt.mul3x3Float3(this.inverseTransform, fArr);
        if (fArr.length < 3) {
            return fArr;
        }
        fArr[0] = (float) this.oetfFunc.invoke(fArr[0]);
        fArr[1] = (float) this.oetfFunc.invoke(fArr[1]);
        fArr[2] = (float) this.oetfFunc.invoke(fArr[2]);
        return fArr;
    }

    public final Function1 getEotf() {
        return this.eotf;
    }

    public final DoubleFunction getEotfFunc$ui_graphics() {
        return this.eotfFunc;
    }

    public final DoubleFunction getEotfOrig$ui_graphics() {
        return this.eotfOrig;
    }

    public final float[] getInverseTransform(float[] fArr) {
        return ArraysKt___ArraysJvmKt.copyInto$default(0, 14, this.inverseTransform, fArr);
    }

    public final float[] getInverseTransform$ui_graphics() {
        return this.inverseTransform;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float getMaxValue(int i) {
        return this.max;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float getMinValue(int i) {
        return this.min;
    }

    public final Function1 getOetf() {
        return this.oetf;
    }

    public final DoubleFunction getOetfFunc$ui_graphics() {
        return this.oetfFunc;
    }

    public final DoubleFunction getOetfOrig$ui_graphics() {
        return this.oetfOrig;
    }

    public final float[] getPrimaries(float[] fArr) {
        return ArraysKt___ArraysJvmKt.copyInto$default(0, 14, this.primaries, fArr);
    }

    public final float[] getPrimaries$ui_graphics() {
        return this.primaries;
    }

    public final TransferParameters getTransferParameters() {
        return this.transferParameters;
    }

    public final float[] getTransform(float[] fArr) {
        return ArraysKt___ArraysJvmKt.copyInto$default(0, 14, this.transform, fArr);
    }

    public final float[] getTransform$ui_graphics() {
        return this.transform;
    }

    public final WhitePoint getWhitePoint() {
        return this.whitePoint;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final int hashCode() {
        int iM = DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(this.primaries, (this.whitePoint.hashCode() + (super.hashCode() * 31)) * 31, 31);
        float f = this.min;
        int iFloatToIntBits = (iM + (f == 0.0f ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.max;
        int iFloatToIntBits2 = (iFloatToIntBits + (f2 == 0.0f ? 0 : Float.floatToIntBits(f2))) * 31;
        TransferParameters transferParameters = this.transferParameters;
        int iHashCode = iFloatToIntBits2 + (transferParameters != null ? transferParameters.hashCode() : 0);
        if (this.transferParameters != null) {
            return iHashCode;
        }
        return this.eotfOrig.hashCode() + ((this.oetfOrig.hashCode() + (iHashCode * 31)) * 31);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final boolean isSrgb() {
        return this.isSrgb;
    }

    public final float[] toLinear(float[] fArr) {
        if (fArr.length < 3) {
            return fArr;
        }
        fArr[0] = (float) this.eotfFunc.invoke(fArr[0]);
        fArr[1] = (float) this.eotfFunc.invoke(fArr[1]);
        fArr[2] = (float) this.eotfFunc.invoke(fArr[2]);
        return fArr;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final long toXy$ui_graphics(float f, float f2, float f3) {
        float fInvoke = (float) this.eotfFunc.invoke(f);
        float fInvoke2 = (float) this.eotfFunc.invoke(f2);
        float fInvoke3 = (float) this.eotfFunc.invoke(f3);
        float[] fArr = this.transform;
        if (fArr.length < 9) {
            return 0L;
        }
        float f4 = (fArr[6] * fInvoke3) + (fArr[3] * fInvoke2) + (fArr[0] * fInvoke);
        float f5 = (fArr[7] * fInvoke3) + (fArr[4] * fInvoke2) + (fArr[1] * fInvoke);
        return (Float.floatToRawIntBits(f4) << 32) | (4294967295L & Float.floatToRawIntBits(f5));
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public float[] toXyz(float[] fArr) {
        if (fArr.length < 3) {
            return fArr;
        }
        fArr[0] = (float) this.eotfFunc.invoke(fArr[0]);
        fArr[1] = (float) this.eotfFunc.invoke(fArr[1]);
        fArr[2] = (float) this.eotfFunc.invoke(fArr[2]);
        return ColorSpaceKt.mul3x3Float3(this.transform, fArr);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float toZ$ui_graphics(float f, float f2, float f3) {
        float fInvoke = (float) this.eotfFunc.invoke(f);
        float fInvoke2 = (float) this.eotfFunc.invoke(f2);
        float fInvoke3 = (float) this.eotfFunc.invoke(f3);
        float[] fArr = this.transform;
        return (fArr[8] * fInvoke3) + (fArr[5] * fInvoke2) + (fArr[2] * fInvoke);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    /* renamed from: xyzaToColor-JlNiLsg$ui_graphics */
    public long mo3194xyzaToColorJlNiLsg$ui_graphics(float f, float f2, float f3, float f4, ColorSpace colorSpace) {
        float[] fArr = this.inverseTransform;
        return ColorKt.Color((float) this.oetfFunc.invoke((fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f)), (float) this.oetfFunc.invoke((fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f)), (float) this.oetfFunc.invoke((fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f)), f4, colorSpace);
    }

    public final float[] getInverseTransform() {
        float[] fArr = this.inverseTransform;
        return Arrays.copyOf(fArr, fArr.length);
    }

    public final float[] getPrimaries() {
        float[] fArr = this.primaries;
        return Arrays.copyOf(fArr, fArr.length);
    }

    public final float[] getTransform() {
        float[] fArr = this.transform;
        return Arrays.copyOf(fArr, fArr.length);
    }

    public final float[] fromLinear(float f, float f2, float f3) {
        return fromLinear(new float[]{f, f2, f3});
    }

    public final float[] toLinear(float f, float f2, float f3) {
        return toLinear(new float[]{f, f2, f3});
    }

    public Rgb(String str, float[] fArr, Function1 function1, Function1 function12) {
        Companion companion = Companion;
        float[] fArrComputePrimaries$ui_graphics = companion.computePrimaries$ui_graphics(fArr);
        WhitePoint whitePointAccess$computeWhitePoint = Companion.access$computeWhitePoint(companion, fArr);
        Rgb$$ExternalSyntheticLambda3 rgb$$ExternalSyntheticLambda3 = new Rgb$$ExternalSyntheticLambda3(0);
        rgb$$ExternalSyntheticLambda3.f$0 = function1;
        VarHandle.storeStoreFence();
        Rgb$$ExternalSyntheticLambda3 rgb$$ExternalSyntheticLambda32 = new Rgb$$ExternalSyntheticLambda3(1);
        rgb$$ExternalSyntheticLambda32.f$0 = function12;
        VarHandle.storeStoreFence();
        this(str, fArrComputePrimaries$ui_graphics, whitePointAccess$computeWhitePoint, null, rgb$$ExternalSyntheticLambda3, rgb$$ExternalSyntheticLambda32, 0.0f, 1.0f, null, -1);
    }

    public Rgb(String str, float[] fArr, WhitePoint whitePoint, Function1 function1, Function1 function12, float f, float f2) {
        Rgb$$ExternalSyntheticLambda3 rgb$$ExternalSyntheticLambda3 = new Rgb$$ExternalSyntheticLambda3(2);
        rgb$$ExternalSyntheticLambda3.f$0 = function1;
        VarHandle.storeStoreFence();
        Rgb$$ExternalSyntheticLambda3 rgb$$ExternalSyntheticLambda32 = new Rgb$$ExternalSyntheticLambda3(3);
        rgb$$ExternalSyntheticLambda32.f$0 = function12;
        VarHandle.storeStoreFence();
        this(str, fArr, whitePoint, null, rgb$$ExternalSyntheticLambda3, rgb$$ExternalSyntheticLambda32, f, f2, null, -1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Rgb(String str, float[] fArr, TransferParameters transferParameters) {
        Companion companion = Companion;
        this(str, companion.computePrimaries$ui_graphics(fArr), Companion.access$computeWhitePoint(companion, fArr), transferParameters, -1);
    }

    public Rgb(String str, float[] fArr, WhitePoint whitePoint, TransferParameters transferParameters) {
        this(str, fArr, whitePoint, transferParameters, -1);
    }

    public Rgb(String str, float[] fArr, WhitePoint whitePoint, TransferParameters transferParameters, int i) {
        Rgb$Companion$$ExternalSyntheticLambda0 rgb$Companion$$ExternalSyntheticLambda0;
        Rgb$Companion$$ExternalSyntheticLambda0 rgb$Companion$$ExternalSyntheticLambda02;
        Companion.getClass();
        double d = transferParameters.gamma;
        if (d == -3.0d) {
            rgb$Companion$$ExternalSyntheticLambda0 = new Rgb$Companion$$ExternalSyntheticLambda0(4);
            rgb$Companion$$ExternalSyntheticLambda0.f$0 = transferParameters;
            VarHandle.storeStoreFence();
        } else if (d == -2.0d) {
            rgb$Companion$$ExternalSyntheticLambda0 = new Rgb$Companion$$ExternalSyntheticLambda0(5);
            rgb$Companion$$ExternalSyntheticLambda0.f$0 = transferParameters;
            VarHandle.storeStoreFence();
        } else if (transferParameters.getE() == 0.0d && transferParameters.getF() == 0.0d) {
            rgb$Companion$$ExternalSyntheticLambda0 = new Rgb$Companion$$ExternalSyntheticLambda0(6);
            rgb$Companion$$ExternalSyntheticLambda0.f$0 = transferParameters;
            VarHandle.storeStoreFence();
        } else {
            rgb$Companion$$ExternalSyntheticLambda0 = new Rgb$Companion$$ExternalSyntheticLambda0(7);
            rgb$Companion$$ExternalSyntheticLambda0.f$0 = transferParameters;
            VarHandle.storeStoreFence();
        }
        double d2 = transferParameters.gamma;
        if (d2 == -3.0d) {
            rgb$Companion$$ExternalSyntheticLambda02 = new Rgb$Companion$$ExternalSyntheticLambda0(0);
            rgb$Companion$$ExternalSyntheticLambda02.f$0 = transferParameters;
            VarHandle.storeStoreFence();
        } else if (d2 == -2.0d) {
            rgb$Companion$$ExternalSyntheticLambda02 = new Rgb$Companion$$ExternalSyntheticLambda0(1);
            rgb$Companion$$ExternalSyntheticLambda02.f$0 = transferParameters;
            VarHandle.storeStoreFence();
        } else if (transferParameters.getE() == 0.0d && transferParameters.getF() == 0.0d) {
            rgb$Companion$$ExternalSyntheticLambda02 = new Rgb$Companion$$ExternalSyntheticLambda0(2);
            rgb$Companion$$ExternalSyntheticLambda02.f$0 = transferParameters;
            VarHandle.storeStoreFence();
        } else {
            rgb$Companion$$ExternalSyntheticLambda02 = new Rgb$Companion$$ExternalSyntheticLambda0(3);
            rgb$Companion$$ExternalSyntheticLambda02.f$0 = transferParameters;
            VarHandle.storeStoreFence();
        }
        this(str, fArr, whitePoint, null, rgb$Companion$$ExternalSyntheticLambda0, rgb$Companion$$ExternalSyntheticLambda02, 0.0f, 1.0f, transferParameters, i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Rgb(String str, float[] fArr, double d) {
        Companion companion = Companion;
        this(str, companion.computePrimaries$ui_graphics(fArr), Companion.access$computeWhitePoint(companion, fArr), d, 0.0f, 1.0f, -1);
    }

    public Rgb(String str, float[] fArr, WhitePoint whitePoint, double d) {
        this(str, fArr, whitePoint, d, 0.0f, 1.0f, -1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.compose.ui.graphics.colorspace.DoubleFunction] */
    /* JADX WARN: Type inference failed for: r3v5, types: [androidx.compose.ui.graphics.colorspace.DoubleFunction] */
    public Rgb(String str, float[] fArr, WhitePoint whitePoint, double d, float f, float f2, int i) {
        Rgb$$ExternalSyntheticLambda5 rgb$$ExternalSyntheticLambda5;
        Rgb$$ExternalSyntheticLambda5 rgb$$ExternalSyntheticLambda52;
        if (d == 1.0d) {
            rgb$$ExternalSyntheticLambda5 = DoubleIdentity;
        } else {
            Rgb$$ExternalSyntheticLambda5 rgb$$ExternalSyntheticLambda53 = new Rgb$$ExternalSyntheticLambda5(0);
            rgb$$ExternalSyntheticLambda53.f$0 = d;
            VarHandle.storeStoreFence();
            rgb$$ExternalSyntheticLambda5 = rgb$$ExternalSyntheticLambda53;
        }
        Rgb$$ExternalSyntheticLambda5 rgb$$ExternalSyntheticLambda54 = rgb$$ExternalSyntheticLambda5;
        if (d == 1.0d) {
            rgb$$ExternalSyntheticLambda52 = DoubleIdentity;
        } else {
            Rgb$$ExternalSyntheticLambda5 rgb$$ExternalSyntheticLambda55 = new Rgb$$ExternalSyntheticLambda5(1);
            rgb$$ExternalSyntheticLambda55.f$0 = d;
            VarHandle.storeStoreFence();
            rgb$$ExternalSyntheticLambda52 = rgb$$ExternalSyntheticLambda55;
        }
        this(str, fArr, whitePoint, null, rgb$$ExternalSyntheticLambda54, rgb$$ExternalSyntheticLambda52, f, f2, new TransferParameters(d, 1.0d, 0.0d, 0.0d, 0.0d), i);
    }

    public Rgb(Rgb rgb, float[] fArr, WhitePoint whitePoint) {
        this(rgb.getName(), rgb.primaries, whitePoint, fArr, rgb.oetfOrig, rgb.eotfOrig, rgb.min, rgb.max, rgb.transferParameters, -1);
    }
}
