package com.android.wm.shell.back;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.graphics.Color;
import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.internal.graphics.ColorUtils;
import com.android.internal.view.AppearanceRegion;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class BackAnimationBackground {
    private static final int BACKGROUND_LAYER = -1;
    private static final int NO_APPEARANCE = 0;
    private boolean mBackgroundIsDark;
    private SurfaceControl mBackgroundSurface;
    private StatusBarCustomizer mCustomizer;
    private boolean mIsRequestingStatusBarAppearance;
    private final RootTaskDisplayAreaOrganizer mRootTaskDisplayAreaOrganizer;
    private Rect mStartBounds;
    private int mStatusbarHeight;

    public BackAnimationBackground(RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer) {
        this.mRootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
    }

    public void customizeStatusBarAppearance(int i) {
        if (this.mCustomizer == null || this.mStartBounds.isEmpty()) {
            return;
        }
        boolean z = i > this.mStatusbarHeight / 2;
        if (z == this.mIsRequestingStatusBarAppearance) {
            return;
        }
        this.mIsRequestingStatusBarAppearance = z;
        if (z) {
            this.mCustomizer.customizeStatusBarAppearance(new AppearanceRegion(this.mBackgroundIsDark ? 0 : 8, this.mStartBounds));
        } else {
            resetStatusBarCustomization();
        }
    }

    public void ensureBackground(Rect rect, int i, @NonNull SurfaceControl.Transaction transaction, int i2, @Nullable Rect rect2, float[] fArr, int i3, @Nullable SurfaceControl surfaceControl) {
        if (this.mBackgroundSurface != null) {
            return;
        }
        this.mBackgroundIsDark = ColorUtils.calculateLuminance(i) < 0.5d;
        float[] fArr2 = {Color.red(i) / 255.0f, Color.green(i) / 255.0f, Color.blue(i) / 255.0f};
        SurfaceControl.Builder colorLayer = new SurfaceControl.Builder().setName("back-animation-background").setCallsite("BackAnimationBackground").setColorLayer();
        this.mRootTaskDisplayAreaOrganizer.attachToDisplayArea(i3, colorLayer);
        SurfaceControl surfaceControlBuild = colorLayer.build();
        this.mBackgroundSurface = surfaceControlBuild;
        transaction.setColor(surfaceControlBuild, fArr2).show(this.mBackgroundSurface);
        SurfaceControl surfaceControl2 = this.mBackgroundSurface;
        if (surfaceControl != null) {
            transaction.setRelativeLayer(surfaceControl2, surfaceControl, -1);
        } else {
            transaction.setLayer(surfaceControl2, -1);
        }
        if (rect2 != null && !rect2.isEmpty()) {
            transaction.setCrop(this.mBackgroundSurface, rect2);
            if (fArr != null && fArr.length == 4) {
                transaction.setCornerRadius(this.mBackgroundSurface, fArr[0]);
            }
        }
        this.mStartBounds = rect;
        this.mIsRequestingStatusBarAppearance = false;
        this.mStatusbarHeight = i2;
    }

    public RootTaskDisplayAreaOrganizer getTDAOrganizer() {
        return this.mRootTaskDisplayAreaOrganizer;
    }

    public void removeBackground(@NonNull SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = this.mBackgroundSurface;
        if (surfaceControl == null) {
            return;
        }
        if (surfaceControl.isValid()) {
            transaction.remove(this.mBackgroundSurface);
        }
        this.mBackgroundSurface = null;
        this.mIsRequestingStatusBarAppearance = false;
    }

    public void resetStatusBarCustomization() {
        this.mCustomizer.customizeStatusBarAppearance(null);
    }

    public void setStatusBarCustomizer(StatusBarCustomizer statusBarCustomizer) {
        this.mCustomizer = statusBarCustomizer;
    }

    public void ensureBackground(Rect rect, int i, @NonNull SurfaceControl.Transaction transaction, int i2, int i3) {
        ensureBackground(rect, i, transaction, i2, null, null, i3, null);
    }
}
