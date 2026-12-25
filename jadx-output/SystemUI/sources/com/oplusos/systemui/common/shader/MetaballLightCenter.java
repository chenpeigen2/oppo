package com.oplusos.systemui.common.shader;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MetaballLightCenter {
    public final float x;
    public final float y;

    public MetaballLightCenter(float f, float f2) {
        this.x = f;
        this.y = f2;
    }

    public final MetaballLightCenter copy(float f, float f2) {
        return new MetaballLightCenter(f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MetaballLightCenter)) {
            return false;
        }
        MetaballLightCenter metaballLightCenter = (MetaballLightCenter) obj;
        return Float.compare(this.x, metaballLightCenter.x) == 0 && Float.compare(this.y, metaballLightCenter.y) == 0;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final int hashCode() {
        return Float.hashCode(this.y) + (Float.hashCode(this.x) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MetaballLightCenter(x=");
        sb.append(this.x);
        sb.append(", y=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.y, ')');
    }
}
