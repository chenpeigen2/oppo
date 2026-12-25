package com.oplus.deviceplugin.sdk.ui.view.battery;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.android.systemui.R;
import com.oplus.deviceplugin.sdk.utils.DisplayUtils;
import com.oplus.deviceplugin.sdk.utils.PlatformUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LeftHeadsetView extends View {
    public final Drawable a;

    public /* synthetic */ LeftHeadsetView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void setIconColor(int i) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setColorFilter(i, PorterDuff.Mode.SRC_IN);
        }
        invalidate();
    }

    public final void a() {
        Integer systemUIColor;
        int iIntValue = -16777216;
        if (PlatformUtils.isDarkMode(getContext())) {
            setIconColor(-16777216);
        }
        if (PlatformUtils.isGlobalThemeApplied(getResources()) && (systemUIColor = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID, 1.0f)) != null) {
            iIntValue = systemUIColor.intValue();
        }
        setIconColor(iIntValue);
        invalidate();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        a();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) throws Resources.NotFoundException {
        Drawable drawable;
        super.onDraw(canvas);
        if (PlatformUtils.isGlobalThemeApplied(getResources())) {
            Integer systemUIColor = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID, 1.0f);
            int iIntValue = systemUIColor != null ? systemUIColor.intValue() : -16777216;
            Drawable drawable2 = this.a;
            if (drawable2 != null) {
                drawable2.setColorFilter(iIntValue, PorterDuff.Mode.SRC_IN);
            }
        } else {
            Drawable drawable3 = this.a;
            if (drawable3 != null) {
                drawable3.setColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
            }
        }
        if (PlatformUtils.isDarkMode(getContext()) && (drawable = this.a) != null) {
            drawable.setColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        Drawable drawable4 = this.a;
        if (drawable4 != null) {
            drawable4.setBounds(0, 0, getWidth(), getHeight());
        }
        Drawable drawable5 = this.a;
        if (drawable5 != null) {
            drawable5.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iLockDpi = DisplayUtils.lockDpi(10.0f, getContext());
        setMeasuredDimension(iLockDpi, iLockDpi);
    }

    public LeftHeadsetView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public LeftHeadsetView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = context.getDrawable(R.drawable.icon_headset_left_mark);
    }

    public LeftHeadsetView(Context context) {
        this(context, null, 0, 6, null);
    }
}
