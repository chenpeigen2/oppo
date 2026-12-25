package com.oplus.systemui.plugins.drawable;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.oplusos.systemui.common.outline.RoundRectOutlineProvider;
import com.oplusos.systemui.common.util.NotifiAndQsPlatformBlurExKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class PluginDrawable extends DrawableWrapper {
    public boolean isMaterialBlurEnable;
    public boolean isSupportStroke;
    private RoundRectOutlineProvider pathProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Builder {
        PluginDrawable build(View view, boolean z);
    }

    public PluginDrawable(Drawable drawable) {
        super(drawable);
        this.pathProvider = new RoundRectOutlineProvider(0.0f, (Float) null);
    }

    public final float getMirrorScaleValue() {
        if (this.isMaterialBlurEnable) {
            return NotifiAndQsPlatformBlurExKt.panelMirrorScaleEnd();
        }
        return 1.0f;
    }

    public ViewOutlineProvider getPathProvider() {
        return this.pathProvider;
    }

    public void invalidatePath() {
    }

    public void setCornerRadius(float f, Float f2) {
        if (f == this.pathProvider.getCornerRadius(this) && Intrinsics.areEqual(f2, this.pathProvider.getCornerWeight(this))) {
            return;
        }
        this.pathProvider.update(f, f2);
        invalidatePath();
    }

    public void setMaterialBlurEnable(boolean z) {
        if (this.isMaterialBlurEnable == z) {
            return;
        }
        this.isMaterialBlurEnable = z;
        invalidatePath();
    }

    public void setSupportStroke(boolean z) {
        if (this.isSupportStroke == z) {
            return;
        }
        this.isSupportStroke = z;
        invalidatePath();
    }
}
