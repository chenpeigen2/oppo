package com.android.systemui.battery.unified;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.PathParser;
import com.android.systemui.R;
import com.android.systemui.battery.unified.BatteryColors;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BatteryLayersDrawable extends LayerDrawable {
    private static final M Metrics;
    private final RectF attrFullCanvas;
    private final RectF attrRightCanvas;
    private final BatteryAttributionDrawable attribution;
    private BatteryDrawableState batteryState;
    private BatteryColors colors;
    private final BatteryFillDrawable fill;
    private final Drawable frame;
    private final Drawable frameBg;
    private final Matrix scaleMatrix;
    private final RectF scaledAttrFullCanvas;
    private final RectF scaledAttrRightCanvas;
    private final BatterySpaceSharingPercentTextDrawable spaceSharingText;
    private final BatteryPercentTextOnlyDrawable textOnly;
    public static final Companion Companion = new Companion();
    public static final Typeface PercentFont = Typeface.create("google-sans", 1);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final M getMetrics() {
            return BatteryLayersDrawable.Metrics;
        }

        public final BatteryLayersDrawable newBatteryDrawable(Context context, BatteryDrawableState batteryDrawableState) {
            Path pathCreatePathFromPathData = PathParser.createPathFromPathData(context.getString(R.string.battery_unified_frame_path_string));
            Drawable drawable = context.getDrawable(R.drawable.battery_unified_frame_bg);
            if (drawable == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Missing battery_unified_frame_bg.xml");
                return null;
            }
            Drawable drawable2 = context.getDrawable(R.drawable.battery_unified_frame);
            if (drawable2 == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Missing battery_unified_frame.xml");
                return null;
            }
            pathCreatePathFromPathData.getClass();
            BatteryFillDrawable batteryFillDrawable = new BatteryFillDrawable(pathCreatePathFromPathData);
            Typeface typeface = BatteryLayersDrawable.PercentFont;
            return new BatteryLayersDrawable(drawable, drawable2, batteryFillDrawable, new BatteryPercentTextOnlyDrawable(typeface), new BatterySpaceSharingPercentTextDrawable(typeface), new BatteryAttributionDrawable(null), batteryDrawableState);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface M {
        RectF getAttrFullCanvasInsets();

        RectF getAttrRightCanvasInsets();

        RectF getAttrRightCanvasInsetsRtl();

        float getViewportHeight();

        float getViewportWidth();
    }

    static {
        BatteryLayersDrawable$Companion$Metrics$1 batteryLayersDrawable$Companion$Metrics$1 = new BatteryLayersDrawable$Companion$Metrics$1();
        batteryLayersDrawable$Companion$Metrics$1.AttrFullCanvasInsets = new RectF(4.0f, 3.0f, 2.0f, 3.0f);
        batteryLayersDrawable$Companion$Metrics$1.AttrRightCanvasInsets = new RectF(16.0f, 4.0f, 2.0f, 4.0f);
        batteryLayersDrawable$Companion$Metrics$1.AttrRightCanvasInsetsRtl = new RectF(14.0f, 4.0f, 4.0f, 4.0f);
        VarHandle.storeStoreFence();
        Metrics = batteryLayersDrawable$Companion$Metrics$1;
    }

    public BatteryLayersDrawable(Drawable drawable, Drawable drawable2, BatteryFillDrawable batteryFillDrawable, BatteryPercentTextOnlyDrawable batteryPercentTextOnlyDrawable, BatterySpaceSharingPercentTextDrawable batterySpaceSharingPercentTextDrawable, BatteryAttributionDrawable batteryAttributionDrawable, BatteryDrawableState batteryDrawableState) {
        super(new Drawable[]{drawable, drawable2, batteryFillDrawable, batteryPercentTextOnlyDrawable, batterySpaceSharingPercentTextDrawable, batteryAttributionDrawable});
        this.frameBg = drawable;
        this.frame = drawable2;
        this.fill = batteryFillDrawable;
        this.textOnly = batteryPercentTextOnlyDrawable;
        this.spaceSharingText = batterySpaceSharingPercentTextDrawable;
        this.attribution = batteryAttributionDrawable;
        Matrix matrix = new Matrix();
        matrix.setScale(1.0f, 1.0f);
        this.scaleMatrix = matrix;
        this.attrFullCanvas = new RectF();
        this.attrRightCanvas = new RectF();
        this.scaledAttrFullCanvas = new RectF();
        this.scaledAttrRightCanvas = new RectF();
        this.batteryState = batteryDrawableState;
        this.colors = BatteryColors.LightThemeColors.INSTANCE;
        setAutoMirrored(true);
        setAttrRects(getLayoutDirection() == 1);
    }

    private final void setAttrRects(boolean z) {
        M m = Metrics;
        RectF attrFullCanvasInsets = ((BatteryLayersDrawable$Companion$Metrics$1) m).getAttrFullCanvasInsets();
        RectF attrRightCanvasInsets = ((BatteryLayersDrawable$Companion$Metrics$1) m).getAttrRightCanvasInsets();
        RectF attrRightCanvasInsetsRtl = ((BatteryLayersDrawable$Companion$Metrics$1) m).getAttrRightCanvasInsetsRtl();
        float viewportHeight = ((BatteryLayersDrawable$Companion$Metrics$1) m).getViewportHeight();
        float viewportWidth = ((BatteryLayersDrawable$Companion$Metrics$1) m).getViewportWidth();
        this.attrFullCanvas.set(z ? attrFullCanvasInsets.right : attrFullCanvasInsets.left, attrFullCanvasInsets.top, viewportWidth - (z ? attrFullCanvasInsets.left : attrFullCanvasInsets.right), viewportHeight - attrFullCanvasInsets.bottom);
        this.attrRightCanvas.set(z ? attrRightCanvasInsetsRtl.left : attrRightCanvasInsets.left, attrRightCanvasInsets.top, viewportWidth - (z ? attrRightCanvasInsetsRtl.right : attrRightCanvasInsets.right), viewportHeight - attrRightCanvasInsets.bottom);
    }

    private final void setFillInsets(boolean z) {
        this.fill.setFillInsetAmount(z ? 0.0f : 1.5f);
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.frameBg.draw(canvas);
        this.frame.draw(canvas);
        this.fill.draw(canvas);
        if (this.batteryState.getShowPercent() && this.batteryState.getAttribution() != null) {
            this.attribution.setGravity(3);
            this.attribution.setBounds((int) Math.floor(this.scaledAttrRightCanvas.left), (int) Math.floor(this.scaledAttrRightCanvas.top), (int) Math.ceil(this.scaledAttrRightCanvas.right), (int) Math.ceil(this.scaledAttrRightCanvas.bottom));
            this.attribution.draw(canvas);
            this.spaceSharingText.draw(canvas);
            return;
        }
        if (this.batteryState.getShowPercent()) {
            this.textOnly.draw(canvas);
        } else if (this.batteryState.getAttribution() != null) {
            this.attribution.setGravity(17);
            this.attribution.setBounds(MathKt.roundToInt(this.scaledAttrFullCanvas.left), MathKt.roundToInt(this.scaledAttrFullCanvas.top), MathKt.roundToInt(this.scaledAttrFullCanvas.right), MathKt.roundToInt(this.scaledAttrFullCanvas.bottom));
            this.attribution.draw(canvas);
        }
    }

    public final BatteryDrawableState getBatteryState() {
        return this.batteryState;
    }

    public final BatteryColors getColors() {
        return this.colors;
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Matrix matrix = this.scaleMatrix;
        float fWidth = rect.width();
        BatteryLayersDrawable$Companion$Metrics$1 batteryLayersDrawable$Companion$Metrics$1 = (BatteryLayersDrawable$Companion$Metrics$1) Metrics;
        matrix.setScale(fWidth / batteryLayersDrawable$Companion$Metrics$1.getViewportWidth(), rect.height() / batteryLayersDrawable$Companion$Metrics$1.getViewportHeight());
        this.scaleMatrix.mapRect(this.scaledAttrFullCanvas, this.attrFullCanvas);
        this.scaleMatrix.mapRect(this.scaledAttrRightCanvas, this.attrRightCanvas);
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i) {
        setAttrRects(i == 1);
        this.scaleMatrix.mapRect(this.scaledAttrFullCanvas, this.attrFullCanvas);
        this.scaleMatrix.mapRect(this.scaledAttrRightCanvas, this.attrRightCanvas);
        return super.onLayoutDirectionChanged(i);
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    public final void setBatteryState(BatteryDrawableState batteryDrawableState) {
        if (Intrinsics.areEqual(this.batteryState, batteryDrawableState)) {
            return;
        }
        BatteryDrawableState batteryDrawableState2 = this.batteryState;
        if (batteryDrawableState.getLevel() != batteryDrawableState2.getLevel()) {
            this.fill.setBatteryLevel(batteryDrawableState.getLevel());
            this.textOnly.setBatteryLevel(batteryDrawableState.getLevel());
            this.spaceSharingText.setBatteryLevel(batteryDrawableState.getLevel());
        }
        boolean z = (batteryDrawableState.getColor() == batteryDrawableState2.getColor() && Intrinsics.areEqual(batteryDrawableState.getAttribution(), this.attribution.getDrawable()) && batteryDrawableState.hasForegroundContent() == batteryDrawableState2.hasForegroundContent()) ? false : true;
        if (batteryDrawableState.getAttribution() != null && !Intrinsics.areEqual(batteryDrawableState.getAttribution(), this.attribution.getDrawable())) {
            this.attribution.setDrawable(batteryDrawableState.getAttribution());
        }
        if (batteryDrawableState.hasForegroundContent() != batteryDrawableState2.hasForegroundContent()) {
            setFillInsets(batteryDrawableState.hasForegroundContent());
        }
        if (z) {
            updateColorProfile(batteryDrawableState.hasForegroundContent(), batteryDrawableState.getColor(), this.colors);
        }
        this.batteryState = batteryDrawableState;
        invalidateSelf();
    }

    public final void setColors(BatteryColors batteryColors) {
        this.colors = batteryColors;
        updateColorProfile(this.batteryState.hasForegroundContent(), this.batteryState.getColor(), batteryColors);
    }

    public final void updateColorProfile(boolean z, ColorProfile colorProfile, BatteryColors batteryColors) {
        this.frame.setTint(batteryColors.getFg());
        this.frameBg.setTint(batteryColors.getBg());
        this.textOnly.setTint(batteryColors.getFg());
        this.spaceSharingText.setTint(batteryColors.getFg());
        this.attribution.setTint(batteryColors.getFg());
        int iOrdinal = colorProfile.ordinal();
        if (iOrdinal == 0) {
            this.fill.setFillColor(z ? batteryColors.getFill() : batteryColors.getFillOnly());
            return;
        }
        if (iOrdinal == 1) {
            this.fill.setFillColor(batteryColors.getActiveFill());
            return;
        }
        if (iOrdinal == 2) {
            this.fill.setFillColor(batteryColors.getWarnFill());
        } else if (iOrdinal == 3) {
            this.fill.setFillColor(batteryColors.getErrorFill());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        }
    }
}
