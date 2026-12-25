package com.android.systemui.shared.customization.data;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SensorLocation {
    public static final Companion Companion = new Companion();
    private static final String DELIMITER = ",";
    public final int naturalCenterX;
    public final int naturalCenterY;
    public final int naturalRadius;
    public final float scale;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SensorLocation decode(String str) {
            List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{","}, 0, 6);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(Float.valueOf(Float.parseFloat((String) it.next())));
            }
            float[] floatArray = CollectionsKt___CollectionsKt.toFloatArray(arrayList);
            return new SensorLocation((int) floatArray[0], (int) floatArray[1], floatArray[3], (int) floatArray[2]);
        }
    }

    public SensorLocation(int i, int i2, float f, int i3) {
        this.naturalCenterX = i;
        this.naturalCenterY = i2;
        this.naturalRadius = i3;
        this.scale = f;
    }

    public final SensorLocation copy(int i, int i2, int i3, float f) {
        return new SensorLocation(i, i2, f, i3);
    }

    public final String encode() {
        return ArraysKt___ArraysKt.joinToString$default(new float[]{this.naturalCenterX, this.naturalCenterY, this.naturalRadius, this.scale}, null, 62);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SensorLocation)) {
            return false;
        }
        SensorLocation sensorLocation = (SensorLocation) obj;
        return this.naturalCenterX == sensorLocation.naturalCenterX && this.naturalCenterY == sensorLocation.naturalCenterY && this.naturalRadius == sensorLocation.naturalRadius && Float.compare(this.scale, sensorLocation.scale) == 0;
    }

    public final float getCenterX() {
        return this.naturalCenterX * this.scale;
    }

    public final float getCenterY() {
        return this.naturalCenterY * this.scale;
    }

    public final float getRadius() {
        return this.naturalRadius * this.scale;
    }

    public final int hashCode() {
        return Float.hashCode(this.scale) + MonoSpline$$ExternalSyntheticOutline0.m(this.naturalRadius, MonoSpline$$ExternalSyntheticOutline0.m(this.naturalCenterY, Integer.hashCode(this.naturalCenterX) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("SensorLocation(naturalCenterX=", this.naturalCenterX, this.naturalCenterY, ", naturalCenterY=", ", naturalRadius=");
        sbM.append(this.naturalRadius);
        sbM.append(", scale=");
        sbM.append(this.scale);
        sbM.append(")");
        return sbM.toString();
    }
}
