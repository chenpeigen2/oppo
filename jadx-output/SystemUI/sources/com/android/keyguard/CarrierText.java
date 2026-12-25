package com.android.keyguard;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.android.systemui.res.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class CarrierText extends TextView {
    public final String mDebugLocation;
    public final boolean mShowAirplaneMode;
    public final boolean mShowMissingSim;

    public CarrierText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.CarrierText, 0, 0);
        try {
            typedArrayObtainStyledAttributes.getBoolean(0, false);
            this.mShowAirplaneMode = typedArrayObtainStyledAttributes.getBoolean(2, false);
            this.mShowMissingSim = typedArrayObtainStyledAttributes.getBoolean(3, false);
            this.mDebugLocation = typedArrayObtainStyledAttributes.getString(1);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public String getDebugLocation() {
        return this.mDebugLocation;
    }

    public boolean getShowAirplaneMode() {
        return this.mShowAirplaneMode;
    }

    public boolean getShowMissingSim() {
        return this.mShowMissingSim;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setSelected(false);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            setEllipsize(TextUtils.TruncateAt.MARQUEE);
        } else {
            setEllipsize(TextUtils.TruncateAt.END);
        }
    }

    public CarrierText(Context context) {
        this(context, null);
    }
}
