package com.oplus.systemui.statusbar.notification.row;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.IndentingPrintWriter;
import android.util.Log;
import android.util.MathUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.notification.stackednotification.NotificationGroupSplitEx;
import com.android.systemui.statusbar.notification.animation.RowAnimationStateEx;
import com.android.systemui.statusbar.notification.animation.ScaleState;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.statusbar.notification.row.OplusExpandableViewEx;
import com.android.systemui.statusbar.notification.row.OplusExpandableViewProxy;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.AnimationFilter;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.android.systemui.statusbar.notification.stack.MediaContainerView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx;
import com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateExKt;
import com.android.systemui.statusbar.phone.ScrimControllerEx;
import com.android.systemui.util.ConvenienceExtensionsKt;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.keyguard.folder.OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.base.radius.SmoothRoundExKt;
import com.oplus.systemui.notification.extbutton.ExtButtonRowDataKt;
import com.oplus.systemui.notification.extbutton.ui.NotificationExtButtonView;
import com.oplus.systemui.notification.lockscreen.base.LockScreenNotificationKotlinExKt;
import com.oplus.systemui.notification.lockscreen.capsule.CapsuleItemView;
import com.oplus.systemui.notification.lockscreen.capsule.utils.ViewExpandKtKt;
import com.oplus.systemui.notification.lockscreen.config.CapsuleConfig;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.notification.row.material.NotificationBlurMode;
import com.oplus.systemui.notification.row.oplusgroup.OplusNotificationChildrenContainer;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplus.systemui.statusbar.notification.animation.RowAnimationStateExImpl;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl;
import com.oplusos.systemui.common.rendercache.RenderBooster;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusExpandableViewExImpl implements OplusExpandableViewEx {
    public static final Companion Companion = new Companion();
    private static final String KEY_SCALE_FOR_TOUCH = "scale_for_touch";
    private static final String TAG = "ExpandableViewExtImpl";
    private final MutableStateFlow _actualHeight;
    public float animationCornerRadius;
    private final AnimationProperties animationProperties;
    public float blurRadio;
    private Pair<? extends View, ? extends View> blurView;
    private Integer cachedIntrinsicHeight;
    public float capsuleProgress;
    public int clipWidth;
    public float colorTransitionProgress;
    private final Context context;
    private Object currentClipWidthSource;
    public float effectedBlurRatio;
    public float groupExpandHeaderAlpha;
    public float groupExpansionProgress;
    public float immersiveProgress;
    public boolean needResetRadius;
    public final boolean oplusStyle;
    private OplusExpandableViewProxy proxy;
    private final Rect proxyScaledRect;
    private View scaleView;
    public int targetClipHeight;
    public int targetClipWidth;
    public int targetShowHeight;
    private final Runnable timeoutRunnable;
    private final Lazy touchScaleAnimator$delegate;
    private ExpandableView view;
    private final Lazy ambientState$delegate = LazyKt__LazyJVMKt.lazy(new OplusExpandableViewExImpl$$ExternalSyntheticLambda0());
    public boolean metaBallDesired = true;
    public float groupExpandContentAlpha = 1.0f;
    private MaterialColorMode materialColorMode = MaterialColorMode.UNINITIATED;
    private NotificationBlurMode notificationBlurMode = NotificationBlurMode.UNINITIATED;
    private final AnimationFilter animationFilter = new AnimationFilter();
    private final Set<Runnable> animationFinishedRunnables = new HashSet();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl$1, reason: invalid class name */
    public final class AnonymousClass1 extends AnimationProperties {
        public /* synthetic */ OplusExpandableViewExImpl this$0;

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public AnimationFilter getAnimationFilter() {
            return this.this$0.animationFilter;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public static final View access$getContextView(Companion companion, ExpandableView expandableView, boolean z) {
            Object obj;
            companion.getClass();
            if (expandableView instanceof CapsuleItemView) {
                return z ? ((CapsuleItemView) expandableView).getContentContainer() : ((CapsuleItemView) expandableView).getBlurView();
            }
            if (expandableView instanceof MediaContainerView) {
                return expandableView.findViewById(R.id.qs_media_controls);
            }
            Iterator<Object> it = ConvenienceExtensionsKt.getChildren(expandableView).iterator();
            int i = 0;
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                View view = (View) next;
                if (i != 0 && (view instanceof ViewGroup) && view.getVisibility() == 0) {
                    obj = next;
                    break;
                }
                i = i2;
            }
            return (View) obj;
        }
    }

    public OplusExpandableViewExImpl(Context context) {
        this.context = context;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.animationProperties = anonymousClass1;
        OplusExpandableViewExImpl$$ExternalSyntheticLambda1 oplusExpandableViewExImpl$$ExternalSyntheticLambda1 = new OplusExpandableViewExImpl$$ExternalSyntheticLambda1();
        oplusExpandableViewExImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.touchScaleAnimator$delegate = LazyKt__LazyJVMKt.lazy(oplusExpandableViewExImpl$$ExternalSyntheticLambda1);
        this.oplusStyle = true;
        this._actualHeight = StateFlowKt.MutableStateFlow(0);
        this.proxyScaledRect = new Rect();
        OplusExpandableViewExImpl$timeoutRunnable$1 oplusExpandableViewExImpl$timeoutRunnable$1 = new OplusExpandableViewExImpl$timeoutRunnable$1();
        oplusExpandableViewExImpl$timeoutRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.timeoutRunnable = oplusExpandableViewExImpl$timeoutRunnable$1;
    }

    public static final void access$runAnimationFinishedRunnables(OplusExpandableViewExImpl oplusExpandableViewExImpl) {
        Iterator<Runnable> it = oplusExpandableViewExImpl.animationFinishedRunnables.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        oplusExpandableViewExImpl.animationFinishedRunnables.clear();
    }

    private final AmbientState getAmbientState() {
        return (AmbientState) this.ambientState$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final COUISpringAnimation getTouchScaleAnimator() {
        return (COUISpringAnimation) this.touchScaleAnimator$delegate.getValue();
    }

    private final void setBlurView(Pair<? extends View, ? extends View> pair) {
        View second;
        View second2;
        RenderBooster renderBooster;
        View second3;
        View first;
        View first2;
        RenderBooster renderBooster2;
        View first3;
        if (Intrinsics.areEqual(this.blurView, pair)) {
            return;
        }
        Pair<? extends View, ? extends View> pair2 = this.blurView;
        if (!Intrinsics.areEqual(pair2 != null ? pair2.getFirst() : null, pair != null ? pair.getFirst() : null)) {
            Pair<? extends View, ? extends View> pair3 = this.blurView;
            if (pair3 != null && (first3 = pair3.getFirst()) != null) {
                setupBlurRadio(0.0f, first3);
            }
            Pair<? extends View, ? extends View> pair4 = this.blurView;
            if (pair4 != null && (first2 = pair4.getFirst()) != null && (renderBooster2 = RenderBooster.Companion.renderBooster(first2)) != null) {
                renderBooster2.requestStop(16);
            }
            if (pair != null && (first = pair.getFirst()) != null) {
                RenderBooster renderBoosterEnsureRenderBooster$default = RenderBooster.Companion.ensureRenderBooster$default(RenderBooster.Companion, first, getView() instanceof ExpandableNotificationRow ? new OplusExpandableViewExImpl$resolveRenderExpensiveView$1(1, OplusExpandableNotificationRowExImpl.Companion, OplusExpandableNotificationRowExImpl.Companion.class, "isRenderExpensiveView", "isRenderExpensiveView(Landroid/view/View;)Z", 0) : null, 1);
                if (renderBoosterEnsureRenderBooster$default != null) {
                    RenderBooster.requestBooster$default(renderBoosterEnsureRenderBooster$default, 16, false, 6);
                }
            }
        }
        Pair<? extends View, ? extends View> pair5 = this.blurView;
        if (!Intrinsics.areEqual(pair5 != null ? pair5.getSecond() : null, pair != null ? pair.getSecond() : null)) {
            Pair<? extends View, ? extends View> pair6 = this.blurView;
            if (pair6 != null && (second3 = pair6.getSecond()) != null) {
                setupBlurRadio(0.0f, second3);
            }
            Pair<? extends View, ? extends View> pair7 = this.blurView;
            if (pair7 != null && (second2 = pair7.getSecond()) != null && (renderBooster = RenderBooster.Companion.renderBooster(second2)) != null) {
                renderBooster.requestStop(16);
            }
            if (pair != null && (second = pair.getSecond()) != null) {
                RenderBooster renderBoosterEnsureRenderBooster$default2 = RenderBooster.Companion.ensureRenderBooster$default(RenderBooster.Companion, second, getView() instanceof ExpandableNotificationRow ? new OplusExpandableViewExImpl$resolveRenderExpensiveView$1(1, OplusExpandableNotificationRowExImpl.Companion, OplusExpandableNotificationRowExImpl.Companion.class, "isRenderExpensiveView", "isRenderExpensiveView(Landroid/view/View;)Z", 0) : null, 1);
                if (renderBoosterEnsureRenderBooster$default2 != null) {
                    RenderBooster.requestBooster$default(renderBoosterEnsureRenderBooster$default2, 16, false, 6);
                }
            }
        }
        this.blurView = pair;
    }

    private final void setScaleView(View view) {
        if (Intrinsics.areEqual(this.scaleView, view)) {
            return;
        }
        View view2 = this.scaleView;
        if (view2 != null) {
            view2.setTranslationY(0.0f);
        }
        View view3 = this.scaleView;
        if (view3 != null) {
            ViewExpandKtKt.setScaleXY(view3, 1.0f, 1.0f);
        }
        this.scaleView = view;
    }

    public static void setupBlurRadio(float f, View view) {
        OplusNotificationChildrenContainer oplusNotificationChildrenContainer = view instanceof OplusNotificationChildrenContainer ? (OplusNotificationChildrenContainer) view : null;
        if (oplusNotificationChildrenContainer != null) {
            oplusNotificationChildrenContainer.setBlurRadio(f);
        } else if (f > 0.0f) {
            view.setRenderEffect(RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP));
        } else {
            view.setRenderEffect(null);
        }
    }

    public static void updateExtButtonScale(ExpandableView expandableView, float f) {
        NotificationExtButtonView attachedNotificationExtButtonView;
        float contentCollapsedHeight;
        boolean z = expandableView instanceof ExpandableNotificationRow;
        ExpandableNotificationRow expandableNotificationRow = z ? (ExpandableNotificationRow) expandableView : null;
        if (expandableNotificationRow == null || (attachedNotificationExtButtonView = ExtButtonRowDataKt.getAttachedNotificationExtButtonView(expandableNotificationRow)) == null || attachedNotificationExtButtonView.getVisibility() != 0) {
            return;
        }
        attachedNotificationExtButtonView.setPivotX((r3.getWidth() / 2.0f) - attachedNotificationExtButtonView.getTranslationX());
        attachedNotificationExtButtonView.setPivotY(0.0f);
        ViewExpandKtKt.setScaleXY(attachedNotificationExtButtonView, 1.0f, 1.0f);
        int width = ((ExpandableNotificationRow) expandableView).getWidth();
        ExpandableNotificationRow expandableNotificationRow2 = z ? (ExpandableNotificationRow) expandableView : null;
        NotificationExtButtonView attachedNotificationExtButtonView2 = expandableNotificationRow2 != null ? ExtButtonRowDataKt.getAttachedNotificationExtButtonView(expandableNotificationRow2) : null;
        if (attachedNotificationExtButtonView2 == null || attachedNotificationExtButtonView2.getVisibility() != 0 || attachedNotificationExtButtonView2.getTranslationY() <= 0.0f) {
            ExpandableNotificationRow expandableNotificationRow3 = z ? (ExpandableNotificationRow) expandableView : null;
            if (expandableNotificationRow3 == null) {
                contentCollapsedHeight = 0.0f;
            } else {
                try {
                    contentCollapsedHeight = expandableNotificationRow3.mIsSummaryWithChildren ? expandableNotificationRow3.getContentCollapsedHeight() : expandableNotificationRow3.getContentIntrinsicHeight();
                } catch (NullPointerException unused) {
                }
            }
        } else {
            contentCollapsedHeight = attachedNotificationExtButtonView2.getTranslationY();
        }
        View viewFindViewById = attachedNotificationExtButtonView.findViewById(R.id.notification_ext_button_content);
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setPivotX(((width / 2.0f) - attachedNotificationExtButtonView.getTranslationX()) - viewFindViewById.getTranslationX());
        viewFindViewById.setPivotY(0.0f);
        ViewExpandKtKt.setScaleXY(viewFindViewById, f, f);
        float f2 = f - 1.0f;
        viewFindViewById.setTranslationY(Math.abs(f2) >= 0.001f ? contentCollapsedHeight * f2 : 0.0f);
        viewFindViewById.invalidate();
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx, com.oplusos.systemui.common.BaseViewBinder
    public /* bridge */ /* synthetic */ void bind(View view) {
        super.bind(view);
    }

    public final boolean canUseTargetShowHeight() {
        ExpandableView view = getView();
        ExpandableNotificationRow expandableNotificationRow = view instanceof ExpandableNotificationRow ? (ExpandableNotificationRow) view : null;
        return expandableNotificationRow != null && expandableNotificationRow.mIsSummaryWithChildren && ((OplusExpandableNotificationRowExImpl) expandableNotificationRow.mRowEx).isChildrenExpandedAnimating() && getAmbientState().isOnKeyguard();
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public boolean childNeedsClipping(View view) {
        if (view.getId() == R.id.notification_ext_button) {
            return true;
        }
        if (getClipWidth() == 0) {
            return false;
        }
        return (view instanceof NotificationContentView) || view.getId() == R.id.oplus_notification_overlay;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void dump(IndentingPrintWriter indentingPrintWriter, String[] strArr) {
        if (getProxy() != null) {
            OplusExpandableViewProxy proxy = getProxy();
            indentingPrintWriter.println("has proxy: " + (proxy != null ? proxy.getProxyName() : null));
        }
        indentingPrintWriter.println("clipWidth: " + getClipWidth());
        indentingPrintWriter.println("effectedBlurRatio: " + this.effectedBlurRatio);
        indentingPrintWriter.println("blurRadio: " + getBlurRadio());
        indentingPrintWriter.println("animationCornerRadius: " + getAnimationCornerRadius());
        indentingPrintWriter.println("capsuleProgress: " + getCapsuleProgress());
        indentingPrintWriter.println("immersiveProgress: " + getImmersiveProgress());
        indentingPrintWriter.println("clipWidth: " + getClipWidth());
        indentingPrintWriter.println("actualClipHeight: " + getActualClipHeight());
        indentingPrintWriter.println("blurView: " + this.blurView);
        indentingPrintWriter.println("scaleView: " + this.scaleView);
        Integer num = this.cachedIntrinsicHeight;
        if (num != null) {
            indentingPrintWriter.println("resetPassCache: " + num);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void executeRunnableAnimationFinish(Runnable runnable) {
        if (getTouchScaleAnimator().mRunning) {
            this.animationFinishedRunnables.add(runnable);
        } else {
            runnable.run();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public int getActualClipHeight() {
        if (getTargetClipHeight() == 0 || getClipWidth() == 0 || getTargetClipWidth() == 0) {
            return 0;
        }
        if (getTargetShowHeight() <= 0 || !canUseTargetShowHeight()) {
            int targetClipHeight = (int) ((getTargetClipHeight() * getClipWidth()) / getTargetClipWidth());
            int targetClipHeight2 = getTargetClipHeight();
            return targetClipHeight > targetClipHeight2 ? targetClipHeight2 : targetClipHeight;
        }
        ExpandableView view = getView();
        int actualHeight = view != null ? view.getActualHeight() : 0;
        int iLerp = actualHeight - ((int) MathUtils.lerp(actualHeight, getTargetShowHeight(), getClipWidth() / getTargetClipWidth()));
        if (iLerp < 0) {
            return 0;
        }
        return iLerp;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public StateFlow getActualHeight() {
        return this._actualHeight;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public float getAnimationCornerRadius() {
        return this.animationCornerRadius;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public float getBlurRadio() {
        return this.blurRadio;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public int getCachedIntrinsicHeight() {
        Integer num = this.cachedIntrinsicHeight;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public float getCapsuleProgress() {
        return this.capsuleProgress;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public int getClipWidth() {
        return this.clipWidth;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public float getColorTransitionProgress() {
        return this.colorTransitionProgress;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public Object getCurrentClipWidthSource() {
        return this.currentClipWidthSource;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public Drawable getCustomBackground(Context context) {
        return SmoothRoundExKt.getSmoothLayerDrawable(context, R.color.notification_material_background_color_compass);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public float getGroupExpandContentAlpha() {
        return this.groupExpandContentAlpha;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public float getGroupExpandHeaderAlpha() {
        return this.groupExpandHeaderAlpha;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public float getGroupExpansionProgress() {
        return this.groupExpansionProgress;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public float getImmersiveProgress() {
        return this.immersiveProgress;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public MaterialColorMode getMaterialColorMode() {
        return this.materialColorMode;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public /* bridge */ /* synthetic */ NotificationBackgroundView getNotificationBackgroundView() {
        return super.getNotificationBackgroundView();
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public NotificationBlurMode getNotificationBlurMode() {
        return this.notificationBlurMode;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public boolean getOplusStyle() {
        return this.oplusStyle;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public OplusExpandableViewProxy getProxy() {
        return this.proxy;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public int getTargetClipHeight() {
        return this.targetClipHeight;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public int getTargetClipWidth() {
        return this.targetClipWidth;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public int getTargetShowHeight() {
        return this.targetShowHeight;
    }

    public final void invalidateResetPassCache(boolean z) {
        List<ExpandableNotificationRow> attachedChildren;
        if (z && this.cachedIntrinsicHeight != null && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Integer num = this.cachedIntrinsicHeight;
            ExpandableView view = getView();
            Log.d("SystemUi--Notification", "ExpandableViewExtImpl-->".concat("invalidateResetPassCache unexpected resetPassCache=" + num + ",key=" + (view != null ? LockScreenNotificationKotlinExKt.getLogKey(view) : null)));
        }
        this.cachedIntrinsicHeight = null;
        ExpandableView view2 = getView();
        if (view2 == null || !(view2 instanceof ExpandableNotificationRow)) {
            return;
        }
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view2;
        if (!expandableNotificationRow.mIsSummaryWithChildren || (attachedChildren = expandableNotificationRow.getAttachedChildren()) == null) {
            return;
        }
        Iterator<T> it = attachedChildren.iterator();
        while (it.hasNext()) {
            OplusExpandableViewEx oplusExpandableViewEx = ((ExpandableNotificationRow) it.next()).mExpandableViewEx;
            if (oplusExpandableViewEx != null) {
                ((OplusExpandableViewExImpl) oplusExpandableViewEx).invalidateResetPassCache(z);
            }
        }
    }

    public final boolean isHasMetaBall() {
        if (this.metaBallDesired && !SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState && !ScrimUtil.isBPAnimLevel(false) && !ScrimUtil.isBAnimLevel(false)) {
            ScrimControllerEx.Companion.getClass();
            if (!ScrimControllerEx.isThirdTheme) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0082  */
    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDispatchTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl.onDispatchTouchEvent(android.view.MotionEvent):void");
    }

    public final void onViewRemoved() {
        setBlurView(null);
        setScaleView(null);
        OplusExpandableViewProxy proxy = getProxy();
        if (proxy != null) {
            proxy.onStackViewRemoved();
        }
        setProxy(null);
    }

    public final void processAnimationToViewOrigin() {
        ExpandableView view;
        NotificationStackScrollLayout view2;
        this.animationFilter.reset();
        AnimationFilter animationFilter = this.animationFilter;
        animationFilter.animateTopInset = true;
        animationFilter.animateY = true;
        animationFilter.animateZ = true;
        animationFilter.animateAlpha = true;
        animationFilter.animateHeight = true;
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = (NotificationStackScrollLayoutController) Dependency.sDependency.getDependencyInner(NotificationStackScrollLayoutController.class);
        if ((notificationStackScrollLayoutController == null || (view2 = notificationStackScrollLayoutController.getView()) == null || !view2.mExpandingNotification) && (view = getView()) != null) {
            view.getViewState().clipBottomAmount = view.getClipBottomAmount();
            view.getViewState().animateTo(view, this.animationProperties);
        }
    }

    public final void putCachedIntrinsicHeight(int i) {
        if (getView() instanceof ExpandableNotificationRow) {
            this.cachedIntrinsicHeight = Integer.valueOf(i);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void resetTouchScaleImmediately(String str) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("resetTouchScaleImmediately ", str, "ExpandableViewExtImpl-->", "SystemUi--Notification");
        }
        if (getTouchScaleAnimator().mRunning) {
            getTouchScaleAnimator().cancel();
        }
        ExpandableView view = getView();
        if (view != null) {
            if (isHasMetaBall()) {
                ((RowAnimationStateExImpl) view.getViewState().mExpandableViewStateEx.getRowAnimationStateEx()).requestClipWidth("clip_width_touch_scale", 0);
                if (getProxy() == null) {
                    view.getViewState().applyToView(view);
                    return;
                }
                return;
            }
            RowAnimationStateEx rowAnimationStateEx = OplusExpandableViewStateExKt.getRowAnimationStateEx(view);
            if (rowAnimationStateEx != null) {
                ((RowAnimationStateExImpl) rowAnimationStateEx).requestRowScale(KEY_SCALE_FOR_TOUCH, ScaleState.Companion.invoke(1.0f));
            }
            processAnimationToViewOrigin();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void resetViewState(ExpandableViewState expandableViewState) {
        MaterialColorMode materialColorMode;
        NotificationBlurMode notificationBlurMode;
        OplusExpandableViewEx oplusExpandableViewEx;
        OplusExpandableViewEx oplusExpandableViewEx2;
        expandableViewState.mExpandableViewStateEx.setClipWidth(0);
        expandableViewState.mExpandableViewStateEx.setBlurRadio(0.0f);
        expandableViewState.mExpandableViewStateEx.setAnimationCornerRadius(0.0f);
        expandableViewState.mExpandableViewStateEx.setNotGoneIndexWithOutChildren(-1);
        expandableViewState.mExpandableViewStateEx.setCapsuleProgress(0.0f);
        expandableViewState.mExpandableViewStateEx.setImmersiveProgress(0.0f);
        expandableViewState.mExpandableViewStateEx.setGroupExpansionProgress(0.0f);
        expandableViewState.mExpandableViewStateEx.setGroupExpandHeaderAlpha(0.0f);
        expandableViewState.mExpandableViewStateEx.setGroupExpandContentAlpha(1.0f);
        ((RowAnimationStateExImpl) expandableViewState.mExpandableViewStateEx.getRowAnimationStateEx()).requestRowScale(NotificationGroupSplitEx.KEY_GROUPED_NOTIFICATION_EXPANDING, ScaleState.Companion.getINVALID());
        OplusExpandableViewStateEx oplusExpandableViewStateEx = expandableViewState.mExpandableViewStateEx;
        ExpandableView view = getView();
        if (view == null || (oplusExpandableViewEx2 = view.mExpandableViewEx) == null || (materialColorMode = oplusExpandableViewEx2.getMaterialColorMode()) == null) {
            materialColorMode = MaterialColorMode.UNINITIATED;
        }
        oplusExpandableViewStateEx.setMaterialColorMode(materialColorMode);
        OplusExpandableViewStateEx oplusExpandableViewStateEx2 = expandableViewState.mExpandableViewStateEx;
        ExpandableView view2 = getView();
        if (view2 == null || (oplusExpandableViewEx = view2.mExpandableViewEx) == null || (notificationBlurMode = oplusExpandableViewEx.getNotificationBlurMode()) == null) {
            notificationBlurMode = NotificationBlurMode.UNINITIATED;
        }
        oplusExpandableViewStateEx2.setNotificationBlurMode(notificationBlurMode);
    }

    public final Rect scaleClipRectForProxy(float f, float f2, Rect rect) {
        ExpandableView view;
        if ((f == 1.0f && f2 == 1.0f) || (view = getView()) == null) {
            return rect;
        }
        float pivotX = view.getPivotX();
        float pivotY = view.getPivotY();
        this.proxyScaledRect.set((int) DrawerArrowDrawable$$ExternalSyntheticOutline0.m(rect.left, pivotX, f, pivotX), (int) DrawerArrowDrawable$$ExternalSyntheticOutline0.m(rect.top, pivotY, f2, pivotY), (int) DrawerArrowDrawable$$ExternalSyntheticOutline0.m(rect.right, pivotX, f, pivotX), (int) DrawerArrowDrawable$$ExternalSyntheticOutline0.m(rect.bottom, pivotY, f2, pivotY));
        return this.proxyScaledRect;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setActualHeight(int i) {
        this._actualHeight.setValue(Integer.valueOf(i));
        updateContentScaleAndTranslationY(getClipWidth(), i - getActualClipHeight());
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setAlpha(float f) {
        OplusExpandableViewProxy proxy = getProxy();
        if (proxy != null) {
            proxy.setAlpha(f);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setAnimationCornerRadius(float f) {
        this.animationCornerRadius = f;
        ExpandableView view = getView();
        if (view == null) {
            view = null;
        }
        if (view == null || (view instanceof CapsuleItemView)) {
            return;
        }
        int cardRadius = CapsuleConfig.INSTANCE.getCardRadius();
        int clipTopAmount = view.getClipTopAmount();
        int actualClipHeight = getActualClipHeight();
        int actualHeight = view.getActualHeight();
        if (actualClipHeight == 0) {
            actualClipHeight = view.getClipBottomAmount();
        }
        int i = actualHeight - actualClipHeight;
        if (i < clipTopAmount) {
            i = clipTopAmount;
        }
        int minimumHeightForClipping = view.getMinimumHeightForClipping();
        if (i < minimumHeightForClipping) {
            i = minimumHeightForClipping;
        }
        int i2 = i - clipTopAmount;
        if (i2 <= 0) {
            i2 = cardRadius * 3;
        }
        float f2 = cardRadius;
        if (f >= f2) {
            f2 = f;
        }
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f2, 0.0f, i2 / 3.0f);
        this.needResetRadius = fCoerceIn < f;
        view.getRoundableState().setMaxRadius(fCoerceIn);
        OplusExpandableViewProxy proxy = getProxy();
        if (proxy != null) {
            proxy.setTopRadius(fCoerceIn);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setBlurRadio(float f) {
        this.blurRadio = f;
        ExpandableView view = getView();
        if ((view == null || view.getVisibility() != 0) && f != 0.0f) {
            return;
        }
        if (Math.abs(f - this.effectedBlurRatio) > 2.0f || f == 0.0f) {
            this.effectedBlurRatio = f;
            if (f <= 2.0f) {
                setBlurView(null);
                return;
            }
            ExpandableView view2 = getView();
            if (view2 != null) {
                View viewAccess$getContextView = Companion.access$getContextView(Companion, view2, false);
                View viewFindViewById = view2.findViewById(R.id.oplus_notification_overlay_text);
                if (viewAccess$getContextView != null) {
                    setupBlurRadio(f, viewAccess$getContextView);
                }
                if (viewFindViewById != null) {
                    setupBlurRadio(f, viewFindViewById);
                }
                Pair<? extends View, ? extends View> pair = this.blurView;
                if (Intrinsics.areEqual(viewAccess$getContextView, pair != null ? pair.getFirst() : null)) {
                    Pair<? extends View, ? extends View> pair2 = this.blurView;
                    if (Intrinsics.areEqual(viewFindViewById, pair2 != null ? pair2.getSecond() : null)) {
                        return;
                    }
                }
                setBlurView(new Pair<>(viewAccess$getContextView, viewFindViewById));
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setCapsuleProgress(float f) {
        if (this.capsuleProgress == f) {
            return;
        }
        this.capsuleProgress = f;
        OplusExpandableViewProxy proxy = getProxy();
        if (proxy != null) {
            proxy.setCapsuleProgress(f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004e  */
    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setClipWidth(int r8) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl.setClipWidth(int):void");
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setColorTransitionProgress(float f) {
        this.colorTransitionProgress = f;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setCurrentClipWidthSource(Object obj) {
        if (Intrinsics.areEqual(this.currentClipWidthSource, obj)) {
            return;
        }
        this.currentClipWidthSource = obj;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0.m("set currentClipWidthSource to ", obj, "ExpandableViewExtImpl-->", "SystemUi--Notification");
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setGroupExpandContentAlpha(float f) {
        this.groupExpandContentAlpha = f;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setGroupExpandHeaderAlpha(float f) {
        this.groupExpandHeaderAlpha = f;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setGroupExpansionProgress(float f) {
        this.groupExpansionProgress = f;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setHasMetaBall(boolean z) {
        this.metaBallDesired = z;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setImmersiveProgress(float f) {
        if (this.immersiveProgress == f) {
            return;
        }
        this.immersiveProgress = f;
        ExpandableView view = getView();
        OplusCustomRow oplusCustomRow = view instanceof OplusCustomRow ? (OplusCustomRow) view : null;
        if (oplusCustomRow != null) {
            oplusCustomRow.setImmersiveProgress(f);
        }
        OplusExpandableViewProxy proxy = getProxy();
        if (proxy != null) {
            proxy.setImmersiveProgress(f);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setMaterialColorMode(MaterialColorMode materialColorMode) {
        this.materialColorMode = materialColorMode;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setNotificationBlurMode(NotificationBlurMode notificationBlurMode) {
        this.notificationBlurMode = notificationBlurMode;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setProxy(OplusExpandableViewProxy oplusExpandableViewProxy) {
        this.proxy = oplusExpandableViewProxy;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setTargetClipHeight(int i) {
        this.targetClipHeight = i;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setTargetClipWidth(int i) {
        this.targetClipWidth = i;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setTargetShowHeight(int i) {
        this.targetShowHeight = i;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setTranslationY(float f) {
        OplusExpandableViewProxy proxy = getProxy();
        if (proxy != null) {
            ExpandableView view = getView();
            if (view != null) {
                f += view.getPivotY() * (1.0f - view.getScaleY());
            }
            proxy.setTranslationY(f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateClipping() {
        /*
            r8 = this;
            com.android.systemui.statusbar.notification.row.ExpandableView r0 = r8.getView()
            if (r0 == 0) goto Lfd
            int r1 = r0.getClipTopAmount()
            int r2 = r8.getActualClipHeight()
            int r3 = r0.getActualHeight()
            if (r2 == 0) goto L15
            goto L19
        L15:
            int r2 = r0.getClipBottomAmount()
        L19:
            int r3 = r3 - r2
            if (r3 >= r1) goto L1d
            r3 = r1
        L1d:
            int r2 = r0.getMinimumHeightForClipping()
            if (r3 >= r2) goto L24
            r3 = r2
        L24:
            float r2 = r0.getExtraWidthForClipping()
            r4 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r4
            int r2 = (int) r2
            boolean r4 = r0 instanceof com.android.systemui.statusbar.notification.row.ExpandableNotificationRow
            if (r4 == 0) goto L43
            r4 = r0
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r4 = (com.android.systemui.statusbar.notification.row.ExpandableNotificationRow) r4
            boolean r5 = r4.mIsSummaryWithChildren
            if (r5 == 0) goto L43
            boolean r4 = r4.isGroupExpanded()
            if (r4 == 0) goto L43
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = 2147483647(0x7fffffff, float:NaN)
            goto L9f
        L43:
            java.lang.Object r4 = r8.getCurrentClipWidthSource()
            java.lang.String r5 = "clip_width_touch_scale"
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            r6 = 1
            if (r4 == 0) goto L6b
            android.content.Context r4 = r8.context
            android.content.res.Resources r4 = r4.getResources()
            if (r4 == 0) goto L65
            android.content.res.Configuration r4 = r4.getConfiguration()
            if (r4 == 0) goto L65
            int r4 = r4.getLayoutDirection()
            if (r4 != r6) goto L65
            goto L6b
        L65:
            int r4 = r0.getWidth()
            int r4 = r4 + r2
            goto L77
        L6b:
            int r4 = r0.getWidth()
            int r4 = r4 + r2
            int r7 = r8.getClipWidth()
            int r7 = r7 / 2
            int r4 = r4 - r7
        L77:
            java.lang.Object r7 = r8.getCurrentClipWidthSource()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r5)
            if (r5 == 0) goto L97
            android.content.Context r5 = r8.context
            android.content.res.Resources r5 = r5.getResources()
            if (r5 == 0) goto L97
            android.content.res.Configuration r5 = r5.getConfiguration()
            if (r5 == 0) goto L97
            int r5 = r5.getLayoutDirection()
            if (r5 != r6) goto L97
            r2 = 0
            goto L9f
        L97:
            int r5 = r8.getClipWidth()
            int r5 = r5 / 2
            int r5 = r5 - r2
            r2 = r5
        L9f:
            if (r3 != r1) goto Ld6
            android.graphics.Rect r5 = r0.getClipBounds()
            if (r5 == 0) goto Ld6
            android.graphics.Rect r5 = r0.getClipRect()
            int r5 = r5.bottom
            android.graphics.Rect r6 = r0.getClipRect()
            int r6 = r6.top
            if (r5 != r6) goto Ld6
            android.graphics.Rect r5 = r0.getClipRect()
            r5.set(r2, r1, r4, r3)
            com.android.systemui.statusbar.notification.row.OplusExpandableViewProxy r1 = r8.getProxy()
            if (r1 == 0) goto Lfd
            android.graphics.Rect r2 = r0.getClipRect()
            float r3 = r0.getScaleX()
            float r0 = r0.getScaleY()
            android.graphics.Rect r8 = r8.scaleClipRectForProxy(r3, r0, r2)
            r1.setClipRect(r8)
            return
        Ld6:
            android.graphics.Rect r5 = r0.getClipRect()
            r5.set(r2, r1, r4, r3)
            com.android.systemui.statusbar.notification.row.OplusExpandableViewProxy r1 = r8.getProxy()
            if (r1 == 0) goto Lf6
            android.graphics.Rect r2 = r0.getClipRect()
            float r3 = r0.getScaleX()
            float r4 = r0.getScaleY()
            android.graphics.Rect r8 = r8.scaleClipRectForProxy(r3, r4, r2)
            r1.setClipRect(r8)
        Lf6:
            android.graphics.Rect r8 = r0.getClipRect()
            r0.setClipBounds(r8)
        Lfd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl.updateClipping():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0016, code lost:
    
        if (r7 >= (r1 != null ? r1.getIntrinsicHeight() : 0)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateContentScaleAndTranslationY(int r6, int r7) {
        /*
            r5 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            if (r6 != 0) goto L26
            int r1 = r5.getActualClipHeight()
            if (r1 == 0) goto L18
            com.android.systemui.statusbar.notification.row.ExpandableView r1 = r5.getView()
            if (r1 == 0) goto L15
            int r1 = r1.getIntrinsicHeight()
            goto L16
        L15:
            r1 = 0
        L16:
            if (r7 < r1) goto L26
        L18:
            com.android.systemui.statusbar.notification.row.ExpandableView r6 = r5.getView()
            if (r6 == 0) goto L21
            updateExtButtonScale(r6, r0)
        L21:
            r6 = 0
            r5.setScaleView(r6)
            return
        L26:
            java.lang.Object r7 = r5.getCurrentClipWidthSource()
            java.lang.String r1 = "clip_width_touch_scale"
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r1)
            java.lang.String r1 = "SystemUi--Notification"
            java.lang.String r2 = "Notification"
            if (r7 == 0) goto L48
            boolean r5 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r5 == 0) goto Ld4
            boolean r5 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
            if (r5 == 0) goto Ld4
            java.lang.String r5 = "ExpandableViewExtImpl-->updateContentScaleAndTranslationY return"
            android.util.Log.d(r1, r5)
            return
        L48:
            com.android.systemui.statusbar.notification.row.ExpandableView r7 = r5.getView()
            if (r7 == 0) goto Ld4
            com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl$Companion r3 = com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl.Companion
            r4 = 1
            android.view.View r3 = com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl.Companion.access$getContextView(r3, r7, r4)
            r5.setScaleView(r3)
            if (r3 != 0) goto L5c
            goto Ld4
        L5c:
            int r4 = r7.getIntrinsicHeight()
            if (r4 > 0) goto L7b
            boolean r5 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r5 == 0) goto Ld4
            boolean r5 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
            if (r5 == 0) goto Ld4
            java.lang.String r5 = com.oplus.systemui.notification.lockscreen.base.LockScreenNotificationKotlinExKt.getLogKey(r7)
            java.lang.String r6 = "updateContentScaleAndTranslationY intrinsicHeight=0, key="
            java.lang.String r7 = "ExpandableViewExtImpl-->"
            com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(r6, r5, r7, r1)
            return
        L7b:
            int r1 = r7.getWidth()
            float r1 = (float) r1
            float r6 = (float) r6
            float r1 = r1 - r6
            int r6 = r7.getWidth()
            float r6 = (float) r6
            float r1 = r1 / r6
            int r6 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r6 <= 0) goto L8d
            goto L8e
        L8d:
            r0 = r1
        L8e:
            updateExtButtonScale(r7, r0)
            int r6 = r3.getId()
            r1 = 2131364405(0x7f0a0a35, float:1.8348646E38)
            r2 = 1073741824(0x40000000, float:2.0)
            r4 = 0
            if (r6 != r1) goto La1
            r3.setPivotY(r4)
            goto Lc8
        La1:
            int r6 = r5.getTargetShowHeight()
            if (r6 <= 0) goto Laf
            boolean r6 = r5.canUseTargetShowHeight()
            if (r6 == 0) goto Laf
            r5 = r4
            goto Lc2
        Laf:
            int r6 = r7.getActualHeight()
            int r5 = r5.getActualClipHeight()
            int r6 = r6 - r5
            float r5 = (float) r6
            int r6 = r7.getIntrinsicHeight()
            float r6 = (float) r6
            float r5 = androidx.compose.material3.carousel.KeylinesKt$$ExternalSyntheticOutline0.m(r6, r0, r5, r2)
        Lc2:
            r3.setTranslationY(r5)
            r3.setPivotY(r4)
        Lc8:
            int r5 = r7.getWidth()
            float r5 = (float) r5
            float r5 = r5 / r2
            r3.setPivotX(r5)
            com.oplus.systemui.notification.lockscreen.capsule.utils.ViewExpandKtKt.setScaleXY(r3, r0, r0)
        Ld4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl.updateContentScaleAndTranslationY(int, int):void");
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx, com.oplusos.systemui.common.BaseViewBinder
    public ExpandableView getView() {
        return this.view;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableViewEx, com.oplusos.systemui.common.BaseViewBinder
    public void setView(ExpandableView expandableView) {
        this.view = expandableView;
    }
}
