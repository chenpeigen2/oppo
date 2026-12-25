package com.oplus.systemui.qs.base.background;

import android.view.View;
import com.oplus.systemui.qs.base.res.SepQSResPool;
import com.oplus.systemui.qs.base.res.drawable.TileDrawableWrapper;
import com.oplus.systemui.qs.base.res.model.QSDrawableBuilder;
import com.oplusos.systemui.common.outline.CornerOutlineProvider;
import com.oplusos.systemui.common.outline.RoundRectOutlineProvider;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class BaseBackgroundProxy {
    private final TileDrawableWrapper bgDrawable = new TileDrawableWrapper(null);
    private final View bgView;
    private final RoundRectOutlineProvider outlineProvider;
    private final Function0 radiusProvider;
    private final Float weight;

    public BaseBackgroundProxy(View view, Float f, Function0 function0) {
        this.bgView = view;
        this.weight = f;
        this.radiusProvider = function0;
        this.outlineProvider = new RoundRectOutlineProvider(((Number) function0.invoke()).floatValue(), (Float) null);
    }

    public final TileDrawableWrapper getBgDrawable() {
        return this.bgDrawable;
    }

    public RoundRectOutlineProvider getOutlineProvider() {
        return this.outlineProvider;
    }

    public void refreshViewBackground() {
        this.bgView.setBackground(this.bgDrawable);
        getOutlineProvider().update(((Number) this.radiusProvider.invoke()).floatValue(), this.weight);
        CornerOutlineProvider pathProvider = this.bgDrawable.getPathProvider();
        RoundRectOutlineProvider outlineProvider = getOutlineProvider();
        TileDrawableWrapper tileDrawableWrapper = this.bgDrawable;
        if (pathProvider != outlineProvider) {
            tileDrawableWrapper.setPathProvider(getOutlineProvider());
        } else {
            tileDrawableWrapper.invalidatePath();
        }
        this.bgDrawable.setDrawable(QSDrawableBuilder.build$default((QSDrawableBuilder) SepQSResPool.INSTANCE.getCustomizerDrawable().getValue(), this.bgView, true, 4));
    }
}
