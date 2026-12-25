package com.oplus.systemui.statusbar.notification.customcard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.FloatProperty;
import android.util.Log;
import android.util.MathUtils;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.core.view.ViewGroupKt;
import com.android.app.animation.Interpolators;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.animation.LaunchableViewDelegate;
import com.android.systemui.plugins.custom.CustomRowEntry;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.notification.LaunchAnimationParameters;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.animation.RowAppearAnimationEx;
import com.android.systemui.statusbar.notification.helper.NotificationApplyDelayHelper;
import com.android.systemui.statusbar.notification.row.ExpandableOutlineView;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt;
import com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx;
import com.android.systemui.statusbar.notification.row.OplusExpandableViewEx;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper;
import com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx;
import com.android.systemui.statusbar.notification.stack.SwipeableView;
import com.android.systemui.util.DumpUtilsKt;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.google.android.material.animation.ArgbEvaluatorCompat;
import com.oplus.posteffect.drawable.MetaBallBlurDrawable;
import com.oplus.systemui.blur.GaussBlurUtils;
import com.oplus.systemui.notification.base.radius.SmoothRoundExKt;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplus.systemui.notification.lockscreen.effect.OplusPhysicsPropertyAnimatorExtKt;
import com.oplus.systemui.notification.lockscreen.seedling.ImmersiveViewEntry;
import com.oplus.systemui.notification.lockscreen.seedling.LockScreenSeedingInteractor;
import com.oplus.systemui.notification.lockscreen.seedling.SeedlingImmersiveViewState;
import com.oplus.systemui.notification.material.NotificationSpotLightDelegate;
import com.oplus.systemui.notification.material.NotificationSpotLightParamsKind;
import com.oplus.systemui.notification.row.NotificationBackgroundCustomRowHandler;
import com.oplus.systemui.notification.row.NotificationMenuRowExtImpl;
import com.oplus.systemui.notification.row.NotificationMenuRowProviderKt;
import com.oplus.systemui.notification.row.customrow.guidetips.OplusCustomRowGuideTipsController;
import com.oplus.systemui.notification.row.overlay.NotificationOverlayBackgroundView;
import com.oplus.systemui.qs.base.res.BaseQSResPool;
import com.oplus.systemui.statusbar.notification.animation.RowAppearAnimationExImpl;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;
import com.oplus.systemui.statusbar.notification.helper.NotificationApplyDelayHelperImpl;
import com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableOutlineViewExImpl;
import com.oplus.systemui.util.NotificationUtil;
import com.oplus.wrapper.os.Trace;
import com.oplusos.systemui.common.BaseViewBinder;
import com.oplusos.systemui.common.blurability.BlurMixConfig;
import com.oplusos.systemui.common.blurability.MixColorWithShader;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusCustomRow extends ExpandableOutlineView implements SwipeableView, LaunchableView {
    private static final String TAG = "OplusCustomRow";
    private static final String TAG_CARD_VIEW_LAYOUT_ANIMATOR_SUPPORTED = "cardViewLayoutAnimatorSupport";
    public boolean _isExpandAnimationRunning;
    public float appearAnimationFraction;
    private ValueAnimator appearAnimator;
    public boolean canViewBeDismissed;
    private NotificationBackgroundCustomRowHandler.ContentBgColor contentColors;
    public float currentTranslationY;
    public final OplusCustomRowControllerManager customManager;
    public float defaultCornerRadius;
    private final LaunchableViewDelegate delegate;
    private CustomRowEntry entry;
    private NotificationBackgroundCustomRowHandler.ContentBgColor gradientColors;
    private final Lazy guideTipsController$delegate;
    private final Drawable immersiveCustomDrawable;
    public final int immersiveEndBottomLayerColor;
    public final int immersiveEndBottomLayerSpecialColor;
    public final int immersiveEndTopLayerColor;
    public final int immersiveEndTopLayerSpecialColor;
    private ImmersiveViewEntry immersiveViewEntry;
    public boolean initTranslationY;
    public boolean isLaunchAnimationRunning;
    public boolean isShowDeleteMenu;
    public boolean isShowSettingMenu;
    private String mAppName;
    private NotificationBackgroundView mBackgroundNormal;
    private LayoutListener mLayoutListener;
    private final NotificationMenuRowPlugin mMenuRow;
    public int mNormalColor;
    private NotificationOverlayBackgroundView mOverlayBackgroundView;
    private SpringAnimation mSpringTranslateAnim;
    private Animator mTranslateAnim;
    private final List<View> mTranslateableViews;
    private final Handler mainHandler;
    private OplusCustomMenuRow menuRow;
    private final Lazy notificationApplyDelayHelper$delegate;
    public int notificationLaunchHeight;
    public int orientation;
    private final Lazy rowAppearAnimationEx$delegate;
    public boolean skipNotificationSpotLightForCapture;
    private final Path tmpCustomViewPath;
    private FloatProperty<View> translationContent;
    public final ViewBlurManager viewBlurManager;
    public static final Companion Companion = new Companion();
    private static final SourceType BASE_VALUE = SourceType.Companion.from("BaseValue");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        public final boolean isOplusMediaCustomRow(String str) {
            return Intrinsics.areEqual(str, OplusCustomRowControllerManager.MEDIA_CONTROLLER_SERVICE_ID) || Intrinsics.areEqual(str, OplusCustomRowControllerManager.MEDIA_CONTROLLER_SERVICE_ID_NEW);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface LayoutListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OplusCustomRowViewState extends ExpandableViewState {
        @Override // com.android.systemui.statusbar.notification.stack.ExpandableViewState, com.android.systemui.statusbar.notification.stack.ViewState
        public void animateTo(View view, AnimationProperties animationProperties) {
            if (view instanceof OplusCustomRow) {
                OplusCustomRow oplusCustomRow = (OplusCustomRow) view;
                if (oplusCustomRow._isExpandAnimationRunning) {
                    return;
                }
                ImmersiveViewEntry immersiveViewEntry = oplusCustomRow.getImmersiveViewEntry();
                if (immersiveViewEntry != null) {
                    SeedlingImmersiveViewState viewState = immersiveViewEntry.getViewState();
                    SeedlingImmersiveViewState.Companion companion = SeedlingImmersiveViewState.Companion;
                    viewState.animateTo(immersiveViewEntry, animationProperties, null, null);
                }
                super.animateTo(view, animationProperties);
            }
        }

        @Override // com.android.systemui.statusbar.notification.stack.ExpandableViewState, com.android.systemui.statusbar.notification.stack.ViewState
        public void applyToView(View view) {
            if (view instanceof OplusCustomRow) {
                OplusCustomRow oplusCustomRow = (OplusCustomRow) view;
                if (oplusCustomRow._isExpandAnimationRunning) {
                    return;
                }
                ImmersiveViewEntry immersiveViewEntry = oplusCustomRow.getImmersiveViewEntry();
                if (immersiveViewEntry != null) {
                    immersiveViewEntry.getViewState().applyTo(immersiveViewEntry);
                }
                super.applyToView(view);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow$dispatchDraw$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements NotificationSpotLightDelegate.NotificationSpotLightClipPathProvider {
        public /* synthetic */ OplusCustomRow this$0;

        @Override // com.oplus.systemui.notification.material.NotificationSpotLightDelegate.NotificationSpotLightClipPathProvider
        public final NotificationSpotLightDelegate.ClipSpec getClipSpec() {
            OplusCustomRow oplusCustomRow = this.this$0;
            OplusExpandableOutlineViewEx oplusExpandableOutlineViewEx = oplusCustomRow.mOutlineViewEx;
            OplusExpandableOutlineViewExImpl oplusExpandableOutlineViewExImpl = oplusExpandableOutlineViewEx instanceof OplusExpandableOutlineViewExImpl ? (OplusExpandableOutlineViewExImpl) oplusExpandableOutlineViewEx : null;
            if (oplusExpandableOutlineViewExImpl != null) {
                return oplusExpandableOutlineViewExImpl.getSpotLightClipSpec(oplusCustomRow);
            }
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow$startScaleAlphaAppearAnimation$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    public final class ChoreographerFrameCallbackC22571 implements Choreographer.FrameCallback {
        public /* synthetic */ ValueAnimator $cachedAnimator;
        public /* synthetic */ OplusCustomRow this$0;

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            ValueAnimator valueAnimator = this.this$0.appearAnimator;
            ValueAnimator valueAnimator2 = this.$cachedAnimator;
            if (valueAnimator == valueAnimator2) {
                valueAnimator2.start();
            }
        }
    }

    public static Unit $r8$lambda$NmJYklb0fncjT_z8F30BiKXzm44(OplusCustomRow oplusCustomRow, int i) {
        super.setVisibility(i);
        return Unit.INSTANCE;
    }

    public OplusCustomRow(Context context, AttributeSet attributeSet) {
        OplusCustomMenuRow oplusCustomMenuRow;
        super(context, attributeSet);
        this.appearAnimationFraction = -1.0f;
        final int i = 0;
        this.rowAppearAnimationEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        OplusCustomRow.Companion companion = OplusCustomRow.Companion;
                        return (RowAppearAnimationEx) DependencyEx.sDependency.getDependency(RowAppearAnimationEx.class);
                    default:
                        OplusCustomRow.Companion companion2 = OplusCustomRow.Companion;
                        return (NotificationApplyDelayHelper) DependencyEx.sDependency.getDependency(NotificationApplyDelayHelper.class);
                }
            }
        });
        final int i2 = 1;
        this.notificationApplyDelayHelper$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        OplusCustomRow.Companion companion = OplusCustomRow.Companion;
                        return (RowAppearAnimationEx) DependencyEx.sDependency.getDependency(RowAppearAnimationEx.class);
                    default:
                        OplusCustomRow.Companion companion2 = OplusCustomRow.Companion;
                        return (NotificationApplyDelayHelper) DependencyEx.sDependency.getDependency(NotificationApplyDelayHelper.class);
                }
            }
        });
        this.translationContent = new OplusCustomRow$translationContent$1("translate");
        this.mTranslateableViews = new ArrayList();
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.tmpCustomViewPath = new Path();
        CustomRowEntry customRowEntry = this.entry;
        this.canViewBeDismissed = customRowEntry != null ? customRowEntry.isShowDeleteMenu() : false;
        OplusCustomRow$$ExternalSyntheticLambda2 oplusCustomRow$$ExternalSyntheticLambda2 = new OplusCustomRow$$ExternalSyntheticLambda2();
        oplusCustomRow$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.delegate = new LaunchableViewDelegate(this, oplusCustomRow$$ExternalSyntheticLambda2);
        this.viewBlurManager = (ViewBlurManager) DependencyEx.sDependency.getDependency(ViewBlurManager.class);
        this.customManager = (OplusCustomRowControllerManager) DependencyEx.sDependency.getDependency(OplusCustomRowControllerManager.class);
        OplusCustomRow$$ExternalSyntheticLambda3 oplusCustomRow$$ExternalSyntheticLambda3 = new OplusCustomRow$$ExternalSyntheticLambda3();
        oplusCustomRow$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.guideTipsController$delegate = LazyKt__LazyJVMKt.lazy(oplusCustomRow$$ExternalSyntheticLambda3);
        this.defaultCornerRadius = getResources().getDimensionPixelSize(R.dimen.notification_corner_radius);
        this.mAppName = "Breeno Suggestions";
        ArrayList arrayList = new ArrayList();
        if (this.menuRow == null) {
            this.menuRow = context != null ? new OplusCustomMenuRow(context, arrayList) : null;
        }
        OplusCustomMenuRow oplusCustomMenuRow2 = this.menuRow;
        if ((oplusCustomMenuRow2 != null ? oplusCustomMenuRow2.getMenuView() : null) != null && (oplusCustomMenuRow = this.menuRow) != null) {
            oplusCustomMenuRow.setAppName(this.mAppName);
        }
        this.immersiveEndTopLayerColor = getContext().getColor(R.color.lockscreen_immersive_end_color_top_layer);
        this.immersiveEndBottomLayerColor = getContext().getColor(R.color.lockscreen_immersive_end_color_bottom_layer);
        this.immersiveEndTopLayerSpecialColor = getContext().getColor(R.color.lockscreen_immersive_end_special_color_top_layer);
        this.immersiveEndBottomLayerSpecialColor = getContext().getColor(R.color.lockscreen_immersive_end_special_color_bottom_layer);
        Drawable smoothDrawable = SmoothRoundExKt.getSmoothDrawable(getContext(), R.color.white);
        smoothDrawable.getClass();
        this.immersiveCustomDrawable = smoothDrawable;
        setClipChildren(false);
        setClipToPadding(false);
        NotificationSpotLightDelegate.Companion.markLazyParamsKind(this, NotificationSpotLightParamsKind.NOTIFICATION_SEEDLING_CARD);
    }

    private final int getContentIntrinsicHeight() {
        int height = getContentLayout().getHeight();
        return getGuideTipsController().shouldUseGuideTipsIntrinsicHeight() ? getGuideTipsController().computeContentIntrinsicHeight(height) : height;
    }

    private final Map<Integer, Pair<Integer, Integer>> getImmersiveColorMap() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(1, new Pair(Integer.valueOf(this.immersiveEndTopLayerSpecialColor), Integer.valueOf(this.immersiveEndBottomLayerSpecialColor))));
    }

    private final NotificationApplyDelayHelper getNotificationApplyDelayHelper() {
        return (NotificationApplyDelayHelper) this.notificationApplyDelayHelper$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RowAppearAnimationEx getRowAppearAnimationEx() {
        return (RowAppearAnimationEx) this.rowAppearAnimationEx$delegate.getValue();
    }

    public final void applyLaunchAnimationParams(LaunchAnimationParameters launchAnimationParameters) throws Resources.NotFoundException {
        int top;
        if (launchAnimationParameters == null) {
            setTranslationX(0.0f);
            getViewState().setXTranslation(0.0f);
            float dimension = getResources().getDimension(R.dimen.notification_corner_radius);
            NotificationBackgroundView notificationBackgroundView = this.mBackgroundNormal;
            if (notificationBackgroundView != null) {
                notificationBackgroundView.setRadius(dimension, dimension, true);
            }
            OplusPhysicsPropertyAnimatorExtKt.setFinalValue(this, OplusPhysicsPropertyAnimator.Y_TRANSLATION, getViewState().getYTranslation());
            return;
        }
        if (!launchAnimationParameters.getVisible() && getVisibility() == 0) {
            setVisibility(4);
            return;
        }
        PathInterpolator pathInterpolator = (PathInterpolator) Interpolators.FAST_OUT_SLOW_IN;
        setTranslationZ(MathUtils.lerp(launchAnimationParameters.getStartTranslationZ(), this.notificationLaunchHeight, pathInterpolator.getInterpolation(launchAnimationParameters.getProgress(50L))));
        setExtraWidthForClipping(launchAnimationParameters.getWidth() - getWidth());
        if (launchAnimationParameters.getStartRoundedTopClipping() > 0) {
            float interpolation = pathInterpolator.getInterpolation(launchAnimationParameters.getProgress(100L));
            int startNotificationTop = launchAnimationParameters.getStartNotificationTop();
            top = Math.min((int) MathUtils.lerp(startNotificationTop, launchAnimationParameters.getTop(), interpolation), startNotificationTop);
        } else {
            top = launchAnimationParameters.getTop();
        }
        int bottom = launchAnimationParameters.getBottom() - top;
        setFinalActualHeight(bottom);
        int notificationParentTop = top - launchAnimationParameters.getNotificationParentTop();
        int startClipTopAmount = launchAnimationParameters.getStartClipTopAmount();
        int iLerp = (int) MathUtils.lerp(startClipTopAmount, 0, launchAnimationParameters.getProgress());
        if (startClipTopAmount != 0) {
            setClipTopAmount(iLerp);
        }
        setTranslationY(notificationParentTop);
        setTranslationX(launchAnimationParameters.getCenterX() - (((getWidth() / 2.0f) + getLocationOnScreen()[0]) - getTranslationX()));
        if (getTopRoundness() == getBottomRoundness()) {
            getRoundableState().setRoundness(getTopRoundness(), false);
        } else {
            getRoundableState().setTopRoundness(getTopRoundness(), false);
            getRoundableState().setBottomRoundness(getBottomRoundness(), false);
        }
        NotificationBackgroundView notificationBackgroundView2 = this.mBackgroundNormal;
        if (notificationBackgroundView2 != null) {
            int width = launchAnimationParameters.getWidth();
            notificationBackgroundView2.mExpandAnimationHeight = bottom;
            notificationBackgroundView2.mExpandAnimationWidth = width;
            notificationBackgroundView2.invalidate();
        }
        NotificationBackgroundView notificationBackgroundView3 = this.mBackgroundNormal;
        if (notificationBackgroundView3 != null) {
            notificationBackgroundView3.setRadius(launchAnimationParameters.getTopCornerRadius(), launchAnimationParameters.getBottomCornerRadius(), true);
        }
        invalidateOutline();
    }

    public final void attachGuideTipsViewForController(View view) {
        addView(view);
        this.mTranslateableViews.add(view);
    }

    public final Path buildCustomViewRoundedPath(Path path) throws Resources.NotFoundException {
        View contentLayout = getContentLayout();
        if (contentLayout == this || contentLayout.getWidth() <= 0 || contentLayout.getHeight() <= 0) {
            path.reset();
            return null;
        }
        boolean z = getResources().getBoolean(R.bool.config_clipNotificationsToOutline);
        Pair pair = TuplesKt.to(Float.valueOf(z ? getMaxRadius() : getTopCornerRadius()), Float.valueOf(z ? getMaxRadius() : getBottomCornerRadius()));
        float fFloatValue = ((Number) pair.component1()).floatValue();
        float fFloatValue2 = ((Number) pair.component2()).floatValue();
        path.reset();
        getRoundedRectPath(contentLayout.getLeft(), contentLayout.getTop(), contentLayout.getRight(), contentLayout.getBottom(), fFloatValue, fFloatValue2, path);
        return path;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0018  */
    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean childNeedsClipping(android.view.View r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof com.android.systemui.statusbar.notification.row.NotificationBackgroundView
            r1 = 1
            if (r0 != 0) goto L25
            if (r3 == 0) goto L18
            com.android.systemui.plugins.custom.CustomRowEntry r0 = r2.entry
            if (r0 == 0) goto L10
            android.view.View r0 = r0.getCustomView()
            goto L11
        L10:
            r0 = 0
        L11:
            boolean r0 = r3.equals(r0)
            if (r0 != r1) goto L18
            goto L25
        L18:
            com.oplus.systemui.notification.row.customrow.guidetips.OplusCustomRowGuideTipsController r2 = r2.getGuideTipsController()
            boolean r2 = r2.isGuideTipsChild(r3)
            if (r2 == 0) goto L23
            goto L25
        L23:
            r2 = 0
            return r2
        L25:
            boolean r2 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r2 == 0) goto L4c
            java.lang.String r2 = "Notification"
            boolean r2 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
            if (r2 == 0) goto L4c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "childNeedsClipping, child = "
            r2.<init>(r0)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "OplusCustomRow-->"
            java.lang.String r2 = r3.concat(r2)
            java.lang.String r3 = "SystemUi--Notification"
            android.util.Log.d(r3, r2)
        L4c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow.childNeedsClipping(android.view.View):boolean");
    }

    public final void closeMenuView() {
        OplusCustomMenuRow oplusCustomMenuRow = this.menuRow;
        if ((oplusCustomMenuRow != null ? oplusCustomMenuRow.getMenuView() : null) != null) {
            NotificationMenuRowPlugin provider = getProvider();
            removeView(provider != null ? provider.getMenuView() : null);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public ExpandableViewState createExpandableViewState() {
        return new OplusCustomRowViewState();
    }

    @Override // com.android.systemui.statusbar.notification.stack.SwipeableView
    public NotificationMenuRowPlugin createMenu() {
        OplusCustomMenuRow oplusCustomMenuRow = this.menuRow;
        if (oplusCustomMenuRow != null && oplusCustomMenuRow.getMenuView() == null) {
            oplusCustomMenuRow.createMenu(this);
            oplusCustomMenuRow.setAppName(this.mAppName);
            addView(oplusCustomMenuRow.getMenuView(), 0, new FrameLayout.LayoutParams(-1, -1));
        }
        List<View> list = this.mTranslateableViews;
        OplusCustomMenuRow oplusCustomMenuRow2 = this.menuRow;
        TypeIntrinsics.asMutableCollection(list).remove(oplusCustomMenuRow2 != null ? oplusCustomMenuRow2.getMenuView() : null);
        return this.menuRow;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.skipNotificationSpotLightForCapture) {
            return;
        }
        int width = getWidth() - Math.abs((int) getTranslation());
        float maxRadius = this.mAlwaysRoundBothCorners ? getMaxRadius() : getBottomCornerRadius();
        if (width <= 0 || width >= 3.0f * maxRadius) {
            NotificationSpotLightDelegate.Companion companion = NotificationSpotLightDelegate.Companion;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            companion.draw(this, canvas, anonymousClass1);
        }
    }

    public final void doLongClick(String str) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OplusCustomRow-->doLongClick");
        }
        Companion companion = Companion;
        CustomRowEntry customRowEntry = this.entry;
        if (companion.isOplusMediaCustomRow(customRowEntry != null ? customRowEntry.getServiceId() : null)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OplusCustomRow-->media controller not show popupMenu");
                return;
            }
            return;
        }
        performHapticFeedback(0);
        View rootView = getRootView();
        if (rootView != null) {
            NotificationUtil.sendCancelMotionEvent((ViewGroup) rootView, "doLongClick");
        }
        this.customManager.requestShadeOverlayMenu(this, str);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        PrintWriter printWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        super.dump(printWriter, strArr);
        NotificationBackgroundView notificationBackgroundView = this.mBackgroundNormal;
        if (notificationBackgroundView != null) {
            notificationBackgroundView.dump(printWriterAsIndenting, strArr);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getBottomCornerRadius() {
        return super.getBottomCornerRadius();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getBottomRoundness() {
        return super.getBottomRoundness();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ Set getBottomRoundnessSources() {
        return super.getBottomRoundnessSources();
    }

    public final boolean getCanViewBeDismissed() {
        return this.canViewBeDismissed;
    }

    public final View getContentLayout() {
        for (View view : ViewGroupKt.getChildren(this)) {
            CustomRowEntry customRowEntry = this.entry;
            if (!Intrinsics.areEqual(view, customRowEntry != null ? customRowEntry.getCustomView() : null)) {
                if (!(view instanceof NotificationBackgroundView)) {
                    OplusCustomMenuRow oplusCustomMenuRow = this.menuRow;
                    if (Intrinsics.areEqual(view, oplusCustomMenuRow != null ? oplusCustomMenuRow.getMenuView() : null) || getGuideTipsController().isGuideTipsChild(view)) {
                    }
                }
            }
            return view;
        }
        return this;
    }

    public final int getContentLayoutMeasuredHeight() {
        int measuredHeight = getContentLayout().getMeasuredHeight();
        return measuredHeight > 0 ? measuredHeight : getMeasuredHeight();
    }

    public final void getContentViewClipPath(Path path) {
        path.reset();
        buildCustomViewRoundedPath(path);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView
    public Path getCustomClipPath(View view) {
        if (getGuideTipsController().isTipsViewVisible()) {
            CustomRowEntry customRowEntry = this.entry;
            if (Intrinsics.areEqual(view, customRowEntry != null ? customRowEntry.getCustomView() : null)) {
                return buildCustomViewRoundedPath(this.tmpCustomViewPath);
            }
        }
        return getClipPath(false);
    }

    public final CustomRowEntry getEntry() {
        return this.entry;
    }

    public final NotificationBackgroundCustomRowHandler.ContentBgColor getGradientColors() {
        return this.gradientColors;
    }

    public final OplusCustomRowGuideTipsController getGuideTipsController() {
        return (OplusCustomRowGuideTipsController) this.guideTipsController$delegate.getValue();
    }

    public final ImmersiveViewEntry getImmersiveViewEntry() {
        return this.immersiveViewEntry;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public int getIntrinsicHeight() {
        return getContentIntrinsicHeight();
    }

    public final NotificationBackgroundView getMBackgroundNormal() {
        return this.mBackgroundNormal;
    }

    public final NotificationOverlayBackgroundView getMOverlayBackgroundView() {
        return this.mOverlayBackgroundView;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getMaxRadius() {
        return super.getMaxRadius();
    }

    public final List<NotificationMenuRowPlugin.MenuItem> getMenuItems() {
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.mMenuRow;
        if (notificationMenuRowPlugin != null) {
            return notificationMenuRowPlugin.getMenuItems(getContext());
        }
        return null;
    }

    @Override // com.android.systemui.animation.LaunchableView
    public /* bridge */ /* synthetic */ Rect getPaddingForLaunchAnimation() {
        return super.getPaddingForLaunchAnimation();
    }

    public final NotificationMenuRowPlugin getProvider() {
        return this.menuRow;
    }

    public final boolean getSkipNotificationSpotLightForCapture() {
        return this.skipNotificationSpotLightForCapture;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getTopCornerRadius() {
        return super.getTopCornerRadius();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getTopRoundness() {
        return super.getTopRoundness();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ Set getTopRoundnessSources() {
        return super.getTopRoundnessSources();
    }

    public final Animator getTranslateViewAnimator(final float f, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        Animator animator = this.mTranslateAnim;
        if (animator != null) {
            animator.cancel();
        }
        SpringAnimation springAnimation = this.mSpringTranslateAnim;
        if (springAnimation != null) {
            springAnimation.cancel();
        }
        PhysicsAnimator.Companion companion = PhysicsAnimator.Companion;
        if (companion.getInstance(this).isRunning()) {
            companion.getInstance(this).cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, this.translationContent, f);
        if (animatorUpdateListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        }
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter(this) { // from class: com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow.getTranslateViewAnimator.1
            public boolean cancelled;
            public final /* synthetic */ OplusCustomRow this$0;

            {
                this.this$0 = this;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator2) {
                this.cancelled = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                if (this.cancelled || f != 0.0f) {
                    return;
                }
                NotificationMenuRowPlugin notificationMenuRowPlugin = this.this$0.mMenuRow;
                if (notificationMenuRowPlugin != null) {
                    notificationMenuRowPlugin.resetMenu();
                }
                OplusCustomMenuRow oplusCustomMenuRow = this.this$0.menuRow;
                if (oplusCustomMenuRow != null) {
                    oplusCustomMenuRow.resetState$1(true);
                }
                this.this$0.mTranslateAnim = null;
            }
        });
        this.mTranslateAnim = objectAnimatorOfFloat;
        return objectAnimatorOfFloat;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.stack.SwipeableView
    public float getTranslation() {
        if (this.mDismissUsingRowTranslationX) {
            return getTranslationX();
        }
        if (this.mTranslateableViews.isEmpty()) {
            return 0.0f;
        }
        return this.mTranslateableViews.get(0).getTranslationX();
    }

    public final FloatProperty<View> getTranslationContent() {
        return this.translationContent;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float[] getUpdatedRadii() {
        return super.getUpdatedRadii();
    }

    @Override // com.android.systemui.statusbar.notification.stack.SwipeableView
    public final boolean hasFinishedInitialization() {
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean isExpandAnimationRunning() {
        return this._isExpandAnimationRunning;
    }

    @Override // com.android.systemui.statusbar.notification.stack.SwipeableView
    public final boolean isRemoved() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView
    public final BaseViewBinder makeEx() {
        final Context context = getContext();
        OplusExpandableOutlineViewExImpl oplusExpandableOutlineViewExImpl = new OplusExpandableOutlineViewExImpl(context) { // from class: com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow$oplusExpandableOutlineViewExImpl$1
            public final boolean oplusStyle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                context.getClass();
                this.oplusStyle = true;
            }

            @Override // com.oplus.systemui.statusbar.notification.row.OplusExpandableOutlineViewExImpl, com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx, com.oplusos.systemui.common.BaseViewBinder
            public /* bridge */ /* synthetic */ void bind(View view) {
                super.bind(view);
            }

            @Override // com.oplus.systemui.statusbar.notification.row.OplusExpandableOutlineViewExImpl, com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
            public NotificationBackgroundView getNotificationBackgroundView() {
                OplusCustomRow oplusCustomRow = this.this$0;
                NotificationBackgroundView mBackgroundNormal = oplusCustomRow.getMBackgroundNormal();
                return mBackgroundNormal == null ? (NotificationBackgroundView) oplusCustomRow.findViewById(R.id.custombackgroundNormal) : mBackgroundNormal;
            }

            @Override // com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
            public boolean getOplusStyle() {
                return this.oplusStyle;
            }

            @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
            public final boolean shouldUseSmoothClip() {
                return true;
            }

            @Override // com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
            public final void syncClipCanvasToBgView(float f, int i, int i2, float f2, int i3, int i4) {
                OplusCustomRow oplusCustomRow = this.this$0;
                NotificationOverlayBackgroundView mOverlayBackgroundView = oplusCustomRow.getMOverlayBackgroundView();
                if (mOverlayBackgroundView != null) {
                    mOverlayBackgroundView.invalidate();
                }
                NotificationBackgroundView mBackgroundNormal = oplusCustomRow.getMBackgroundNormal();
                NotificationBackgroundViewExt ext = mBackgroundNormal != null ? mBackgroundNormal.getExt() : null;
                NotificationBackgroundViewExtImp notificationBackgroundViewExtImp = ext instanceof NotificationBackgroundViewExtImp ? (NotificationBackgroundViewExtImp) ext : null;
                if (notificationBackgroundViewExtImp != null) {
                    boolean z = false;
                    boolean z2 = notificationBackgroundViewExtImp.getClipLeft() == i && notificationBackgroundViewExtImp.getClipRight() == i3 && notificationBackgroundViewExtImp.getClipTop() == i2 && notificationBackgroundViewExtImp.getClipBottom() == i4;
                    if (notificationBackgroundViewExtImp.getClipTopRadius() == f && notificationBackgroundViewExtImp.getClipBottomRadius() == f2) {
                        z = true;
                    }
                    if (z2 && z) {
                        return;
                    }
                    notificationBackgroundViewExtImp.setClipLeft(i);
                    notificationBackgroundViewExtImp.setClipRight(i3);
                    notificationBackgroundViewExtImp.setClipTop(i2);
                    notificationBackgroundViewExtImp.setClipBottom(i4);
                    notificationBackgroundViewExtImp.setClipTopRadius(f);
                    notificationBackgroundViewExtImp.setClipBottomRadius(f2);
                    if (((StatusBarStateController) Dependency.sDependency.getDependencyInner(StatusBarStateController.class)).getState() == 1) {
                        notificationBackgroundViewExtImp.updateRadius(f, f2);
                    } else {
                        String str = OplusExpandableViewStateEx.Companion != null ? "clip_width_touch_scale" : null;
                        OplusExpandableViewEx oplusExpandableViewEx = oplusCustomRow.mExpandableViewEx;
                        if (!Intrinsics.areEqual(str, oplusExpandableViewEx != null ? oplusExpandableViewEx.getCurrentClipWidthSource() : null)) {
                            NotificationBackgroundView mBackgroundNormal2 = oplusCustomRow.getMBackgroundNormal();
                            if (mBackgroundNormal2 != null) {
                                i4 = mBackgroundNormal2.getActualHeight();
                            }
                            notificationBackgroundViewExtImp.setClipBottom(i4);
                        }
                        float f3 = oplusCustomRow.defaultCornerRadius;
                        notificationBackgroundViewExtImp.updateRadius(f3, f3);
                    }
                    NotificationBackgroundView mBackgroundNormal3 = oplusCustomRow.getMBackgroundNormal();
                    if (mBackgroundNormal3 != null) {
                        mBackgroundNormal3.invalidate();
                    }
                }
            }
        };
        oplusExpandableOutlineViewExImpl.bind(this);
        return oplusExpandableOutlineViewExImpl;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        updateBaseRoundness();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        int i = configuration != null ? configuration.orientation : this.orientation;
        if (this.orientation != i) {
            resetTranslation();
            this.orientation = i;
        }
        resetTranslation();
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.mMenuRow;
        if (notificationMenuRowPlugin != null && notificationMenuRowPlugin.getMenuView() != null) {
            this.mMenuRow.onConfigurationChanged();
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OplusCustomRow-->onConfigurationChanged");
        }
        OplusCustomMenuRow oplusCustomMenuRow = this.menuRow;
        View menuView = oplusCustomMenuRow != null ? oplusCustomMenuRow.getMenuView() : null;
        if (menuView != null) {
            int iIndexOfChild = indexOfChild(menuView);
            removeView(menuView);
            OplusCustomMenuRow oplusCustomMenuRow2 = this.menuRow;
            if (oplusCustomMenuRow2 != null) {
                oplusCustomMenuRow2.createMenu(this);
            }
            OplusCustomMenuRow oplusCustomMenuRow3 = this.menuRow;
            if (oplusCustomMenuRow3 != null) {
                oplusCustomMenuRow3.setAppName(this.mAppName);
            }
            OplusCustomMenuRow oplusCustomMenuRow4 = this.menuRow;
            addView(oplusCustomMenuRow4 != null ? oplusCustomMenuRow4.getMenuView() : null, iIndexOfChild, new FrameLayout.LayoutParams(-1, -1));
        }
        this.defaultCornerRadius = getResources().getDimensionPixelSize(R.dimen.notification_corner_radius);
        updateBaseRoundness();
        updateResource(true);
        OplusExpandableViewEx oplusExpandableViewEx = this.mExpandableViewEx;
        setImmersiveProgress(oplusExpandableViewEx != null ? oplusExpandableViewEx.getImmersiveProgress() : 0.0f);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mBackgroundNormal = (NotificationBackgroundView) findViewById(R.id.custombackgroundNormal);
        updateResource(true);
        setAllChildViewInTranslateable();
        OplusCustomMenuRow oplusCustomMenuRow = this.menuRow;
        if (oplusCustomMenuRow != null) {
            oplusCustomMenuRow.setCustomContainer(this);
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        if (!KeyEvent.isConfirmKey(i)) {
            return false;
        }
        doLongClick(null);
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        LayoutListener layoutListener = this.mLayoutListener;
        if (layoutListener != null) {
            ((OplusCustomMenuRow) layoutListener).onLayout();
        }
        OplusCustomMenuRow oplusCustomMenuRow = this.menuRow;
        if (oplusCustomMenuRow != null && oplusCustomMenuRow.getMenuView() != null) {
            oplusCustomMenuRow.onParentHeightUpdate();
        }
        int contentIntrinsicHeight = getContentIntrinsicHeight();
        super.onLayout(z, i, i2, i3, i4);
        if (contentIntrinsicHeight != getContentIntrinsicHeight()) {
            if (contentIntrinsicHeight != 0 || getActualHeight() > 0) {
                notifyHeightChanged("OCR: onLayout", Intrinsics.areEqual(getContentLayout().getTag(), TAG_CARD_VIEW_LAYOUT_ANIMATOR_SUPPORTED));
                if (getGuideTipsController().shouldSyncActualHeightFromLayout()) {
                    setActualHeight(getContentIntrinsicHeight(), true);
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        long j = Trace.TRACE_TAG_VIEW;
        Trace.traceBegin(j, "OplusCustomRow#onMeasure");
        super.onMeasure(i, i2);
        getGuideTipsController().onMeasureAfterSuper(this.mBackgroundNormal);
        Trace.traceEnd(j);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public void performAddAnimation(long j, long j2, boolean z, boolean z2, Runnable runnable) {
        if (!shouldSkipAppearAnimation(z, z2)) {
            startScaleAlphaAppearAnimation(true, j, j2, z, null, runnable, null);
        } else if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public long performRemoveAnimation(long j, long j2, float f, boolean z, boolean z2, Runnable runnable, Runnable runnable2, AnimatorListenerAdapter animatorListenerAdapter, ExpandableView.ClipSide clipSide) {
        boolean zShouldSkipAppearAnimation = shouldSkipAppearAnimation(z, z2);
        CustomRowEntry customRowEntry = this.entry;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("performRemoveAnimation: key=", customRowEntry != null ? customRowEntry.getKey() : null, " skip=", zShouldSkipAppearAnimation, " delay=");
        sbM.append(j2);
        DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sbM, " duration=", j, " headsUp=");
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m(sbM, z, " cycling=", z2), null, 8);
        OplusCustomRow$performRemoveAnimation$finish$1 oplusCustomRow$performRemoveAnimation$finish$1 = new OplusCustomRow$performRemoveAnimation$finish$1();
        oplusCustomRow$performRemoveAnimation$finish$1.$onFinishedRunnable = runnable2;
        VarHandle.storeStoreFence();
        if (!zShouldSkipAppearAnimation) {
            startScaleAlphaAppearAnimation(false, j2, j, z, runnable, oplusCustomRow$performRemoveAnimation$finish$1, animatorListenerAdapter);
            return 0L;
        }
        if (runnable != null) {
            runnable.run();
        }
        oplusCustomRow$performRemoveAnimation$finish$1.run();
        return 0L;
    }

    public final void removeListener() {
        this.mLayoutListener = null;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestBottomRoundness(float f, SourceType sourceType) {
        return super.requestBottomRoundness(f, sourceType);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        NotificationSwipeHelper swipeHepler;
        Companion companion = Companion;
        CustomRowEntry customRowEntry = this.entry;
        if (companion.isOplusMediaCustomRow(customRowEntry != null ? customRowEntry.getServiceId() : null) && (swipeHepler = this.customManager.getSwipeHepler()) != null) {
            swipeHepler.requestDisallowInterceptTouchEvent = z;
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestRoundness(float f, float f2, SourceType sourceType) {
        return super.requestRoundness(f, f2, sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void requestRoundnessReset(SourceType sourceType) {
        super.requestRoundnessReset(sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestTopRoundness(float f, SourceType sourceType) {
        return super.requestTopRoundness(f, sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.stack.SwipeableView
    public final void resetTranslation() {
        Animator animator = this.mTranslateAnim;
        if (animator != null) {
            animator.cancel();
        }
        SpringAnimation springAnimation = this.mSpringTranslateAnim;
        if (springAnimation != null) {
            springAnimation.cancel();
        }
        if (this.mDismissUsingRowTranslationX) {
            setTranslationX(0.0f);
        } else {
            PhysicsAnimator.Companion companion = PhysicsAnimator.Companion;
            if (companion.getInstance(this).isRunning()) {
                companion.getInstance(this).cancel();
            }
            if (!this.mTranslateableViews.isEmpty()) {
                Iterator<T> it = this.mTranslateableViews.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).setTranslationX(0.0f);
                }
            }
        }
        OplusCustomMenuRow oplusCustomMenuRow = this.menuRow;
        if (oplusCustomMenuRow != null) {
            oplusCustomMenuRow.resetState$1(true);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public ExpandableViewState resetViewState() {
        SeedlingImmersiveViewState viewState;
        ImmersiveViewEntry immersiveViewEntry = this.immersiveViewEntry;
        if (immersiveViewEntry != null && (viewState = immersiveViewEntry.getViewState()) != null) {
            viewState.setImmersiveState(0);
            viewState.setFromExtState(2);
            viewState.setToExtState(0);
            OplusExpandableViewStateEx oplusExpandableViewStateEx = viewState.mExpandableViewStateEx;
            if (oplusExpandableViewStateEx != null) {
                oplusExpandableViewStateEx.setAnimationCornerRadius(this.defaultCornerRadius);
            }
        }
        return super.resetViewState();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView
    public final void setActualHeight(int i, boolean z) {
        super.setActualHeight(i, z);
        NotificationBackgroundView notificationBackgroundView = this.mBackgroundNormal;
        if (notificationBackgroundView != null) {
            notificationBackgroundView.setActualHeight(i);
        }
        getGuideTipsController().setActualHeight(i, getContentIntrinsicHeight());
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public void setActualHeightAnimating(boolean z) {
        super.setActualHeightAnimating(z);
        getGuideTipsController().setActualHeightAnimating(z);
    }

    public final void setAllChildViewInTranslateable() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!this.mTranslateableViews.contains(childAt)) {
                List<View> list = this.mTranslateableViews;
                childAt.getClass();
                list.add(childAt);
            }
        }
        List<View> list2 = this.mTranslateableViews;
        NotificationBackgroundView notificationBackgroundView = this.mBackgroundNormal;
        if (notificationBackgroundView == null) {
            notificationBackgroundView = null;
        }
        TypeIntrinsics.asMutableCollection(list2).remove(notificationBackgroundView);
        List<View> list3 = this.mTranslateableViews;
        OplusCustomMenuRow oplusCustomMenuRow = this.menuRow;
        TypeIntrinsics.asMutableCollection(list3).remove(oplusCustomMenuRow != null ? oplusCustomMenuRow.getMenuView() : null);
    }

    public final void setCanViewBeDismissed(boolean z) {
        this.canViewBeDismissed = z;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView
    public void setClipBottomAmount(int i) {
        if (this._isExpandAnimationRunning) {
            return;
        }
        super.setClipBottomAmount(i);
        NotificationBackgroundView notificationBackgroundView = this.mBackgroundNormal;
        if (notificationBackgroundView != null) {
            notificationBackgroundView.setBottomAmountClips(i == 0);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView
    public void setClipTopAmount(int i) {
        super.setClipTopAmount(i);
        NotificationBackgroundView notificationBackgroundView = this.mBackgroundNormal;
        if (notificationBackgroundView != null) {
            notificationBackgroundView.setClipTopAmount(i);
        }
    }

    public final void setDismissUsingRowTranslationXInner(boolean z) {
        if (z != this.mDismissUsingRowTranslationX) {
            float translation = getTranslation();
            if (translation != 0.0f) {
                setTranslation(0.0f);
            }
            this.mDismissUsingRowTranslationX = z;
            if (translation != 0.0f) {
                setTranslation(translation);
            }
            invalidate();
        }
    }

    public final void setEntry(CustomRowEntry customRowEntry) {
        NotificationBackgroundViewExt ext;
        ViewBlurProxy viewBlurProxy;
        NotificationBackgroundCustomRowHandler notificationBackgroundCustomRowHandler = NotificationBackgroundCustomRowHandler.INSTANCE;
        if (!Intrinsics.areEqual(notificationBackgroundCustomRowHandler.getGradientBgColors(this.entry), notificationBackgroundCustomRowHandler.getGradientBgColors(customRowEntry))) {
            Context context = getContext();
            NotificationBackgroundView notificationBackgroundView = this.mBackgroundNormal;
            Drawable blurDrawable = null;
            if (notificationBackgroundView != null && (ext = notificationBackgroundView.getExt()) != null && (viewBlurProxy = ext.getViewBlurProxy()) != null) {
                ViewBlurProxy.Companion companion = ViewBlurProxy.Companion;
                blurDrawable = viewBlurProxy.getBlurDrawable(null);
            }
            this.gradientColors = notificationBackgroundCustomRowHandler.updateDrawableMetaColor(context, customRowEntry, NotificationMenuRowProviderKt.tryGetMetaBallBlurDrawable(blurDrawable));
        }
        this.entry = customRowEntry;
        boolean zIsOplusMediaCustomRow = Companion.isOplusMediaCustomRow(customRowEntry.getServiceId());
        this.isShowSettingMenu = customRowEntry.isShowSettingMenu() && !zIsOplusMediaCustomRow;
        boolean z = customRowEntry.isShowDeleteMenu() && !zIsOplusMediaCustomRow;
        this.isShowDeleteMenu = z;
        OplusExpandableViewEx oplusExpandableViewEx = this.mExpandableViewEx;
        if (oplusExpandableViewEx != null) {
            oplusExpandableViewEx.setHasMetaBall(this.isShowSettingMenu || z);
        }
        this.immersiveViewEntry = new ImmersiveViewEntry(customRowEntry, new SeedlingImmersiveViewState(1));
        OplusCustomMenuRow oplusCustomMenuRow = this.menuRow;
        if (oplusCustomMenuRow != null) {
            oplusCustomMenuRow.setEntry(customRowEntry);
        }
        CustomRowEntry customRowEntry2 = this.entry;
        this.canViewBeDismissed = customRowEntry2 != null ? customRowEntry2.isShowDeleteMenu() : false;
        this.immersiveCustomDrawable.clearColorFilter();
        CustomRowEntry customRowEntry3 = this.entry;
        if (customRowEntry3 == null || LockScreenSeedingInteractor.Companion.getBgType(customRowEntry3) != 1) {
            this.immersiveCustomDrawable.setTint(getContext().getColor(R.color.lockscreen_immersive_custom_end_color));
        } else {
            this.immersiveCustomDrawable.setTint(getContext().getColor(R.color.custom_background_color));
        }
        OplusExpandableViewEx oplusExpandableViewEx2 = this.mExpandableViewEx;
        setImmersiveProgress(oplusExpandableViewEx2 != null ? oplusExpandableViewEx2.getImmersiveProgress() : 0.0f);
    }

    public final void setExpandAnimationRunning(boolean z) {
        this._isExpandAnimationRunning = z;
        if (z) {
            getViewState().cancelAnimations(this);
            this.notificationLaunchHeight = Math.max(1, getContext().getResources().getDimensionPixelSize(R.dimen.z_distance_between_notifications)) * 4;
        } else {
            int state = ((StatusBarStateController) Dependency.sDependency.getDependencyInner(StatusBarStateController.class)).getState();
            Companion companion = Companion;
            CustomRowEntry customRowEntry = this.entry;
            setVisibility((companion.isOplusMediaCustomRow(customRowEntry != null ? customRowEntry.getServiceId() : null) && state == 0) ? 8 : 0);
            setExtraWidthForClipping(0.0f);
        }
        updateClipping$1();
        NotificationBackgroundView notificationBackgroundView = this.mBackgroundNormal;
        if (notificationBackgroundView != null) {
            notificationBackgroundView.setExpandAnimationRunning(z);
        }
    }

    public final void setImmersiveProgress(float f) {
        NotificationBackgroundViewExt ext;
        ViewBlurProxy viewBlurProxy;
        NotificationBackgroundViewExt ext2;
        ViewBlurProxy viewBlurProxy2;
        Drawable customBackground;
        Drawable customBackground2;
        NotificationBackgroundCustomRowHandler.ContentBgColor contentBgColor = null;
        if ((f == 0.0f || f == 1.0f) && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            CustomRowEntry customRowEntry = this.entry;
            Log.d("SystemUi--Notification", "OplusCustomRow-->".concat((customRowEntry != null ? customRowEntry.getKey() : null) + " immersiveProgress=" + f));
        }
        NotificationBackgroundView notificationBackgroundView = this.mBackgroundNormal;
        NotificationBackgroundViewExt ext3 = notificationBackgroundView != null ? notificationBackgroundView.getExt() : null;
        NotificationBackgroundViewExtImp notificationBackgroundViewExtImp = ext3 instanceof NotificationBackgroundViewExtImp ? (NotificationBackgroundViewExtImp) ext3 : null;
        if (notificationBackgroundViewExtImp != null) {
            if (f == 0.0f) {
                notificationBackgroundViewExtImp.setTempDrawable(null);
                NotificationBackgroundView notificationBackgroundView2 = this.mBackgroundNormal;
                if (notificationBackgroundView2 != null && (customBackground2 = notificationBackgroundView2.getCustomBackground()) != null) {
                    customBackground2.setAlpha(255);
                }
            } else {
                this.immersiveCustomDrawable.setAlpha((int) (f * 255.0f));
                notificationBackgroundViewExtImp.setTempDrawable((!ScrimUtil.isMiddleOrHighAnimLevel(getContext(), false) || BaseQSResPool.globalThemeApplied() || GaussBlurUtils.isGaussBlurDisabled()) ? this.immersiveCustomDrawable : null);
                NotificationBackgroundView notificationBackgroundView3 = this.mBackgroundNormal;
                if (notificationBackgroundView3 != null && (customBackground = notificationBackgroundView3.getCustomBackground()) != null) {
                    customBackground.setAlpha((int) ((1.0f - f) * 255.0f));
                }
            }
        }
        NotificationBackgroundView notificationBackgroundView4 = this.mBackgroundNormal;
        if (notificationBackgroundView4 == null || (ext = notificationBackgroundView4.getExt()) == null || (viewBlurProxy = ext.getViewBlurProxy()) == null) {
            return;
        }
        BlurMixConfig blurMixConfigCustomCardPlatformMixConfig = this.viewBlurManager.customCardPlatformMixConfig();
        BlurMixConfig.BlurMixMultiWithShader blurMixMultiWithShader = blurMixConfigCustomCardPlatformMixConfig instanceof BlurMixConfig.BlurMixMultiWithShader ? (BlurMixConfig.BlurMixMultiWithShader) blurMixConfigCustomCardPlatformMixConfig : null;
        if (blurMixMultiWithShader == null) {
            return;
        }
        Map<Integer, Pair<Integer, Integer>> immersiveColorMap = getImmersiveColorMap();
        CustomRowEntry customRowEntry2 = this.entry;
        Pair<Integer, Integer> pair = immersiveColorMap.get(customRowEntry2 != null ? Integer.valueOf(LockScreenSeedingInteractor.Companion.getBgType(customRowEntry2)) : null);
        if (pair == null) {
            pair = new Pair<>(Integer.valueOf(this.immersiveEndTopLayerColor), Integer.valueOf(this.immersiveEndBottomLayerColor));
        }
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        MixColorWithShader foregroundShaderParam = blurMixMultiWithShader.getForegroundShaderParam();
        ArgbEvaluatorCompat argbEvaluatorCompat = ArgbEvaluatorCompat.getInstance();
        Integer numValueOf = Integer.valueOf(foregroundShaderParam.getTopLayerColor());
        Integer numValueOf2 = Integer.valueOf(iIntValue);
        argbEvaluatorCompat.getClass();
        int iIntValue3 = ArgbEvaluatorCompat.evaluate(f, numValueOf, numValueOf2).intValue();
        ArgbEvaluatorCompat argbEvaluatorCompat2 = ArgbEvaluatorCompat.getInstance();
        Integer numValueOf3 = Integer.valueOf(foregroundShaderParam.getBottomLayerColor());
        Integer numValueOf4 = Integer.valueOf(iIntValue2);
        argbEvaluatorCompat2.getClass();
        MixColorWithShader mixColorWithShaderCopy = foregroundShaderParam.copy(foregroundShaderParam.topMode, iIntValue3, foregroundShaderParam.bottomMode, ArgbEvaluatorCompat.evaluate(f, numValueOf3, numValueOf4).intValue());
        MixColorWithShader backgroundShaderParam = blurMixMultiWithShader.getBackgroundShaderParam();
        ArgbEvaluatorCompat argbEvaluatorCompat3 = ArgbEvaluatorCompat.getInstance();
        Integer numValueOf5 = Integer.valueOf(backgroundShaderParam.getTopLayerColor());
        argbEvaluatorCompat3.getClass();
        int iIntValue4 = ArgbEvaluatorCompat.evaluate(f, numValueOf5, (Integer) 0).intValue();
        ArgbEvaluatorCompat argbEvaluatorCompat4 = ArgbEvaluatorCompat.getInstance();
        Integer numValueOf6 = Integer.valueOf(backgroundShaderParam.getBottomLayerColor());
        argbEvaluatorCompat4.getClass();
        viewBlurProxy.getBlurConfig().setPlatformMixConfig(BlurMixConfig.BlurMixMultiWithShader.copy$default(blurMixMultiWithShader, mixColorWithShaderCopy, backgroundShaderParam.copy(backgroundShaderParam.topMode, iIntValue4, backgroundShaderParam.bottomMode, ArgbEvaluatorCompat.evaluate(f, numValueOf6, (Integer) 0).intValue()), 28));
        viewBlurProxy.applyBlurConfig();
        NotificationBackgroundView notificationBackgroundView5 = this.mBackgroundNormal;
        MetaBallBlurDrawable metaBallBlurDrawableTryGetMetaBallBlurDrawable = NotificationMenuRowProviderKt.tryGetMetaBallBlurDrawable((notificationBackgroundView5 == null || (ext2 = notificationBackgroundView5.getExt()) == null || (viewBlurProxy2 = ext2.getViewBlurProxy()) == null) ? null : viewBlurProxy2.getBlurDrawable(null));
        if (metaBallBlurDrawableTryGetMetaBallBlurDrawable == null) {
            return;
        }
        if (f >= 1.0f) {
            metaBallBlurDrawableTryGetMetaBallBlurDrawable.setMetaColor(0);
            return;
        }
        NotificationBackgroundCustomRowHandler.ContentBgColor contentBgColor2 = this.gradientColors;
        if (contentBgColor2 == null) {
            NotificationBackgroundCustomRowHandler.ContentBgColor data = NotificationBackgroundCustomRowHandler.INSTANCE.parseData(this.entry);
            if (data != null) {
                this.contentColors = data;
                contentBgColor = data;
            }
            if (contentBgColor == null) {
                return;
            } else {
                contentBgColor2 = contentBgColor;
            }
        }
        NotificationBackgroundCustomRowHandler.INSTANCE.applyGradientColorsWithFade(metaBallBlurDrawableTryGetMetaBallBlurDrawable, contentBgColor2, f);
    }

    public final void setLaunchAnimationRunning(boolean z) {
        this.isLaunchAnimationRunning = z;
    }

    public final void setLayoutListener(LayoutListener layoutListener) {
        this.mLayoutListener = layoutListener;
    }

    public final void setMBackgroundNormal(NotificationBackgroundView notificationBackgroundView) {
        this.mBackgroundNormal = notificationBackgroundView;
    }

    public final void setMOverlayBackgroundView(NotificationOverlayBackgroundView notificationOverlayBackgroundView) {
        this.mOverlayBackgroundView = notificationOverlayBackgroundView;
    }

    public final void setMeasuredHeightForGuideTips(int i) {
        setMeasuredDimension(getMeasuredWidth(), i);
    }

    public final void setNewSeedlingView(View view) {
        int i;
        int childCount = getChildCount();
        if (childCount >= 0) {
            i = 0;
            while (true) {
                View childAt = getChildAt(i);
                if (childAt != null) {
                    OplusCustomMenuRow oplusCustomMenuRow = this.menuRow;
                    if (!childAt.equals(oplusCustomMenuRow != null ? oplusCustomMenuRow.getMenuView() : null) && !childAt.equals(this.mBackgroundNormal) && !getGuideTipsController().isGuideTipsChild(childAt)) {
                        break;
                    }
                }
                if (i == childCount) {
                    break;
                } else {
                    i++;
                }
            }
            i = -1;
        } else {
            i = -1;
        }
        if (i >= 0) {
            View childAt2 = getChildAt(i);
            if (this.mTranslateableViews.contains(childAt2)) {
                this.mTranslateableViews.remove(childAt2);
            }
            removeView(childAt2);
        }
        if (view.getParent() != null) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
        }
        addView(view, i);
        this.mTranslateableViews.add(view);
    }

    @Override // com.android.systemui.animation.LaunchableView
    public void setShouldBlockVisibilityChanges(boolean z) {
        this.delegate.setShouldBlockVisibilityChanges(z);
    }

    public final void setSkipNotificationSpotLightForCapture(boolean z) {
        this.skipNotificationSpotLightForCapture = z;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.stack.SwipeableView
    public void setTranslation(float f) {
        invalidate();
        if (this.mDismissUsingRowTranslationX) {
            setTranslationX(f);
        } else {
            setTranslationX(0.0f);
            if (!this.mTranslateableViews.isEmpty()) {
                Iterator<T> it = this.mTranslateableViews.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).setTranslationX(f);
                }
            }
            invalidateOutline();
        }
        OplusCustomMenuRow oplusCustomMenuRow = this.menuRow;
        if (oplusCustomMenuRow == null || oplusCustomMenuRow.getMenuView() == null) {
            return;
        }
        oplusCustomMenuRow.onParentTranslationUpdate(f);
    }

    public final void setTranslationContent(FloatProperty<View> floatProperty) {
        this.translationContent = floatProperty;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        if (ScrimUtil.isLowGaussianLevel(getContext(), false) || getVisibility() != 0 || Math.abs(this.currentTranslationY - f) <= 10.0f) {
            return;
        }
        this.currentTranslationY = f;
        NotificationBackgroundView notificationBackgroundView = this.mBackgroundNormal;
        if (notificationBackgroundView != null) {
            notificationBackgroundView.invalidate();
        }
        if (this.initTranslationY) {
            updateResource(false);
        } else {
            updateResource(true);
            this.initTranslationY = true;
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        this.delegate.setVisibility(i);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean shouldClipToActualHeight() {
        return !this._isExpandAnimationRunning;
    }

    public final boolean shouldSkipAppearAnimation(boolean z, boolean z2) {
        return z || z2 || this._isExpandAnimationRunning || this.isLaunchAnimationRunning || ((NotificationApplyDelayHelperImpl) getNotificationApplyDelayHelper()).animating;
    }

    public final void startScaleAlphaAppearAnimation(boolean z, long j, long j2, boolean z2, final Runnable runnable, final Runnable runnable2, final AnimatorListenerAdapter animatorListenerAdapter) {
        ValueAnimator valueAnimator = this.appearAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.appearAnimator = null;
        if (this.appearAnimationFraction < 0.0f) {
            this.appearAnimationFraction = z ? 0.0f : 1.0f;
        }
        float f = z ? 1.0f : 0.0f;
        ((RowAppearAnimationExImpl) getRowAppearAnimationEx()).getClass();
        if (!z2) {
            j2 = 600;
        }
        long jAbs = (long) (Math.abs(this.appearAnimationFraction - f) * j2);
        if (jAbs < 0) {
            jAbs = 0;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.appearAnimationFraction, f);
        valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        valueAnimatorOfFloat.setDuration(jAbs);
        OplusCustomRow$startScaleAlphaAppearAnimation$animator$1$1 oplusCustomRow$startScaleAlphaAppearAnimation$animator$1$1 = new OplusCustomRow$startScaleAlphaAppearAnimation$animator$1$1();
        oplusCustomRow$startScaleAlphaAppearAnimation$animator$1$1.this$0 = this;
        oplusCustomRow$startScaleAlphaAppearAnimation$animator$1$1.$isAppearing = z;
        oplusCustomRow$startScaleAlphaAppearAnimation$animator$1$1.$isHeadsUpAnimation = z2;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(oplusCustomRow$startScaleAlphaAppearAnimation$animator$1$1);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow$startScaleAlphaAppearAnimation$animator$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                OplusCustomRow oplusCustomRow = this;
                oplusCustomRow.appearAnimationFraction = -1.0f;
                oplusCustomRow.appearAnimator = null;
                this.getRowAppearAnimationEx().resetAppearAnimation(this);
                AnimatorListenerAdapter animatorListenerAdapter2 = animatorListenerAdapter;
                if (animatorListenerAdapter2 != null) {
                    animatorListenerAdapter2.onAnimationCancel(animator);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                OplusCustomRow oplusCustomRow = this;
                oplusCustomRow.appearAnimationFraction = -1.0f;
                oplusCustomRow.appearAnimator = null;
                this.getRowAppearAnimationEx().resetAppearAnimation(this);
                Runnable runnable3 = runnable2;
                if (runnable3 != null) {
                    runnable3.run();
                }
                AnimatorListenerAdapter animatorListenerAdapter2 = animatorListenerAdapter;
                if (animatorListenerAdapter2 != null) {
                    animatorListenerAdapter2.onAnimationEnd(animator);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Runnable runnable3 = runnable;
                if (runnable3 != null) {
                    runnable3.run();
                }
                AnimatorListenerAdapter animatorListenerAdapter2 = animatorListenerAdapter;
                if (animatorListenerAdapter2 != null) {
                    animatorListenerAdapter2.onAnimationStart(animator);
                }
            }
        });
        this.appearAnimator = valueAnimatorOfFloat;
        getRowAppearAnimationEx().doAppearAnimation(z, z2, this.appearAnimationFraction, this);
        Choreographer choreographer = Choreographer.getInstance();
        ChoreographerFrameCallbackC22571 choreographerFrameCallbackC22571 = new ChoreographerFrameCallbackC22571();
        choreographerFrameCallbackC22571.this$0 = this;
        choreographerFrameCallbackC22571.$cachedAnimator = valueAnimatorOfFloat;
        VarHandle.storeStoreFence();
        choreographer.postFrameCallbackDelayed(choreographerFrameCallbackC22571, j);
    }

    public final void updateBaseRoundness() {
        float maxRadius = this.defaultCornerRadius / getMaxRadius();
        SourceType sourceType = BASE_VALUE;
        requestRoundness(maxRadius, maxRadius, sourceType, false);
        OplusExpandableViewEx oplusExpandableViewEx = this.mExpandableViewEx;
        if (oplusExpandableViewEx == null || oplusExpandableViewEx.getAnimationCornerRadius() <= this.defaultCornerRadius || oplusExpandableViewEx.getAnimationCornerRadius() == getTopCornerRadius()) {
            return;
        }
        getRoundableState().setMaxRadius(oplusExpandableViewEx.getAnimationCornerRadius());
        requestRoundness(1.0f, 1.0f, sourceType, false);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void updateRadii(float f, float f2, float[] fArr) {
        super.updateRadii(f, f2, fArr);
    }

    public final void updateResource(boolean z) {
        NotificationBackgroundViewExt ext;
        if (z) {
            this.mNormalColor = getContext().getColor(R.color.custom_background_color);
            NotificationBackgroundView notificationBackgroundView = this.mBackgroundNormal;
            if (notificationBackgroundView != null) {
                notificationBackgroundView.setCustomBackground(SmoothRoundExKt.getSmoothLayerDrawable(getContext(), R.color.custom_background_color));
            }
            NotificationBackgroundView notificationBackgroundView2 = this.mBackgroundNormal;
            if (notificationBackgroundView2 != null && (ext = notificationBackgroundView2.getExt()) != null) {
                ext.init();
            }
            NotificationBackgroundView notificationBackgroundView3 = this.mBackgroundNormal;
            if (notificationBackgroundView3 != null) {
                notificationBackgroundView3.setTint(this.mNormalColor);
            }
            OplusExpandableViewEx oplusExpandableViewEx = this.mExpandableViewEx;
            setImmersiveProgress(oplusExpandableViewEx != null ? oplusExpandableViewEx.getImmersiveProgress() : 0.0f);
        }
        OplusCustomMenuRow oplusCustomMenuRow = this.menuRow;
        if (oplusCustomMenuRow != null) {
            ((NotificationMenuRowExtImpl) oplusCustomMenuRow.mNotificationMenuRowExt).updateResources();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void requestRoundnessReset(SourceType sourceType, boolean z) {
        super.requestRoundnessReset(sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestRoundness(float f, float f2, SourceType sourceType, boolean z) {
        return super.requestRoundness(f, f2, sourceType, z);
    }
}
