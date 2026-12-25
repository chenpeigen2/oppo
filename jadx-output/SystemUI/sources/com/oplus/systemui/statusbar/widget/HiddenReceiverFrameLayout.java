package com.oplus.systemui.statusbar.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.AlphaOptimizedFrameLayout;
import com.oplus.systemui.statusbar.seeding.HiddenIconDispatcher;
import com.oplus.systemui.statusbar.seeding.ILocationCalculatorKt;
import com.oplus.systemui.statusbar.seeding.IScaledAncestorView;
import com.oplus.systemui.statusbar.seeding.anim.CoordAnimIcon;
import java.io.PrintWriter;
import java.util.ArrayList;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class HiddenReceiverFrameLayout extends AlphaOptimizedFrameLayout implements HiddenIconDispatcher.HiddenReceiver, CoordAnimIcon {
    public boolean hidden;
    private final ArrayList<Rect> hiddenAreas;
    public int lastWidth;
    public int layoutLeft;
    public boolean shouldScale;
    public float transXForCoord;

    public HiddenReceiverFrameLayout(Context context) {
        super(context);
        this.layoutLeft = -1;
        this.lastWidth = -1;
        this.hiddenAreas = new ArrayList<>();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (getTransXForCoord() == 0.0f) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.save();
        canvas.translate(getTransXForCoord(), 0.0f);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("HiddenReceiverFrameLayout state: ");
        printWriter.println("  view: " + this);
        printWriter.println("  hidden: " + this.hidden);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("  transXForCoord: ", getTransXForCoord(), printWriter);
        printWriter.println("  hiddenAreas: " + this.hiddenAreas);
    }

    @Override // com.android.systemui.statusbar.AlphaOptimizedFrameLayout, com.android.systemui.animation.LaunchableView
    public /* bridge */ /* synthetic */ Rect getPaddingForLaunchAnimation() {
        return super.getPaddingForLaunchAnimation();
    }

    @Override // com.oplus.systemui.statusbar.seeding.anim.CoordAnimIcon
    public float getTransXForCoord() {
        return this.transXForCoord;
    }

    @Override // com.oplus.systemui.statusbar.seeding.HiddenIconDispatcher.HiddenReceiver
    public void onHiddenChanged(ArrayList<Rect> arrayList, boolean z) {
        Pair<Integer, Integer> locationByDefault;
        IScaledAncestorView scaledAncestorViewOrNull = ILocationCalculatorKt.getScaledAncestorViewOrNull(this);
        this.shouldScale = z;
        if (scaledAncestorViewOrNull != null) {
            locationByDefault = ILocationCalculatorKt.getLocationByScaledAncestorView(this, scaledAncestorViewOrNull.getScaledAncestorView(), scaledAncestorViewOrNull.getScaleFraction(z), scaledAncestorViewOrNull.getPivotXDirection());
        } else {
            locationByDefault = ILocationCalculatorKt.getLocationByDefault(this);
        }
        this.hidden = HiddenIconDispatcher.Companion.isInAreas(arrayList, locationByDefault);
        this.hiddenAreas.clear();
        this.hiddenAreas.addAll(arrayList);
        if (this.hidden) {
            setAlpha(0.0f);
        } else {
            setAlpha(1.0f);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int[] locationOnScreen = getLocationOnScreen();
        if (this.layoutLeft == locationOnScreen[0] && this.lastWidth == getWidth()) {
            return;
        }
        this.layoutLeft = locationOnScreen[0];
        this.lastWidth = getWidth();
        onHiddenChanged(new ArrayList<>(this.hiddenAreas), this.shouldScale);
    }

    @Override // com.oplus.systemui.statusbar.seeding.HiddenIconDispatcher.HiddenReceiver
    public /* bridge */ /* synthetic */ void setHiddenIconListChanged(boolean z, ArrayList arrayList) {
        super.setHiddenIconListChanged(z, arrayList);
    }

    @Override // com.oplus.systemui.statusbar.seeding.anim.CoordAnimIcon
    public void setTransXForCoord(float f) {
        if (this.transXForCoord == f) {
            return;
        }
        this.transXForCoord = f;
        invalidate();
    }

    public HiddenReceiverFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.layoutLeft = -1;
        this.lastWidth = -1;
        this.hiddenAreas = new ArrayList<>();
    }

    public HiddenReceiverFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.layoutLeft = -1;
        this.lastWidth = -1;
        this.hiddenAreas = new ArrayList<>();
    }
}
