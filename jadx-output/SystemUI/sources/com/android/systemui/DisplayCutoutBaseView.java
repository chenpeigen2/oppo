package com.android.systemui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.util.IndentingPrintWriter;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.DisplayInfo;
import android.view.View;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.systemui.RegionInterceptingFrameLayout;
import com.android.systemui.util.DumpUtilsKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class DisplayCutoutBaseView extends View implements RegionInterceptingFrameLayout.RegionInterceptableView {
    public static final Companion Companion = new Companion();
    private ValueAnimator cameraProtectionAnimator;
    public float cameraProtectionProgress;
    protected final Path cutoutPath;
    public final DisplayInfo displayInfo;
    private Display.Mode displayMode;
    public int displayRotation;
    private String displayUniqueId;
    private final int[] location;
    protected final Paint paint;
    public boolean pendingConfigChange;
    public final Path protectionPath;
    private final Path protectionPathOrig;
    public final RectF protectionRect;
    private final RectF protectionRectOrig;
    public boolean shouldDrawCutout;
    public boolean showProtection;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final void transformPhysicalToLogicalCoordinates(int i, int i2, int i3, Matrix matrix) {
            if (i != 0) {
                if (i == 1) {
                    matrix.postRotate(270.0f);
                    matrix.postTranslate(0.0f, i2);
                } else if (i == 2) {
                    matrix.postRotate(180.0f);
                    matrix.postTranslate(i2, i3);
                } else if (i != 3) {
                    Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Unknown rotation: "));
                } else {
                    matrix.postRotate(90.0f);
                    matrix.postTranslate(i3, 0.0f);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.DisplayCutoutBaseView$enableShowProtection$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ DisplayCutoutBaseView this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.this$0.setCameraProtectionProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
            this.this$0.invalidate();
        }
    }

    public DisplayCutoutBaseView(Context context) {
        super(context);
        Resources resources = getContext().getResources();
        Display display = getContext().getDisplay();
        this.shouldDrawCutout = DisplayCutout.getFillBuiltInDisplayCutout(resources, display != null ? display.getUniqueId() : null);
        this.location = new int[2];
        this.displayInfo = new DisplayInfo();
        this.paint = new Paint();
        this.cutoutPath = new Path();
        this.protectionRect = new RectF();
        this.protectionPath = new Path();
        this.protectionRectOrig = new RectF();
        this.protectionPathOrig = new Path();
        this.cameraProtectionProgress = 0.5f;
    }

    public static /* synthetic */ void getCameraProtectionProgress$annotations() {
    }

    public static /* synthetic */ void getDisplayInfo$annotations() {
    }

    public static /* synthetic */ void getProtectionPath$annotations() {
    }

    public static /* synthetic */ void getProtectionRect$annotations() {
    }

    public static final void transformPhysicalToLogicalCoordinates(int i, int i2, int i3, Matrix matrix) {
        Companion.transformPhysicalToLogicalCoordinates(i, i2, i3, matrix);
    }

    public void drawCutoutProtection(Canvas canvas) {
        if (this.cameraProtectionProgress <= 0.5f || this.protectionRect.isEmpty()) {
            return;
        }
        float f = this.cameraProtectionProgress;
        canvas.scale(f, f, this.protectionRect.centerX(), this.protectionRect.centerY());
        canvas.drawPath(this.protectionPath, this.paint);
    }

    public void drawCutouts(Canvas canvas) {
        DisplayCutout displayCutout = this.displayInfo.displayCutout;
        if (displayCutout == null || displayCutout.getCutoutPath() == null) {
            return;
        }
        canvas.drawPath(this.cutoutPath, this.paint);
    }

    public void dump(PrintWriter printWriter) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.increaseIndent();
        indentingPrintWriterAsIndenting.println("DisplayCutoutBaseView:");
        indentingPrintWriterAsIndenting.increaseIndent();
        ExpandHelper$$ExternalSyntheticOutline0.m("shouldDrawCutout=", this.shouldDrawCutout, indentingPrintWriterAsIndenting);
        indentingPrintWriterAsIndenting.println("cutout=" + this.displayInfo.displayCutout);
        indentingPrintWriterAsIndenting.println("cameraProtectionProgress=" + this.cameraProtectionProgress);
        indentingPrintWriterAsIndenting.println("protectionRect=" + this.protectionRect);
        indentingPrintWriterAsIndenting.println("protectionRectOrig=" + this.protectionRectOrig);
        indentingPrintWriterAsIndenting.decreaseIndent();
        indentingPrintWriterAsIndenting.decreaseIndent();
    }

    public void enableShowProtection(boolean z) {
        if (this.showProtection == z) {
            return;
        }
        this.showProtection = z;
        updateProtectionBoundingPath();
        if (this.showProtection) {
            requestLayout();
        }
        ValueAnimator valueAnimator = this.cameraProtectionAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator duration = ValueAnimator.ofFloat(this.cameraProtectionProgress, this.showProtection ? 1.0f : 0.5f).setDuration(750L);
        this.cameraProtectionAnimator = duration;
        if (duration != null) {
            duration.setInterpolator(Interpolators.DECELERATE_QUINT);
        }
        ValueAnimator valueAnimator2 = this.cameraProtectionAnimator;
        if (valueAnimator2 != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            valueAnimator2.addUpdateListener(anonymousClass1);
        }
        ValueAnimator valueAnimator3 = this.cameraProtectionAnimator;
        if (valueAnimator3 != null) {
            valueAnimator3.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.DisplayCutoutBaseView.enableShowProtection.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    DisplayCutoutBaseView.this.cameraProtectionAnimator = null;
                    DisplayCutoutBaseView displayCutoutBaseView = DisplayCutoutBaseView.this;
                    if (displayCutoutBaseView.showProtection) {
                        return;
                    }
                    displayCutoutBaseView.requestLayout();
                }
            });
        }
        ValueAnimator valueAnimator4 = this.cameraProtectionAnimator;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    public final float getCameraProtectionProgress() {
        return this.cameraProtectionProgress;
    }

    public final int getDisplayRotation() {
        return this.displayRotation;
    }

    @Override // com.android.systemui.RegionInterceptingFrameLayout.RegionInterceptableView
    public Region getInterceptRegion() {
        DisplayCutout displayCutout = this.displayInfo.displayCutout;
        if (displayCutout == null) {
            return null;
        }
        Region regionRectsToRegion = rectsToRegion(displayCutout != null ? displayCutout.getBoundingRects() : null);
        getRootView().getLocationOnScreen(this.location);
        int[] iArr = this.location;
        regionRectsToRegion.translate(-iArr[0], -iArr[1]);
        regionRectsToRegion.op(getRootView().getLeft(), getRootView().getTop(), getRootView().getRight(), getRootView().getBottom(), Region.Op.INTERSECT);
        return regionRectsToRegion;
    }

    public final int[] getLocation() {
        return this.location;
    }

    public float getPhysicalPixelDisplaySizeRatio() {
        DisplayCutout displayCutout = this.displayInfo.displayCutout;
        if (displayCutout != null) {
            return displayCutout.getCutoutPathParserInfo().getPhysicalPixelDisplaySizeRatio();
        }
        return 1.0f;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Display display = getContext().getDisplay();
        this.displayUniqueId = display != null ? display.getUniqueId() : null;
        updateCutout();
        updateProtectionBoundingPath();
        onUpdate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.shouldDrawCutout) {
            canvas.save();
            getLocationOnScreen(this.location);
            int[] iArr = this.location;
            canvas.translate(-iArr[0], -iArr[1]);
            drawCutouts(canvas);
            drawCutoutProtection(canvas);
            canvas.restore();
        }
    }

    public void onUpdate() {
    }

    public final Region rectsToRegion(List<Rect> list) {
        Region regionObtain = Region.obtain();
        if (list != null) {
            for (Rect rect : list) {
                if (rect != null && !rect.isEmpty()) {
                    regionObtain.op(rect, Region.Op.UNION);
                }
            }
        }
        return regionObtain;
    }

    public final void setCameraProtectionProgress(float f) {
        this.cameraProtectionProgress = f;
    }

    public final void setDisplayRotation(int i) {
        this.displayRotation = i;
    }

    public void setProtection(Path path, Rect rect) {
        this.protectionPathOrig.reset();
        this.protectionPathOrig.set(path);
        this.protectionPath.reset();
        this.protectionRectOrig.setEmpty();
        this.protectionRectOrig.set(rect);
        this.protectionRect.setEmpty();
    }

    @Override // com.android.systemui.RegionInterceptingFrameLayout.RegionInterceptableView
    public final boolean shouldInterceptTouch() {
        return false;
    }

    public final void updateConfiguration(String str) {
        DisplayInfo displayInfo = new DisplayInfo();
        Display display = getContext().getDisplay();
        if (display != null) {
            display.getDisplayInfo(displayInfo);
        }
        Display.Mode mode = this.displayMode;
        this.displayMode = displayInfo.getMode();
        updateDisplayUniqueId(displayInfo.uniqueId);
        Display.Mode mode2 = this.displayMode;
        if (mode != null) {
            if (Integer.valueOf(mode.getPhysicalHeight()).equals(mode2 != null ? Integer.valueOf(mode2.getPhysicalHeight()) : null)) {
                if (Integer.valueOf(mode.getPhysicalWidth()).equals(mode2 != null ? Integer.valueOf(mode2.getPhysicalWidth()) : null) && Intrinsics.areEqual(this.displayInfo.displayCutout, displayInfo.displayCutout) && this.displayRotation == displayInfo.rotation) {
                    return;
                }
            }
        }
        if (Intrinsics.areEqual(str, displayInfo.uniqueId)) {
            this.displayRotation = displayInfo.rotation;
            updateCutout();
            updateProtectionBoundingPath();
            onUpdate();
        }
    }

    public void updateCutout() {
        Path cutoutPath;
        if (this.pendingConfigChange) {
            return;
        }
        this.cutoutPath.reset();
        Display display = getContext().getDisplay();
        if (display != null) {
            display.getDisplayInfo(this.displayInfo);
        }
        DisplayCutout displayCutout = this.displayInfo.displayCutout;
        if (displayCutout != null && (cutoutPath = displayCutout.getCutoutPath()) != null) {
            this.cutoutPath.set(cutoutPath);
        }
        invalidate();
    }

    public void updateDisplayUniqueId(String str) {
        if (Intrinsics.areEqual(this.displayUniqueId, str)) {
            return;
        }
        this.displayUniqueId = str;
        this.shouldDrawCutout = DisplayCutout.getFillBuiltInDisplayCutout(getContext().getResources(), this.displayUniqueId);
        invalidate();
    }

    public void updateProtectionBoundingPath() {
        if (this.pendingConfigChange) {
            return;
        }
        Matrix matrix = new Matrix();
        float physicalPixelDisplaySizeRatio = getPhysicalPixelDisplaySizeRatio();
        matrix.postScale(physicalPixelDisplaySizeRatio, physicalPixelDisplaySizeRatio);
        DisplayInfo displayInfo = this.displayInfo;
        int i = displayInfo.logicalWidth;
        int i2 = displayInfo.logicalHeight;
        int i3 = displayInfo.rotation;
        boolean z = true;
        if (i3 != 1 && i3 != 3) {
            z = false;
        }
        int i4 = z ? i2 : i;
        if (!z) {
            i = i2;
        }
        transformPhysicalToLogicalCoordinates(i3, i4, i, matrix);
        if (this.protectionPathOrig.isEmpty()) {
            return;
        }
        this.protectionPath.set(this.protectionPathOrig);
        this.protectionPath.transform(matrix);
        matrix.mapRect(this.protectionRect, this.protectionRectOrig);
    }

    public DisplayCutoutBaseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Resources resources = getContext().getResources();
        Display display = getContext().getDisplay();
        this.shouldDrawCutout = DisplayCutout.getFillBuiltInDisplayCutout(resources, display != null ? display.getUniqueId() : null);
        this.location = new int[2];
        this.displayInfo = new DisplayInfo();
        this.paint = new Paint();
        this.cutoutPath = new Path();
        this.protectionRect = new RectF();
        this.protectionPath = new Path();
        this.protectionRectOrig = new RectF();
        this.protectionPathOrig = new Path();
        this.cameraProtectionProgress = 0.5f;
    }

    public DisplayCutoutBaseView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Resources resources = getContext().getResources();
        Display display = getContext().getDisplay();
        this.shouldDrawCutout = DisplayCutout.getFillBuiltInDisplayCutout(resources, display != null ? display.getUniqueId() : null);
        this.location = new int[2];
        this.displayInfo = new DisplayInfo();
        this.paint = new Paint();
        this.cutoutPath = new Path();
        this.protectionRect = new RectF();
        this.protectionPath = new Path();
        this.protectionRectOrig = new RectF();
        this.protectionPathOrig = new Path();
        this.cameraProtectionProgress = 0.5f;
    }
}
