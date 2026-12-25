package com.oplus.posteffect.params;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MetaBallParams {
    private List<BallParams> ballParamsList;
    private BlendParams blendParams;
    private GradientColor gradientColor;
    public float index;
    public float mode;
    public boolean valid;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class GradientColor {
        public static final Companion Companion = new Companion();
        public int color1;
        public int color2;
        public int color3;
        public int color4;
        public int numColor;
        public int type;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes4.dex */
        public final class Companion {
        }

        public GradientColor(int i, int i2, int i3, int i4, int i5, int i6) {
            this.type = i;
            this.numColor = i2;
            this.color1 = i3;
            this.color2 = i4;
            this.color3 = i5;
            this.color4 = i6;
        }

        public final GradientColor copy(int i, int i2, int i3, int i4, int i5, int i6) {
            return new GradientColor(i, i2, i3, i4, i5, i6);
        }

        public final void copyFrom(GradientColor gradientColor) {
            this.type = gradientColor != null ? gradientColor.type : 0;
            this.numColor = gradientColor != null ? gradientColor.numColor : 1;
            this.color1 = gradientColor != null ? gradientColor.color1 : 0;
            this.color2 = gradientColor != null ? gradientColor.color2 : 0;
            this.color3 = gradientColor != null ? gradientColor.color3 : 0;
            this.color4 = gradientColor != null ? gradientColor.color4 : 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GradientColor)) {
                return false;
            }
            GradientColor gradientColor = (GradientColor) obj;
            return this.type == gradientColor.type && this.numColor == gradientColor.numColor && this.color1 == gradientColor.color1 && this.color2 == gradientColor.color2 && this.color3 == gradientColor.color3 && this.color4 == gradientColor.color4;
        }

        public final int getColor1() {
            return this.color1;
        }

        public final int getColor2() {
            return this.color2;
        }

        public final int getColor3() {
            return this.color3;
        }

        public final int getColor4() {
            return this.color4;
        }

        public final int getNumColor() {
            return this.numColor;
        }

        public final int getType() {
            return this.type;
        }

        public final int hashCode() {
            return Integer.hashCode(this.color4) + MonoSpline$$ExternalSyntheticOutline0.m(this.color3, MonoSpline$$ExternalSyntheticOutline0.m(this.color2, MonoSpline$$ExternalSyntheticOutline0.m(this.color1, MonoSpline$$ExternalSyntheticOutline0.m(this.numColor, Integer.hashCode(this.type) * 31, 31), 31), 31), 31);
        }

        public final void setColor1(int i) {
            this.color1 = i;
        }

        public final void setColor2(int i) {
            this.color2 = i;
        }

        public final void setColor3(int i) {
            this.color3 = i;
        }

        public final void setColor4(int i) {
            this.color4 = i;
        }

        public final void setNumColor(int i) {
            this.numColor = i;
        }

        public final void setType(int i) {
            this.type = i;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("GradientColor(type=");
            sb.append(this.type);
            sb.append(", numColor=");
            sb.append(this.numColor);
            sb.append(", color1=");
            sb.append(this.color1);
            sb.append(", color2=");
            sb.append(this.color2);
            sb.append(", color3=");
            sb.append(this.color3);
            sb.append(", color4=");
            return FloatList$$ExternalSyntheticOutline0.m(sb, this.color4, ')');
        }
    }

    public /* synthetic */ MetaBallParams() {
        GradientColor gradientColor = new GradientColor(0, 1, 0, 0, 0, 0);
        ArrayList arrayList = new ArrayList(3);
        for (int i = 0; i < 3; i++) {
            arrayList.add(new BallParams());
        }
        this(false, 0.0f, 1.0f, gradientColor, arrayList, new BlendParams());
    }

    public final GradientColor component4() {
        return this.gradientColor;
    }

    public final List<BallParams> component5() {
        return this.ballParamsList;
    }

    public final BlendParams component6() {
        return this.blendParams;
    }

    public final MetaBallParams copy(boolean z, float f, float f2, GradientColor gradientColor, List<BallParams> list, BlendParams blendParams) {
        return new MetaBallParams(z, f, f2, gradientColor, list, blendParams);
    }

    public final void copyFrom(MetaBallParams metaBallParams) {
        List<BallParams> list;
        List<BallParams> list2;
        List<BallParams> list3;
        this.valid = metaBallParams != null ? metaBallParams.valid : false;
        this.mode = metaBallParams != null ? metaBallParams.mode : 0.0f;
        this.index = metaBallParams != null ? metaBallParams.index : 1.0f;
        this.gradientColor.copyFrom(metaBallParams != null ? metaBallParams.gradientColor : null);
        this.ballParamsList.get(0).copyFrom((metaBallParams == null || (list3 = metaBallParams.ballParamsList) == null) ? null : list3.get(0));
        this.ballParamsList.get(1).copyFrom((metaBallParams == null || (list2 = metaBallParams.ballParamsList) == null) ? null : list2.get(1));
        this.ballParamsList.get(2).copyFrom((metaBallParams == null || (list = metaBallParams.ballParamsList) == null) ? null : list.get(2));
        this.blendParams.copyFrom(metaBallParams != null ? metaBallParams.blendParams : null);
    }

    public boolean equals(Object obj) {
        MetaBallParams metaBallParams = obj instanceof MetaBallParams ? (MetaBallParams) obj : null;
        return metaBallParams != null && this.valid == metaBallParams.valid && this.mode == metaBallParams.mode && this.index == metaBallParams.index && Intrinsics.areEqual(this.gradientColor, metaBallParams.gradientColor) && Intrinsics.areEqual(this.ballParamsList.get(0), metaBallParams.ballParamsList.get(0)) && Intrinsics.areEqual(this.ballParamsList.get(1), metaBallParams.ballParamsList.get(1)) && Intrinsics.areEqual(this.ballParamsList.get(2), metaBallParams.ballParamsList.get(2)) && Intrinsics.areEqual(this.blendParams, metaBallParams.blendParams);
    }

    public final List<BallParams> getAllBallParams() {
        return this.ballParamsList;
    }

    public final List<BallParams> getBallParamsList() {
        return this.ballParamsList;
    }

    public final BlendParams getBlendParams() {
        return this.blendParams;
    }

    public final BallParams getCurrentBallParams() {
        return this.ballParamsList.get(RangesKt___RangesKt.coerceIn(((int) this.index) - 1, 0, CollectionsKt__CollectionsKt.getLastIndex(this.ballParamsList)));
    }

    public final GradientColor getGradientColor() {
        return this.gradientColor;
    }

    public final float getIndex() {
        return this.index;
    }

    public final List<BallParams> getInfluenceBallParams() {
        int i = 0;
        int iCoerceIn = RangesKt___RangesKt.coerceIn(((int) this.index) - 1, 0, CollectionsKt__CollectionsKt.getLastIndex(this.ballParamsList));
        List<BallParams> list = this.ballParamsList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            if (i != iCoerceIn) {
                arrayList.add(obj);
            }
            i = i2;
        }
        return arrayList;
    }

    public final float getMode() {
        return this.mode;
    }

    public final boolean getValid() {
        return this.valid;
    }

    public final int hashCode() {
        return this.blendParams.hashCode() + ((this.ballParamsList.get(2).hashCode() + ((this.ballParamsList.get(1).hashCode() + ((this.ballParamsList.get(0).hashCode() + ((this.gradientColor.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.index, ChangeSize$$ExternalSyntheticOutline0.m(this.mode, Boolean.hashCode(this.valid) * 31, 31), 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final void setBallParamsList(List<BallParams> list) {
        this.ballParamsList = list;
    }

    public final void setBlendParams(BlendParams blendParams) {
        this.blendParams = blendParams;
    }

    public final void setGradientColor(GradientColor gradientColor) {
        this.gradientColor = gradientColor;
    }

    public final void setIndex(float f) {
        this.index = f;
    }

    public final void setMode(float f) {
        this.mode = f;
    }

    public final void setValid(boolean z) {
        this.valid = z;
    }

    public String toString() {
        return "MetaBallParams(valid=" + this.valid + ", mode=" + this.mode + ", index=" + this.index + ", gradientColor=" + this.gradientColor + ", ballParamsList=" + this.ballParamsList + ", blendParams=" + this.blendParams + ')';
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BallParams {
        public static final Companion Companion = new Companion();
        public float blendShape;
        public float corner;
        public float height;
        public float posX;
        public float posY;
        public float shapeRangeFactorX;
        public float shapeRangeFactorY;
        public float weight;
        public float width;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes4.dex */
        public final class Companion {
        }

        public BallParams(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
            this.posX = f;
            this.posY = f2;
            this.width = f3;
            this.height = f4;
            this.corner = f5;
            this.weight = f6;
            this.blendShape = f7;
            this.shapeRangeFactorX = f8;
            this.shapeRangeFactorY = f9;
        }

        public final BallParams copy(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
            return new BallParams(f, f2, f3, f4, f5, f6, f7, f8, f9);
        }

        public final void copyFrom(BallParams ballParams) {
            this.posX = ballParams != null ? ballParams.posX : 0.0f;
            this.posY = ballParams != null ? ballParams.posY : 0.0f;
            this.width = ballParams != null ? ballParams.width : 0.0f;
            this.height = ballParams != null ? ballParams.height : 0.0f;
            this.corner = ballParams != null ? ballParams.corner : 0.0f;
            this.weight = ballParams != null ? ballParams.weight : 1.0f;
            this.blendShape = ballParams != null ? ballParams.blendShape : 0.0f;
            this.shapeRangeFactorX = ballParams != null ? ballParams.shapeRangeFactorX : 0.0f;
            this.shapeRangeFactorY = ballParams != null ? ballParams.shapeRangeFactorY : 0.0f;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BallParams)) {
                return false;
            }
            BallParams ballParams = (BallParams) obj;
            return Float.compare(this.posX, ballParams.posX) == 0 && Float.compare(this.posY, ballParams.posY) == 0 && Float.compare(this.width, ballParams.width) == 0 && Float.compare(this.height, ballParams.height) == 0 && Float.compare(this.corner, ballParams.corner) == 0 && Float.compare(this.weight, ballParams.weight) == 0 && Float.compare(this.blendShape, ballParams.blendShape) == 0 && Float.compare(this.shapeRangeFactorX, ballParams.shapeRangeFactorX) == 0 && Float.compare(this.shapeRangeFactorY, ballParams.shapeRangeFactorY) == 0;
        }

        public final float getBlendShape() {
            return this.blendShape;
        }

        public final float getCorner() {
            return this.corner;
        }

        public final float getHeight() {
            return this.height;
        }

        public final float getPosX() {
            return this.posX;
        }

        public final float getPosY() {
            return this.posY;
        }

        public final float getShapeRangeFactorX() {
            return this.shapeRangeFactorX;
        }

        public final float getShapeRangeFactorY() {
            return this.shapeRangeFactorY;
        }

        public final float getWeight() {
            return this.weight;
        }

        public final float getWidth() {
            return this.width;
        }

        public final int hashCode() {
            return Float.hashCode(this.shapeRangeFactorY) + ChangeSize$$ExternalSyntheticOutline0.m(this.shapeRangeFactorX, ChangeSize$$ExternalSyntheticOutline0.m(this.blendShape, ChangeSize$$ExternalSyntheticOutline0.m(this.weight, ChangeSize$$ExternalSyntheticOutline0.m(this.corner, ChangeSize$$ExternalSyntheticOutline0.m(this.height, ChangeSize$$ExternalSyntheticOutline0.m(this.width, ChangeSize$$ExternalSyntheticOutline0.m(this.posY, Float.hashCode(this.posX) * 31, 31), 31), 31), 31), 31), 31), 31);
        }

        public final void setBlendShape(float f) {
            this.blendShape = f;
        }

        public final void setCorner(float f) {
            this.corner = f;
        }

        public final void setHeight(float f) {
            this.height = f;
        }

        public final void setPosX(float f) {
            this.posX = f;
        }

        public final void setPosY(float f) {
            this.posY = f;
        }

        public final void setShapeRangeFactorX(float f) {
            this.shapeRangeFactorX = f;
        }

        public final void setShapeRangeFactorY(float f) {
            this.shapeRangeFactorY = f;
        }

        public final void setWeight(float f) {
            this.weight = f;
        }

        public final void setWidth(float f) {
            this.width = f;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("BallParams(posX=");
            sb.append(this.posX);
            sb.append(", posY=");
            sb.append(this.posY);
            sb.append(", width=");
            sb.append(this.width);
            sb.append(", height=");
            sb.append(this.height);
            sb.append(", corner=");
            sb.append(this.corner);
            sb.append(", weight=");
            sb.append(this.weight);
            sb.append(", blendShape=");
            sb.append(this.blendShape);
            sb.append(", shapeRangeFactorX=");
            sb.append(this.shapeRangeFactorX);
            sb.append(", shapeRangeFactorY=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.shapeRangeFactorY, ')');
        }

        public /* synthetic */ BallParams() {
            this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BlendParams {
        public static final Companion Companion = new Companion();
        public float antiAliasing;
        public float blendStrength;
        public float colorFade;
        public float colorRange;
        public float colorSpeedPixel;
        public float edgeFade;
        public float shapeChangeRangeX;
        public float shapeChangeRangeY;
        public float shapeDis;
        public float strengthSmooth;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes4.dex */
        public final class Companion {
        }

        public /* synthetic */ BlendParams() {
            this(4.0f, 5.0f, 40.0f, 29.0f, 15.0f, 12.0f, 28.0f, 50.0f, 50.0f, 2.5f);
        }

        public final BlendParams copy(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
            return new BlendParams(f, f2, f3, f4, f5, f6, f7, f8, f9, f10);
        }

        public final void copyFrom(BlendParams blendParams) {
            this.antiAliasing = blendParams != null ? blendParams.antiAliasing : 2.0f;
            this.shapeChangeRangeX = blendParams != null ? blendParams.shapeChangeRangeX : 0.0f;
            this.shapeChangeRangeY = blendParams != null ? blendParams.shapeChangeRangeY : 0.0f;
            this.shapeDis = blendParams != null ? blendParams.shapeDis : 0.0f;
            this.edgeFade = blendParams != null ? blendParams.edgeFade : 0.0f;
            this.strengthSmooth = blendParams != null ? blendParams.strengthSmooth : 0.0f;
            this.blendStrength = blendParams != null ? blendParams.blendStrength : 0.0f;
            this.colorSpeedPixel = blendParams != null ? blendParams.colorSpeedPixel : 0.0f;
            this.colorRange = blendParams != null ? blendParams.colorRange : 0.0f;
            this.colorFade = blendParams != null ? blendParams.colorFade : 1.0f;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BlendParams)) {
                return false;
            }
            BlendParams blendParams = (BlendParams) obj;
            return Float.compare(this.antiAliasing, blendParams.antiAliasing) == 0 && Float.compare(this.shapeChangeRangeX, blendParams.shapeChangeRangeX) == 0 && Float.compare(this.shapeChangeRangeY, blendParams.shapeChangeRangeY) == 0 && Float.compare(this.shapeDis, blendParams.shapeDis) == 0 && Float.compare(this.edgeFade, blendParams.edgeFade) == 0 && Float.compare(this.strengthSmooth, blendParams.strengthSmooth) == 0 && Float.compare(this.blendStrength, blendParams.blendStrength) == 0 && Float.compare(this.colorSpeedPixel, blendParams.colorSpeedPixel) == 0 && Float.compare(this.colorRange, blendParams.colorRange) == 0 && Float.compare(this.colorFade, blendParams.colorFade) == 0;
        }

        public final float getAntiAliasing() {
            return this.antiAliasing;
        }

        public final float getBlendStrength() {
            return this.blendStrength;
        }

        public final float getColorFade() {
            return this.colorFade;
        }

        public final float getColorRange() {
            return this.colorRange;
        }

        public final float getColorSpeedPixel() {
            return this.colorSpeedPixel;
        }

        public final float getEdgeFade() {
            return this.edgeFade;
        }

        public final float getShapeChangeRangeX() {
            return this.shapeChangeRangeX;
        }

        public final float getShapeChangeRangeY() {
            return this.shapeChangeRangeY;
        }

        public final float getShapeDis() {
            return this.shapeDis;
        }

        public final float getStrengthSmooth() {
            return this.strengthSmooth;
        }

        public final int hashCode() {
            return Float.hashCode(this.colorFade) + ChangeSize$$ExternalSyntheticOutline0.m(this.colorRange, ChangeSize$$ExternalSyntheticOutline0.m(this.colorSpeedPixel, ChangeSize$$ExternalSyntheticOutline0.m(this.blendStrength, ChangeSize$$ExternalSyntheticOutline0.m(this.strengthSmooth, ChangeSize$$ExternalSyntheticOutline0.m(this.edgeFade, ChangeSize$$ExternalSyntheticOutline0.m(this.shapeDis, ChangeSize$$ExternalSyntheticOutline0.m(this.shapeChangeRangeY, ChangeSize$$ExternalSyntheticOutline0.m(this.shapeChangeRangeX, Float.hashCode(this.antiAliasing) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
        }

        public final void setAntiAliasing(float f) {
            this.antiAliasing = f;
        }

        public final void setBlendStrength(float f) {
            this.blendStrength = f;
        }

        public final void setColorFade(float f) {
            this.colorFade = f;
        }

        public final void setColorRange(float f) {
            this.colorRange = f;
        }

        public final void setColorSpeedPixel(float f) {
            this.colorSpeedPixel = f;
        }

        public final void setEdgeFade(float f) {
            this.edgeFade = f;
        }

        public final void setShapeChangeRangeX(float f) {
            this.shapeChangeRangeX = f;
        }

        public final void setShapeChangeRangeY(float f) {
            this.shapeChangeRangeY = f;
        }

        public final void setShapeDis(float f) {
            this.shapeDis = f;
        }

        public final void setStrengthSmooth(float f) {
            this.strengthSmooth = f;
        }

        public String toString() {
            return "BlendParams()";
        }

        public BlendParams(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
            this.antiAliasing = f;
            this.shapeChangeRangeX = f2;
            this.shapeChangeRangeY = f3;
            this.shapeDis = f4;
            this.edgeFade = f5;
            this.strengthSmooth = f6;
            this.blendStrength = f7;
            this.colorSpeedPixel = f8;
            this.colorRange = f9;
            this.colorFade = f10;
        }
    }

    public MetaBallParams(boolean z, float f, float f2, GradientColor gradientColor, List<BallParams> list, BlendParams blendParams) {
        this.valid = z;
        this.mode = f;
        this.index = f2;
        this.gradientColor = gradientColor;
        this.ballParamsList = list;
        this.blendParams = blendParams;
    }
}
