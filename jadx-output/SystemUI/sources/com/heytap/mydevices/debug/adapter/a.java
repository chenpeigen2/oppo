package com.heytap.mydevices.debug.adapter;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class a {
    public final List a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    public a(List list, float f, float f2, float f3, float f4) {
        this.a = list;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    public static a a(a aVar, float f, float f2, float f3, float f4, int i) {
        float f5 = f;
        List list = aVar.a;
        if ((i & 2) != 0) {
            f5 = aVar.b;
        }
        if ((i & 4) != 0) {
            f2 = aVar.c;
        }
        if ((i & 8) != 0) {
            f3 = aVar.d;
        }
        if ((i & 16) != 0) {
            f4 = aVar.e;
        }
        float f6 = f4;
        float f7 = f3;
        return new a(list, f5, f2, f7, f6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.a, aVar.a) && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.c, aVar.c) == 0 && Float.compare(this.d, aVar.d) == 0 && Float.compare(this.e, aVar.e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + ChangeSize$$ExternalSyntheticOutline0.m(this.d, ChangeSize$$ExternalSyntheticOutline0.m(this.c, ChangeSize$$ExternalSyntheticOutline0.m(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        List list = this.a;
        StringBuilder sb = new StringBuilder("MatrixRow(items=");
        sb.append(list);
        sb.append(", scaleX=");
        sb.append(this.b);
        sb.append(", scaleY=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sb, this.c, ", alpha=", this.d, ", translationY=");
        return DpCornerSize$$ExternalSyntheticOutline0.m(this.e, ")", sb);
    }

    public /* synthetic */ a(List list) {
        this(list, 1.0f, 1.0f, 1.0f, 0.0f);
    }
}
