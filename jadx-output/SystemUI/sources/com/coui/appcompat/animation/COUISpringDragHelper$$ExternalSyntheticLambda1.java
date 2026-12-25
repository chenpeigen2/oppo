package com.coui.appcompat.animation;

import com.coui.appcompat.animation.COUISpringDragHelper;
import java.util.Comparator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUISpringDragHelper$$ExternalSyntheticLambda1 implements Comparator {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ float f$0;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.$r8$classId;
        float f = this.f$0;
        COUISpringDragHelper.Vec2 vec2 = (COUISpringDragHelper.Vec2) obj;
        COUISpringDragHelper.Vec2 vec22 = (COUISpringDragHelper.Vec2) obj2;
        switch (i) {
            case 0:
                int i2 = (int) (vec2.mY - vec22.mY);
                if (i2 == 0) {
                    i2 = (int) (vec2.mX - vec22.mX);
                    if (f > 0.0f) {
                        return i2;
                    }
                } else if (f > 0.0f) {
                    return i2;
                }
                return -i2;
            default:
                int i3 = (int) (vec2.mX - vec22.mX);
                if (i3 == 0) {
                    i3 = (int) (vec2.mY - vec22.mY);
                    if (f > 0.0f) {
                        return i3;
                    }
                } else if (f > 0.0f) {
                    return i3;
                }
                return -i3;
        }
    }
}
