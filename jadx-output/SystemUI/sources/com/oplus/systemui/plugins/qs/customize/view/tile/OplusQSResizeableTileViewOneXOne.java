package com.oplus.systemui.plugins.qs.customize.view.tile;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQSResizeableTileViewOneXOne extends OplusQSResizeableTileView {
    private final SpanSize tileViewSize;
    public float viewRadius;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileViewOneXOne$bindClickListener$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ View.OnClickListener $qsTileClick;
        public /* synthetic */ Function0 $viewClick;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.$viewClick.invoke();
            this.$qsTileClick.onClick(view);
        }
    }

    public OplusQSResizeableTileViewOneXOne(Context context, QSIconView qSIconView, QsLabelView qsLabelView) {
        super(context, qSIconView, qsLabelView);
        this.tileViewSize = SpanCache.INSTANCE.spanSize(1, 1);
        LinearLayout.inflate(context, R.layout.oplus_qs_tile_1x1, this);
        setTag(R.id.oplus_separate_highlight_expandable_view, Boolean.FALSE);
        setId(R.id.oplus_separate_qs_resizeable_tile_container);
        setClipChildren(false);
        setClipToPadding(false);
        setFocusable(true);
        setOrientation(1);
        setGravity(1);
        getLeftView().addView(qSIconView, -1, -1);
        this.viewRadius = getCornerRadius();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public void bindClickListener(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnLongClickListener onLongClickListener, Function0 function0) {
        setOnLongClickListener(onLongClickListener);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$viewClick = function0;
        anonymousClass1.$qsTileClick = onClickListener;
        VarHandle.storeStoreFence();
        setOnClickListener(anonymousClass1);
        QsLabelView labelView = getLabelView();
        if (labelView != null) {
            labelView.setOnLongClickListener(onLongClickListener);
            OplusQSResizeableTileViewOneXOne$bindClickListener$2$1 oplusQSResizeableTileViewOneXOne$bindClickListener$2$1 = new OplusQSResizeableTileViewOneXOne$bindClickListener$2$1();
            oplusQSResizeableTileViewOneXOne$bindClickListener$2$1.$qsTileSecondaryClick = onClickListener2;
            VarHandle.storeStoreFence();
            labelView.setOnClickListener(oplusQSResizeableTileViewOneXOne$bindClickListener$2$1);
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView, com.oplus.systemui.qs.base.springtransition.ITransitionDesc
    public List<Pair<Object, Class<?>>> collectProperties(String str, List<Pair<Object, Class<?>>> list) {
        if (Intrinsics.areEqual(str, "enter_exit_edit_mode_main_transition") && BaseQSResPool.globalThemeApplied()) {
            list.add(new Pair<>(getBgTransitionTarget(), AlphaTransitionProperty.class));
            QSIconView iconView = getIconView();
            OplusQSIconView oplusQSIconView = iconView instanceof OplusQSIconView ? (OplusQSIconView) iconView : null;
            if (oplusQSIconView != null) {
                list.add(new Pair<>(oplusQSIconView.getIconViewTransitionTarget(), ColorTransitionProperty.class));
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
        return CellCalculatorManager.getLayoutConstraint$default(CellCalculatorManager.Companion.getInstance(getContext()), getTileViewSize(), false, false, 14).getCapsuleHeight() / 2.0f;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public Float getCornerWeight() {
        return ((CornerOutlineProvider) SepQSResPool.INSTANCE.getTileOutline().getValue()).getCornerWeight(getTransitionDrawable());
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public View getLabelContainer() {
        return getLabelView();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public View getSecondaryClickHostView() {
        return getLabelView();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView, com.android.systemui.plugins.qs.IQSSpotLightConfig
    public int getSpotLightType() {
        return 1;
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
        String strM = FileProvider$$ExternalSyntheticOutline0.m("OplusQSResizeableTileViewOneXOne-", state != null ? state.spec : null);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(strM, LogUtil.SEPARATOR);
            sbM16m.append("handleCellLayoutConstraintChanged constraint = \n" + layoutConstraint);
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        ((OplusQSIconView) getIconView()).setIconScaleRatio(layoutConstraint.getInnerContentRatio());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0014  */
    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleEditModeChanged(boolean r3) {
        /*
            r2 = this;
            com.oplus.systemui.plugins.qs.customize.view.tile.QsLabelView r0 = r2.getLabelView()
            if (r0 == 0) goto L18
            com.android.systemui.plugins.qs.QSTile$State r2 = r2.getTileState()
            if (r2 == 0) goto L14
            boolean r2 = r2.dualTarget
            r1 = 1
            if (r2 != r1) goto L14
            if (r3 != 0) goto L14
            goto L15
        L14:
            r1 = 0
        L15:
            r0.setEnableExpandIndicator(r1)
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileViewOneXOne.handleEditModeChanged(boolean):void");
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public void handleLabelColorChanged(Pair<? extends ColorStateList, ? extends ColorStateList> pair) {
        QSTile.State tileState;
        QsLabelView labelView = getLabelView();
        if (labelView != null) {
            int qsColorState = QsColorUtil.getQsColorState();
            QSTile.State tileState2 = getTileState();
            labelView.updateColor(qsColorState, (tileState2 != null && tileState2.state == 0) || ((tileState = getTileState()) != null && tileState.state == 101), this.isEditMode);
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public void handleTileStateChange(QSTile.State state) throws Resources.NotFoundException {
        QSTile.State tileState = getTileState();
        if ((tileState == null || state.state != tileState.state) && getClicked()) {
            OplusSeparateClickTileManager.Companion.getInstance().onClickTileStateChange(getContext(), state);
            setClicked(false);
        }
        QSTile.State tileState2 = getTileState();
        if ((tileState2 == null || state.threeStageMode != tileState2.threeStageMode) && getClicked()) {
            OplusSeparateClickTileManager.Companion.getInstance().onThreeStageChange(getContext(), state, this);
            setClicked(false);
        }
        QSTile.State tileState3 = getTileState();
        QSTile.BooleanState booleanState = tileState3 instanceof QSTile.BooleanState ? (QSTile.BooleanState) tileState3 : null;
        Boolean boolValueOf = booleanState != null ? Boolean.valueOf(booleanState.value) : null;
        QSTile.BooleanState booleanState2 = state instanceof QSTile.BooleanState ? (QSTile.BooleanState) state : null;
        if (!Intrinsics.areEqual(boolValueOf, booleanState2 != null ? Boolean.valueOf(booleanState2.value) : null)) {
            setClicked(false);
        }
        QsLabelView labelView = getLabelView();
        if (labelView != null) {
            if (!labelView.isAttachedToWindow()) {
                OplusQSResizeableTileViewOneXOne$handleTileStateChange$lambda$6$$inlined$doOnAttach$1 oplusQSResizeableTileViewOneXOne$handleTileStateChange$lambda$6$$inlined$doOnAttach$1 = new OplusQSResizeableTileViewOneXOne$handleTileStateChange$lambda$6$$inlined$doOnAttach$1();
                oplusQSResizeableTileViewOneXOne$handleTileStateChange$lambda$6$$inlined$doOnAttach$1.$this_doOnAttach = labelView;
                oplusQSResizeableTileViewOneXOne$handleTileStateChange$lambda$6$$inlined$doOnAttach$1.$this_apply$inlined = labelView;
                oplusQSResizeableTileViewOneXOne$handleTileStateChange$lambda$6$$inlined$doOnAttach$1.$newState$inlined = state;
                oplusQSResizeableTileViewOneXOne$handleTileStateChange$lambda$6$$inlined$doOnAttach$1.this$0 = this;
                VarHandle.storeStoreFence();
                labelView.addOnAttachStateChangeListener(oplusQSResizeableTileViewOneXOne$handleTileStateChange$lambda$6$$inlined$doOnAttach$1);
                return;
            }
            labelView.setEnabled(!state.disabledByPolicy);
            labelView.setSelected(false);
            labelView.getTextView().setSelected(!TextUtils.isEmpty(state.label));
            labelView.setContentDescription(state.toggleable ? state.dualLabelContentDescription : null);
            labelView.setStateDescription(labelView.getResources().getString(state.state == 2 ? R.string.switch_bar_on : R.string.switch_bar_off));
            labelView.setEnableExpandIndicator(state.dualTarget && !this.isEditMode);
            CharSequence charSequence = state.importantLabel;
            labelView.updateText((charSequence == null || charSequence.length() == 0) ? state.label : state.importantLabel);
            int qsColorState = QsColorUtil.getQsColorState();
            int i = state.state;
            labelView.updateColor(qsColorState, i == 0 || i == 101, this.isEditMode);
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public View initializeBgView() {
        View viewInitializeBgView = super.initializeBgView();
        viewInitializeBgView.setTag(R.id.oplus_qs_transition_animator_show_background_tag, Boolean.FALSE);
        return viewInitializeBgView;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public IOplusQSTileViewLabelColorManager initializeLabelColorManager() {
        return new OplusQSTileViewLabelColorManager();
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public void onDrawableUpdate(List<SpanSize> list, boolean z) {
        if (list.contains(getTileViewSize())) {
            if (z) {
                getThemeDrawable().setDrawable(QSDrawableBuilder.build$default((QSDrawableBuilder) SepQSResPool.INSTANCE.getTileThemeDrawable().getValue(), getBg(), false, 4));
            } else {
                getBgDrawable().setDrawable(QSDrawableBuilder.build$default((QSDrawableBuilder) SepQSResPool.INSTANCE.getTileViewDrawable().getValue(), getBg(), false, 6));
            }
        }
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public void onOutlineUpdate(List<SpanSize> list) {
        if (list.contains(getTileViewSize())) {
            getTransitionDrawable().setPathProvider((CornerOutlineProvider) SepQSResPool.INSTANCE.getTileOutline().getValue());
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView, com.android.systemui.plugins.qs.IEditableView
    public final void onRecycle() {
        super.onRecycle();
        setOnLongClickListener(null);
        setOnClickListener(null);
        QsLabelView labelView = getLabelView();
        if (labelView != null) {
            labelView.setOnLongClickListener(null);
            labelView.setOnClickListener(null);
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public void refreshClickable(QSTile.State state) {
        boolean z = false;
        setClickable((state.state == 0 || this.isEditMode) ? false : true);
        if (state.handlesLongClick && !this.isEditMode) {
            z = true;
        }
        setLongClickable(z);
        QsLabelView labelView = getLabelView();
        if (labelView != null) {
            labelView.setLongClickable(!this.isEditMode);
            labelView.setClickable(!this.isEditMode);
        }
    }

    public void setViewRadius(float f) {
        this.viewRadius = f;
    }
}
