package com.oplus.systemui.plugins.qs.customize.view.tile;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.core.view.ViewGroupKt;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.animation.LaunchableViewDelegate;
import com.android.systemui.plugins.qs.IEditableView;
import com.android.systemui.plugins.qs.IQSSpotLightConfig;
import com.android.systemui.plugins.qs.QSIconView;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.qs.QSTileView;
import com.android.systemui.plugins.qs.TileTipsData;
import com.oplus.systemui.plugins.qs.CellCalculatorManager;
import com.oplus.systemui.plugins.qs.OplusSeparateClickTileManager;
import com.oplus.systemui.qs.base.res.BaseQSResPool;
import com.oplus.systemui.qs.base.res.drawable.TileDrawableWrapper;
import com.oplus.systemui.qs.base.res.drawable.TileTransitionDrawable;
import com.oplus.systemui.qs.base.res.model.InterestingViewFlag;
import com.oplus.systemui.qs.base.res.model.TileViewFlag;
import com.oplus.systemui.qs.base.spotlight.SharedSpotLightEffect;
import com.oplus.systemui.qs.base.springtransition.DrawableTransitionAlphaTarget;
import com.oplus.systemui.qs.base.springtransition.ITransitionDesc;
import com.oplus.systemui.qs.base.tile.OplusQsDeformRadiusParam;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.outline.CornerOutlineProvider;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.view.ViewExtKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class OplusQSResizeableTileView extends QSTileView implements IEditableView, ITransitionDesc, IQSSpotLightConfig, LaunchableView {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final Lazy accessibilityHelper$delegate;
    private final Lazy bg$delegate;
    private final TileDrawableWrapper bgDrawable;
    private final DrawableTransitionAlphaTarget bgTransitionTarget;
    public boolean clicked;
    private OplusQsDeformRadiusParam deformPathProvider;
    private final Lazy iconFrame$delegate;
    private final QSIconView iconView;
    private final InterestingViewFlag interestingViewFlag;
    public boolean isBeingDragged;
    public boolean isEditMode;
    private final Lazy labelResourceManager$delegate;
    private QsLabelView labelView;
    public int lastMeasureHeight;
    public int lastMeasureWidth;
    private LaunchableViewDelegate launchableViewDelegate;
    private final Lazy leftView$delegate;
    private final Lazy padLock$delegate;
    private DisposableHandle preloadDisposableHandle;
    private final TileDrawableWrapper themeDrawable;
    private TileClickListener tileClickListener;
    private QSTile.State tileState;
    private final TileTransitionDrawable transitionDrawable;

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
            OplusQSResizeableTileView.access$handleStateChanged(OplusQSResizeableTileView.this, this.newState);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface TileClickListener {
        void tileOnClick(String str, QSTile.State state);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView$init$3, reason: invalid class name */
    final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            OplusQSResizeableTileView.access$performViewClick((OplusQSResizeableTileView) this.receiver);
            return Unit.INSTANCE;
        }
    }

    public static Unit $r8$lambda$y8TnAO0XCp5cNBR9VYaRUmamd6E(OplusQSResizeableTileView oplusQSResizeableTileView, int i) {
        super.setVisibility(i);
        return Unit.INSTANCE;
    }

    public OplusQSResizeableTileView(Context context, QSIconView qSIconView, QsLabelView qsLabelView) {
        super(context);
        this.iconView = qSIconView;
        this.labelView = qsLabelView;
        OplusQSResizeableTileView$$ExternalSyntheticLambda2 oplusQSResizeableTileView$$ExternalSyntheticLambda2 = new OplusQSResizeableTileView$$ExternalSyntheticLambda2(0);
        oplusQSResizeableTileView$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.accessibilityHelper$delegate = LazyKt__LazyJVMKt.lazy(oplusQSResizeableTileView$$ExternalSyntheticLambda2);
        OplusQSResizeableTileView$$ExternalSyntheticLambda2 oplusQSResizeableTileView$$ExternalSyntheticLambda22 = new OplusQSResizeableTileView$$ExternalSyntheticLambda2(1);
        oplusQSResizeableTileView$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        this.labelResourceManager$delegate = LazyKt__LazyJVMKt.lazy(oplusQSResizeableTileView$$ExternalSyntheticLambda22);
        OplusQSResizeableTileView$$ExternalSyntheticLambda2 oplusQSResizeableTileView$$ExternalSyntheticLambda23 = new OplusQSResizeableTileView$$ExternalSyntheticLambda2(2);
        oplusQSResizeableTileView$$ExternalSyntheticLambda23.f$0 = this;
        VarHandle.storeStoreFence();
        this.iconFrame$delegate = LazyKt__LazyJVMKt.lazy(oplusQSResizeableTileView$$ExternalSyntheticLambda23);
        OplusQSResizeableTileView$$ExternalSyntheticLambda2 oplusQSResizeableTileView$$ExternalSyntheticLambda24 = new OplusQSResizeableTileView$$ExternalSyntheticLambda2(3);
        oplusQSResizeableTileView$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        this.bg$delegate = LazyKt__LazyJVMKt.lazy(oplusQSResizeableTileView$$ExternalSyntheticLambda24);
        OplusQSResizeableTileView$$ExternalSyntheticLambda2 oplusQSResizeableTileView$$ExternalSyntheticLambda25 = new OplusQSResizeableTileView$$ExternalSyntheticLambda2(4);
        oplusQSResizeableTileView$$ExternalSyntheticLambda25.f$0 = this;
        VarHandle.storeStoreFence();
        this.leftView$delegate = LazyKt__LazyJVMKt.lazy(oplusQSResizeableTileView$$ExternalSyntheticLambda25);
        OplusQSResizeableTileView$$ExternalSyntheticLambda2 oplusQSResizeableTileView$$ExternalSyntheticLambda26 = new OplusQSResizeableTileView$$ExternalSyntheticLambda2(5);
        oplusQSResizeableTileView$$ExternalSyntheticLambda26.f$0 = this;
        VarHandle.storeStoreFence();
        this.padLock$delegate = LazyKt__LazyJVMKt.lazy(oplusQSResizeableTileView$$ExternalSyntheticLambda26);
        TileDrawableWrapper tileDrawableWrapper = new TileDrawableWrapper(null);
        this.bgDrawable = tileDrawableWrapper;
        TileDrawableWrapper tileDrawableWrapper2 = new TileDrawableWrapper(null);
        this.themeDrawable = tileDrawableWrapper2;
        TileTransitionDrawable tileTransitionDrawable = new TileTransitionDrawable(tileDrawableWrapper, tileDrawableWrapper2);
        this.transitionDrawable = tileTransitionDrawable;
        this.bgTransitionTarget = new DrawableTransitionAlphaTarget(tileTransitionDrawable);
        this.interestingViewFlag = new InterestingViewFlag();
        qSIconView.setId(R.id.qs_tile_icon_view);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$handleStateChanged(com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView r8, com.android.systemui.plugins.qs.QSTile.State r9) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView.access$handleStateChanged(com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView, com.android.systemui.plugins.qs.QSTile$State):void");
    }

    public static final void access$performViewClick(OplusQSResizeableTileView oplusQSResizeableTileView) {
        TileTipsData tileTipsData;
        oplusQSResizeableTileView.getAccessibilityHelper().mClicked = true;
        oplusQSResizeableTileView.clicked = true;
        OplusSeparateClickTileManager companion = OplusSeparateClickTileManager.Companion.getInstance();
        QSTile.State state = oplusQSResizeableTileView.tileState;
        CharSequence mainText = (state == null || (tileTipsData = state.functionName) == null) ? null : tileTipsData.getMainText();
        QSTile.State state2 = oplusQSResizeableTileView.tileState;
        companion.onQStileClick(mainText, state2 != null ? state2.state : 0);
    }

    public abstract void bindClickListener(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnLongClickListener onLongClickListener, Function0 function0);

    public abstract /* synthetic */ List collectProperties(String str, List list);

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        SharedSpotLightEffect.draw(this, canvas);
    }

    public final OplusQSHighlightTileViewAccessibilityHelper getAccessibilityHelper() {
        return (OplusQSHighlightTileViewAccessibilityHelper) this.accessibilityHelper$delegate.getValue();
    }

    public final Drawable getBackgroundDrawable() {
        return this.bgDrawable;
    }

    public final View getBg() {
        return (View) this.bg$delegate.getValue();
    }

    public final TileDrawableWrapper getBgDrawable() {
        return this.bgDrawable;
    }

    public final DrawableTransitionAlphaTarget getBgTransitionTarget() {
        return this.bgTransitionTarget;
    }

    public abstract Expandable getClickExpandView();

    public final boolean getClicked() {
        return this.clicked;
    }

    public float getCornerRadius() {
        return getContext().getResources().getDimension(R.dimen.qs_tile_corner_radius_default) * CellCalculatorManager.getLayoutConstraint$default(CellCalculatorManager.Companion.getInstance(getContext()), getTileViewSize(), false, false, 14).getInnerMarginRatio();
    }

    public Float getCornerWeight() {
        return null;
    }

    public OplusQsDeformRadiusParam getDeformPathProvider() {
        return this.deformPathProvider;
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public final int getDetailY() {
        return (getHeight() / 2) + getTop();
    }

    @Override // com.android.systemui.plugins.qs.IEditableView
    public boolean getEnablePressFeedback() {
        return super.getEnablePressFeedback();
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public final QSIconView getIcon() {
        return this.iconView;
    }

    public final ViewGroup getIconFrame() {
        return (ViewGroup) this.iconFrame$delegate.getValue();
    }

    public final QSIconView getIconView() {
        return this.iconView;
    }

    public final InterestingViewFlag getInterestingViewFlag() {
        return this.interestingViewFlag;
    }

    public final IOplusQSTileViewLabelColorManager getLabelResourceManager() {
        return (IOplusQSTileViewLabelColorManager) this.labelResourceManager$delegate.getValue();
    }

    public final QsLabelView getLabelView() {
        return this.labelView;
    }

    public final FrameLayout getLeftView() {
        return (FrameLayout) this.leftView$delegate.getValue();
    }

    public final View getPadLock() {
        return (View) this.padLock$delegate.getValue();
    }

    @Override // com.android.systemui.animation.LaunchableView
    public Rect getPaddingForLaunchAnimation() {
        return super.getPaddingForLaunchAnimation();
    }

    public abstract View getSecondaryClickHostView();

    @Override // com.android.systemui.plugins.qs.IQSSpotLightConfig
    public int getSpotLightType() {
        return 2;
    }

    public final TileDrawableWrapper getThemeDrawable() {
        return this.themeDrawable;
    }

    public final TileClickListener getTileClickListener() {
        return this.tileClickListener;
    }

    public final QSTile.State getTileState() {
        return this.tileState;
    }

    public abstract SpanSize getTileViewSize();

    public final TileTransitionDrawable getTransitionDrawable() {
        return this.transitionDrawable;
    }

    public abstract void handleCellLayoutConstraintChanged(CellCalculatorManager.LayoutConstraint layoutConstraint);

    public abstract void handleEditModeChanged(boolean z);

    public abstract void handleLabelColorChanged(Pair<? extends ColorStateList, ? extends ColorStateList> pair);

    public abstract void handleTileStateChange(QSTile.State state);

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public void init(QSTile qSTile) {
        View view;
        String str = qSTile.getState().spec;
        QSTile.State state = this.tileState;
        DisposableHandle disposableHandlePreloadAndRelease = null;
        if (!Intrinsics.areEqual(str, state != null ? state.spec : null)) {
            this.tileState = null;
        }
        Expandable clickExpandView = getClickExpandView();
        if (clickExpandView != null && (view = clickExpandView.getView()) != null) {
            view.setTag(qSTile.getTileSpec());
        }
        View secondaryClickHostView = getSecondaryClickHostView();
        int i = 1;
        int i2 = 0;
        if (secondaryClickHostView != null) {
            OplusQSResizeableTileView$$ExternalSyntheticLambda0 oplusQSResizeableTileView$$ExternalSyntheticLambda0 = new OplusQSResizeableTileView$$ExternalSyntheticLambda0(i2);
            oplusQSResizeableTileView$$ExternalSyntheticLambda0.f$0 = secondaryClickHostView;
            oplusQSResizeableTileView$$ExternalSyntheticLambda0.f$1 = qSTile;
            oplusQSResizeableTileView$$ExternalSyntheticLambda0.f$2 = clickExpandView;
            VarHandle.storeStoreFence();
            OplusQSResizeableTileView$$ExternalSyntheticLambda0 oplusQSResizeableTileView$$ExternalSyntheticLambda02 = new OplusQSResizeableTileView$$ExternalSyntheticLambda0(i);
            oplusQSResizeableTileView$$ExternalSyntheticLambda02.f$0 = secondaryClickHostView;
            oplusQSResizeableTileView$$ExternalSyntheticLambda02.f$1 = qSTile;
            oplusQSResizeableTileView$$ExternalSyntheticLambda02.f$2 = clickExpandView;
            VarHandle.storeStoreFence();
            disposableHandlePreloadAndRelease = ViewExtKt.preloadAndRelease(secondaryClickHostView, oplusQSResizeableTileView$$ExternalSyntheticLambda0, oplusQSResizeableTileView$$ExternalSyntheticLambda02);
        }
        this.preloadDisposableHandle = disposableHandlePreloadAndRelease;
        OplusQSResizeableTileView$init$tileClick$1 oplusQSResizeableTileView$init$tileClick$1 = new OplusQSResizeableTileView$init$tileClick$1(i2);
        oplusQSResizeableTileView$init$tileClick$1.$expandable = clickExpandView;
        oplusQSResizeableTileView$init$tileClick$1.$tile = qSTile;
        oplusQSResizeableTileView$init$tileClick$1.this$0 = this;
        VarHandle.storeStoreFence();
        OplusQSResizeableTileView$init$tileClick$1 oplusQSResizeableTileView$init$tileClick$12 = new OplusQSResizeableTileView$init$tileClick$1(i);
        oplusQSResizeableTileView$init$tileClick$12.$tile = qSTile;
        oplusQSResizeableTileView$init$tileClick$12.$expandable = secondaryClickHostView;
        oplusQSResizeableTileView$init$tileClick$12.this$0 = this;
        VarHandle.storeStoreFence();
        OplusQSResizeableTileView$init$tileLongClick$1 oplusQSResizeableTileView$init$tileLongClick$1 = new OplusQSResizeableTileView$init$tileLongClick$1();
        oplusQSResizeableTileView$init$tileLongClick$1.$tile = qSTile;
        oplusQSResizeableTileView$init$tileLongClick$1.$expandable = clickExpandView;
        oplusQSResizeableTileView$init$tileLongClick$1.this$0 = this;
        VarHandle.storeStoreFence();
        bindClickListener(oplusQSResizeableTileView$init$tileClick$1, oplusQSResizeableTileView$init$tileClick$12, oplusQSResizeableTileView$init$tileLongClick$1, new AnonymousClass3(0, this, OplusQSResizeableTileView.class, "performViewClick", "performViewClick()V", 0));
        if (qSTile.isTileReady()) {
            setStateImmediately(qSTile.getState());
        }
    }

    public View initializeBgView() {
        return requireViewById(R.id.qs_tile_bg);
    }

    public ViewGroup initializeIconFrame() {
        return (ViewGroup) requireViewById(R.id.icon_frame);
    }

    public abstract IOplusQSTileViewLabelColorManager initializeLabelColorManager();

    public FrameLayout initializeLeftView() {
        return (FrameLayout) requireViewById(R.id.left_view);
    }

    public View initializePadLockView() {
        return findViewById(R.id.restricted_padlock);
    }

    @Override // com.android.systemui.plugins.qs.IEditableView
    public final boolean isEditMode() {
        return this.isEditMode;
    }

    public boolean isNeedLayer(View view) {
        return view.getId() != R.id.qs_tile_bg;
    }

    public final void logD(Function0 function0) {
        String simpleName = getClass().getSimpleName();
        QSTile.State state = this.tileState;
        String strM = CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(simpleName, "-", state != null ? state.spec : null);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(strM, LogUtil.SEPARATOR);
            String str = (String) function0.invoke();
            if (str == null) {
                str = "";
            }
            ExifInterface$$ExternalSyntheticOutline1.m(sbM16m, str, "SystemUi--QuickSettings");
        }
    }

    @Override // com.android.systemui.animation.LaunchableView
    public final void onActivityLaunchAnimationEnd() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getBg().setBackground(this.transitionDrawable);
        List<SpanSize> listListOf = CollectionsKt__CollectionsJVMKt.listOf(getTileViewSize());
        onOutlineUpdate(listListOf);
        onDrawableUpdate(listListOf, false);
        onDrawableUpdate(listListOf, true);
        onThemeApplied(BaseQSResPool.globalThemeApplied());
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        String simpleName = getClass().getSimpleName();
        QSTile.State state = this.tileState;
        String strM = CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(simpleName, "-", state != null ? state.spec : null);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", strM.concat("-->onConfigurationChanged"));
        }
        this.iconView.updateIconColorImmediately();
        refreshTileOuterLabelColor(this.tileState);
        refreshTileInnerLabelColor(this.tileState);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        InterestingViewFlag interestingViewFlag = getInterestingViewFlag();
        int[] drawableState = interestingViewFlag.getDrawableState();
        InterestingViewFlag interestingViewFlag2 = getInterestingViewFlag();
        QSTile.State state = this.tileState;
        boolean z = interestingViewFlag2.setDragged(this.isBeingDragged) || interestingViewFlag2.setTileState(state != null ? state.state : 1);
        QSTile.State state2 = this.tileState;
        if (!interestingViewFlag2.setToggleable(state2 != null && state2.toggleable) && !z && drawableState != null) {
            return drawableState;
        }
        String simpleName = getClass().getSimpleName();
        QSTile.State state3 = this.tileState;
        String strM = CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(simpleName, "-", state3 != null ? state3.spec : null);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(strM, LogUtil.SEPARATOR);
            sbM16m.append("onCreateDrawableState: viewFlag=" + interestingViewFlag);
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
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
        if (interestingViewFlag.isDragged()) {
            LinearLayout.mergeDrawableStates(iArrOnCreateDrawableState, TileViewFlag.Dragged.getFlag());
        }
        if (interestingViewFlag.isToggleable()) {
            LinearLayout.mergeDrawableStates(iArrOnCreateDrawableState, TileViewFlag.Toggleable.getFlag());
        }
        interestingViewFlag.setDrawableState(iArrOnCreateDrawableState);
        iArrOnCreateDrawableState.getClass();
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        getAccessibilityHelper().onInitializeAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        getAccessibilityHelper().onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size != this.lastMeasureWidth || size2 != this.lastMeasureHeight) {
            this.lastMeasureWidth = size;
            this.lastMeasureHeight = size2;
            handleCellLayoutConstraintChanged(CellCalculatorManager.getLayoutConstraint$default(CellCalculatorManager.Companion.getInstance(getContext()), getTileViewSize(), false, false, 14));
        }
        super.onMeasure(i, i2);
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public void onQsColorStateChanged(QSTile.State state) {
        String simpleName = getClass().getSimpleName();
        QSTile.State state2 = this.tileState;
        String strM = CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(simpleName, "-", state2 != null ? state2.spec : null);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(strM, LogUtil.SEPARATOR);
            sbM16m.append("onQsColorStateChanged state: " + state);
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        if (state != null) {
            refreshTileInnerLabelColor(this.tileState);
            refreshTileOuterLabelColor(this.tileState);
        }
    }

    public void onRecycle() {
        DisposableHandle disposableHandle = this.preloadDisposableHandle;
        if (disposableHandle != null) {
            disposableHandle.dispose();
        }
        this.preloadDisposableHandle = null;
        setBeingDragged(false);
        this.iconView.onRecycle();
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public final void onStateChanged(QSTile.State state) {
        String simpleName = getClass().getSimpleName();
        QSTile.State state2 = this.tileState;
        String strM = CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(simpleName, "-", state2 != null ? state2.spec : null);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(strM, LogUtil.SEPARATOR);
            sbM16m.append("onStateChanged state: " + state + ", isAttachedToWindow : " + isAttachedToWindow());
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        StateChangeRunnable stateChangeRunnable = new StateChangeRunnable(state.copy());
        removeCallbacks(stateChangeRunnable);
        post(stateChangeRunnable);
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public final void onThemeApplied(boolean z) {
        this.iconView.onThemeApplied(z);
        if (!BaseQSResPool.globalThemeApplied() || this.isEditMode) {
            this.transitionDrawable.setTransitionAlpha(255);
        } else {
            this.transitionDrawable.setTransitionAlpha(0);
        }
    }

    public abstract void refreshClickable(QSTile.State state);

    public final void refreshTileInnerLabelColor(QSTile.State state) {
        IOplusQSTileViewLabelColorManager labelResourceManager = getLabelResourceManager();
        labelResourceManager.initLabelColor(getContext());
        Pair<ColorStateList, ColorStateList> colorByTileState = labelResourceManager.getColorByTileState(getContext(), state);
        if (colorByTileState != null) {
            handleLabelColorChanged(colorByTileState);
        }
    }

    public final void refreshTileOuterLabelColor(QSTile.State state) {
        QsLabelView qsLabelView;
        if (!isAttachedToWindow() || (qsLabelView = this.labelView) == null) {
            return;
        }
        qsLabelView.updateColor(QsColorUtil.getQsColorState(), (state != null && state.state == 0) || (state != null && state.state == 101), this.isEditMode);
    }

    public final void setBeingDragged(boolean z) {
        if (this.isBeingDragged != z) {
            this.isBeingDragged = z;
            refreshDrawableState();
        }
    }

    public final void setClicked(boolean z) {
        this.clicked = z;
    }

    public void setDeformPathProvider(OplusQsDeformRadiusParam oplusQsDeformRadiusParam) {
        this.deformPathProvider = oplusQsDeformRadiusParam;
    }

    @Override // com.android.systemui.plugins.qs.IEditableView
    public void setEditMode(boolean z) {
        if (this.isEditMode != z) {
            this.isEditMode = z;
            if (z) {
                getIcon().disableAnimation();
            } else {
                getIcon().enableAnimation();
            }
            if (!BaseQSResPool.globalThemeApplied() || this.isEditMode) {
                this.transitionDrawable.setTransitionAlpha(255);
            } else {
                this.transitionDrawable.setTransitionAlpha(0);
            }
            this.iconView.disableTheme(z);
            if (BaseQSResPool.globalThemeApplied()) {
                getLabelResourceManager().disableTheme(this.isEditMode);
                refreshTileInnerLabelColor(this.tileState);
            }
            handleEditModeChanged(z);
            QSTile.State state = this.tileState;
            if (state != null) {
                refreshClickable(state);
            }
        }
    }

    public final void setLabelView(QsLabelView qsLabelView) {
        this.labelView = qsLabelView;
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public final void setPosition(int i) {
    }

    public void setShouldBlockVisibilityChanges(boolean z) {
        if (z && this.launchableViewDelegate == null) {
            OplusQSResizeableTileView$$ExternalSyntheticLambda8 oplusQSResizeableTileView$$ExternalSyntheticLambda8 = new OplusQSResizeableTileView$$ExternalSyntheticLambda8();
            oplusQSResizeableTileView$$ExternalSyntheticLambda8.f$0 = this;
            VarHandle.storeStoreFence();
            this.launchableViewDelegate = new LaunchableViewDelegate(this, oplusQSResizeableTileView$$ExternalSyntheticLambda8);
        }
        LaunchableViewDelegate launchableViewDelegate = this.launchableViewDelegate;
        if (launchableViewDelegate != null) {
            launchableViewDelegate.setShouldBlockVisibilityChanges(z);
        }
    }

    public final void setStateImmediately(QSTile.State state) {
        this.iconView.updateIconColorImmediately();
        new StateChangeRunnable(state.copy()).run();
    }

    public final void setTileClickListener(TileClickListener tileClickListener) {
        this.tileClickListener = tileClickListener;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        LaunchableViewDelegate launchableViewDelegate = this.launchableViewDelegate;
        if (launchableViewDelegate != null) {
            launchableViewDelegate.setVisibility(i);
        } else {
            super.setVisibility(i);
        }
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public final void spiltActionForLayerOrNot() {
        android.util.Pair<List<View>, List<View>> pair = this.mSplitViews;
        List list = (List) pair.first;
        List list2 = (List) pair.second;
        list.clear();
        list2.clear();
        if (BaseQSResPool.supportMixColor()) {
            for (View view : ViewGroupKt.getChildren(this)) {
                if (getIconFrame() != view) {
                    list.add(view);
                    list2.add(view);
                } else {
                    for (View view2 : ViewGroupKt.getChildren(getIconFrame())) {
                        list.add(view2);
                        if (isNeedLayer(view2)) {
                            list2.add(view2);
                        }
                    }
                }
            }
        }
        if (list2.isEmpty()) {
            list.clear();
        }
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public final View updateAccessibilityOrder(View view) {
        setAccessibilityTraversalAfter(view != null ? view.getId() : 0);
        return this;
    }

    @Override // com.android.systemui.plugins.qs.IQSSpotLightConfig
    public void updateSpotLightPath(Path path, Object obj) {
        CornerOutlineProvider pathProvider = this.transitionDrawable.getPathProvider();
        TileTransitionDrawable tileTransitionDrawable = this.transitionDrawable;
        CornerOutlineProvider.Companion companion = CornerOutlineProvider.Companion;
        pathProvider.updatePath(tileTransitionDrawable, path, null, obj);
    }

    @Override // com.android.systemui.plugins.qs.QSTileView
    public final FrameLayout getIconWithBackground() {
        return getLeftView();
    }
}
