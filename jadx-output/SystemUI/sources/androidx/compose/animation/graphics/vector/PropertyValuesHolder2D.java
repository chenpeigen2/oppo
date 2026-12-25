package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.Easing;
import androidx.compose.ui.graphics.vector.PathNode;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PropertyValuesHolder2D extends PropertyValuesHolder {
    private final Easing interpolator;
    private final List<PathNode> pathData;
    private final String xPropertyName;
    private final String yPropertyName;

    /* JADX WARN: Multi-variable type inference failed */
    public PropertyValuesHolder2D(String str, String str2, List<? extends PathNode> list, Easing easing) {
        this.xPropertyName = str;
        this.yPropertyName = str2;
        this.pathData = list;
        this.interpolator = easing;
    }

    public final String component1() {
        return this.xPropertyName;
    }

    public final String component2() {
        return this.yPropertyName;
    }

    public final List<PathNode> component3() {
        return this.pathData;
    }

    public final Easing component4() {
        return this.interpolator;
    }

    public final PropertyValuesHolder2D copy(String str, String str2, List<? extends PathNode> list, Easing easing) {
        return new PropertyValuesHolder2D(str, str2, list, easing);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PropertyValuesHolder2D)) {
            return false;
        }
        PropertyValuesHolder2D propertyValuesHolder2D = (PropertyValuesHolder2D) obj;
        return Intrinsics.areEqual(this.xPropertyName, propertyValuesHolder2D.xPropertyName) && Intrinsics.areEqual(this.yPropertyName, propertyValuesHolder2D.yPropertyName) && Intrinsics.areEqual(this.pathData, propertyValuesHolder2D.pathData) && Intrinsics.areEqual(this.interpolator, propertyValuesHolder2D.interpolator);
    }

    public final Easing getInterpolator() {
        return this.interpolator;
    }

    public final List<PathNode> getPathData() {
        return this.pathData;
    }

    public final String getXPropertyName() {
        return this.xPropertyName;
    }

    public final String getYPropertyName() {
        return this.yPropertyName;
    }

    public final int hashCode() {
        return this.interpolator.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.xPropertyName.hashCode() * 31, 31, this.yPropertyName), 31, this.pathData);
    }

    public String toString() {
        return "PropertyValuesHolder2D(xPropertyName=" + this.xPropertyName + ", yPropertyName=" + this.yPropertyName + ", pathData=" + this.pathData + ", interpolator=" + this.interpolator + ')';
    }
}
