package com.oplus.systemui.qs.media;

import android.content.Context;
import android.util.StateSet;
import android.view.View;
import com.android.systemui.R;
import com.oplus.systemui.qs.base.res.drawable.GradientTileDrawable;
import com.oplus.systemui.qs.base.res.model.DrawableStateKt;
import com.oplus.systemui.qs.base.res.model.QSDrawableBuilder;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.util.OplusContextUtil;
import com.oplusos.systemui.common.outline.RoundRectOutlineProvider;
import com.oplusos.systemui.common.util.OplusQsSmoothRoundUtil;
import com.oplusos.systemui.common.util.OplusRoundParams;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OutPutBackgroundProxy {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OutPutBackgroundProxy";
    private final View containerView;
    public final float cornerRadius;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public OutPutBackgroundProxy(View view, float f) {
        this.containerView = view;
        this.cornerRadius = f;
    }

    public final void applyBackgroundStyle() {
        Context context = this.containerView.getContext();
        GradientTileDrawable gradientTileDrawable = (GradientTileDrawable) QSDrawableBuilder.build$default(new GradientTileDrawable.Builder(MapsKt__MapsKt.linkedMapOf(TuplesKt.to(DrawableStateKt.toState(StateSet.WILD_CARD), Integer.valueOf(QsColorUtil.INSTANCE.getEnableSeparateNotificationAndQS() ? context.getColor(R.color.qs_media_output_device_color) : OplusContextUtil.getAttrColor(context, R.attr.couiColorLabelQuaternary))))), this.containerView, true, 4);
        this.containerView.setBackground(gradientTileDrawable);
        OplusRoundParams fullCornerParams = OplusQsSmoothRoundUtil.getFullCornerParams(this.cornerRadius);
        gradientTileDrawable.setPathProvider(new RoundRectOutlineProvider(fullCornerParams.getRadius(), Float.valueOf(fullCornerParams.getWeight())));
    }
}
