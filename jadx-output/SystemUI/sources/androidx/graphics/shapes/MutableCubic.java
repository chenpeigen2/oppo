package androidx.graphics.shapes;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MutableCubic extends Cubic {
    public MutableCubic() {
        super(new float[8]);
    }

    public final void interpolate(Cubic cubic, Cubic cubic2, float f) {
        for (int i = 0; i < 8; i++) {
            getPoints$graphics_shapes()[i] = Utils.interpolate(cubic.getPoints$graphics_shapes()[i], cubic2.getPoints$graphics_shapes()[i], f);
        }
    }

    public final void transform(PointTransformer pointTransformer) {
        transformOnePoint(pointTransformer, 0);
        transformOnePoint(pointTransformer, 2);
        transformOnePoint(pointTransformer, 4);
        transformOnePoint(pointTransformer, 6);
    }

    public final void transformOnePoint(PointTransformer pointTransformer, int i) {
        int i2 = i + 1;
        long jMo1937transformXgqJiTY = pointTransformer.mo1937transformXgqJiTY(getPoints$graphics_shapes()[i], getPoints$graphics_shapes()[i2]);
        getPoints$graphics_shapes()[i] = Float.intBitsToFloat((int) (jMo1937transformXgqJiTY >> 32));
        getPoints$graphics_shapes()[i2] = Float.intBitsToFloat((int) (4294967295L & jMo1937transformXgqJiTY));
    }
}
