package com.android.wm.shell.hierarchy.properties;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.view.SurfaceControl;
import android.window.WindowContainerToken;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.udfps.NormalizedTouchData$$ExternalSyntheticOutline0;
import com.android.wm.shell.hierarchy.containers.Container;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SurfaceProperties {
    public static final Companion Companion = new Companion(null);
    public static final boolean WARN_ON_OUT_OF_BOUNDS = true;
    private int backgroundBlurRadius;
    private final Container container;
    private int layer;
    private WindowContainerToken relativeToContainer;
    private boolean visibleRequested;
    private RectF referenceFrame = new RectF();
    private RectF relBounds = new RectF();
    private Matrix tmpMatrix = new Matrix(Matrix.IDENTITY_MATRIX);
    private float[] tmpMatrixValues = new float[9];
    private float alpha = 1.0f;
    private Rect crop = new Rect(SurfacePropertiesKt.EMPTY_RECT);
    private float[] cornerRadius = {0.0f, 0.0f, 0.0f, 0.0f};
    private float backgroundBlurScale = 1.0f;

    public SurfaceProperties(Container container) {
        this.container = container;
    }

    public static /* synthetic */ SurfaceProperties setCrop$default(SurfaceProperties surfaceProperties, SurfaceControl.Transaction transaction, Rect rect, int i, Object obj) {
        if ((i & 2) != 0) {
            rect = SurfacePropertiesKt.EMPTY_RECT;
        }
        return surfaceProperties.setCrop(transaction, rect);
    }

    public final SurfaceProperties copy() {
        SurfaceProperties surfaceProperties = new SurfaceProperties(this.container);
        surfaceProperties.alpha = this.alpha;
        surfaceProperties.crop.set(this.crop);
        float[] fArr = this.cornerRadius;
        surfaceProperties.cornerRadius = Arrays.copyOf(fArr, fArr.length);
        surfaceProperties.relativeToContainer = this.relativeToContainer;
        surfaceProperties.layer = this.layer;
        surfaceProperties.backgroundBlurRadius = this.backgroundBlurRadius;
        surfaceProperties.backgroundBlurScale = this.backgroundBlurScale;
        surfaceProperties.visibleRequested = this.visibleRequested;
        return surfaceProperties;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final int getBackgroundBlurRadius() {
        return this.backgroundBlurRadius;
    }

    public final float getBackgroundBlurScale() {
        return this.backgroundBlurScale;
    }

    public final float[] getCornerRadius() {
        return this.cornerRadius;
    }

    public final Rect getCrop() {
        return this.crop;
    }

    public final int getLayer() {
        return this.layer;
    }

    public final RectF getReferenceFrame() {
        return this.referenceFrame;
    }

    public final RectF getRelBounds() {
        return this.relBounds;
    }

    public final WindowContainerToken getRelativeToContainer() {
        return this.relativeToContainer;
    }

    public final boolean getVisibleRequested() {
        return this.visibleRequested;
    }

    public final SurfaceProperties hide(SurfaceControl.Transaction transaction) {
        transaction.hide(this.container.getLeash());
        this.visibleRequested = false;
        return this;
    }

    public final SurfaceProperties setAlpha(SurfaceControl.Transaction transaction, float f) {
        transaction.setAlpha(this.container.getLeash(), f);
        this.alpha = f;
        return this;
    }

    public final SurfaceProperties setBackgroundBlur(SurfaceControl.Transaction transaction, int i, float f) {
        transaction.setBackgroundBlurRadius(this.container.getLeash(), i);
        transaction.setBackgroundBlurScale(this.container.getLeash(), f);
        this.backgroundBlurRadius = i;
        this.backgroundBlurScale = f;
        return this;
    }

    public final SurfaceProperties setBounds(SurfaceControl.Transaction transaction, RectF rectF) {
        if (this.referenceFrame.contains(rectF)) {
            Log.w(ShellProtoLogGroup.WM_SHELL_MODES.getTag(), "Non-contained bounds requested for " + this.container.getName() + ": ref=" + this.referenceFrame + " bounds=" + rectF);
        }
        RectF rectF2 = new RectF(this.referenceFrame);
        rectF2.offsetTo(0.0f, 0.0f);
        RectF rectF3 = new RectF(rectF);
        rectF3.offsetTo(0.0f, 0.0f);
        this.tmpMatrix.setRectToRect(rectF2, rectF3, Matrix.ScaleToFit.FILL);
        this.tmpMatrix.postTranslate(rectF.left, rectF.top);
        transaction.setMatrix(this.container.getLeash(), this.tmpMatrix, this.tmpMatrixValues);
        this.relBounds.set(rectF);
        return this;
    }

    public final SurfaceProperties setCornerRadius(SurfaceControl.Transaction transaction, float f, float f2, float f3, float f4) {
        transaction.setCornerRadius(this.container.getLeash(), f, f2, f3, f4);
        float[] fArr = this.cornerRadius;
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        fArr[3] = f4;
        return this;
    }

    public final SurfaceProperties setCrop(SurfaceControl.Transaction transaction, Rect rect) {
        transaction.setCrop(this.container.getLeash(), rect);
        this.crop.set(rect);
        return this;
    }

    public final SurfaceProperties setLayer(SurfaceControl.Transaction transaction, int i) {
        transaction.setLayer(this.container.getLeash(), i);
        this.layer = i;
        return this;
    }

    public final SurfaceProperties setRelativeToContainer(SurfaceControl.Transaction transaction, Container container, int i) {
        transaction.setRelativeLayer(this.container.getLeash(), container.getLeash(), i);
        this.relativeToContainer = container.getToken();
        return this;
    }

    public final SurfaceProperties show(SurfaceControl.Transaction transaction) {
        transaction.show(this.container.getLeash());
        this.visibleRequested = true;
        return this;
    }

    public String toString() {
        int i = this.layer;
        float f = this.alpha;
        String shortString = this.crop.toShortString();
        String shortString2 = this.referenceFrame.toShortString();
        String shortString3 = this.relBounds.toShortString();
        int i2 = this.backgroundBlurRadius;
        StringBuilder sbM = NormalizedTouchData$$ExternalSyntheticOutline0.m(f, i, "layer=", " alpha=", " crop=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, shortString, " refFrame=", shortString2, " bounds=");
        sbM.append(shortString3);
        sbM.append(" bgBlur=");
        sbM.append(i2);
        return Bundler$$ExternalSyntheticOutline0.m("s {", sbM.toString(), "}");
    }

    public final void updateReferenceFrame(RectF rectF) {
        if (Intrinsics.areEqual(this.referenceFrame, rectF)) {
            return;
        }
        boolean zIsEmpty = this.relBounds.isEmpty();
        RectF rectF2 = this.relBounds;
        if (zIsEmpty) {
            rectF2.set(rectF);
            return;
        }
        float f = rectF2.left;
        RectF rectF3 = this.referenceFrame;
        float f2 = f - rectF3.left;
        float f3 = rectF2.top - rectF3.top;
        rectF3.set(rectF);
        this.relBounds.offsetTo(rectF.left + f2, rectF.top + f3);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final void setCrop(Rect rect) {
        this.crop = rect;
    }
}
