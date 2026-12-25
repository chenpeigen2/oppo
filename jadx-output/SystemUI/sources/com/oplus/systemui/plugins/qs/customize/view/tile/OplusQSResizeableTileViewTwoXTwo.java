package com.oplus.systemui.plugins.qs.customize.view.tile;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.ColorStateList;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextSwitcher;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.LaunchableViewDelegate;
import com.android.systemui.plugins.qs.QSIconView;
import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.plugins.qs.CellCalculatorManager;
import com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSHighlightTileViewAnimatorController;
import com.oplus.systemui.qs.base.res.BaseQSResPool;
import com.oplus.systemui.qs.base.res.SepQSResPool;
import com.oplus.systemui.qs.base.res.model.QSDrawableBuilder;
import com.oplus.systemui.qs.base.springtransition.AlphaTransitionProperty;
import com.oplus.systemui.qs.base.springtransition.ColorTransitionProperty;
import com.oplus.systemui.qs.base.springtransition.IIntTarget;
import com.oplus.systemui.qs.base.tile.OplusQsDeformRadiusParam;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.outline.CornerOutlineProvider;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.view.TextSwitcherExtKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSResizeableTileViewTwoXTwo extends OplusQSResizeableTileView implements OplusQSHighlightTileViewAnimatorController.Callback {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final OplusQSHighlightTileViewAnimatorLabel animatorForLabel;
    public boolean isFirstInit;
    private final ViewGroup labelContainer;
    private final TextSwitcher labelDesc;
    private final IIntTarget labelDescTransitionTarget;
    private final TextSwitcher labelTitle;
    private final IIntTarget labelTitleTransitionTarget;
    private LaunchableViewDelegate launchableViewDelegate;
    private final SpanSize tileViewSize;
    public final float viewRadius;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileViewTwoXTwo$1, reason: invalid class name */
    public final class AnonymousClass1 implements IIntTarget {
        public /* synthetic */ OplusQSResizeableTileViewTwoXTwo this$0;

        @Override // com.oplus.systemui.qs.base.springtransition.IIntTarget
        public int get() {
            return TextSwitcherExtKt.getTextColor(this.this$0.labelTitle, 0);
        }

        @Override // com.oplus.systemui.qs.base.springtransition.IIntTarget
        public void set(int i) {
            TextSwitcherExtKt.setTextColor(this.this$0.labelTitle, ColorStateList.valueOf(i));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileViewTwoXTwo$2, reason: invalid class name */
    public final class AnonymousClass2 implements IIntTarget {
        public /* synthetic */ OplusQSResizeableTileViewTwoXTwo this$0;

        @Override // com.oplus.systemui.qs.base.springtransition.IIntTarget
        public int get() {
            return TextSwitcherExtKt.getTextColor(this.this$0.labelDesc, 0);
        }

        @Override // com.oplus.systemui.qs.base.springtransition.IIntTarget
        public void set(int i) {
            TextSwitcherExtKt.setTextColor(this.this$0.labelDesc, ColorStateList.valueOf(i));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileViewTwoXTwo$bindClickListener$1, reason: invalid class name and case insensitive filesystem */
    public final class ViewOnLongClickListenerC21741 implements View.OnLongClickListener {
        public /* synthetic */ View.OnLongClickListener $qsTileLongClick;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Function0 $viewClick;
        public /* synthetic */ OplusQSResizeableTileViewTwoXTwo this$0;

        public /* synthetic */ ViewOnLongClickListenerC21741(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    this.$qsTileLongClick.onLongClick(view);
                    QSTile.State tileState = this.this$0.getTileState();
                    if (tileState != null && tileState.dualTarget) {
                        this.$viewClick.invoke();
                        break;
                    }
                    break;
                default:
                    this.$qsTileLongClick.onLongClick(view);
                    QSTile.State tileState2 = this.this$0.getTileState();
                    if (tileState2 != null && tileState2.dualTarget) {
                        this.$viewClick.invoke();
                        break;
                    }
                    break;
            }
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileViewTwoXTwo$bindClickListener$2, reason: invalid class name and case insensitive filesystem */
    public final class ViewOnClickListenerC21752 implements View.OnClickListener {
        public /* synthetic */ View.OnClickListener $qsTileClick;
        public /* synthetic */ Function0 $viewClick;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.$viewClick.invoke();
            this.$qsTileClick.onClick(view);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileViewTwoXTwo$bindClickListener$4, reason: invalid class name */
    public final class AnonymousClass4 implements View.OnClickListener {
        public /* synthetic */ View.OnClickListener $qsTileClick;
        public /* synthetic */ View.OnClickListener $qsTileSecondaryClick;
        public /* synthetic */ Function0 $viewClick;
        public /* synthetic */ OplusQSResizeableTileViewTwoXTwo this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            QSTile.State tileState = this.this$0.getTileState();
            if (tileState != null && tileState.dualTarget) {
                this.$qsTileSecondaryClick.onClick(view);
            } else {
                this.$viewClick.invoke();
                this.$qsTileClick.onClick(view);
            }
        }
    }

    /* renamed from: $r8$lambda$nIbdRJh-A58Huv4JcIaSsTdniSs, reason: not valid java name */
    public static Unit m10390$r8$lambda$nIbdRJhA58Huv4JcIaSsTdniSs(OplusQSResizeableTileViewTwoXTwo oplusQSResizeableTileViewTwoXTwo, int i) {
        super.setVisibility(i);
        return Unit.INSTANCE;
    }

    public OplusQSResizeableTileViewTwoXTwo(Context context, QSIconView qSIconView, QsLabelView qsLabelView) {
        super(context, qSIconView, qsLabelView);
        this.isFirstInit = true;
        this.animatorForLabel = new OplusQSHighlightTileViewAnimatorLabel(context);
        this.tileViewSize = SpanCache.INSTANCE.spanSize(2, 2);
        LinearLayout.inflate(context, R.layout.oplus_qs_tile_2x2, this);
        setTag(R.id.oplus_separate_highlight_expandable_view, Boolean.TRUE);
        setId(LinearLayout.generateViewId());
        setClipChildren(false);
        setClipToPadding(false);
        setFocusable(true);
        setOrientation(1);
        setGravity(1);
        ViewGroup viewGroup = (ViewGroup) requireViewById(R.id.label_container);
        this.labelContainer = viewGroup;
        viewGroup.setId(R.id.label_container_two_x_two);
        this.labelTitle = (TextSwitcher) viewGroup.requireViewById(R.id.tile_label);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.labelTitleTransitionTarget = anonymousClass1;
        this.labelDesc = (TextSwitcher) viewGroup.requireViewById(R.id.tile_label_desc);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.labelDescTransitionTarget = anonymousClass2;
        getLeftView().addView(qSIconView, -1, -1);
        this.viewRadius = getCornerRadius();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public void bindClickListener(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnLongClickListener onLongClickListener, Function0 function0) {
        FrameLayout leftView = getLeftView();
        ViewOnLongClickListenerC21741 viewOnLongClickListenerC21741 = new ViewOnLongClickListenerC21741(0);
        viewOnLongClickListenerC21741.$qsTileLongClick = onLongClickListener;
        viewOnLongClickListenerC21741.this$0 = this;
        viewOnLongClickListenerC21741.$viewClick = function0;
        VarHandle.storeStoreFence();
        leftView.setOnLongClickListener(viewOnLongClickListenerC21741);
        FrameLayout leftView2 = getLeftView();
        ViewOnClickListenerC21752 viewOnClickListenerC21752 = new ViewOnClickListenerC21752();
        viewOnClickListenerC21752.$viewClick = function0;
        viewOnClickListenerC21752.$qsTileClick = onClickListener;
        VarHandle.storeStoreFence();
        leftView2.setOnClickListener(viewOnClickListenerC21752);
        ViewGroup viewGroup = this.labelContainer;
        ViewOnLongClickListenerC21741 viewOnLongClickListenerC217412 = new ViewOnLongClickListenerC21741(1);
        viewOnLongClickListenerC217412.$qsTileLongClick = onLongClickListener;
        viewOnLongClickListenerC217412.this$0 = this;
        viewOnLongClickListenerC217412.$viewClick = function0;
        VarHandle.storeStoreFence();
        viewGroup.setOnLongClickListener(viewOnLongClickListenerC217412);
        ViewGroup viewGroup2 = this.labelContainer;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        anonymousClass4.$qsTileSecondaryClick = onClickListener2;
        anonymousClass4.$viewClick = function0;
        anonymousClass4.$qsTileClick = onClickListener;
        VarHandle.storeStoreFence();
        viewGroup2.setOnClickListener(anonymousClass4);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView, com.oplus.systemui.qs.base.springtransition.ITransitionDesc
    public List<Pair<Object, Class<?>>> collectProperties(String str, List<Pair<Object, Class<?>>> list) {
        if (Intrinsics.areEqual(str, "enter_exit_edit_mode_main_transition") && BaseQSResPool.globalThemeApplied()) {
            list.add(new Pair<>(getBgTransitionTarget(), AlphaTransitionProperty.class));
            QSIconView iconView = getIconView();
            OplusQSIconView oplusQSIconView = iconView instanceof OplusQSIconView ? (OplusQSIconView) iconView : null;
            if (oplusQSIconView != null) {
                list.add(new Pair<>(oplusQSIconView.getIconBgTransitionTarget(), AlphaTransitionProperty.class));
                list.add(new Pair<>(oplusQSIconView.getIconViewTransitionTarget(), ColorTransitionProperty.class));
            }
            list.add(new Pair<>(this.labelTitleTransitionTarget, ColorTransitionProperty.class));
            list.add(new Pair<>(this.labelDescTransitionTarget, ColorTransitionProperty.class));
        }
        return list;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSHighlightTileViewAnimatorController.Callback
    public void doAnimation(final QSTile.State state, final boolean z) {
        if (!isAttachedToWindow()) {
            refreshTextDesc(state, z);
        } else {
            this.animatorForLabel.startLabelAnim(this.labelTitle, this.labelDesc, this.labelDesc.getMeasuredHeight(), z, new AnimatorListenerAdapter() { // from class: com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileViewTwoXTwo.doAnimation.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    if (z) {
                        return;
                    }
                    OplusQSResizeableTileViewTwoXTwo oplusQSResizeableTileViewTwoXTwo = this;
                    QSTile.State state2 = state;
                    int i = OplusQSResizeableTileViewTwoXTwo.$r8$clinit;
                    oplusQSResizeableTileViewTwoXTwo.updateLabelDescText$1(state2);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    if (z) {
                        OplusQSResizeableTileViewTwoXTwo oplusQSResizeableTileViewTwoXTwo = this;
                        QSTile.State state2 = state;
                        int i = OplusQSResizeableTileViewTwoXTwo.$r8$clinit;
                        oplusQSResizeableTileViewTwoXTwo.updateLabelDescText$1(state2);
                    }
                }
            });
        }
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
        return this.labelContainer;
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
        String strM = FileProvider$$ExternalSyntheticOutline0.m("OplusQSResizeableTileViewTwoXTwo-", state != null ? state.spec : null);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(strM, LogUtil.SEPARATOR);
            sbM16m.append("handleCellLayoutConstraintChanged constraint = \n" + layoutConstraint);
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        FrameLayout leftView = getLeftView();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) leftView.getLayoutParams();
        marginLayoutParams.setMarginStart(MathKt.roundToInt(layoutConstraint.getInnerMarginRatio() * leftView.getResources().getDimensionPixelSize(R.dimen.std_2x2_icon_margin_start)));
        marginLayoutParams.topMargin = MathKt.roundToInt(layoutConstraint.getInnerMarginRatio() * leftView.getResources().getDimensionPixelSize(R.dimen.std_2x2_icon_margin_top));
        marginLayoutParams.width = MathKt.roundToInt(layoutConstraint.getInnerContentRatio() * leftView.getResources().getDimensionPixelSize(R.dimen.std_2x2_switch_icon_bg_size));
        marginLayoutParams.height = MathKt.roundToInt(layoutConstraint.getInnerContentRatio() * leftView.getResources().getDimensionPixelSize(R.dimen.std_2x2_switch_icon_bg_size));
        leftView.setLayoutParams(marginLayoutParams);
        ViewGroup viewGroup = this.labelContainer;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams();
        marginLayoutParams2.setMarginStart(MathKt.roundToInt(layoutConstraint.getInnerMarginRatio() * viewGroup.getResources().getDimensionPixelSize(R.dimen.std_2x2_text_margin_start)));
        marginLayoutParams2.bottomMargin = MathKt.roundToInt(layoutConstraint.getInnerMarginRatio() * viewGroup.getResources().getDimensionPixelSize(R.dimen.std_2x2_text_margin_bottom));
        viewGroup.setLayoutParams(marginLayoutParams2);
        ((OplusQSIconView) getIconView()).setIconScaleRatio(layoutConstraint.getInnerContentRatio());
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public final void handleEditModeChanged(boolean z) {
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public void handleLabelColorChanged(Pair<? extends ColorStateList, ? extends ColorStateList> pair) {
        TextSwitcherExtKt.setTextColor(this.labelTitle, pair.getFirst());
        TextSwitcherExtKt.setTextColor(this.labelDesc, pair.getSecond());
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public void handleTileStateChange(QSTile.State state) {
        if (!state.dualTarget && state.toggleable && state.state == 2 && !Intrinsics.areEqual(state.spec, "cell")) {
            state.labelDesc = ((LinearLayout) this).mContext.getString(R.string.oplus_qs_status_subtitle_open);
        }
        state.toggleable = state.toggleable || state.state == 2;
        boolean z = state.state == 2;
        QSTile.State state2 = ((OplusQSResizeableTileView) this).tileState;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("OplusQSResizeableTileViewTwoXTwo-", state2 != null ? state2.spec : null);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(strM, LogUtil.SEPARATOR);
            boolean z2 = this.isFirstInit;
            int i = state.state;
            QSTile.State tileState = getTileState();
            Integer numValueOf = tileState != null ? Integer.valueOf(tileState.state) : null;
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("playAnimation isOpen ", " isFirstInit: ", " state.state:", z, z2);
            sbM.append(i);
            sbM.append(" mState:");
            sbM.append(numValueOf);
            sbM16m.append(sbM.toString());
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        if (this.isFirstInit) {
            this.isFirstInit = false;
            if (z) {
                updateLabelDescText$1(state);
            } else {
                doAnimation(state, false);
            }
        } else {
            OplusQSHighlightTileViewAnimatorController.INSTANCE.playAnimation(state, getTileState(), this);
        }
        CharSequence charSequence = state.label;
        if (charSequence != null) {
            TextSwitcherExtKt.setContent(this.labelTitle, charSequence);
            this.labelTitle.setSelected(!TextUtils.isEmpty(state.label));
        }
        this.labelContainer.setContentDescription(state.toggleable ? state.dualLabelContentDescription : null);
        this.labelTitle.setEnabled(!state.disabledByPolicy);
        QsLabelView labelView = getLabelView();
        if (labelView != null) {
            OplusQSResizeableTileViewTwoXTwo$handleTileStateChange$1$1 oplusQSResizeableTileViewTwoXTwo$handleTileStateChange$1$1 = new OplusQSResizeableTileViewTwoXTwo$handleTileStateChange$1$1();
            oplusQSResizeableTileViewTwoXTwo$handleTileStateChange$1$1.$this_apply = labelView;
            oplusQSResizeableTileViewTwoXTwo$handleTileStateChange$1$1.$newState = state;
            oplusQSResizeableTileViewTwoXTwo$handleTileStateChange$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            labelView.post(oplusQSResizeableTileViewTwoXTwo$handleTileStateChange$1$1);
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public IOplusQSTileViewLabelColorManager initializeLabelColorManager() {
        return new OplusQSHighlightTileViewLabelColorManager();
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
        getLeftView().setOnLongClickListener(null);
        getLeftView().setOnClickListener(null);
        this.labelContainer.setOnLongClickListener(null);
        this.labelContainer.setOnClickListener(null);
        this.labelDesc.reset();
        this.labelTitle.reset();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public void refreshClickable(QSTile.State state) {
        boolean z = false;
        setClickable((state.state == 0 || this.isEditMode) ? false : true);
        if (state.handlesLongClick && !this.isEditMode) {
            z = true;
        }
        setLongClickable(z);
        getLeftView().setLongClickable(!this.isEditMode);
        getLeftView().setClickable(!this.isEditMode);
        this.labelContainer.setLongClickable(!this.isEditMode);
        this.labelContainer.setClickable(!this.isEditMode);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSHighlightTileViewAnimatorController.Callback
    public void refreshTextDesc(QSTile.State state, boolean z) {
        updateLabelDescText$1(state);
        TextSwitcher textSwitcher = this.labelDesc;
        if (!textSwitcher.isLaidOut() || textSwitcher.isLayoutRequested()) {
            OplusQSResizeableTileViewTwoXTwo$refreshTextDesc$$inlined$doOnLayout$1 oplusQSResizeableTileViewTwoXTwo$refreshTextDesc$$inlined$doOnLayout$1 = new OplusQSResizeableTileViewTwoXTwo$refreshTextDesc$$inlined$doOnLayout$1();
            oplusQSResizeableTileViewTwoXTwo$refreshTextDesc$$inlined$doOnLayout$1.this$0 = this;
            oplusQSResizeableTileViewTwoXTwo$refreshTextDesc$$inlined$doOnLayout$1.$isOpen$inlined = z;
            VarHandle.storeStoreFence();
            textSwitcher.addOnLayoutChangeListener(oplusQSResizeableTileViewTwoXTwo$refreshTextDesc$$inlined$doOnLayout$1);
            return;
        }
        float measuredHeight = this.labelDesc.getMeasuredHeight() / 2.0f;
        this.labelTitle.setTranslationY(z ? 0.0f : measuredHeight);
        TextSwitcher textSwitcher2 = this.labelDesc;
        if (z) {
            measuredHeight = 0.0f;
        }
        textSwitcher2.setTranslationY(measuredHeight);
        this.labelDesc.setAlpha(z ? 1.0f : 0.0f);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView, com.android.systemui.animation.LaunchableView
    public void setShouldBlockVisibilityChanges(boolean z) {
        if (z && this.launchableViewDelegate == null) {
            OplusQSResizeableTileViewTwoXTwo$$ExternalSyntheticLambda0 oplusQSResizeableTileViewTwoXTwo$$ExternalSyntheticLambda0 = new OplusQSResizeableTileViewTwoXTwo$$ExternalSyntheticLambda0();
            oplusQSResizeableTileViewTwoXTwo$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.launchableViewDelegate = new LaunchableViewDelegate(this, oplusQSResizeableTileViewTwoXTwo$$ExternalSyntheticLambda0);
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

    public final void updateLabelDescText$1(QSTile.State state) {
        if (state.state != 2) {
            this.labelDesc.setCurrentText("");
        } else {
            CharSequence charSequence = state.labelDesc;
            if (charSequence != null && charSequence.length() != 0 && !Intrinsics.areEqual(state.spec, "wifi") && !Intrinsics.areEqual(state.spec, "bt") && !Intrinsics.areEqual(state.spec, "hotspot")) {
                TextSwitcherExtKt.setContent(this.labelDesc, state.labelDesc.toString());
            }
        }
        OplusQSHighlightTileViewLabelTextHandler.INSTANCE.handleSpecialCases$vendor__oplus__packages__apps__systemui__oplus_separate_qs__android_common__OplusSystemUISeparateQSLib_domestic(getContext(), TextSwitcherExtKt.getCurrentText(this.labelDesc), state);
    }
}
