package com.oplus.systemui.plugins.qs.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.IEditableView;
import com.android.systemui.plugins.qs.IQSSpotLightConfig;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.systemui.plugins.qs.CellCalculatorManager;
import com.oplus.systemui.qs.base.spotlight.SharedSpotLightEffect;
import com.oplus.systemui.qs.base.springtransition.FadeTransition;
import com.oplus.systemui.qs.base.springtransition.ITransitionDesc;
import com.oplusos.systemui.common.model.SpanCache;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQsBrightnessVolumeLayout extends FrameLayout implements ITransitionDesc, IEditableView, IQSSpotLightConfig {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQsBrightnessVolumeLayout";
    public boolean isEditMode;
    public float lastRadius;
    public float lastWeight;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public /* synthetic */ OplusQsBrightnessVolumeLayout(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Override // com.oplus.systemui.qs.base.springtransition.ITransitionDesc
    public List<Pair<Object, Class<?>>> collectProperties(String str, List<Pair<Object, Class<?>>> list) {
        View viewFindViewById;
        if ((Intrinsics.areEqual(str, "drag_transition") || Intrinsics.areEqual(str, "parent_translation_transition")) && (viewFindViewById = findViewById(R.id.view_bg_stroke)) != null) {
            list.add(new Pair<>(viewFindViewById, FadeTransition.class));
        }
        return list;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        SharedSpotLightEffect.draw(this, canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSetPressed(boolean z) {
    }

    @Override // com.android.systemui.plugins.qs.IEditableView
    public boolean getEnablePressFeedback() {
        return super.getEnablePressFeedback();
    }

    public final float getLastRadius() {
        return this.lastRadius;
    }

    public final float getLastWeight() {
        return this.lastWeight;
    }

    @Override // com.android.systemui.plugins.qs.IQSSpotLightConfig
    public int getSpotLightType() {
        return 2;
    }

    @Override // com.android.systemui.plugins.qs.IEditableView
    public float getViewRadius() {
        return 0.0f;
    }

    @Override // com.android.systemui.plugins.qs.IEditableView
    public final boolean isEditMode() {
        return this.isEditMode;
    }

    @Override // com.android.systemui.plugins.qs.IQSSpotLightConfig
    public final boolean isViewSupportSpotLight() {
        return this.isEditMode;
    }

    @Override // com.android.systemui.plugins.qs.IEditableView
    public void setEditMode(boolean z) {
        this.isEditMode = z;
    }

    public final void setLastRadius(float f) {
        this.lastRadius = f;
    }

    public final void setLastWeight(float f) {
        this.lastWeight = f;
    }

    @Override // android.view.View
    public void setLayerType(int i, Paint paint) {
        View viewFindViewById = findViewById(R.id.view_bg_stroke);
        if (viewFindViewById != null) {
            viewFindViewById.setLayerType(i, null);
        }
    }

    @Override // com.android.systemui.plugins.qs.IQSSpotLightConfig
    public void updateSpotLightPath(Path path, Object obj) {
        float capsuleHeight = CellCalculatorManager.Companion.getInstance(getContext()).getLayoutConstraint(SpanCache.ONE_X_TWO, false, this.isEditMode, false).getCapsuleHeight();
        if (obj instanceof OplusPathAdapter) {
            RectF rectF = new RectF(0.0f, 0.0f, capsuleHeight, capsuleHeight);
            float f = this.lastRadius;
            ((OplusPathAdapter) obj).addSmoothRoundRect(rectF, f, f, this.lastWeight, Path.Direction.CW);
        } else {
            RectF rectF2 = new RectF(0.0f, 0.0f, capsuleHeight, capsuleHeight);
            float f2 = this.lastRadius;
            path.addRoundRect(rectF2, f2, f2, Path.Direction.CW);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OplusQsBrightnessVolumeLayout(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
    }

    public OplusQsBrightnessVolumeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.lastWeight = 1.0f;
    }
}
