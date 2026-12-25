package com.oplus.deviceplugin.sdk.ui.view.drawable;

import android.graphics.BlendMode;
import com.coui.appcompat.shadowedge.COUIShadowEdgeDrawable;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class f {
    public static final e a;
    public static final e b;

    static {
        IShadowEdgeEffect.EdgeStyle edgeStyle = IShadowEdgeEffect.EdgeStyle.EDGE_STYLE_1;
        IShadowEdgeEffect.ShadowStyle shadowStyle = IShadowEdgeEffect.ShadowStyle.SHADOW_STYLE_1;
        BlendMode blendMode = BlendMode.SRC_OVER;
        a = new e(edgeStyle, shadowStyle, 0.35f, 0.9f, 0.7f);
        b = new e(IShadowEdgeEffect.EdgeStyle.EDGE_STYLE_0, IShadowEdgeEffect.ShadowStyle.SHADOW_STYLE_0, 0.1f, 0.13f, 0.4f);
    }

    public static void a(COUIShadowEdgeDrawable cOUIShadowEdgeDrawable, e eVar, float f, float f2, c cVar) {
        boolean z = cVar.a != eVar;
        boolean z2 = Float.isNaN(cVar.b) || cVar.b != f;
        boolean z3 = Float.isNaN(cVar.c) || cVar.c != f2;
        if (z || z2 || z3) {
            if (z) {
                cOUIShadowEdgeDrawable.setEdgeEnable(true);
                cOUIShadowEdgeDrawable.setShadowEnable(true);
                cOUIShadowEdgeDrawable.setCornerRadius(f);
                cOUIShadowEdgeDrawable.setWeight(f2);
                eVar.getClass();
                cOUIShadowEdgeDrawable.setIsDarkMode(false);
                cOUIShadowEdgeDrawable.setCornerType(0);
                cOUIShadowEdgeDrawable.setEdgeStyle(eVar.a);
                cOUIShadowEdgeDrawable.setShadowStyle(eVar.b);
                cOUIShadowEdgeDrawable.setLineAlpha(0.4f);
                cOUIShadowEdgeDrawable.setLineWidth(1.0f);
                cOUIShadowEdgeDrawable.setLineAngle(0.0f);
                cOUIShadowEdgeDrawable.setFadeAlpha(eVar.c, eVar.d);
                cOUIShadowEdgeDrawable.setFadeWidthScale(eVar.e);
                cOUIShadowEdgeDrawable.setPaintBlendMode(BlendMode.SRC_OVER);
                cVar.a = eVar;
            } else {
                if (z2) {
                    cOUIShadowEdgeDrawable.setCornerRadius(f);
                }
                if (z3) {
                    cOUIShadowEdgeDrawable.setWeight(f2);
                }
            }
            cVar.b = f;
            cVar.c = f2;
        }
    }
}
