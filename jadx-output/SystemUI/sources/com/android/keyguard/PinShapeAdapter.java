package com.android.keyguard;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import com.android.systemui.bouncer.shared.constants.PinBouncerConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.random.Random;
import kotlin.random.RandomKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PinShapeAdapter {
    private List<Integer> shapes = new ArrayList();
    private final Random random = RandomKt.Random(System.currentTimeMillis());

    public PinShapeAdapter(Context context) throws Resources.NotFoundException {
        TypedArray typedArrayObtainTypedArray = context.getResources().obtainTypedArray(PinBouncerConstants.pinShapes);
        int length = typedArrayObtainTypedArray.length();
        for (int i = 0; i < length; i++) {
            this.shapes.add(Integer.valueOf(typedArrayObtainTypedArray.getResourceId(i, 0)));
        }
        Collections.shuffle(this.shapes);
        typedArrayObtainTypedArray.recycle();
    }

    public final Random getRandom() {
        return this.random;
    }

    public final int getShape(int i) {
        List<Integer> list = this.shapes;
        int size = list.size();
        int i2 = i % size;
        return list.get(i2 + (size & (((i2 ^ size) & ((-i2) | i2)) >> 31))).intValue();
    }

    public final List<Integer> getShapes() {
        return this.shapes;
    }

    public final void setShapes(List<Integer> list) {
        this.shapes = list;
    }
}
