package com.oplus.deviceplugin.sdk.ui.view.drawable;

import android.graphics.BlendMode;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class e {
    public final IShadowEdgeEffect.EdgeStyle a;
    public final IShadowEdgeEffect.ShadowStyle b;
    public final float c;
    public final float d;
    public final float e;

    public e(IShadowEdgeEffect.EdgeStyle edgeStyle, IShadowEdgeEffect.ShadowStyle shadowStyle, float f, float f2, float f3) {
        BlendMode blendMode = BlendMode.SRC_OVER;
        this.a = edgeStyle;
        this.b = shadowStyle;
        this.c = f;
        this.d = f2;
        this.e = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.a != eVar.a || this.b != eVar.b || Float.compare(0.4f, 0.4f) != 0 || Float.compare(1.0f, 1.0f) != 0 || Float.compare(0.0f, 0.0f) != 0 || Float.compare(this.c, eVar.c) != 0 || Float.compare(this.d, eVar.d) != 0 || Float.compare(this.e, eVar.e) != 0) {
            return false;
        }
        BlendMode blendMode = BlendMode.SRC_OVER;
        return true;
    }

    public final int hashCode() {
        return BlendMode.SRC_OVER.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.e, ChangeSize$$ExternalSyntheticOutline0.m(this.d, ChangeSize$$ExternalSyntheticOutline0.m(this.c, ChangeSize$$ExternalSyntheticOutline0.m(0.0f, ChangeSize$$ExternalSyntheticOutline0.m(1.0f, ChangeSize$$ExternalSyntheticOutline0.m(0.4f, (this.b.hashCode() + ((this.a.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(0, Boolean.hashCode(false) * 31, 31)) * 31)) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        BlendMode blendMode = BlendMode.SRC_OVER;
        StringBuilder sb = new StringBuilder("StrokeParams(isDarkMode=false, cornerType=0, edgeStyle=");
        sb.append(this.a);
        sb.append(", shadowStyle=");
        sb.append(this.b);
        sb.append(", lineAlpha=0.4, lineWidth=1.0, lineAngle=0.0, fadeAlphaIn=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sb, this.c, ", fadeAlphaOut=", this.d, ", fadeWidthScale=");
        sb.append(this.e);
        sb.append(", paintBlendMode=");
        sb.append(blendMode);
        sb.append(")");
        return sb.toString();
    }
}
