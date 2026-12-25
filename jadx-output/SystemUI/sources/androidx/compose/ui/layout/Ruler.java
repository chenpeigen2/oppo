package androidx.compose.ui.layout;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class Ruler {
    private final Function2 calculate;

    public Ruler(Function2 function2) {
        this.calculate = function2;
    }

    public abstract float calculateCoordinate$ui(float f, LayoutCoordinates layoutCoordinates, LayoutCoordinates layoutCoordinates2);

    public final Function2 getCalculate$ui() {
        return this.calculate;
    }
}
