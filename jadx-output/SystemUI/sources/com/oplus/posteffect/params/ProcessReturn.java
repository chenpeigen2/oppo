package com.oplus.posteffect.params;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ProcessReturn {
    private final Vec2 dir_c;
    public final float dis;
    public final float p;
    private final Vec2 point_c;
    private final MetaBallRect rect_c;
    public final float shortLen;

    public ProcessReturn(MetaBallRect metaBallRect, Vec2 vec2, Vec2 vec22, float f, float f2, float f3) {
        this.rect_c = metaBallRect;
        this.dir_c = vec2;
        this.point_c = vec22;
        this.p = f;
        this.dis = f2;
        this.shortLen = f3;
    }

    public final MetaBallRect component1() {
        return this.rect_c;
    }

    public final Vec2 component2() {
        return this.dir_c;
    }

    public final Vec2 component3() {
        return this.point_c;
    }

    public final ProcessReturn copy(MetaBallRect metaBallRect, Vec2 vec2, Vec2 vec22, float f, float f2, float f3) {
        return new ProcessReturn(metaBallRect, vec2, vec22, f, f2, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProcessReturn)) {
            return false;
        }
        ProcessReturn processReturn = (ProcessReturn) obj;
        return Intrinsics.areEqual(this.rect_c, processReturn.rect_c) && Intrinsics.areEqual(this.dir_c, processReturn.dir_c) && Intrinsics.areEqual(this.point_c, processReturn.point_c) && Float.compare(this.p, processReturn.p) == 0 && Float.compare(this.dis, processReturn.dis) == 0 && Float.compare(this.shortLen, processReturn.shortLen) == 0;
    }

    public final Vec2 getDir_c() {
        return this.dir_c;
    }

    public final float getDis() {
        return this.dis;
    }

    public final float getP() {
        return this.p;
    }

    public final Vec2 getPoint_c() {
        return this.point_c;
    }

    public final MetaBallRect getRect_c() {
        return this.rect_c;
    }

    public final float getShortLen() {
        return this.shortLen;
    }

    public final int hashCode() {
        return Float.hashCode(this.shortLen) + ChangeSize$$ExternalSyntheticOutline0.m(this.dis, ChangeSize$$ExternalSyntheticOutline0.m(this.p, (this.point_c.hashCode() + ((this.dir_c.hashCode() + (this.rect_c.hashCode() * 31)) * 31)) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ProcessReturn(rect_c=");
        sb.append(this.rect_c);
        sb.append(", dir_c=");
        sb.append(this.dir_c);
        sb.append(", point_c=");
        sb.append(this.point_c);
        sb.append(", p=");
        sb.append(this.p);
        sb.append(", dis=");
        sb.append(this.dis);
        sb.append(", shortLen=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.shortLen, ')');
    }
}
