package com.oplusos.systemui.common.outline;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface PathCornerDrawable {
    float getCornerRadius();

    Float getCornerWeight();

    CornerOutlineProvider getPathProvider();

    void invalidatePath();

    void setAnimationEnable(boolean z);

    void setBlockPathProvider(CornerOutlineProvider cornerOutlineProvider);

    default void setDeformFraction(Float f) {
    }

    void setPathProvider(CornerOutlineProvider cornerOutlineProvider);
}
