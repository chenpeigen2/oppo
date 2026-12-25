package com.android.settingslib.graph;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class BatteryMeterDrawableBase extends Drawable {
    public boolean mCharging;
    public int mLevel;
    public boolean mPowerSaveEnabled;

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i = this.mLevel;
        getBounds();
        if (i != -1) {
            throw null;
        }
    }

    public float getAspectRatio() {
        return 0.58f;
    }

    public int getBatteryLevel() {
        return this.mLevel;
    }

    public boolean getCharging() {
        return this.mCharging;
    }

    public int getCriticalLevel() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        throw null;
    }

    public boolean getPowerSave() {
        return this.mPowerSaveEnabled;
    }

    public float getRadiusRatio() {
        return 0.05882353f;
    }

    public final void postInvalidate() {
        BatteryMeterDrawableBase$$ExternalSyntheticLambda0 batteryMeterDrawableBase$$ExternalSyntheticLambda0 = new BatteryMeterDrawableBase$$ExternalSyntheticLambda0();
        batteryMeterDrawableBase$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        unscheduleSelf(batteryMeterDrawableBase$$ExternalSyntheticLambda0);
        BatteryMeterDrawableBase$$ExternalSyntheticLambda0 batteryMeterDrawableBase$$ExternalSyntheticLambda02 = new BatteryMeterDrawableBase$$ExternalSyntheticLambda0();
        batteryMeterDrawableBase$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        scheduleSelf(batteryMeterDrawableBase$$ExternalSyntheticLambda02, 0L);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    public void setBatteryLevel(int i) {
        this.mLevel = i;
        postInvalidate();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        int i5 = getBounds().bottom;
        throw null;
    }

    public void setCharging(boolean z) {
        this.mCharging = z;
        postInvalidate();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        throw null;
    }

    public void setPowerSave(boolean z) {
        this.mPowerSaveEnabled = z;
        postInvalidate();
    }

    public void setPowerSaveAsColorError(boolean z) {
    }

    public void setShowPercent(boolean z) {
        postInvalidate();
    }
}
