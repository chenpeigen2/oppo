package com.oplus.posteffect.path;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import com.oplus.graphics.OplusPath;
import com.oplus.posteffect.drawable.BaseDrawable;
import com.oplus.posteffect.util.OplusPathAdapterCompatUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SmoothRoundRectPathProvider extends BaseRoundRectPathProvider {
    private final RectF tmpRoundRectF;

    public SmoothRoundRectPathProvider(float f, float f2, float f3) {
        super(f, f2);
        this.tmpRoundRectF = new RectF();
        setWeight(f3);
    }

    @Override // com.oplus.posteffect.path.BaseRoundRectPathProvider, com.oplus.posteffect.path.BlurDrawablePathProvider
    public void getPath(BaseDrawable baseDrawable, Path path, OplusPath oplusPath, Object obj, boolean z) {
        Rect bounds = baseDrawable.getBounds();
        this.tmpRoundRectF.set(0.0f, 0.0f, bounds.width(), bounds.height());
        if (obj == null || !z) {
            oplusPath.addSmoothRoundRect(this.tmpRoundRectF, getCornerRadii(), Path.Direction.CW, getWeight());
            return;
        }
        OplusPathAdapterCompatUtils oplusPathAdapterCompatUtils = OplusPathAdapterCompatUtils.INSTANCE;
        RectF rectF = this.tmpRoundRectF;
        float[] cornerRadii = getCornerRadii();
        Path.Direction direction = Path.Direction.CW;
        if (oplusPathAdapterCompatUtils.addSmoothRoundRect(obj, rectF, cornerRadii, direction, getWeight())) {
            return;
        }
        oplusPath.addSmoothRoundRect(this.tmpRoundRectF, getCornerRadii(), direction, getWeight());
    }

    public final void setRadius(BaseDrawable baseDrawable, float f, float f2, float f3) {
        boolean cornerRadii = setCornerRadii(f, f2);
        if (f3 != getWeight()) {
            setWeight(f3);
            cornerRadii = true;
        }
        if (cornerRadii) {
            baseDrawable.updatePath(false);
        }
    }

    public SmoothRoundRectPathProvider(float[] fArr, float f) {
        super(fArr);
        this.tmpRoundRectF = new RectF();
        setWeight(f);
    }

    public final void setRadius(BaseDrawable baseDrawable, float[] fArr, float f) {
        boolean cornerRadii = setCornerRadii(fArr);
        if (f != getWeight()) {
            setWeight(f);
            cornerRadii = true;
        }
        if (cornerRadii) {
            baseDrawable.updatePath(false);
        }
    }
}
