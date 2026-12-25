package com.android.wm.shell.unfold;

import android.annotation.NonNull;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.view.SurfaceControl;
import com.android.wm.shell.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class UnfoldBackgroundController {
    private static final int BACKGROUND_LAYER_Z_INDEX = -1;
    private final float[] mBackgroundColor;
    private float[] mBackgroundColorSet;
    private SurfaceControl mBackgroundLayer;
    private final float[] mSplitScreenBackgroundColor;
    private boolean mSplitScreenVisible = false;

    public UnfoldBackgroundController(@NonNull Context context) {
        this.mBackgroundColor = getRGBColorFromId(context, R.color.unfold_background);
        this.mSplitScreenBackgroundColor = getRGBColorFromId(context, R.color.split_divider_background);
    }

    private float[] getCurrentBackgroundColor() {
        return this.mSplitScreenVisible ? this.mSplitScreenBackgroundColor : this.mBackgroundColor;
    }

    private float[] getRGBColorFromId(Context context, int i) throws Resources.NotFoundException {
        int color = context.getResources().getColor(i);
        return new float[]{Color.red(color) / 255.0f, Color.green(color) / 255.0f, Color.blue(color) / 255.0f};
    }

    public void ensureBackground(@NonNull SurfaceControl.Transaction transaction) {
        float[] currentBackgroundColor = getCurrentBackgroundColor();
        SurfaceControl surfaceControl = this.mBackgroundLayer;
        if (surfaceControl != null) {
            if (this.mBackgroundColorSet != currentBackgroundColor) {
                transaction.setColor(surfaceControl, currentBackgroundColor);
                this.mBackgroundColorSet = currentBackgroundColor;
                return;
            }
            return;
        }
        SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setName("app-unfold-background").setCallsite("AppUnfoldTransitionController").setColorLayer().build();
        this.mBackgroundLayer = surfaceControlBuild;
        transaction.setColor(surfaceControlBuild, currentBackgroundColor).show(this.mBackgroundLayer).setLayer(this.mBackgroundLayer, -1);
        this.mBackgroundColorSet = currentBackgroundColor;
    }

    public void onSplitVisibilityChanged(boolean z) {
        this.mSplitScreenVisible = z;
    }

    public void removeBackground(@NonNull SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = this.mBackgroundLayer;
        if (surfaceControl == null) {
            return;
        }
        if (surfaceControl.isValid()) {
            transaction.remove(this.mBackgroundLayer);
        }
        this.mBackgroundLayer = null;
    }
}
