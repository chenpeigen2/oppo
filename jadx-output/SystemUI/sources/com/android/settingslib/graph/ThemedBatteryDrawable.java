package com.android.settingslib.graph;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.PathParser;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.android.settingslib.Utils;
import com.android.settingslib.internal.resource.InternalResourceLoadImpl;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class ThemedBatteryDrawable extends Drawable {
    public static final Companion Companion = new Companion();
    public int batteryLevel;
    public boolean charging;
    private int[] colorLevels;
    private final Context context;
    public int criticalLevel;
    public final boolean dualTone;
    private final Paint dualToneBackgroundFill;
    private final Paint errorPaint;
    private final Paint fillColorStrokePaint;
    private final Paint fillColorStrokeProtection;
    private final Paint fillPaint;
    public final int intrinsicHeight;
    public final int intrinsicWidth;
    private final Function0 invalidateRunnable;
    public boolean invertFillIcon;
    public boolean powerSaveEnabled;
    private final Path perimeterPath = new Path();
    private final Path scaledPerimeter = new Path();
    private final Path errorPerimeterPath = new Path();
    private final Path scaledErrorPerimeter = new Path();
    private final Path fillMask = new Path();
    private final Path scaledFill = new Path();
    private final RectF fillRect = new RectF();
    private final RectF levelRect = new RectF();
    private final Path levelPath = new Path();
    private final Matrix scaleMatrix = new Matrix();
    private final Rect padding = new Rect();
    private final Path unifiedPath = new Path();
    private final Path boltPath = new Path();
    private final Path scaledBolt = new Path();
    private final Path plusPath = new Path();
    private final Path scaledPlus = new Path();
    public final int fillColor = -65281;
    public int levelColor = -65281;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ThemedBatteryDrawable(Context context, int i) throws Resources.NotFoundException {
        this.context = context;
        ThemedBatteryDrawable$$ExternalSyntheticLambda2 themedBatteryDrawable$$ExternalSyntheticLambda2 = new ThemedBatteryDrawable$$ExternalSyntheticLambda2();
        themedBatteryDrawable$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.invalidateRunnable = themedBatteryDrawable$$ExternalSyntheticLambda2;
        this.criticalLevel = context.getResources().getInteger(InternalResourceLoadImpl.getIdentifier(context, "config_criticalBatteryWarningLevel", "integer"));
        Paint paint = new Paint(1);
        paint.setColor(i);
        paint.setAlpha(255);
        paint.setDither(true);
        paint.setStrokeWidth(5.0f);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        BlendMode blendMode = BlendMode.SRC;
        paint.setBlendMode(blendMode);
        paint.setStrokeMiter(5.0f);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        this.fillColorStrokePaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setDither(true);
        paint2.setStrokeWidth(5.0f);
        paint2.setStyle(style);
        paint2.setBlendMode(BlendMode.CLEAR);
        paint2.setStrokeMiter(5.0f);
        paint2.setStrokeJoin(join);
        this.fillColorStrokeProtection = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(i);
        paint3.setAlpha(255);
        paint3.setDither(true);
        paint3.setStrokeWidth(0.0f);
        Paint.Style style2 = Paint.Style.FILL_AND_STROKE;
        paint3.setStyle(style2);
        this.fillPaint = paint3;
        Paint paint4 = new Paint(1);
        paint4.setColor(Utils.getColorStateListDefaultColor(R.color.batterymeter_saver_color, context));
        paint4.setAlpha(255);
        paint4.setDither(true);
        paint4.setStrokeWidth(0.0f);
        paint4.setStyle(style2);
        paint4.setBlendMode(blendMode);
        this.errorPaint = paint4;
        Paint paint5 = new Paint(1);
        paint5.setColor(i);
        paint5.setAlpha(85);
        paint5.setDither(true);
        paint5.setStrokeWidth(0.0f);
        paint5.setStyle(style2);
        this.dualToneBackgroundFill = paint5;
        float f = context.getResources().getDisplayMetrics().density;
        this.intrinsicHeight = (int) (20.0f * f);
        this.intrinsicWidth = (int) (f * 12.0f);
        Resources resources = context.getResources();
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(R.array.batterymeter_color_levels);
        TypedArray typedArrayObtainTypedArray2 = resources.obtainTypedArray(R.array.batterymeter_color_values);
        int length = typedArrayObtainTypedArray.length();
        this.colorLevels = new int[length * 2];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            this.colorLevels[i3] = typedArrayObtainTypedArray.getInt(i2, 0);
            int type = typedArrayObtainTypedArray2.getType(i2);
            int[] iArr = this.colorLevels;
            if (type == 2) {
                iArr[i3 + 1] = Utils.getColorAttrDefaultColor(typedArrayObtainTypedArray2.getThemeAttributeId(i2, 0), 0, this.context);
            } else {
                iArr[i3 + 1] = typedArrayObtainTypedArray2.getColor(i2, 0);
            }
        }
        typedArrayObtainTypedArray.recycle();
        typedArrayObtainTypedArray2.recycle();
        this.perimeterPath.set(PathParser.createPathFromPathData(this.context.getResources().getString(InternalResourceLoadImpl.getIdentifier(this.context, "config_batterymeterPerimeterPath", "string"))));
        this.perimeterPath.computeBounds(new RectF(), true);
        this.errorPerimeterPath.set(PathParser.createPathFromPathData(this.context.getResources().getString(InternalResourceLoadImpl.getIdentifier(this.context, "config_batterymeterErrorPerimeterPath", "string"))));
        this.errorPerimeterPath.computeBounds(new RectF(), true);
        this.fillMask.set(PathParser.createPathFromPathData(this.context.getResources().getString(InternalResourceLoadImpl.getIdentifier(this.context, "config_batterymeterFillMask", "string"))));
        this.fillMask.computeBounds(this.fillRect, true);
        this.boltPath.set(PathParser.createPathFromPathData(this.context.getResources().getString(InternalResourceLoadImpl.getIdentifier(this.context, "config_batterymeterBoltPath", "string"))));
        this.plusPath.set(PathParser.createPathFromPathData(this.context.getResources().getString(InternalResourceLoadImpl.getIdentifier(this.context, "config_batterymeterPowersavePath", "string"))));
        this.dualTone = this.context.getResources().getBoolean(InternalResourceLoadImpl.getIdentifier(this.context, "config_batterymeterDualTone", "bool"));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float fM;
        canvas.saveLayer(null, null);
        this.unifiedPath.reset();
        this.levelPath.reset();
        this.levelRect.set(this.fillRect);
        int i = this.batteryLevel;
        float f = i / 100.0f;
        RectF rectF = this.fillRect;
        if (i >= 95) {
            fM = rectF.top;
        } else {
            fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(1.0f, f, rectF.height(), rectF.top);
        }
        this.levelRect.top = (float) Math.floor(fM);
        this.levelPath.addRect(this.levelRect, Path.Direction.CCW);
        this.unifiedPath.addPath(this.scaledPerimeter);
        if (!this.dualTone) {
            this.unifiedPath.op(this.levelPath, Path.Op.UNION);
        }
        this.fillPaint.setColor(this.levelColor);
        if (this.charging) {
            this.unifiedPath.op(this.scaledBolt, Path.Op.DIFFERENCE);
            if (!this.invertFillIcon) {
                canvas.drawPath(this.scaledBolt, this.fillPaint);
            }
        }
        if (this.dualTone) {
            canvas.drawPath(this.unifiedPath, this.dualToneBackgroundFill);
            canvas.save();
            canvas.clipRect(0.0f, getBounds().bottom - (getBounds().height() * f), getBounds().right, getBounds().bottom);
            canvas.drawPath(this.unifiedPath, this.fillPaint);
            canvas.restore();
        } else {
            this.fillPaint.setColor(this.fillColor);
            canvas.drawPath(this.unifiedPath, this.fillPaint);
            this.fillPaint.setColor(this.levelColor);
            if (this.batteryLevel <= 20 && !this.charging) {
                canvas.save();
                canvas.clipPath(this.scaledFill);
                canvas.drawPath(this.levelPath, this.fillPaint);
                canvas.restore();
            }
        }
        if (this.charging) {
            canvas.clipOutPath(this.scaledBolt);
            boolean z = this.invertFillIcon;
            Path path = this.scaledBolt;
            if (z) {
                canvas.drawPath(path, this.fillColorStrokePaint);
            } else {
                canvas.drawPath(path, this.fillColorStrokeProtection);
            }
        } else if (this.powerSaveEnabled) {
            canvas.drawPath(this.levelPath, this.errorPaint);
            this.fillPaint.setColor(this.fillColor);
            canvas.drawPath(this.scaledPlus, this.fillPaint);
        }
        canvas.restore();
    }

    public final int getBatteryLevel() {
        return this.batteryLevel;
    }

    public final boolean getCharging() {
        return this.charging;
    }

    public int getCriticalLevel() {
        return this.criticalLevel;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.intrinsicHeight;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.intrinsicWidth;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    public final boolean getPowerSaveEnabled() {
        return this.powerSaveEnabled;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        boolean zIsEmpty = getBounds().isEmpty();
        Matrix matrix = this.scaleMatrix;
        if (zIsEmpty) {
            matrix.setScale(1.0f, 1.0f);
        } else {
            matrix.setScale(r6.right / 12.0f, r6.bottom / 20.0f);
        }
        this.perimeterPath.transform(this.scaleMatrix, this.scaledPerimeter);
        this.errorPerimeterPath.transform(this.scaleMatrix, this.scaledErrorPerimeter);
        this.fillMask.transform(this.scaleMatrix, this.scaledFill);
        this.scaledFill.computeBounds(this.fillRect, true);
        this.boltPath.transform(this.scaleMatrix, this.scaledBolt);
        this.plusPath.transform(this.scaleMatrix, this.scaledPlus);
        float fMax = Math.max((r6.right / 12.0f) * 3.0f, 6.0f);
        this.fillColorStrokePaint.setStrokeWidth(fMax);
        this.fillColorStrokeProtection.setStrokeWidth(fMax);
    }

    public final void postInvalidate() {
        Function0 function0 = this.invalidateRunnable;
        ThemedBatteryDrawable$$ExternalSyntheticLambda0 themedBatteryDrawable$$ExternalSyntheticLambda0 = new ThemedBatteryDrawable$$ExternalSyntheticLambda0(0);
        themedBatteryDrawable$$ExternalSyntheticLambda0.f$0 = function0;
        VarHandle.storeStoreFence();
        unscheduleSelf(themedBatteryDrawable$$ExternalSyntheticLambda0);
        Function0 function02 = this.invalidateRunnable;
        ThemedBatteryDrawable$$ExternalSyntheticLambda0 themedBatteryDrawable$$ExternalSyntheticLambda02 = new ThemedBatteryDrawable$$ExternalSyntheticLambda0(1);
        themedBatteryDrawable$$ExternalSyntheticLambda02.f$0 = function02;
        VarHandle.storeStoreFence();
        scheduleSelf(themedBatteryDrawable$$ExternalSyntheticLambda02, 0L);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    public void setBatteryLevel(int i) {
        int i2;
        int i3 = 0;
        this.invertFillIcon = i >= 67 ? true : i <= 33 ? false : this.invertFillIcon;
        this.batteryLevel = i;
        if (!this.charging && !this.powerSaveEnabled) {
            i2 = 0;
            while (true) {
                int[] iArr = this.colorLevels;
                if (i3 >= iArr.length) {
                    break;
                }
                int i4 = iArr[i3];
                int i5 = iArr[i3 + 1];
                if (i <= i4) {
                    i2 = i3 == iArr.length + (-2) ? this.fillColor : i5;
                } else {
                    i3 += 2;
                    i2 = i5;
                }
            }
        } else {
            i2 = this.fillColor;
        }
        this.levelColor = i2;
        invalidateSelf();
    }

    public final void setCharging(boolean z) {
        this.charging = z;
        postInvalidate();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.fillPaint.setColorFilter(colorFilter);
        this.fillColorStrokePaint.setColorFilter(colorFilter);
        this.dualToneBackgroundFill.setColorFilter(colorFilter);
    }

    public void setCriticalLevel(int i) {
        this.criticalLevel = i;
    }

    public final void setPowerSaveEnabled(boolean z) {
        this.powerSaveEnabled = z;
        postInvalidate();
    }
}
