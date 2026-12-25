package com.oplus.deviceplugin.sdk.ui.view.progressbar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.View;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.deviceplugin.sdk.utils.PlatformUtils;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import java.lang.invoke.VarHandle;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BatteryCircularProgressBar extends View {
    public int a;
    public int b;
    public int c;
    public final int d;
    public float e;
    public int f;
    public final v g;
    public boolean h;

    public BatteryCircularProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = 100;
        setForceDarkAllowed(false);
        v vVar = new v();
        vVar.a = 255;
        vVar.b = 100;
        vVar.c = new u();
        vVar.d = new u();
        Paint paint = new Paint(1);
        vVar.m = paint;
        vVar.n = new Paint(1);
        new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint(1);
        vVar.n = paint2;
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStyle(style);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        vVar.d = new u();
        new Paint(1).setStyle(Paint.Style.FILL);
        VarHandle.storeStoreFence();
        this.g = vVar;
    }

    public final void a() {
        v vVar;
        float f;
        float f2;
        Integer systemUIColor;
        boolean zIsGlobalThemeApplied = PlatformUtils.isGlobalThemeApplied(getResources());
        PluginLog.INSTANCE.d("BatteryCircularProgressBar", PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("dealWithCharge: isCharge: ", ",globalThemeApplied: ", this.h, zIsGlobalThemeApplied));
        boolean z = this.h;
        v vVar2 = this.g;
        int i = this.c;
        if (z) {
            vVar2.f = RangesKt___RangesKt.coerceIn(RangesKt___RangesKt.coerceIn(i, 0, 100), 6, 95);
            vVar2.e = (((int) ((r1 * 100.0f) / r3)) / 100.0f) * vVar2.b;
            vVar2.invalidateSelf();
            vVar = this.g;
            f = vVar.b;
            f2 = 500.0f;
        } else {
            vVar2.f = i;
            float f3 = i * 100.0f;
            vVar2.e = (((int) (f3 / r3)) / 100.0f) * vVar2.b;
            vVar2.invalidateSelf();
            vVar = this.g;
            f = vVar.b;
            f2 = 0.0f;
        }
        vVar.k = (((((int) (f2 / f)) / 100.0f) * f) * 360.0f) / f;
        this.b = (!zIsGlobalThemeApplied || (systemUIColor = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_CHARGING_UNDER, 1.0f)) == null) ? getResources().getColor(R.color.circle_progress_bar_track_color, null) : systemUIColor.intValue();
    }

    public final int getProgress() {
        return this.c;
    }

    public final int getProgressBarColor() {
        return this.a;
    }

    public final int getProgressBarTrackColor() {
        return this.b;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        this.g.l = this;
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.g.l = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.d("BatteryCircularProgressBar", "onDraw");
        this.f = getWidth() >> 1;
        int height = getHeight() >> 1;
        int i = this.f;
        if (i <= height) {
            height = i;
        }
        this.e = (float) ((height * 2.6d) / 19.0d);
        v vVar = this.g;
        vVar.c.c = this.b;
        vVar.d.c = this.a;
        float width = getWidth() / 2.0f;
        float height2 = getHeight() / 2.0f;
        int width2 = getWidth();
        int height3 = getHeight();
        if (width2 > height3) {
            width2 = height3;
        }
        float f = this.e;
        vVar.g = width;
        vVar.h = height2;
        vVar.i = width2;
        vVar.j = f;
        u uVar = vVar.c;
        uVar.a = width;
        uVar.b = height2;
        uVar.d = Math.max(0.0f, f);
        u uVar2 = vVar.c;
        float f2 = vVar.i;
        uVar2.getClass();
        uVar2.f = Math.max(0.0f, f2);
        u uVar3 = vVar.c;
        float f3 = vVar.j;
        uVar3.getClass();
        uVar3.e = Math.max(0.0f, f3);
        u uVar4 = vVar.d;
        uVar4.a = vVar.g;
        uVar4.b = vVar.h;
        uVar4.d = Math.max(0.0f, vVar.j);
        u uVar5 = vVar.d;
        float f4 = vVar.i;
        uVar5.getClass();
        uVar5.f = Math.max(0.0f, f4);
        u uVar6 = vVar.d;
        float f5 = vVar.j;
        uVar6.getClass();
        uVar6.e = Math.max(0.0f, f5);
        vVar.m.setStrokeWidth(vVar.c.d);
        vVar.n.setStrokeWidth(vVar.d.d);
        if (canvas != null) {
            pluginLog.d("BatteryCircularProgressBar", "onDraw material");
            this.g.draw(canvas);
            pluginLog.d("BatteryCircularProgressBar", "onDraw drawable");
        }
    }

    public final void setIsCharge(boolean z) {
        this.h = z;
        a();
    }

    public final void setProgress(int i) {
        int i2 = this.d;
        if (i <= i2) {
            this.c = i;
        } else {
            this.c = i2;
        }
        a();
    }

    public final void setProgressBarColor(int i) {
        this.a = i;
    }

    public final void setProgressBarTrackColor(int i) {
        this.b = i;
    }

    public BatteryCircularProgressBar(Context context) {
        this(context, null);
    }
}
