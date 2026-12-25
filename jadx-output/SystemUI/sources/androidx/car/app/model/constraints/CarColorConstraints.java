package androidx.car.app.model.constraints;

import java.lang.invoke.VarHandle;
import java.util.HashSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CarColorConstraints {
    public static final CarColorConstraints UNCONSTRAINED = create(new int[]{0, 1, 2, 3, 4, 5, 6, 7});
    public HashSet mAllowedTypes;

    static {
        create(new int[]{1, 2, 3, 4, 5, 6, 7});
    }

    public static CarColorConstraints create(int[] iArr) {
        CarColorConstraints carColorConstraints = new CarColorConstraints();
        carColorConstraints.mAllowedTypes = new HashSet();
        for (int i : iArr) {
            carColorConstraints.mAllowedTypes.add(Integer.valueOf(i));
        }
        VarHandle.storeStoreFence();
        return carColorConstraints;
    }
}
