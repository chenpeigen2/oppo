package com.oplus.physicsengine.engine;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Transform {
    public float scaleX;
    public float scaleY;
    public float x;
    public float y;

    public final String toString() {
        StringBuilder sb = new StringBuilder("Transform{x=");
        sb.append(this.x);
        sb.append(", y=");
        sb.append(this.y);
        sb.append(", scaleX=");
        sb.append(this.scaleX);
        sb.append(", scaleY=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.scaleY, '}');
    }
}
