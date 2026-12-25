package com.oplus.systemui.qs.base.tile;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.OplusBaseConfigurationAddon;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextSwitcher;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.sqlite.SQLite__SQLiteKt$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.animation.LaunchableViewDelegate;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.IQSSpotLightConfig;
import com.android.systemui.plugins.qs.QSIconView;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.qs.QSTileView;
import com.oplus.systemui.qs.base.res.StdQSResPool;
import com.oplus.systemui.qs.base.res.drawable.TileDrawableWrapper;
import com.oplus.systemui.qs.base.res.model.InterestingViewFlag;
import com.oplus.systemui.qs.base.res.model.QSDrawableBuilder;
import com.oplus.systemui.qs.base.res.model.TileViewFlag;
import com.oplus.systemui.qs.base.res.util.QSConstant;
import com.oplus.systemui.qs.base.spotlight.SharedSpotLightEffect;
import com.oplus.systemui.qs.base.tile.PressFeedbackHelper;
import com.oplus.systemui.qs.base.util.OplusQSFontHelper;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.base.util.QsFastClickUtil;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.outline.CornerOutlineProvider;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OnePlusQsColorUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.common.view.TextSwitcherExtKt;
import com.oplusos.systemui.common.view.ViewExtKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusQSHighlightTileView extends QSTileView implements LaunchableView, IQSSpotLightConfig {
    private static final String BED_TIME = "custom(com.google.android.apps.wellbeing/.screen.ui.GrayscaleTileService)";
    private static final String BLUETOOTH = "bt";
    private static final String CAMERA_ACCESS = "cameratoggle";
    private static final String CELL = "cell";
    public static final Companion Companion = new Companion();
    private static final String DND = "dnd";
    private static final String HOTSPOT = "hotspot";
    private static final String MIC_ACCESS = "mictoggle";
    private static final String TAG = "OplusQSHighlightTileViewImpl";
    private static final String WIFI = "wifi";
    private LaunchableViewDelegate delegate;
    private final QSIconView iconView;
    private final InterestingViewFlag interestingViewFlag;
    private String mAccessibilityClass;
    private final View mBg;
    private final TileDrawableWrapper mBgDrawable;
    public int mBgHeight;
    public int mBgSize;
    public boolean mClicked;
    private ColorStateList mColorLabelActive;
    private ColorStateList mColorLabelInActive;
    private ColorStateList mColorLabelUnavailable;
    private ColorStateList mColorSecondLabelActive;
    private ImageView mExpandIndicator;
    public boolean mHasDetachedFromWindow;
    private final FrameLayout mIconFrame;
    public int mIconSize;
    private LinearLayout mIndicatorContainer;
    public boolean mIsCollapsedView;
    public boolean mIsDualTarget;
    private TextSwitcher mLabel;
    private ViewGroup mLabelContainer;
    private LinearLayout mLabelGroup;
    public int mLastFlipFont;
    private final int[] mLocInScreen;
    private ImageView mPadLock;
    public int mState;
    private QSTile.State mTempState;
    public int mTileIconState;
    public boolean mTileState;
    private final Handler mainHandler;
    private final PressFeedbackHelper.QsTilePressFeedback tilePressFeedback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class StateChangeRunnable implements Runnable {
        private final QSTile.State state;

        public StateChangeRunnable(QSTile.State state) {
            this.state = state;
        }

        public boolean equals(Object obj) {
            return obj instanceof StateChangeRunnable;
        }

        public final int hashCode() {
            return Reflection.getOrCreateKotlinClass(StateChangeRunnable.class).hashCode();
        }

        @Override // java.lang.Runnable
        public final void run() {
            OplusQSHighlightTileView oplusQSHighlightTileView = OplusQSHighlightTileView.this;
            QSTile.State state = this.state;
            QSTile.State stateCopy = oplusQSHighlightTileView.mTempState;
            if (stateCopy == null) {
                stateCopy = state.copy();
            }
            if (OplusQSHighlightTileView.this.mTempState == null) {
                OplusQSHighlightTileView.this.mTempState = stateCopy;
            } else {
                state.copyTo(stateCopy);
            }
            oplusQSHighlightTileView.handleStateChanged(stateCopy);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.base.tile.OplusQSHighlightTileView$init$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass3 implements View.OnClickListener {
        public /* synthetic */ Object $expandable;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object $tile;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View.OnClickListener onClickListener;
            switch (this.$r8$classId) {
                case 0:
                    ((QSTile) this.$tile).click((Expandable) this.$expandable);
                    break;
                default:
                    if (((OplusQSHighlightTileView) this.$tile).mIsDualTarget && (onClickListener = (View.OnClickListener) this.$expandable) != null) {
                        onClickListener.onClick(view);
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.base.tile.OplusQSHighlightTileView$init$4, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass4 implements View.OnClickListener {
        public /* synthetic */ Expandable $expandable;
        public /* synthetic */ View $secondaryClickHostView;
        public /* synthetic */ QSTile $tile;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (QsFastClickUtil.isFastClick(QsFastClickUtil.TYPE_QS_SHOW_DIALOG)) {
                return;
            }
            this.$tile.secondaryClick(this.$expandable);
            View view2 = this.$secondaryClickHostView;
            if (view2 != null) {
                ViewExtKt.setPerformClickedFlag(view2, true);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.base.tile.OplusQSHighlightTileView$init$5, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass5 implements View.OnLongClickListener {
        public /* synthetic */ Expandable $expandable;
        public /* synthetic */ QSTile $tile;

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            if (QsFastClickUtil.isFastClick(QsFastClickUtil.TYPE_QS_SHOW_DIALOG)) {
                return true;
            }
            this.$tile.longClick(this.$expandable);
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.base.tile.OplusQSHighlightTileView$onQsColorStateChanged$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ QSTile.State $state;
        public /* synthetic */ OplusQSHighlightTileView this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OplusQSHighlightTileView.access$handleQsColorStateChanged(this.this$0, this.$state);
        }
    }

    public static Unit $r8$lambda$S6o5XjawFiDTDRDJhAYE36Blkdw(OplusQSHighlightTileView oplusQSHighlightTileView, int i) {
        super.setVisibility(i);
        return Unit.INSTANCE;
    }

    public OplusQSHighlightTileView(Context context, QSIconView qSIconView, boolean z) throws Resources.NotFoundException {
        super(context);
        this.iconView = qSIconView;
        FrameLayout frameLayout = new FrameLayout(context);
        this.mIconFrame = frameLayout;
        this.mLocInScreen = new int[2];
        this.mTileIconState = 1;
        TileDrawableWrapper tileDrawableWrapper = new TileDrawableWrapper(null);
        this.mBgDrawable = tileDrawableWrapper;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.interestingViewFlag = new InterestingViewFlag();
        setId(LinearLayout.generateViewId());
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        setClickable(true);
        setOrientation(0);
        setGravity(8388611);
        this.mIsCollapsedView = z;
        frameLayout.setDuplicateParentStateEnabled(true);
        setBgSize();
        addView(frameLayout, new LinearLayout.LayoutParams(-1, this.mBgHeight));
        int tileSize = getTileSize();
        float f = tileSize != 0 ? (this.mBgSize * 1.0f) / tileSize : 1.0f;
        qSIconView.setScaleX(f);
        qSIconView.setScaleY(f);
        int i = this.mIconSize;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i, 8388627);
        layoutParams.setMarginStart(getIconMarginStart());
        frameLayout.addView(qSIconView, layoutParams);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        setPadding(0, 0, 0, 0);
        setClipChildren(false);
        setClipToPadding(false);
        setFocusable(true);
        ImageView imageView = new ImageView(getContext());
        imageView.setDuplicateParentStateEnabled(true);
        imageView.setId(R.id.qs_tile_bg);
        imageView.setBackground(tileDrawableWrapper);
        frameLayout.addView(imageView, 0, new FrameLayout.LayoutParams(-1, -1));
        this.mBg = imageView;
        initLabelColor();
        Configuration configuration = getResources().getConfiguration();
        if (configuration != null) {
            this.mLastFlipFont = OplusBaseConfigurationAddon.getFlipFont(configuration);
        }
        TextSwitcher textSwitcher = this.mLabel;
        if (textSwitcher != null) {
            TextSwitcherExtKt.setTextViewTypeface(textSwitcher, Typeface.DEFAULT);
        }
        Context context2 = getContext();
        ImageView imageView2 = new ImageView(context2);
        this.mPadLock = imageView2;
        imageView2.setVisibility(8);
        imageView2.setImageResource(R.drawable.ic_info);
        imageView2.setImageTintList(context2.getColorStateList(R.color.status_bar_qs_user_icon_default_gray));
        int dimensionPixelSize = context2.getResources().getDimensionPixelSize(R.dimen.qs_pad_lock_size);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
        layoutParams2.gravity = 8388661;
        int i2 = dimensionPixelSize / 2;
        layoutParams2.setMarginsRelative(0, i2, i2, 0);
        frameLayout.addView(imageView2, layoutParams2);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(getContext()).inflate(R.layout.oplus_highlight_qs_tile_label, (ViewGroup) this, false);
        this.mLabelContainer = viewGroup;
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        this.mLabel = (TextSwitcher) viewGroup.findViewById(R.id.tile_label);
        this.mPadLock = (ImageView) viewGroup.findViewById(R.id.restricted_padlock);
        this.mIndicatorContainer = (LinearLayout) viewGroup.findViewById(R.id.expand_indicator_container);
        ImageView imageView3 = (ImageView) viewGroup.findViewById(R.id.expand_indicator);
        this.mExpandIndicator = imageView3;
        if (imageView3 != null) {
            imageView3.setContentDescription(getContext().getString(android.R.string.global_action_lock));
        }
        this.mLabelGroup = (LinearLayout) viewGroup.findViewById(R.id.label_group);
        int titleMarginStart = getTitleMarginStart();
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams3.setMarginStart(titleMarginStart);
        frameLayout.addView(this.mLabelContainer, layoutParams3);
        updateResource$1();
        PressFeedbackHelper.QsTilePressFeedback qsTilePressFeedback = new PressFeedbackHelper.QsTilePressFeedback(this);
        this.tilePressFeedback = qsTilePressFeedback;
        PressFeedbackHelper.attachPressFeedback(this, qsTilePressFeedback);
    }

    public static final void access$handleQsColorStateChanged(OplusQSHighlightTileView oplusQSHighlightTileView, QSTile.State state) {
        if (state != null) {
            oplusQSHighlightTileView.iconView.updateIconColorImmediately();
            oplusQSHighlightTileView.updateLabelColor();
            oplusQSHighlightTileView.updateIndicatorColor();
        }
    }

    public static void setLabelContent(TextSwitcher textSwitcher, CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            return;
        }
        TextSwitcherExtKt.setContent(textSwitcher, charSequence);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        SharedSpotLightEffect.draw(this, canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        SharedSpotLightEffect.onTouchEvent(this, motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public final View getBackgroundView() {
        return this.mBg;
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public int getDetailY() {
        return (getHeight() / 2) + getTop();
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public QSIconView getIcon() {
        return this.iconView;
    }

    public int getIconMarginStart() {
        return 0;
    }

    public final InterestingViewFlag getInterestingViewFlag() {
        return this.interestingViewFlag;
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public View getLabel() {
        return this.mLabel;
    }

    public final int getMBgHeight() {
        return this.mBgHeight;
    }

    public final int getMBgSize() {
        return this.mBgSize;
    }

    public final int getMIconSize() {
        return this.mIconSize;
    }

    public final ImageView getMPadLock() {
        return this.mPadLock;
    }

    @Override // com.android.systemui.animation.LaunchableView
    public /* bridge */ /* synthetic */ Rect getPaddingForLaunchAnimation() {
        return super.getPaddingForLaunchAnimation();
    }

    public View getSecondaryClickHostView() {
        return this.mIndicatorContainer;
    }

    @Override // com.android.systemui.plugins.qs.IQSSpotLightConfig
    public int getSpotLightType() {
        return 2;
    }

    public int getTileSize() {
        return 0;
    }

    public int getTitleMarginStart() {
        return 0;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleStateChanged(com.android.systemui.plugins.qs.QSTile.State r10) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.base.tile.OplusQSHighlightTileView.handleStateChanged(com.android.systemui.plugins.qs.QSTile$State):void");
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public void init(QSTile qSTile) {
        Expandable expandableFromView = Expandable.Companion.fromView(this);
        View secondaryClickHostView = getSecondaryClickHostView();
        int i = 0;
        if (secondaryClickHostView != null) {
            OplusQSHighlightTileView$$ExternalSyntheticLambda0 oplusQSHighlightTileView$$ExternalSyntheticLambda0 = new OplusQSHighlightTileView$$ExternalSyntheticLambda0(0);
            oplusQSHighlightTileView$$ExternalSyntheticLambda0.f$0 = qSTile;
            oplusQSHighlightTileView$$ExternalSyntheticLambda0.f$1 = expandableFromView;
            VarHandle.storeStoreFence();
            OplusQSHighlightTileView$$ExternalSyntheticLambda0 oplusQSHighlightTileView$$ExternalSyntheticLambda02 = new OplusQSHighlightTileView$$ExternalSyntheticLambda0(1);
            oplusQSHighlightTileView$$ExternalSyntheticLambda02.f$0 = qSTile;
            oplusQSHighlightTileView$$ExternalSyntheticLambda02.f$1 = expandableFromView;
            VarHandle.storeStoreFence();
            ViewExtKt.preloadAndRelease(secondaryClickHostView, oplusQSHighlightTileView$$ExternalSyntheticLambda0, oplusQSHighlightTileView$$ExternalSyntheticLambda02);
        }
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(i);
        anonymousClass3.$tile = qSTile;
        anonymousClass3.$expandable = expandableFromView;
        VarHandle.storeStoreFence();
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.$tile = qSTile;
        anonymousClass4.$expandable = expandableFromView;
        anonymousClass4.$secondaryClickHostView = secondaryClickHostView;
        VarHandle.storeStoreFence();
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.$tile = qSTile;
        anonymousClass5.$expandable = expandableFromView;
        VarHandle.storeStoreFence();
        init(anonymousClass3, anonymousClass4, anonymousClass5);
        if (!qSTile.isTileReady() || qSTile.getState() == null) {
            return;
        }
        onStateChanged(qSTile.getState());
    }

    public final void initLabelColor() {
        this.mColorLabelUnavailable = getContext().getColorStateList(R.color.status_bar_qs_highlight_tile_label_color_unavailable);
        this.mColorLabelActive = (!OnePlusQsColorUtil.INSTANCE.getEnableTwoToneTheme() || ScrimUtil.isLowGaussianLevel(getContext(), false)) ? getContext().getColorStateList(R.color.status_bar_qs_highlight_tile_label_color_active) : getContext().getColorStateList(R.color.oneplus_qs_tile_icon_feature_color_active);
        this.mColorLabelInActive = getContext().getColorStateList(R.color.status_bar_qs_highlight_tile_label_color);
        this.mColorSecondLabelActive = getContext().getColorStateList(R.color.status_bar_qs_highlight_tile_label_second_color_active);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mHasDetachedFromWindow = false;
        List<SpanSize> list = QSConstant.highlightTileType;
        onOutlineUpdate(list);
        onDrawableUpdate(list, true);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        if (configuration != null) {
            super.onConfigurationChanged(configuration);
            int flipFont = OplusBaseConfigurationAddon.getFlipFont(configuration);
            if (flipFont != this.mLastFlipFont) {
                this.mLastFlipFont = flipFont;
                TextSwitcher textSwitcher = this.mLabel;
                if (textSwitcher != null) {
                    TextSwitcherExtKt.setTextViewTypeface(textSwitcher, Typeface.DEFAULT);
                }
            }
        }
        setBgSize();
        this.mIconFrame.getLayoutParams().height = this.mBgHeight;
        int tileSize = getTileSize();
        float f = tileSize != 0 ? (this.mBgSize * 1.0f) / tileSize : 1.0f;
        this.iconView.setScaleX(f);
        this.iconView.setScaleY(f);
        updateResource$1();
        FlavorTwoFeatureOption.INSTANCE.getClass();
        if (FlavorTwoFeatureOption.isFlavorTwoDeviceExp()) {
            updateLabelColor();
            updateIndicatorColor();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        InterestingViewFlag interestingViewFlag = getInterestingViewFlag();
        int[] drawableState = interestingViewFlag.getDrawableState();
        InterestingViewFlag interestingViewFlag2 = getInterestingViewFlag();
        QSTile.State state = this.mTempState;
        if (!interestingViewFlag2.setTileState(state != null ? state.state : 1) && drawableState != null) {
            return drawableState;
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "onCreateDrawableState: viewFlag=" + interestingViewFlag, null, 8);
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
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
        this.mHasDetachedFromWindow = true;
        this.mainHandler.removeCallbacksAndMessages(null);
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public void onDrawableUpdate(List<SpanSize> list, boolean z) {
        if (list.contains(SpanCache.TWO_X_ONE)) {
            this.mBgDrawable.setDrawable(QSDrawableBuilder.build$default((QSDrawableBuilder) StdQSResPool.highlightTileViewDrawable.getValue(), this.mBg, false, 6));
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (TextUtils.isEmpty(this.mAccessibilityClass)) {
            return;
        }
        accessibilityEvent.setClassName(this.mAccessibilityClass);
        if (Switch.class.getName().equals(this.mAccessibilityClass)) {
            boolean z = this.mClicked;
            boolean z2 = this.mTileState;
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
        if (TextUtils.isEmpty(this.mAccessibilityClass)) {
            return;
        }
        accessibilityNodeInfo.setClassName(this.mAccessibilityClass);
        if (Switch.class.getName().equals(this.mAccessibilityClass)) {
            boolean z2 = this.mClicked;
            boolean z3 = this.mTileState;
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

    @Override // com.android.systemui.plugins.qs.QSTileView
    public void onOutlineUpdate(List<SpanSize> list) {
        if (list.contains(SpanCache.TWO_X_ONE)) {
            this.mBgDrawable.setPathProvider((CornerOutlineProvider) StdQSResPool.highLightTileOutline.getValue());
        }
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public void onQsColorStateChanged(QSTile.State state) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$state = state;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(anonymousClass1);
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public void onStateChanged(QSTile.State state) {
        if (this.mHasDetachedFromWindow) {
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, "onStateChanged when has detached from window", null, 8);
            return;
        }
        QSTile.State stateCopy = state.copy();
        boolean z = this.mIsDualTarget;
        boolean z2 = stateCopy.dualTarget;
        if (z != z2) {
            this.mIsDualTarget = z2;
        }
        StateChangeRunnable stateChangeRunnable = new StateChangeRunnable(stateCopy);
        removeCallbacks(stateChangeRunnable);
        post(stateChangeRunnable);
    }

    @Override // android.view.View
    public final boolean performClick() {
        this.mClicked = true;
        return super.performClick();
    }

    public void setBgSize() {
    }

    public final void setCollapsedView(boolean z) {
        this.mIsCollapsedView = !z;
    }

    public final void setExpandFraction(float f) {
        TextSwitcher textSwitcher = this.mLabel;
        if (textSwitcher != null) {
            TextSwitcherExtKt.setTextViewSelected(textSwitcher, f == 1.0f);
        }
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public void setListening(boolean z) {
        this.tilePressFeedback.reset();
    }

    public final void setMBgHeight(int i) {
        this.mBgHeight = i;
    }

    public final void setMBgSize(int i) {
        this.mBgSize = i;
    }

    public final void setMIconSize(int i) {
        this.mIconSize = i;
    }

    public final void setMPadLock(ImageView imageView) {
        this.mPadLock = imageView;
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public void setPosition(int i) {
    }

    @Override // com.android.systemui.animation.LaunchableView
    public void setShouldBlockVisibilityChanges(boolean z) {
        if (z && this.delegate == null) {
            OplusQSHighlightTileView$$ExternalSyntheticLambda2 oplusQSHighlightTileView$$ExternalSyntheticLambda2 = new OplusQSHighlightTileView$$ExternalSyntheticLambda2();
            oplusQSHighlightTileView$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            this.delegate = new LaunchableViewDelegate(this, oplusQSHighlightTileView$$ExternalSyntheticLambda2);
        }
        LaunchableViewDelegate launchableViewDelegate = this.delegate;
        if (launchableViewDelegate != null) {
            launchableViewDelegate.setShouldBlockVisibilityChanges(z);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        LaunchableViewDelegate launchableViewDelegate = this.delegate;
        if (launchableViewDelegate != null) {
            launchableViewDelegate.setVisibility(i);
        } else {
            super.setVisibility(i);
        }
    }

    @Override // android.view.View
    public String toString() {
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append('[');
        int[] iArr = this.mLocInScreen;
        sb.append(MutableVectorKt$$ExternalSyntheticOutline0.m("locInScreen=(", iArr[0], iArr[1], ", ", ")"));
        sb.append(", iconView=" + this.iconView);
        sb.append(", tileState=" + this.mTileState);
        SQLite__SQLiteKt$$ExternalSyntheticOutline0.m(this.mTileIconState, ", mTileIconState=", sb);
        SQLite__SQLiteKt$$ExternalSyntheticOutline0.m(this.mBgSize, ", mBgSize=", sb);
        SQLite__SQLiteKt$$ExternalSyntheticOutline0.m(this.mBgHeight, ", mBgHeight=", sb);
        Drawable background = this.mIconFrame.getBackground();
        if (background instanceof GradientDrawable) {
            ColorStateList color = ((GradientDrawable) background).getColor();
            sb.append(", bgColor=" + (color != null ? Integer.toHexString(color.getDefaultColor()) : null));
        } else if (background instanceof ShapeDrawable) {
            Paint paint = ((ShapeDrawable) background).getPaint();
            sb.append(", bgColor=" + (paint != null ? Integer.toHexString(paint.getColor()) : null));
        }
        ColorStateList colorStateList = this.mColorLabelUnavailable;
        sb.append(", mColorLabelUnavailable=" + (colorStateList != null ? Integer.toHexString(colorStateList.getDefaultColor()) : null));
        ColorStateList colorStateList2 = this.mColorLabelActive;
        sb.append(", mColorLabelActive=" + (colorStateList2 != null ? Integer.toHexString(colorStateList2.getDefaultColor()) : null));
        ColorStateList colorStateList3 = this.mColorLabelInActive;
        sb.append(", mColorLabelInActive=" + (colorStateList3 != null ? Integer.toHexString(colorStateList3.getDefaultColor()) : null));
        ColorStateList colorStateList4 = this.mColorSecondLabelActive;
        sb.append(", mColorSecondLabelActive=" + (colorStateList4 != null ? Integer.toHexString(colorStateList4.getDefaultColor()) : null));
        sb.append("]");
        return sb.toString();
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public View updateAccessibilityOrder(View view) {
        setAccessibilityTraversalAfter(view != null ? view.getId() : 0);
        return this;
    }

    public final void updateIndicatorColor() {
        ImageView imageView = this.mExpandIndicator;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.qs_highlight_tile_expand_indicator);
        }
        ImageView imageView2 = this.mExpandIndicator;
        if (imageView2 == null || imageView2.getVisibility() != 0) {
            return;
        }
        int i = this.mTileIconState;
        int i2 = R.color.qs_sep_view_disable_color;
        if (i == 1) {
            boolean zIsNeedDarkThemeColor = QsColorUtil.isNeedDarkThemeColor(getContext(), false);
            ColorStateList colorStateList = getContext().getColorStateList(zIsNeedDarkThemeColor ? R.color.qs_sep_view_inactive_color : R.color.status_bar_qs_highlight_tile_label_color);
            Context context = getContext();
            if (!zIsNeedDarkThemeColor) {
                i2 = R.color.qs_hl_tile_indicator_inactive_bg_color;
            }
            ColorStateList colorStateList2 = context.getColorStateList(i2);
            ImageView imageView3 = this.mExpandIndicator;
            if (imageView3 != null) {
                QsColorUtil.compareAndUpdateImageTintList(imageView3, colorStateList);
            }
            ImageView imageView4 = this.mExpandIndicator;
            if (imageView4 != null) {
                QsColorUtil.compareAndUpdateBgTintList(imageView4, colorStateList2);
                return;
            }
            return;
        }
        if (i == 2) {
            ImageView imageView5 = this.mExpandIndicator;
            if (imageView5 != null) {
                QsColorUtil.compareAndUpdateImageTintList(imageView5, (!OnePlusQsColorUtil.INSTANCE.getEnableTwoToneTheme() || ScrimUtil.isLowGaussianLevel(getContext(), false)) ? getContext().getColorStateList(R.color.status_bar_qs_highlight_tile_label_color_active) : getContext().getColorStateList(R.color.oneplus_qs_tile_icon_feature_color_active));
            }
            ImageView imageView6 = this.mExpandIndicator;
            if (imageView6 != null) {
                QsColorUtil.compareAndUpdateBgTintList(imageView6, getContext().getColorStateList(R.color.qs_hl_tile_indicator_active_bg_color));
                return;
            }
            return;
        }
        boolean zIsNeedDarkThemeColor2 = QsColorUtil.isNeedDarkThemeColor(getContext(), false);
        ColorStateList colorStateList3 = getContext().getColorStateList(zIsNeedDarkThemeColor2 ? R.color.qs_sep_view_disable_color : R.color.status_bar_qs_highlight_tile_label_color_unavailable);
        Context context2 = getContext();
        if (!zIsNeedDarkThemeColor2) {
            i2 = R.color.qs_hl_tile_indicator_unavailable_bg_color;
        }
        ColorStateList colorStateList4 = context2.getColorStateList(i2);
        ImageView imageView7 = this.mExpandIndicator;
        if (imageView7 != null) {
            QsColorUtil.compareAndUpdateImageTintList(imageView7, colorStateList3);
        }
        ImageView imageView8 = this.mExpandIndicator;
        if (imageView8 != null) {
            QsColorUtil.compareAndUpdateBgTintList(imageView8, colorStateList4);
        }
    }

    public final void updateLabelColor() {
        initLabelColor();
        int i = this.mState;
        if (i != 0) {
            if (i == 1) {
                ColorStateList colorStateList = QsColorUtil.isNeedDarkThemeColor(getContext(), false) ? getContext().getColorStateList(R.color.qs_sep_view_inactive_color) : this.mColorLabelInActive;
                TextSwitcher textSwitcher = this.mLabel;
                if (textSwitcher != null) {
                    TextSwitcherExtKt.setTextColor(textSwitcher, colorStateList);
                    return;
                }
                return;
            }
            if (i == 2) {
                TextSwitcher textSwitcher2 = this.mLabel;
                if (textSwitcher2 != null) {
                    TextSwitcherExtKt.setTextColor(textSwitcher2, this.mColorLabelActive);
                    return;
                }
                return;
            }
            if (i != 101) {
                return;
            }
        }
        ColorStateList colorStateList2 = QsColorUtil.isNeedDarkThemeColor(getContext(), false) ? getContext().getColorStateList(R.color.qs_sep_view_disable_color) : this.mColorLabelUnavailable;
        TextSwitcher textSwitcher3 = this.mLabel;
        if (textSwitcher3 != null) {
            TextSwitcherExtKt.setTextColor(textSwitcher3, colorStateList2);
        }
    }

    public final void updateResource$1() throws Resources.NotFoundException {
        TextSwitcher textSwitcher = this.mLabel;
        if (textSwitcher != null) {
            OplusQSFontHelper oplusQSFontHelper = OplusQSFontHelper.getInstance(((LinearLayout) this).mContext);
            float f = 12.0f;
            if (oplusQSFontHelper.mContext != null) {
                float[] fArr = oplusQSFontHelper.mFontScaleSizes;
                float f2 = Resources.getSystem().getConfiguration().fontScale;
                int i = 0;
                float fAbs = Math.abs(fArr[0] - f2);
                for (int i2 = 1; i2 < fArr.length; i2++) {
                    float fAbs2 = Math.abs(fArr[i2] - f2);
                    if (fAbs2 <= fAbs) {
                        i = i2;
                        fAbs = fAbs2;
                    }
                }
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_QS, "OplusQSFontHelper", "fontScale: " + f2);
                }
                int[] intArray = oplusQSFontHelper.mContext.getResources().getIntArray(R.array.qs_hl_tile_text_size);
                if (intArray != null && intArray.length > i) {
                    f = intArray[i];
                    if (LogUtil.getNormalDebug()) {
                        ClipboardOverlayView$$ExternalSyntheticOutline0.m(intArray[i], LogUtil.TAG_QS, "OplusQSFontHelper", new StringBuilder("desiredFontSize: "));
                    }
                }
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_QS, "OplusQSFontHelper", "type: 6 fontSize: " + f);
                }
            }
            TextSwitcherExtKt.setTextSize(textSwitcher, f);
        }
    }

    @Override // com.android.systemui.plugins.qs.IQSSpotLightConfig
    public void updateSpotLightPath(Path path, Object obj) {
        ((CornerOutlineProvider) StdQSResPool.highLightTileOutline.getValue()).updatePath(this.mBgDrawable, path, null, obj);
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public FrameLayout getIconWithBackground() {
        return this.mIconFrame;
    }

    public final void init(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnLongClickListener onLongClickListener) {
        LinearLayout linearLayout = this.mIndicatorContainer;
        if (linearLayout != null) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(1);
            anonymousClass3.$tile = this;
            anonymousClass3.$expandable = onClickListener2;
            VarHandle.storeStoreFence();
            linearLayout.setOnClickListener(anonymousClass3);
        }
        setOnClickListener(onClickListener);
        setOnLongClickListener(onLongClickListener);
        ViewGroup viewGroup = this.mLabelContainer;
        if (viewGroup != null) {
            viewGroup.setClickable(false);
        }
        ViewGroup viewGroup2 = this.mLabelContainer;
        if (viewGroup2 != null) {
            viewGroup2.setLongClickable(false);
        }
    }

    public OplusQSHighlightTileView(Context context, QSIconView qSIconView) {
        this(context, qSIconView, false);
    }
}
