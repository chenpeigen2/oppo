package com.android.systemui.assist.ui;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.Log;
import android.util.Pair;
import androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PerimeterPathGuide {
    public int mBottomCornerRadiusPx;
    public CircularCornerPathRenderer mCornerPathRenderer;
    public int mDeviceHeightPx;
    public int mDeviceWidthPx;
    public int mEdgeInset;
    public RegionAttributes[] mRegions;
    public int mRotation;
    public PathMeasure mScratchPathMeasure;
    public int mTopCornerRadiusPx;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Region {
        public static final /* synthetic */ Region[] $VALUES;
        public static final Region BOTTOM;

        static {
            Region region = new Region("BOTTOM", 0);
            BOTTOM = region;
            $VALUES = new Region[]{region, new Region("BOTTOM_RIGHT", 1), new Region("RIGHT", 2), new Region("TOP_RIGHT", 3), new Region("TOP", 4), new Region("TOP_LEFT", 5), new Region("LEFT", 6), new Region("BOTTOM_LEFT", 7)};
        }

        public static Region valueOf(String str) {
            return (Region) Enum.valueOf(Region.class, str);
        }

        public static Region[] values() {
            return (Region[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RegionAttributes {
        public float absoluteLength;
        public float endCoordinate;
        public float normalizedLength;
        public Path path;
    }

    public final void computeRegions() {
        CircularCornerPathRenderer circularCornerPathRenderer = this.mCornerPathRenderer;
        int i = this.mEdgeInset;
        RegionAttributes[] regionAttributesArr = this.mRegions;
        int i2 = this.mDeviceWidthPx;
        int i3 = this.mDeviceHeightPx;
        int i4 = this.mRotation;
        int i5 = i4 != 1 ? i4 != 2 ? i4 != 3 ? 0 : -270 : -180 : -90;
        Matrix matrix = new Matrix();
        matrix.postRotate(i5, i2 / 2, i3 / 2);
        int i6 = this.mRotation;
        if (i6 == 1 || i6 == 3) {
            matrix.postTranslate((i3 - i2) / 2, (i2 - i3) / 2);
        } else {
            i3 = i2;
            i2 = i3;
        }
        CornerPathRenderer$Corner rotatedCorner = getRotatedCorner(CornerPathRenderer$Corner.BOTTOM_LEFT);
        CornerPathRenderer$Corner rotatedCorner2 = getRotatedCorner(CornerPathRenderer$Corner.BOTTOM_RIGHT);
        CornerPathRenderer$Corner rotatedCorner3 = getRotatedCorner(CornerPathRenderer$Corner.TOP_LEFT);
        CornerPathRenderer$Corner rotatedCorner4 = getRotatedCorner(CornerPathRenderer$Corner.TOP_RIGHT);
        regionAttributesArr[7].path = circularCornerPathRenderer.getInsetPath(rotatedCorner, i);
        regionAttributesArr[1].path = circularCornerPathRenderer.getInsetPath(rotatedCorner2, i);
        regionAttributesArr[3].path = circularCornerPathRenderer.getInsetPath(rotatedCorner4, i);
        regionAttributesArr[5].path = circularCornerPathRenderer.getInsetPath(rotatedCorner3, i);
        regionAttributesArr[7].path.transform(matrix);
        regionAttributesArr[1].path.transform(matrix);
        regionAttributesArr[3].path.transform(matrix);
        regionAttributesArr[5].path.transform(matrix);
        Path path = new Path();
        path.moveTo(getPhysicalCornerRadius(rotatedCorner), i2 - i);
        path.lineTo(i3 - getPhysicalCornerRadius(rotatedCorner2), i2 - i);
        regionAttributesArr[0].path = path;
        Path path2 = new Path();
        path2.moveTo(i3 - getPhysicalCornerRadius(rotatedCorner4), i);
        path2.lineTo(getPhysicalCornerRadius(rotatedCorner3), i);
        regionAttributesArr[4].path = path2;
        Path path3 = new Path();
        path3.moveTo(i3 - i, i2 - getPhysicalCornerRadius(rotatedCorner2));
        path3.lineTo(i3 - i, getPhysicalCornerRadius(rotatedCorner4));
        regionAttributesArr[2].path = path3;
        Path path4 = new Path();
        path4.moveTo(i, getPhysicalCornerRadius(rotatedCorner3));
        path4.lineTo(i, i2 - getPhysicalCornerRadius(rotatedCorner));
        regionAttributesArr[6].path = path4;
        PathMeasure pathMeasure = new PathMeasure();
        float f = 0.0f;
        float f2 = 0.0f;
        for (int i7 = 0; i7 < regionAttributesArr.length; i7++) {
            pathMeasure.setPath(regionAttributesArr[i7].path, false);
            regionAttributesArr[i7].absoluteLength = pathMeasure.getLength();
            f2 += regionAttributesArr[i7].absoluteLength;
        }
        for (RegionAttributes regionAttributes : regionAttributesArr) {
            float f3 = regionAttributes.absoluteLength;
            regionAttributes.normalizedLength = f3 / f2;
            f += f3;
            regionAttributes.endCoordinate = f / f2;
        }
        regionAttributesArr[regionAttributesArr.length - 1].endCoordinate = 1.0f;
    }

    public float getBottomCornerRadiusPx() {
        return this.mBottomCornerRadiusPx;
    }

    public float getPerimeterPx() {
        float f = 0.0f;
        for (RegionAttributes regionAttributes : this.mRegions) {
            f += regionAttributes.absoluteLength;
        }
        return f;
    }

    public final int getPhysicalCornerRadius(CornerPathRenderer$Corner cornerPathRenderer$Corner) {
        return (cornerPathRenderer$Corner == CornerPathRenderer$Corner.BOTTOM_LEFT || cornerPathRenderer$Corner == CornerPathRenderer$Corner.BOTTOM_RIGHT) ? this.mBottomCornerRadiusPx : this.mTopCornerRadiusPx;
    }

    public final CornerPathRenderer$Corner getRotatedCorner(CornerPathRenderer$Corner cornerPathRenderer$Corner) {
        int iOrdinal = cornerPathRenderer$Corner.ordinal();
        int i = this.mRotation;
        if (i == 1) {
            iOrdinal += 3;
        } else if (i == 2) {
            iOrdinal += 2;
        } else if (i == 3) {
            iOrdinal++;
        }
        return CornerPathRenderer$Corner.values()[iOrdinal % 4];
    }

    public final Pair placePoint(float f) {
        Region region;
        Region region2;
        RegionAttributes[] regionAttributesArr = this.mRegions;
        if (0.0f > f || f > 1.0f) {
            f = ((f % 1.0f) + 1.0f) % 1.0f;
        }
        float f2 = (f < 0.0f || f > 1.0f) ? ((f % 1.0f) + 1.0f) % 1.0f : f;
        Region[] regionArrValues = Region.values();
        int length = regionArrValues.length;
        int i = 0;
        while (true) {
            region = Region.BOTTOM;
            if (i >= length) {
                Log.e("PerimeterPathGuide", "Fell out of getRegionForPoint");
                region2 = region;
                break;
            }
            region2 = regionArrValues[i];
            if (f2 <= regionAttributesArr[region2.ordinal()].endCoordinate) {
                break;
            }
            i++;
        }
        return region2.equals(region) ? Pair.create(region2, Float.valueOf(f / regionAttributesArr[region2.ordinal()].normalizedLength)) : Pair.create(region2, Float.valueOf((f - regionAttributesArr[region2.ordinal() - 1].endCoordinate) / regionAttributesArr[region2.ordinal()].normalizedLength));
    }

    public void setRotation(int i) {
        if (i != this.mRotation) {
            if (i != 0 && i != 1 && i != 2 && i != 3) {
                WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "Invalid rotation provided: ", "PerimeterPathGuide");
            } else {
                this.mRotation = i;
                computeRegions();
            }
        }
    }

    public final void strokeRegion(Path path, Region region, float f, float f2) {
        if (f == f2) {
            return;
        }
        this.mScratchPathMeasure.setPath(this.mRegions[region.ordinal()].path, false);
        PathMeasure pathMeasure = this.mScratchPathMeasure;
        pathMeasure.getSegment(pathMeasure.getLength() * f, this.mScratchPathMeasure.getLength() * f2, path, true);
    }

    public final void strokeSegmentInternal(Path path, float f, float f2) {
        Pair pairPlacePoint = placePoint(f);
        Pair pairPlacePoint2 = placePoint(f2);
        boolean zEquals = ((Region) pairPlacePoint.first).equals(pairPlacePoint2.first);
        Object obj = pairPlacePoint.first;
        if (zEquals) {
            strokeRegion(path, (Region) obj, ((Float) pairPlacePoint.second).floatValue(), ((Float) pairPlacePoint2.second).floatValue());
            return;
        }
        strokeRegion(path, (Region) obj, ((Float) pairPlacePoint.second).floatValue(), 1.0f);
        boolean z = false;
        for (Region region : Region.values()) {
            if (region.equals(pairPlacePoint.first)) {
                z = true;
            } else if (!z) {
                continue;
            } else {
                if (region.equals(pairPlacePoint2.first)) {
                    strokeRegion(path, region, 0.0f, ((Float) pairPlacePoint2.second).floatValue());
                    return;
                }
                strokeRegion(path, region, 0.0f, 1.0f);
            }
        }
    }
}
