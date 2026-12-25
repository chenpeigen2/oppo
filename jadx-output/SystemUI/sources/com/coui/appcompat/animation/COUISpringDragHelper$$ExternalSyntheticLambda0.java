package com.coui.appcompat.animation;

import com.coui.appcompat.animation.COUISpringDragHelper;
import java.util.Comparator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUISpringDragHelper$$ExternalSyntheticLambda0 implements Comparator {
    public /* synthetic */ float f$0;
    public /* synthetic */ float f$1;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        float f = this.f$0;
        float f2 = this.f$1;
        COUISpringDragHelper.Vec2 vec2 = (COUISpringDragHelper.Vec2) obj;
        COUISpringDragHelper.Vec2 vec22 = (COUISpringDragHelper.Vec2) obj2;
        int i = (int) (vec2.mY - vec22.mY);
        if (i != 0) {
            return f > 0.0f ? i : -i;
        }
        int i2 = (int) (vec2.mX - vec22.mX);
        return f2 > 0.0f ? i2 : -i2;
    }
}
