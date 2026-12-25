package com.android.wm.shell.common;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.gui.BorderSettings;
import android.gui.BoxShadowSettings;
import com.android.wm.shell.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class BoxShadowHelper {
    public static BorderSettings getBorderSettings(Context context, int i) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, R.styleable.BorderSettings);
        BorderSettings borderSettings = new BorderSettings();
        borderSettings.strokeWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.BorderSettings_borderStrokeWidth, 0.0f);
        borderSettings.color = typedArrayObtainStyledAttributes.getColor(R.styleable.BorderSettings_borderColor, 0);
        typedArrayObtainStyledAttributes.recycle();
        return borderSettings;
    }

    public static BoxShadowSettings getBoxShadowSettings(Context context, int[] iArr) throws Resources.NotFoundException {
        BoxShadowSettings boxShadowSettings = new BoxShadowSettings();
        boxShadowSettings.boxShadows = new BoxShadowSettings.BoxShadowParams[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr[i], R.styleable.BoxShadowSettings);
            BoxShadowSettings.BoxShadowParams boxShadowParams = new BoxShadowSettings.BoxShadowParams();
            boxShadowParams.blurRadius = typedArrayObtainStyledAttributes.getDimension(R.styleable.BoxShadowSettings_boxShadowBlurRadius, 0.0f);
            boxShadowParams.spreadRadius = typedArrayObtainStyledAttributes.getDimension(R.styleable.BoxShadowSettings_boxShadowSpreadRadius, 0.0f);
            boxShadowParams.offsetX = typedArrayObtainStyledAttributes.getDimension(R.styleable.BoxShadowSettings_boxShadowOffsetX, 0.0f);
            boxShadowParams.offsetY = typedArrayObtainStyledAttributes.getDimension(R.styleable.BoxShadowSettings_boxShadowOffsetY, 0.0f);
            boxShadowParams.color = typedArrayObtainStyledAttributes.getColor(R.styleable.BoxShadowSettings_boxShadowColor, 0);
            boxShadowSettings.boxShadows[i] = boxShadowParams;
            typedArrayObtainStyledAttributes.recycle();
        }
        return boxShadowSettings;
    }
}
