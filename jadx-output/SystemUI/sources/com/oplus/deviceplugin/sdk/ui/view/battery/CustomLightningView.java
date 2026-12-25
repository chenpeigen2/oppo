package com.oplus.deviceplugin.sdk.ui.view.battery;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import com.android.systemui.R;
import com.oplus.deviceplugin.sdk.utils.PlatformUtils;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CustomLightningView extends View {
    public boolean a;
    public final Paint b;
    public final Path c;

    public CustomLightningView(Context context, AttributeSet attributeSet, int i) {
        Integer systemUIColor;
        super(context, attributeSet, i);
        this.a = PlatformUtils.isGlobalThemeApplied(getResources());
        Paint paint = new Paint();
        boolean zIsGlobalThemeApplied = PlatformUtils.isGlobalThemeApplied(getResources());
        this.a = zIsGlobalThemeApplied;
        PluginLog.INSTANCE.d("CustomLightningView", "Paint().apply isGlobalTheme=" + zIsGlobalThemeApplied);
        paint.setColor(context.getResources().getColor(R.color.status_qs_device_charging_image_color));
        paint.setColor((!this.a || (systemUIColor = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_CHARGING, 1.0f)) == null) ? context.getResources().getColor(R.color.status_qs_device_charging_image_color) : systemUIColor.intValue());
        if (PlatformUtils.isDarkMode(context)) {
            paint.setColor(context.getResources().getColor(R.color.status_qs_device_charging_image_color));
        }
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.b = paint;
        Path path = new Path();
        path.moveTo(4.265f, 0.846f);
        path.lineTo(4.377f, 0.685f);
        path.lineTo(4.629f, 0.765f);
        path.lineTo(4.629f, 0.96f);
        path.lineTo(4.629f, 3.948f);
        path.lineTo(4.718f, 4.148f);
        path.lineTo(4.829f, 4.148f);
        path.lineTo(7.262f, 4.149f);
        path.lineTo(7.423f, 4.149f);
        path.lineTo(7.518f, 4.331f);
        path.lineTo(7.426f, 4.463f);
        path.lineTo(3.735f, 9.745f);
        path.lineTo(3.623f, 9.906f);
        path.lineTo(3.372f, 9.827f);
        path.lineTo(3.372f, 9.631f);
        path.lineTo(3.372f, 6.643f);
        path.lineTo(3.372f, 6.532f);
        path.lineTo(3.282f, 6.443f);
        path.lineTo(3.172f, 6.443f);
        path.lineTo(0.738f, 6.443f);
        path.lineTo(0.577f, 6.443f);
        path.lineTo(0.482f, 6.261f);
        path.lineTo(0.574f, 6.128f);
        path.lineTo(4.265f, 0.846f);
        path.close();
        this.c = path;
    }

    public final void a() throws Resources.NotFoundException {
        int color;
        boolean zIsGlobalThemeApplied = PlatformUtils.isGlobalThemeApplied(getResources());
        this.a = zIsGlobalThemeApplied;
        PluginLog.INSTANCE.d("CustomLightningView", "refreshCard isGlobalTheme=" + zIsGlobalThemeApplied);
        this.b.setColor(getContext().getResources().getColor(R.color.blur_disable_separate_title_text_normal_charging));
        boolean z = this.a;
        Paint paint = this.b;
        if (z) {
            Integer systemUIColor = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_CHARGING, 1.0f);
            color = systemUIColor != null ? systemUIColor.intValue() : getContext().getResources().getColor(R.color.status_qs_device_charging_image_color);
        } else {
            color = getContext().getResources().getColor(R.color.blur_disable_separate_title_text_normal_charging);
        }
        paint.setColor(color);
        if (PlatformUtils.isDarkMode(getContext())) {
            this.b.setColor(getContext().getResources().getColor(R.color.status_qs_device_charging_image_color));
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        a();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        PluginLog.INSTANCE.d("CustomLightningView", "onDraw");
        canvas.scale(getWidth() / 8.0f, getHeight() / 11.0f);
        canvas.drawPath(this.c, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension((int) TypedValue.applyDimension(1, 8.0f, getResources().getDisplayMetrics()), (int) TypedValue.applyDimension(1, 11.0f, getResources().getDisplayMetrics()));
    }

    public CustomLightningView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public CustomLightningView(Context context) {
        this(context, null, 0, 6, null);
    }

    public /* synthetic */ CustomLightningView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
