package com.oplus.systemui.qs.slider.detail.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.ColorUtils;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.qs.base.res.drawable.TileDrawableWrapper;
import com.oplus.systemui.qs.base.res.model.InterestingViewFlag;
import com.oplus.systemui.qs.base.res.model.TileViewFlag;
import com.oplus.systemui.qs.base.res.widget.QSIconViewProxy;
import com.oplus.systemui.qs.base.tile.PressFeedbackHelper;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.slider.OplusQsDetailTilesContainerController$setTileClickListener$1;
import com.oplus.systemui.qs.slider.detail.tile.QsDetailTile;
import com.oplus.systemui.qs.slider.detail.util.DetailTileTextSizeConfig;
import com.oplus.systemui.qs.slider.detail.widget.QsDetailTileView;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class QsDetailTileBaseView extends LinearLayout implements QsDetailTileView {
    public static final Companion Companion = new Companion();
    private static final String TAG = "QsDetailTileBaseView";
    private String accessibilityClass;
    private final TileDrawableWrapper bgDrawable;
    private QsDetailTileView.OnClickTileListener clickTileListener;
    public boolean clicked;
    private ConstraintLayout flContainer;
    private FrameLayout flIconHost;
    private QSIconViewProxy iconViewProxy;
    private final InterestingViewFlag interestingViewFlag;
    private ImageView ivBg;
    private final PressFeedbackHelper.QsTilePressFeedback pressFeedback;
    private QSTile.State state;
    public int tileIconState;
    public boolean tileState;
    private TextView tvLabel;
    private TextView tvSecondLabel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StateChangeRunnable implements Runnable {
        private final QSTile.State newState;

        public StateChangeRunnable(QSTile.State state) {
            this.newState = state;
        }

        public boolean equals(Object obj) {
            return obj instanceof StateChangeRunnable;
        }

        public final int hashCode() {
            return Reflection.getOrCreateKotlinClass(StateChangeRunnable.class).hashCode();
        }

        @Override // java.lang.Runnable
        public final void run() {
            QsDetailTileBaseView.access$handleStateChanged(QsDetailTileBaseView.this, this.newState);
        }
    }

    public QsDetailTileBaseView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        this.interestingViewFlag = new InterestingViewFlag();
        TileDrawableWrapper tileDrawableWrapper = new TileDrawableWrapper(null);
        this.bgDrawable = tileDrawableWrapper;
        this.tileIconState = 1;
        LinearLayout.inflate(context, i, this);
        setGravity(1);
        setOrientation(1);
        this.flContainer = (ConstraintLayout) findViewById(R.id.fl_container);
        this.ivBg = (ImageView) findViewById(R.id.iv_tile_bg);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.fl_icon_host);
        frameLayout.setDuplicateParentStateEnabled(true);
        this.flIconHost = frameLayout;
        this.tvLabel = provideLabelTextView();
        this.tvSecondLabel = provideSecondLabelTextView();
        QSIconViewProxy qSIconViewProxy = new QSIconViewProxy(this.flIconHost);
        qSIconViewProxy.setDetailTile(true);
        this.iconViewProxy = qSIconViewProxy;
        setLayoutParams(new ViewGroup.LayoutParams(context.getResources().getDimensionPixelOffset(R.dimen.qs_detail_tile_view_width), -2));
        this.flIconHost.addView(this.iconViewProxy.getIconView(), new ViewGroup.LayoutParams(-1, -1));
        this.ivBg.setBackground(tileDrawableWrapper);
        updateSize();
        onDrawableUpdate();
        onOutlineUpdate();
        PressFeedbackHelper.QsTilePressFeedback qsTilePressFeedback = new PressFeedbackHelper.QsTilePressFeedback(this.flContainer);
        this.pressFeedback = qsTilePressFeedback;
        PressFeedbackHelper.attachPressFeedback(this.flContainer, qsTilePressFeedback);
        PressFeedbackHelper.attachPressFeedback(getLabelHostView(), qsTilePressFeedback);
        PressFeedbackHelper.attachPressFeedback(getSecondLabelHostView(), qsTilePressFeedback);
    }

    public static final void access$handleStateChanged(QsDetailTileBaseView qsDetailTileBaseView, QSTile.State state) {
        QSTile.State state2 = qsDetailTileBaseView.state;
        if ((state2 == null || state.state != state2.state || state.threeStageMode != state2.threeStageMode) && qsDetailTileBaseView.clicked) {
            QsDetailTileView.OnClickTileListener onClickTileListener = qsDetailTileBaseView.clickTileListener;
            if (onClickTileListener != null) {
                ((OplusQsDetailTilesContainerController$setTileClickListener$1) onClickTileListener).onClickTileStateChanged(state);
            }
            qsDetailTileBaseView.clicked = false;
        }
        qsDetailTileBaseView.refreshLabelColor(state);
        qsDetailTileBaseView.refreshLabel(state);
        qsDetailTileBaseView.refreshAccessibility(state);
        qsDetailTileBaseView.state = state;
        qsDetailTileBaseView.refreshDrawableState();
        qsDetailTileBaseView.updateIconTint();
        qsDetailTileBaseView.iconViewProxy.setIcon(state, true);
    }

    public void applyLabelColor(ColorStateList colorStateList) {
        this.tvLabel.setTextColor(colorStateList);
    }

    public void applySecondLabelColor(ColorStateList colorStateList) {
        this.tvSecondLabel.setTextColor(colorStateList);
    }

    @Override // com.oplus.systemui.qs.slider.detail.widget.QsDetailTileView
    public View getBgContainer() {
        return this.flContainer;
    }

    public final TileDrawableWrapper getBgDrawable() {
        return this.bgDrawable;
    }

    public final QsDetailTileView.OnClickTileListener getClickTileListener() {
        return this.clickTileListener;
    }

    public final QSIconViewProxy getIconViewProxy() {
        return this.iconViewProxy;
    }

    public final InterestingViewFlag getInterestingViewFlag() {
        return this.interestingViewFlag;
    }

    public final ImageView getIvBg() {
        return this.ivBg;
    }

    public View getLabelHostView() {
        return this.tvLabel;
    }

    public final PressFeedbackHelper.QsTilePressFeedback getPressFeedback() {
        return this.pressFeedback;
    }

    public View getSecondLabelHostView() {
        return this.tvSecondLabel;
    }

    public final QSTile.State getState() {
        return this.state;
    }

    public final TextView getTvSecondLabel() {
        return this.tvSecondLabel;
    }

    public void init(QsDetailTile qsDetailTile) {
        Expandable expandableFromView = Expandable.Companion.fromView(this.flContainer);
        QsDetailTileBaseView$init$clickListener$1 qsDetailTileBaseView$init$clickListener$1 = new QsDetailTileBaseView$init$clickListener$1();
        qsDetailTileBaseView$init$clickListener$1.this$0 = this;
        qsDetailTileBaseView$init$clickListener$1.$tile = qsDetailTile;
        qsDetailTileBaseView$init$clickListener$1.$expandable = expandableFromView;
        VarHandle.storeStoreFence();
        this.flContainer.setOnClickListener(qsDetailTileBaseView$init$clickListener$1);
        getLabelHostView().setOnClickListener(qsDetailTileBaseView$init$clickListener$1);
        getSecondLabelHostView().setOnClickListener(qsDetailTileBaseView$init$clickListener$1);
        QsDetailTileBaseView$init$onLongClickListener$1 qsDetailTileBaseView$init$onLongClickListener$1 = new QsDetailTileBaseView$init$onLongClickListener$1();
        qsDetailTileBaseView$init$onLongClickListener$1.$tile = qsDetailTile;
        qsDetailTileBaseView$init$onLongClickListener$1.$expandable = expandableFromView;
        VarHandle.storeStoreFence();
        this.flContainer.setOnLongClickListener(qsDetailTileBaseView$init$onLongClickListener$1);
        getLabelHostView().setOnLongClickListener(qsDetailTileBaseView$init$onLongClickListener$1);
        getSecondLabelHostView().setOnLongClickListener(qsDetailTileBaseView$init$onLongClickListener$1);
        qsDetailTile.addCallback(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        InterestingViewFlag interestingViewFlag = this.interestingViewFlag;
        int[] drawableState = interestingViewFlag.getDrawableState();
        InterestingViewFlag interestingViewFlag2 = this.interestingViewFlag;
        QSTile.State state = this.state;
        if (!interestingViewFlag2.setTileState(state != null ? state.state : 1) && drawableState != null) {
            return drawableState;
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "onCreateDrawableState: viewFlag = " + interestingViewFlag, null, 8);
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 3);
        int tileState = interestingViewFlag.getTileState();
        if (tileState == 0) {
            LinearLayout.mergeDrawableStates(iArrOnCreateDrawableState, TileViewFlag.Unavailable.getFlag());
        } else if (tileState == 2) {
            LinearLayout.mergeDrawableStates(iArrOnCreateDrawableState, TileViewFlag.Active.getFlag());
        } else if (tileState != 101) {
            LinearLayout.mergeDrawableStates(iArrOnCreateDrawableState, TileViewFlag.Inactive.getFlag());
        } else {
            LinearLayout.mergeDrawableStates(iArrOnCreateDrawableState, TileViewFlag.Inoperable.getFlag());
        }
        interestingViewFlag.setDrawableState(iArrOnCreateDrawableState);
        iArrOnCreateDrawableState.getClass();
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.pressFeedback.reset();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (TextUtils.isEmpty(this.accessibilityClass)) {
            return;
        }
        accessibilityEvent.setClassName(this.accessibilityClass);
        if (Switch.class.getName().equals(this.accessibilityClass)) {
            boolean z = this.clicked;
            boolean z2 = this.tileState;
            if (z) {
                z2 = !z2;
            }
            accessibilityEvent.setContentDescription(getResources().getString(z2 ? R.string.switch_bar_on : R.string.switch_bar_off));
            accessibilityEvent.setChecked(z2);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        boolean z = false;
        accessibilityNodeInfo.setSelected(false);
        if (TextUtils.isEmpty(this.accessibilityClass)) {
            return;
        }
        accessibilityNodeInfo.setClassName(this.accessibilityClass);
        if (Switch.class.getName().equals(this.accessibilityClass)) {
            boolean z2 = this.clicked;
            boolean z3 = this.tileState;
            if (!z2) {
                z = z3;
            } else if (!z3) {
                z = true;
            }
            accessibilityNodeInfo.setText(getResources().getString(z ? R.string.switch_bar_on : R.string.switch_bar_off));
            accessibilityNodeInfo.setChecked(z);
            accessibilityNodeInfo.setCheckable(true);
            if (isLongClickable()) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_LONG_CLICK.getId(), getResources().getString(R.string.accessibility_long_click_tile)));
            }
        }
    }

    @Override // com.android.systemui.plugins.qs.QSTile.Callback
    public void onStateChanged(QSTile.State state) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "onStateChanged: state = " + state, null, 8);
        StateChangeRunnable stateChangeRunnable = new StateChangeRunnable(state.copy());
        getContext().getMainThreadHandler().removeCallbacks(stateChangeRunnable);
        getContext().getMainThreadHandler().post(stateChangeRunnable);
    }

    public TextView provideLabelTextView() {
        return (TextView) findViewById(R.id.tv_tile_label);
    }

    public TextView provideSecondLabelTextView() {
        return (TextView) findViewById(R.id.tv_tile_second_label);
    }

    public void refreshAccessibility(QSTile.State state) {
        boolean z;
        int i = state.state;
        this.accessibilityClass = i == 0 ? null : state.expandedAccessibilityClassName;
        if (i != this.tileIconState && this.clicked) {
            this.clicked = false;
        }
        if ((state instanceof QSTile.BooleanState) && this.tileState != (z = ((QSTile.BooleanState) state).value)) {
            this.clicked = false;
            this.tileState = z;
        }
        this.tileIconState = i;
        this.ivBg.setContentDescription(state.label);
        getLabelHostView().setContentDescription(state.label);
        getSecondLabelHostView().setContentDescription(state.secondaryLabel);
        setContentDescription(state.contentDescription);
    }

    public void refreshLabel(QSTile.State state) {
        if (!Intrinsics.areEqual(state.label, this.tvLabel.getText())) {
            this.tvLabel.setText(state.label);
        }
        if (Intrinsics.areEqual(state.secondaryLabel, this.tvSecondLabel.getText())) {
            return;
        }
        this.tvSecondLabel.setText(state.secondaryLabel);
    }

    public void refreshLabelColor(QSTile.State state) {
        ColorStateList colorStateListValueOf;
        int qsColorState = QsColorUtil.getQsColorState();
        boolean z = state.state == 0;
        ColorStateList colorStateListValueOf2 = QsColorUtil.isTextNeedUseLightColorWhenLight(getContext(), qsColorState) ? z ? ColorStateList.valueOf(QsColorUtil.QS_TILE_LABEL_UNAVAILABLE_COLOR) : getContext().getColorStateList(android.R.color.white) : z ? QsColorUtil.isNeedUseDarkThemeColor(getContext(), false) ? getContext().getColorStateList(R.color.qs_sep_view_disable_color) : getContext().getColorStateList(R.color.status_bar_qs_tile_label_color_unavailable) : QsColorUtil.isNeedUseDarkThemeColor(getContext(), false) ? getContext().getColorStateList(R.color.qs_sep_view_active_color_default) : getContext().getColorStateList(R.color.status_bar_qs_tile_label_color);
        colorStateListValueOf2.getClass();
        if (z) {
            colorStateListValueOf = colorStateListValueOf2;
        } else {
            colorStateListValueOf = ColorStateList.valueOf(ColorUtils.setAlphaComponent(colorStateListValueOf2.getDefaultColor(), 138));
            colorStateListValueOf.getClass();
        }
        applyLabelColor(colorStateListValueOf2);
        applySecondLabelColor(colorStateListValueOf);
    }

    public final void setClickTileListener(QsDetailTileView.OnClickTileListener onClickTileListener) {
        this.clickTileListener = onClickTileListener;
    }

    public final void setIconViewProxy(QSIconViewProxy qSIconViewProxy) {
        this.iconViewProxy = qSIconViewProxy;
    }

    public final void setIvBg(ImageView imageView) {
        this.ivBg = imageView;
    }

    public final void setSecondLabelVisibility(int i) {
        getSecondLabelHostView().setVisibility(i);
    }

    public final void setState(QSTile.State state) {
        this.state = state;
    }

    public final void setTvSecondLabel(TextView textView) {
        this.tvSecondLabel = textView;
    }

    public void updateSize() {
        DetailTileTextSizeConfig detailTileTextSizeConfig = DetailTileTextSizeConfig.INSTANCE;
        detailTileTextSizeConfig.updateScale(getContext());
        this.tvLabel.setLineHeight(detailTileTextSizeConfig.getLineHeight());
        this.tvLabel.setTextSize(0, detailTileTextSizeConfig.getTextSize());
        this.tvSecondLabel.setTextSize(0, detailTileTextSizeConfig.getTextSize());
    }

    public QsDetailTileBaseView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    public /* synthetic */ QsDetailTileBaseView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, R.layout.layout_qs_detail_tile);
    }

    public QsDetailTileBaseView(Context context) {
        this(context, null, 6, 0);
    }
}
