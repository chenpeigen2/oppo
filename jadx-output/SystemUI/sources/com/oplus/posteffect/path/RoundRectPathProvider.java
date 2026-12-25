package com.oplus.posteffect.path;

import android.graphics.Path;
import android.graphics.Rect;
import com.oplus.graphics.OplusPath;
import com.oplus.posteffect.drawable.BaseDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RoundRectPathProvider extends BaseRoundRectPathProvider {
    public RoundRectPathProvider(float[] fArr) {
        super(fArr);
    }

    @Override // com.oplus.posteffect.path.BaseRoundRectPathProvider, com.oplus.posteffect.path.BlurDrawablePathProvider
    public void getPath(BaseDrawable baseDrawable, Path path, OplusPath oplusPath, Object obj, boolean z) {
        Rect bounds = baseDrawable.getBounds();
        path.addRoundRect(0.0f, 0.0f, bounds.width(), bounds.height(), getCornerRadii(), Path.Direction.CW);
    }

    public final void setRadius(BaseDrawable baseDrawable, float f, float f2) {
        if (setCornerRadii(f, f2)) {
            baseDrawable.updatePath(false);
        }
    }

    public final void setRadius(BaseDrawable baseDrawable, float[] fArr) {
        if (setCornerRadii(fArr)) {
            baseDrawable.updatePath(false);
        }
    }
}
