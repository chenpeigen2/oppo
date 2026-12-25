package com.oplus.deviceplugin.sdk.ui.view.drawable;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.oplus.deviceplugin.sdk.entity.SmoothRoundCorner;
import com.oplus.graphics.OplusOutline;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SmoothViewOutlineProvider extends ViewOutlineProvider {
    public float radius;
    public float weight;

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        if (view == null || outline == null) {
            return;
        }
        if (this.radius > view.getWidth() / 2.0f || this.radius > view.getHeight() / 2.0f) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), view.getHeight() / 2.0f);
        } else {
            new OplusOutline(outline).setSmoothRoundRect(0, 0, view.getWidth(), view.getHeight(), this.radius, this.weight);
        }
    }

    public final void setSmoothCorner(SmoothRoundCorner smoothRoundCorner) {
        this.radius = smoothRoundCorner.getRadius();
        this.weight = smoothRoundCorner.getWeight();
    }
}
