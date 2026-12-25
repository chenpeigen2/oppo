package com.android.systemui.util;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class DrawableDumpKt {
    private static final String TAG = "DrawableDump";

    public static final void appendColors(Appendable appendable, ColorStateList colorStateList) {
        int[] colors = colorStateList.getColors();
        if (colors.length == 1) {
            ((StringBuilder) appendable).append((CharSequence) ColorUtilKt.hexColorString(Integer.valueOf(colors[0])));
            return;
        }
        StringBuilder sb = (StringBuilder) appendable;
        sb.append((CharSequence) "<ColorStateList size=");
        sb.append((CharSequence) String.valueOf(colors.length));
        sb.append((CharSequence) " default=");
        sb.append((CharSequence) ColorUtilKt.hexColorString(Integer.valueOf(colorStateList.getDefaultColor())));
        sb.append((CharSequence) ">");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0254  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.StringBuilder appendDrawable(java.lang.StringBuilder r12, android.graphics.drawable.Drawable r13) throws java.lang.NoSuchFieldException {
        /*
            Method dump skipped, instructions count: 697
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.DrawableDumpKt.appendDrawable(java.lang.StringBuilder, android.graphics.drawable.Drawable):java.lang.StringBuilder");
    }

    public static final String dumpToString(Drawable drawable) throws NoSuchFieldException {
        StringBuilder sb = new StringBuilder();
        appendDrawable(sb, drawable);
        return sb.toString();
    }

    public static final String getSolidColor(Drawable drawable) {
        return drawable == null ? "null" : "?";
    }
}
