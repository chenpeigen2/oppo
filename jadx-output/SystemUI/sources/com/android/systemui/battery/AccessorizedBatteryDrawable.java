package com.android.systemui.battery;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.util.PathParser;
import com.android.settingslib.graph.ThemedBatteryDrawable;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AccessorizedBatteryDrawable extends DrawableWrapper {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final Context context;
    public float density;
    public boolean displayShield;
    private final Function0 invalidateRunnable;
    private final Matrix scaleMatrix;
    private final Path scaledShield;
    public float shieldLeftOffsetScaled;
    private final Paint shieldPaint;
    private final Path shieldPath;
    public float shieldTopOffsetScaled;
    private final Paint shieldTransparentOutlinePaint;

    public AccessorizedBatteryDrawable(Context context, int i) throws Resources.NotFoundException {
        super(new ThemedBatteryDrawable(context, i));
        this.context = context;
        Path path = new Path();
        this.shieldPath = path;
        this.scaledShield = new Path();
        this.scaleMatrix = new Matrix();
        this.shieldLeftOffsetScaled = 8.0f;
        this.shieldTopOffsetScaled = 10.0f;
        this.density = context.getResources().getDisplayMetrics().density;
        context.getResources().getBoolean(R.bool.config_bg_prompt_abusive_apps_to_bg_restricted);
        Paint paint = new Paint(1);
        paint.setColor(0);
        paint.setStrokeWidth(6.0f);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.shieldTransparentOutlinePaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(-65281);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setDither(true);
        this.shieldPaint = paint2;
        path.set(PathParser.createPathFromPathData(context.getResources().getString(com.android.systemui.R.string.config_batterymeterShieldPath)));
        AccessorizedBatteryDrawable$$ExternalSyntheticLambda0 accessorizedBatteryDrawable$$ExternalSyntheticLambda0 = new AccessorizedBatteryDrawable$$ExternalSyntheticLambda0();
        accessorizedBatteryDrawable$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.invalidateRunnable = accessorizedBatteryDrawable$$ExternalSyntheticLambda0;
    }

    private final ThemedBatteryDrawable getMainBatteryDrawable() {
        return (ThemedBatteryDrawable) getDrawable();
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.saveLayer(null, null);
        super.draw(canvas);
        if (this.displayShield) {
            canvas.translate(this.shieldLeftOffsetScaled, this.shieldTopOffsetScaled);
            canvas.drawPath(this.scaledShield, this.shieldTransparentOutlinePaint);
            canvas.drawPath(this.scaledShield, this.shieldPaint);
        }
        canvas.restore();
    }

    public final boolean getCharging() {
        return getMainBatteryDrawable().getCharging();
    }

    public final boolean getDisplayShield() {
        return this.displayShield;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) ((this.displayShield ? 23.0f : 20.0f) * this.density);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) ((this.displayShield ? 18.0f : 12.0f) * this.density);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    public final boolean getPowerSaveEnabled() {
        return getMainBatteryDrawable().getPowerSaveEnabled();
    }

    public final void notifyDensityChanged() {
        this.density = this.context.getResources().getDisplayMetrics().density;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            return;
        }
        float fWidth = bounds.width();
        if (this.displayShield) {
            fWidth *= 0.6666667f;
        }
        float fHeight = bounds.height();
        if (this.displayShield) {
            fHeight *= 0.8695652f;
        }
        Drawable drawable = getDrawable();
        if (drawable != null) {
            int i = bounds.left;
            int i2 = bounds.top;
            drawable.setBounds(i, i2, ((int) fWidth) + i, ((int) fHeight) + i2);
        }
        if (this.displayShield) {
            float f = bounds.right / 18.0f;
            float f2 = bounds.bottom / 23.0f;
            this.scaleMatrix.setScale(f, f2);
            this.shieldPath.transform(this.scaleMatrix, this.scaledShield);
            this.shieldLeftOffsetScaled = 8.0f * f;
            this.shieldTopOffsetScaled = f2 * 10.0f;
            float f3 = f * 4.0f;
            if (f3 < 6.0f) {
                f3 = 6.0f;
            }
            this.shieldTransparentOutlinePaint.setStrokeWidth(f3);
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    public final void setBatteryLevel(int i) {
        getMainBatteryDrawable().setBatteryLevel(i);
    }

    public final void setCharging(boolean z) {
        getMainBatteryDrawable().setCharging(z);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(getColorFilter());
        this.shieldPaint.setColorFilter(getColorFilter());
    }

    public final void setDisplayShield(boolean z) {
        this.displayShield = z;
        final Function0 function0 = this.invalidateRunnable;
        unscheduleSelf(new Runnable() { // from class: com.android.systemui.battery.AccessorizedBatteryDrawable$sam$java_lang_Runnable$0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                function0.invoke();
            }
        });
        final Function0 function02 = this.invalidateRunnable;
        scheduleSelf(new Runnable() { // from class: com.android.systemui.battery.AccessorizedBatteryDrawable$sam$java_lang_Runnable$0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                function02.invoke();
            }
        }, 0L);
    }

    public final void setPowerSaveEnabled(boolean z) {
        getMainBatteryDrawable().setPowerSaveEnabled(z);
    }
}
