package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.graphics.Shader;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ComplexColorCompat {
    public int mColor;
    public final ColorStateList mColorStateList;
    public final Shader mShader;

    public ComplexColorCompat(Shader shader, ColorStateList colorStateList, int i) {
        this.mShader = shader;
        this.mColorStateList = colorStateList;
        this.mColor = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0219, code lost:
    
        if (r20 == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x021b, code lost:
    
        r0 = new androidx.core.content.res.GradientColorInflaterCompat$ColorStops();
        r0.mColors = new int[]{r6, r5, r12};
        r0.mOffsets = new float[]{0.0f, 0.5f, 1.0f};
        java.lang.invoke.VarHandle.storeStoreFence();
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0232, code lost:
    
        r0 = new androidx.core.content.res.GradientColorInflaterCompat$ColorStops();
        r0.mColors = new int[]{r6, r12};
        r15 = 2;
        r0.mOffsets = new float[]{0.0f, 1.0f};
        java.lang.invoke.VarHandle.storeStoreFence();
        r14 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0249, code lost:
    
        if (r11 == r14) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x024b, code lost:
    
        if (r11 == r15) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x024d, code lost:
    
        r1 = r0.mColors;
        r0 = r0.mOffsets;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0253, code lost:
    
        if (r10 == r14) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0255, code lost:
    
        if (r10 == r15) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0257, code lost:
    
        r2 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0268, code lost:
    
        r2 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x026b, code lost:
    
        r2 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x026e, code lost:
    
        r11 = new android.graphics.LinearGradient(r21, r22, r26, r27, r1, r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0272, code lost:
    
        r11 = new android.graphics.SweepGradient(r8, r9, r0.mColors, r0.mOffsets);
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0280, code lost:
    
        if (r25 <= 0.0f) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0282, code lost:
    
        r1 = r0.mColors;
        r0 = r0.mOffsets;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0289, code lost:
    
        if (r10 == 1) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x028c, code lost:
    
        if (r10 == 2) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x028e, code lost:
    
        r2 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x029d, code lost:
    
        r2 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02a0, code lost:
    
        r2 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x02a3, code lost:
    
        r11 = new android.graphics.RadialGradient(r8, r9, r25, r1, r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02af, code lost:
    
        return new androidx.core.content.res.ComplexColorCompat(r11, null, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x02b7, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01da, code lost:
    
        if (r13.size() <= 0) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01dc, code lost:
    
        r0 = new androidx.core.content.res.GradientColorInflaterCompat$ColorStops();
        r1 = r13.size();
        r0.mColors = new int[r1];
        r0.mOffsets = new float[r1];
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01ee, code lost:
    
        if (r2 >= r1) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01f0, code lost:
    
        r0.mColors[r2] = ((java.lang.Integer) r13.get(r2)).intValue();
        r0.mOffsets[r2] = ((java.lang.Float) r7.get(r2)).floatValue();
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x020f, code lost:
    
        java.lang.invoke.VarHandle.storeStoreFence();
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0213, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0214, code lost:
    
        if (r0 == null) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0216, code lost:
    
        r14 = 1;
        r15 = 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.core.content.res.ComplexColorCompat createFromXml(android.content.res.Resources.Theme r30, android.content.res.Resources r31, int r32) {
        /*
            Method dump skipped, instructions count: 754
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.ComplexColorCompat.createFromXml(android.content.res.Resources$Theme, android.content.res.Resources, int):androidx.core.content.res.ComplexColorCompat");
    }

    public int getColor() {
        return this.mColor;
    }

    public Shader getShader() {
        return this.mShader;
    }

    public final boolean isStateful() {
        ColorStateList colorStateList;
        return this.mShader == null && (colorStateList = this.mColorStateList) != null && colorStateList.isStateful();
    }

    public void setColor(int i) {
        this.mColor = i;
    }
}
