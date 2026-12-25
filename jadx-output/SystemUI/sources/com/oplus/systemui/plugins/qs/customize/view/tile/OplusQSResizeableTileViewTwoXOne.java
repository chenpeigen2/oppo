package com.oplus.systemui.plugins.qs.customize.view.tile;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextSwitcher;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.core.view.OneShotPreDrawListener;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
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
import com.oplusos.systemui.common.view.ViewExtKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQSResizeableTileViewTwoXOne extends OplusQSResizeableTileView implements OplusQSHighlightTileViewAnimatorController.Callback {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final OplusQSHighlightTileViewAnimatorLabel animatorForLabel;
    public boolean isAnimating;
    private final ViewGroup labelContainer;
    private final TextSwitcher labelDesc;
    private final IIntTarget labelDescTransitionTarget;
    public final int labelPadding;
    private final TextSwitcher labelTitle;
    private final IIntTarget labelTitleTransitionTarget;
    public int lastMeasureHeight;
    public int lastMeasureWidth;
    private final SpanSize tileViewSize;
    public final float viewRadius;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileViewTwoXOne$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements IIntTarget {
        public /* synthetic */ OplusQSResizeableTileViewTwoXOne this$0;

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
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileViewTwoXOne$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements IIntTarget {
        public /* synthetic */ OplusQSResizeableTileViewTwoXOne this$0;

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
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileViewTwoXOne$bindClickListener$1, reason: invalid class name and case insensitive filesystem */
    public final class ViewOnLongClickListenerC21721 implements View.OnLongClickListener {
        public /* synthetic */ View.OnLongClickListener $qsTileLongClick;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Function0 $viewClick;
        public /* synthetic */ OplusQSResizeableTileViewTwoXOne this$0;

        public /* synthetic */ ViewOnLongClickListenerC21721(int i) {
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
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileViewTwoXOne$bindClickListener$2, reason: invalid class name and case insensitive filesystem */
    public final class ViewOnClickListenerC21732 implements View.OnClickListener {
        public /* synthetic */ View.OnClickListener $qsTileClick;
        public /* synthetic */ Function0 $viewClick;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.$viewClick.invoke();
            this.$qsTileClick.onClick(view);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileViewTwoXOne$bindClickListener$5, reason: invalid class name */
    public final class AnonymousClass5 implements View.OnClickListener {
        public /* synthetic */ View.OnClickListener $qsTileClick;
        public /* synthetic */ View.OnClickListener $qsTileSecondaryClick;
        public /* synthetic */ Function0 $viewClick;
        public /* synthetic */ OplusQSResizeableTileViewTwoXOne this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.$viewClick.invoke();
            QSTile.State tileState = this.this$0.getTileState();
            if (tileState == null || !tileState.dualTarget) {
                this.$qsTileClick.onClick(view);
            } else {
                this.$qsTileSecondaryClick.onClick(view);
            }
        }
    }

    public OplusQSResizeableTileViewTwoXOne(Context context, QSIconView qSIconView, QsLabelView qsLabelView) {
        super(context, qSIconView, qsLabelView);
        this.animatorForLabel = new OplusQSHighlightTileViewAnimatorLabel(context);
        this.tileViewSize = SpanCache.INSTANCE.spanSize(2, 1);
        LinearLayout.inflate(context, R.layout.oplus_qs_tile_2x1, this);
        setTag(R.id.oplus_separate_highlight_expandable_view, Boolean.TRUE);
        setId(R.id.oplus_separate_qs_resizeable_tile_container);
        setClipChildren(false);
        setClipToPadding(false);
        setFocusable(true);
        ViewGroup viewGroup = (ViewGroup) requireViewById(R.id.label_container);
        this.labelContainer = viewGroup;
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
        getLeftView().addView(qSIconView);
        this.labelPadding = CellCalculatorManager.Companion.lockDpi(context, R.dimen.qs_text_margin_min);
        updateTextStyleInfo();
        this.viewRadius = getCornerRadius();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public void bindClickListener(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnLongClickListener onLongClickListener, Function0 function0) {
        FrameLayout leftView = getLeftView();
        ViewOnLongClickListenerC21721 viewOnLongClickListenerC21721 = new ViewOnLongClickListenerC21721(0);
        viewOnLongClickListenerC21721.$qsTileLongClick = onLongClickListener;
        viewOnLongClickListenerC21721.this$0 = this;
        viewOnLongClickListenerC21721.$viewClick = function0;
        VarHandle.storeStoreFence();
        leftView.setOnLongClickListener(viewOnLongClickListenerC21721);
        FrameLayout leftView2 = getLeftView();
        ViewOnClickListenerC21732 viewOnClickListenerC21732 = new ViewOnClickListenerC21732();
        viewOnClickListenerC21732.$viewClick = function0;
        viewOnClickListenerC21732.$qsTileClick = onClickListener;
        VarHandle.storeStoreFence();
        leftView2.setOnClickListener(viewOnClickListenerC21732);
        getLeftView().setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileViewTwoXOne.bindClickListener.3
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                OplusQSResizeableTileViewTwoXOne.this.getAccessibilityHelper().onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            }
        });
        ViewGroup viewGroup = this.labelContainer;
        ViewOnLongClickListenerC21721 viewOnLongClickListenerC217212 = new ViewOnLongClickListenerC21721(1);
        viewOnLongClickListenerC217212.$qsTileLongClick = onLongClickListener;
        viewOnLongClickListenerC217212.this$0 = this;
        viewOnLongClickListenerC217212.$viewClick = function0;
        VarHandle.storeStoreFence();
        viewGroup.setOnLongClickListener(viewOnLongClickListenerC217212);
        ViewGroup viewGroup2 = this.labelContainer;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.$viewClick = function0;
        anonymousClass5.this$0 = this;
        anonymousClass5.$qsTileSecondaryClick = onClickListener2;
        anonymousClass5.$qsTileClick = onClickListener;
        VarHandle.storeStoreFence();
        viewGroup2.setOnClickListener(anonymousClass5);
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
    public void doAnimation(QSTile.State state, boolean z) {
        if (isAttachedToWindow()) {
            String string = TextSwitcherExtKt.getCurrentText(this.labelDesc).toString();
            CharSequence labelDescText = getLabelDescText(state);
            if (string.length() != 0 || labelDescText.length() != 0) {
                this.isAnimating = true;
                TextSwitcher textSwitcher = this.labelDesc;
                OplusQSResizeableTileViewTwoXOne$doAnimation$$inlined$doOnPreDraw$1 oplusQSResizeableTileViewTwoXOne$doAnimation$$inlined$doOnPreDraw$1 = new OplusQSResizeableTileViewTwoXOne$doAnimation$$inlined$doOnPreDraw$1(0);
                oplusQSResizeableTileViewTwoXOne$doAnimation$$inlined$doOnPreDraw$1.this$0 = this;
                oplusQSResizeableTileViewTwoXOne$doAnimation$$inlined$doOnPreDraw$1.$isOpen$inlined = z;
                VarHandle.storeStoreFence();
                OneShotPreDrawListener.add(textSwitcher, oplusQSResizeableTileViewTwoXOne$doAnimation$$inlined$doOnPreDraw$1);
                return;
            }
        }
        refreshTextDesc(state, z);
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

    public final CharSequence getLabelDescText(QSTile.State state) {
        CharSequence charSequence;
        CharSequence charSequence2 = (state.state != 2 || (charSequence = state.labelDesc) == null || charSequence.length() == 0 || Intrinsics.areEqual(state.spec, "wifi") || Intrinsics.areEqual(state.spec, "bt") || Intrinsics.areEqual(state.spec, "hotspot")) ? "" : state.labelDesc;
        CharSequence charSequenceHandleSpecialCases$vendor__oplus__packages__apps__systemui__oplus_separate_qs__android_common__OplusSystemUISeparateQSLib_domestic = OplusQSHighlightTileViewLabelTextHandler.INSTANCE.handleSpecialCases$vendor__oplus__packages__apps__systemui__oplus_separate_qs__android_common__OplusSystemUISeparateQSLib_domestic(getContext(), TextSwitcherExtKt.getCurrentText(this.labelDesc), state);
        return charSequenceHandleSpecialCases$vendor__oplus__packages__apps__systemui__oplus_separate_qs__android_common__OplusSystemUISeparateQSLib_domestic == null ? charSequence2 : charSequenceHandleSpecialCases$vendor__oplus__packages__apps__systemui__oplus_separate_qs__android_common__OplusSystemUISeparateQSLib_domestic;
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
        String strM = FileProvider$$ExternalSyntheticOutline0.m("OplusQSResizeableTileViewTwoXOne-", state != null ? state.spec : null);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(strM, LogUtil.SEPARATOR);
            sbM16m.append("handleCellLayoutConstraintChanged constraint = \n" + layoutConstraint);
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        QSIconView iconView = getIconView();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) iconView.getLayoutParams();
        layoutParams.width = MathKt.roundToInt(layoutConstraint.getInnerContentRatio() * iconView.getResources().getDimensionPixelSize(R.dimen.std_2x1_switch_icon_bg_size));
        layoutParams.height = MathKt.roundToInt(layoutConstraint.getInnerContentRatio() * iconView.getResources().getDimensionPixelSize(R.dimen.std_2x1_switch_icon_bg_size));
        layoutParams.gravity = 17;
        iconView.setLayoutParams(layoutParams);
        getLeftView().setPaddingRelative(MathKt.roundToInt(layoutConstraint.getInnerMarginRatio() * r0.getResources().getDimensionPixelSize(R.dimen.std_2x1_icon_padding_start)), 0, 0, 0);
        ViewGroup viewGroup = this.labelContainer;
        CellCalculatorManager.Companion companion = CellCalculatorManager.Companion;
        int iRoundToInt = MathKt.roundToInt(layoutConstraint.getInnerMarginRatio() * companion.lockDpi(viewGroup.getContext(), R.dimen.std_2x1_text_padding_start));
        int iRoundToInt2 = MathKt.roundToInt(layoutConstraint.getInnerMarginRatio() * companion.lockDpi(viewGroup.getContext(), R.dimen.std_2x1_text_padding_end));
        int i = this.labelPadding;
        viewGroup.setPaddingRelative(iRoundToInt, i, iRoundToInt2, i);
        ((OplusQSIconView) getIconView()).setIconScaleRatio(layoutConstraint.getInnerContentRatio());
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public final void handleEditModeChanged(boolean z) {
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public void handleLabelColorChanged(Pair<? extends ColorStateList, ? extends ColorStateList> pair) {
        QSTile.State state = ((OplusQSResizeableTileView) this).tileState;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("OplusQSResizeableTileViewTwoXOne-", state != null ? state.spec : null);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(strM, LogUtil.SEPARATOR);
            ColorStateList first = pair.getFirst();
            sbM16m.append("handleLabelColorChanged first - " + Integer.toHexString(first != null ? first.getDefaultColor() : 0));
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        QSTile.State state2 = ((OplusQSResizeableTileView) this).tileState;
        String strM2 = FileProvider$$ExternalSyntheticOutline0.m("OplusQSResizeableTileViewTwoXOne-", state2 != null ? state2.spec : null);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m2 = Bundler$$ExternalSyntheticOutline0.m16m(strM2, LogUtil.SEPARATOR);
            ColorStateList second = pair.getSecond();
            sbM16m2.append("handleLabelColorChanged second - " + Integer.toHexString(second != null ? second.getDefaultColor() : 0));
            Log.d("SystemUi--QuickSettings", sbM16m2.toString());
        }
        TextSwitcherExtKt.setTextColor(this.labelTitle, pair.getFirst());
        TextSwitcherExtKt.setTextColor(this.labelDesc, pair.getSecond());
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public void handleTileStateChange(QSTile.State state) {
        if (!state.dualTarget && state.toggleable && state.state == 2 && !Intrinsics.areEqual(state.spec, "cell")) {
            state.labelDesc = ((LinearLayout) this).mContext.getString(R.string.oplus_qs_status_subtitle_open);
        }
        boolean z = state.state == 2;
        QSTile.State state2 = ((OplusQSResizeableTileView) this).tileState;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("OplusQSResizeableTileViewTwoXOne-", state2 != null ? state2.spec : null);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(strM, LogUtil.SEPARATOR);
            int i = state.state;
            QSTile.State tileState = getTileState();
            Integer numValueOf = tileState != null ? Integer.valueOf(tileState.state) : null;
            StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("playAnimation isOpen ", i, " state.state:", " mState:", z);
            sbM.append(numValueOf);
            sbM16m.append(sbM.toString());
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        if (getTileState() == null) {
            doAnimation(state, z);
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
            OplusQSResizeableTileViewTwoXOne$handleTileStateChange$1$1 oplusQSResizeableTileViewTwoXOne$handleTileStateChange$1$1 = new OplusQSResizeableTileViewTwoXOne$handleTileStateChange$1$1();
            oplusQSResizeableTileViewTwoXOne$handleTileStateChange$1$1.$this_apply = labelView;
            oplusQSResizeableTileViewTwoXOne$handleTileStateChange$1$1.$newState = state;
            oplusQSResizeableTileViewTwoXOne$handleTileStateChange$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            labelView.post(oplusQSResizeableTileViewTwoXOne$handleTileStateChange$1$1);
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public IOplusQSTileViewLabelColorManager initializeLabelColorManager() {
        return new OplusQSHighlightTileViewLabelColorManager();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView
    public boolean isNeedLayer(View view) {
        return super.isNeedLayer(view) && view.getId() != R.id.left_view;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        updateTextStyleInfo();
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

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView, android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size != this.lastMeasureWidth || size2 != this.lastMeasureHeight) {
            this.lastMeasureWidth = size;
            this.lastMeasureHeight = size2;
            updateTextStyleInfo();
        }
        super.onMeasure(i, i2);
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
        getLeftView().setAccessibilityDelegate(null);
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
        updateLabelDescText(state);
        if (this.isAnimating) {
            return;
        }
        TextSwitcher textSwitcher = this.labelDesc;
        OplusQSResizeableTileViewTwoXOne$doAnimation$$inlined$doOnPreDraw$1 oplusQSResizeableTileViewTwoXOne$doAnimation$$inlined$doOnPreDraw$1 = new OplusQSResizeableTileViewTwoXOne$doAnimation$$inlined$doOnPreDraw$1(1);
        oplusQSResizeableTileViewTwoXOne$doAnimation$$inlined$doOnPreDraw$1.$isOpen$inlined = z;
        oplusQSResizeableTileViewTwoXOne$doAnimation$$inlined$doOnPreDraw$1.this$0 = this;
        VarHandle.storeStoreFence();
        OneShotPreDrawListener.add(textSwitcher, oplusQSResizeableTileViewTwoXOne$doAnimation$$inlined$doOnPreDraw$1);
    }

    public final void updateLabelDescText(QSTile.State state) {
        TextSwitcherExtKt.setContent(this.labelDesc, getLabelDescText(state));
    }

    public final void updateTextStyleInfo() {
        CellCalculatorManager.TwoXOneTextStyleInfo twoXOneTextStyleInfo = CellCalculatorManager.getLayoutConstraint$default(CellCalculatorManager.Companion.getInstance(getContext()), SpanCache.TWO_X_ONE, false, false, 14).getTwoXOneTextStyleInfo();
        QSTile.State state = ((OplusQSResizeableTileView) this).tileState;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("OplusQSResizeableTileViewTwoXOne-", state != null ? state.spec : null);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(strM, LogUtil.SEPARATOR);
            sbM16m.append("updateTextStyleInfo twoXOneTextStyleInfo = \n" + twoXOneTextStyleInfo);
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        TextSwitcher textSwitcher = this.labelTitle;
        TextSwitcherExtKt.setLineHeight(textSwitcher, twoXOneTextStyleInfo.getTwoXOneLabelLineHeight());
        TextSwitcherExtKt.setLineSpacing(textSwitcher);
        TextSwitcherExtKt.setTextSizePx(textSwitcher, twoXOneTextStyleInfo.getTwoXOneLabelTextSize());
        int twoXOneLabelDescLineHeight = twoXOneTextStyleInfo.getTwoXOneLabelDescLineHeight();
        TextSwitcher textSwitcher2 = this.labelDesc;
        TextSwitcherExtKt.setLineHeight(textSwitcher2, twoXOneLabelDescLineHeight);
        TextSwitcherExtKt.setTextSizePx(textSwitcher2, twoXOneTextStyleInfo.getTwoXOneLabelDescTextSize());
        OplusQSResizeableTileViewTwoXOne$$ExternalSyntheticLambda0 oplusQSResizeableTileViewTwoXOne$$ExternalSyntheticLambda0 = new OplusQSResizeableTileViewTwoXOne$$ExternalSyntheticLambda0();
        oplusQSResizeableTileViewTwoXOne$$ExternalSyntheticLambda0.f$0 = twoXOneLabelDescLineHeight;
        VarHandle.storeStoreFence();
        ViewExtKt.updateLayoutParamsOptimized(textSwitcher2, oplusQSResizeableTileViewTwoXOne$$ExternalSyntheticLambda0);
    }
}
