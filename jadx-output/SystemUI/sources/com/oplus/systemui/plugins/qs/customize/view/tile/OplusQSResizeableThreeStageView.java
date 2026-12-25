package com.oplus.systemui.plugins.qs.customize.view.tile;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.LaunchableViewDelegate;
import com.android.systemui.plugins.qs.QSIconView;
import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.plugins.qs.CellCalculatorManager;
import com.oplus.systemui.plugins.qs.OplusSeparateClickTileManager;
import com.oplus.systemui.qs.base.res.BaseQSResPool;
import com.oplus.systemui.qs.base.res.SepQSResPool;
import com.oplus.systemui.qs.base.res.model.QSDrawableBuilder;
import com.oplus.systemui.qs.base.springtransition.AlphaTransitionProperty;
import com.oplus.systemui.qs.base.springtransition.ColorTransitionProperty;
import com.oplus.systemui.qs.base.tile.OplusQsDeformRadiusParam;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.outline.CornerOutlineProvider;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQSResizeableThreeStageView extends OplusQSResizeableTileView {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQSResizeableThreeStageView";
    private LaunchableViewDelegate launchableViewDelegate;
    private final SpanSize tileViewSize;
    public final float viewRadius;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public static Unit $r8$lambda$7OAroeo2B4a2NvM3qIKYnp2S5R0(OplusQSResizeableThreeStageView oplusQSResizeableThreeStageView, int i) {
        super.setVisibility(i);
        return Unit.INSTANCE;
    }

    public OplusQSResizeableThreeStageView(Context context, QSIconView qSIconView, QsLabelView qsLabelView) {
        super(context, qSIconView, qsLabelView);
        this.tileViewSize = SpanCache.INSTANCE.spanSize(2, 1);
        LinearLayout.inflate(context, R.layout.oplus_qs_tile_three_stage, this);
        setTag(R.id.oplus_separate_highlight_expandable_view, Boolean.TRUE);
        setId(R.id.oplus_separate_qs_resizeable_tile_container);
        setClipChildren(false);
        setClipToPadding(false);
        setFocusable(true);
        getLeftView().addView(qSIconView, -1, -1);
        this.viewRadius = getCornerRadius();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public void bindClickListener(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnLongClickListener onLongClickListener, Function0 function0) {
        View iconView = getIconView().getIconView();
        OplusQSThreeStageLayout oplusQSThreeStageLayout = iconView instanceof OplusQSThreeStageLayout ? (OplusQSThreeStageLayout) iconView : null;
        if (oplusQSThreeStageLayout != null) {
            oplusQSThreeStageLayout.setOnClickListener(onClickListener);
            oplusQSThreeStageLayout.setOnLongClickListener(onLongClickListener);
            oplusQSThreeStageLayout.setViewClick(function0);
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView, com.oplus.systemui.qs.base.springtransition.ITransitionDesc
    public List<Pair<Object, Class<?>>> collectProperties(String str, List<Pair<Object, Class<?>>> list) {
        if (Intrinsics.areEqual(str, "enter_exit_edit_mode_main_transition") && BaseQSResPool.globalThemeApplied()) {
            list.add(new Pair<>(getBgTransitionTarget(), AlphaTransitionProperty.class));
            QSIconView iconView = getIconView();
            OplusQSThreeStageIconView oplusQSThreeStageIconView = iconView instanceof OplusQSThreeStageIconView ? (OplusQSThreeStageIconView) iconView : null;
            if (oplusQSThreeStageIconView != null) {
                list.add(new Pair<>(oplusQSThreeStageIconView.getIconBgTransitionTarget(), AlphaTransitionProperty.class));
                list.add(new Pair<>(oplusQSThreeStageIconView.getIconViewTransitionTarget(), ColorTransitionProperty.class));
            }
        }
        return list;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public Expandable getClickExpandView() {
        return Expandable.Companion.fromView(this);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public float getCornerRadius() {
        return ((CornerOutlineProvider) SepQSResPool.INSTANCE.getHighLightTileOutline().getValue()).getCornerRadius(getTransitionDrawable());
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public Float getCornerWeight() {
        return ((CornerOutlineProvider) SepQSResPool.INSTANCE.getHighLightTileOutline().getValue()).getCornerWeight(getTransitionDrawable());
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public View getSecondaryClickHostView() {
        return getLabelView();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public SpanSize getTileViewSize() {
        return this.tileViewSize;
    }

    @Override // com.android.systemui.plugins.qs.IEditableView
    public float getViewRadius() {
        OplusQsDeformRadiusParam deformPathProvider = getDeformPathProvider();
        return deformPathProvider != null ? deformPathProvider.getRadius() : this.viewRadius;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public void handleCellLayoutConstraintChanged(CellCalculatorManager.LayoutConstraint layoutConstraint) {
        QSTile.State state = ((OplusQSResizeableTileView) this).tileState;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("OplusQSResizeableThreeStageView-", state != null ? state.spec : null);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(strM, LogUtil.SEPARATOR);
            sbM16m.append("handleCellLayoutConstraintChanged constraint = \n" + layoutConstraint);
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        int iRoundToInt = MathKt.roundToInt(layoutConstraint.getInnerMarginRatio() * getResources().getDimensionPixelSize(R.dimen.std_3_icon_margin_start));
        int iRoundToInt2 = MathKt.roundToInt(layoutConstraint.getInnerMarginRatio() * getResources().getDimensionPixelSize(R.dimen.std_3_icon_margin_end));
        View iconView = getIconView().getIconView();
        OplusQSThreeStageLayout oplusQSThreeStageLayout = iconView instanceof OplusQSThreeStageLayout ? (OplusQSThreeStageLayout) iconView : null;
        if (oplusQSThreeStageLayout != null) {
            oplusQSThreeStageLayout.updateContainerLayoutParams(iRoundToInt, iRoundToInt2);
        }
        if (getIconView() instanceof OplusQSThreeStageIconView) {
            ((OplusQSThreeStageIconView) getIconView()).setIconScaleRatio(layoutConstraint.getInnerContentRatio());
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public final void handleEditModeChanged(boolean z) {
        View iconView = getIconView().getIconView();
        OplusQSThreeStageLayout oplusQSThreeStageLayout = iconView instanceof OplusQSThreeStageLayout ? (OplusQSThreeStageLayout) iconView : null;
        if (oplusQSThreeStageLayout != null) {
            oplusQSThreeStageLayout.isEditMode = z;
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public void handleLabelColorChanged(Pair<? extends ColorStateList, ? extends ColorStateList> pair) {
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public void handleTileStateChange(QSTile.State state) {
        QSTile.State tileState;
        QSTile.State tileState2;
        if (!state.dualTarget && state.toggleable && state.state == 2 && !Intrinsics.areEqual(state.spec, "cell")) {
            state.labelDesc = ((LinearLayout) this).mContext.getString(R.string.oplus_qs_status_subtitle_open);
        }
        state.toggleable = state.toggleable || state.state == 2;
        QSTile.State tileState3 = getTileState();
        if ((tileState3 == null || state.threeStageMode != tileState3.threeStageMode) && getClicked()) {
            OplusSeparateClickTileManager.Companion.getInstance().onThreeStageChange(getContext(), state, this);
            setClicked(false);
        }
        QSTile.State tileState4 = getTileState();
        if (tileState4 == null || state.dualTarget != tileState4.dualTarget || (tileState = getTileState()) == null || state.toggleable != tileState.toggleable || (tileState2 = getTileState()) == null || state.threeStageMode != tileState2.threeStageMode) {
            View iconView = getIconView().getIconView();
            OplusQSThreeStageLayout oplusQSThreeStageLayout = iconView instanceof OplusQSThreeStageLayout ? (OplusQSThreeStageLayout) iconView : null;
            if (oplusQSThreeStageLayout != null) {
                oplusQSThreeStageLayout.setSelectedIndex(state.threeStageMode, state.contentDescription);
            }
        }
        QsLabelView labelView = getLabelView();
        if (labelView == null || !labelView.isAttachedToWindow()) {
            return;
        }
        labelView.setEnabled(!state.disabledByPolicy);
        labelView.setSelected(!TextUtils.isEmpty(state.label));
        labelView.setContentDescription(state.toggleable ? state.dualLabelContentDescription : null);
        int qsColorState = QsColorUtil.getQsColorState();
        int i = state.state;
        labelView.updateColor(qsColorState, i == 0 || i == 101, this.isEditMode);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public IOplusQSTileViewLabelColorManager initializeLabelColorManager() {
        return new OplusQSHighlightTileViewLabelColorManager();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public View initializePadLockView() {
        return null;
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public void onDrawableUpdate(List<SpanSize> list, boolean z) {
        if (list.contains(getTileViewSize())) {
            if (z) {
                getThemeDrawable().setDrawable(QSDrawableBuilder.build$default((QSDrawableBuilder) SepQSResPool.INSTANCE.getHighLightTileThemeDrawable().getValue(), getBg(), false, 4));
            } else {
                getBgDrawable().setDrawable(QSDrawableBuilder.build$default((QSDrawableBuilder) SepQSResPool.INSTANCE.getHighlightTileViewDrawable().getValue(), getBg(), false, 6));
            }
        }
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public void onOutlineUpdate(List<SpanSize> list) {
        if (list.contains(getTileViewSize())) {
            getTransitionDrawable().setPathProvider((CornerOutlineProvider) SepQSResPool.INSTANCE.getHighLightTileOutline().getValue());
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView, com.android.systemui.plugins.qs.IEditableView
    public final void onRecycle() {
        super.onRecycle();
        OplusQSThreeStageLayout oplusQSThreeStageLayout = (OplusQSThreeStageLayout) getIconView().getIconView();
        oplusQSThreeStageLayout.setOnClickListener(null);
        oplusQSThreeStageLayout.setOnLongClickListener(null);
        oplusQSThreeStageLayout.clearRunnable();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public void refreshClickable(QSTile.State state) {
        boolean z = false;
        setClickable((state.state == 0 || this.isEditMode) ? false : true);
        if (state.handlesLongClick && !this.isEditMode) {
            z = true;
        }
        setLongClickable(z);
    }

    @Override // com.android.systemui.plugins.qs.QSTileView, android.view.View
    public void setLayerType(int i, Paint paint) {
        if (BaseQSResPool.supportMixColor()) {
            return;
        }
        super.setLayerType(i, paint);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView, com.android.systemui.animation.LaunchableView
    public void setShouldBlockVisibilityChanges(boolean z) {
        if (z && this.launchableViewDelegate == null) {
            OplusQSResizeableThreeStageView$$ExternalSyntheticLambda0 oplusQSResizeableThreeStageView$$ExternalSyntheticLambda0 = new OplusQSResizeableThreeStageView$$ExternalSyntheticLambda0();
            oplusQSResizeableThreeStageView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.launchableViewDelegate = new LaunchableViewDelegate(this, oplusQSResizeableThreeStageView$$ExternalSyntheticLambda0);
        }
        LaunchableViewDelegate launchableViewDelegate = this.launchableViewDelegate;
        if (launchableViewDelegate != null) {
            launchableViewDelegate.setShouldBlockVisibilityChanges(z);
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView, android.view.View
    public void setVisibility(int i) {
        LaunchableViewDelegate launchableViewDelegate = this.launchableViewDelegate;
        if (launchableViewDelegate != null) {
            launchableViewDelegate.setVisibility(i);
        } else {
            super.setVisibility(i);
        }
    }
}
