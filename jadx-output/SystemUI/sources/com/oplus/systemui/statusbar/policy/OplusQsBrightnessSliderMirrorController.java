package com.oplus.systemui.statusbar.policy;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.window.embedding.EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.SegmentHaptics$SpringTension$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.qs.brightness.BrightnessSliderController;
import com.android.systemui.qs.brightness.IBrightnessSliderController;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.statusbar.NotificationShadeDepthController;
import com.android.systemui.util.SeparateModeHelper;
import com.oplus.graphics.OplusPath;
import com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout;
import com.oplus.systemui.qs.base.seek.OplusQsVerticalSeekBar;
import com.oplus.systemui.qs.base.spotlight.SharedSpotLightEffect;
import com.oplus.systemui.qs.base.tile.PressFeedbackHelper;
import com.oplus.systemui.statusbar.policy.OplusQsBrightnessSliderMirrorController;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQsBrightnessSliderMirrorController extends OplusBrightnessMirrorController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQsBrightnessSliderMirrorController";
    private final int[] originInt2Cache;
    private final ViewTreeObserver.OnPreDrawListener originPreDrawListener;
    public int originalHeight;
    public int originalWidth;
    private final OplusQsBrightnessSliderMirrorController$preDrawListener$1 preDrawListener;
    private final Lazy separateNotificationAndQSEx$delegate;
    private final Lazy shadowConfig$delegate;
    private PressFeedbackHelper.QsTilePressFeedback tilePressFeedback;
    private final OplusQsBrightnessSliderMirrorController$viewOutlineProvider$1 viewOutlineProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class OutlineShadowConfig {
        private final OplusPath oplusPath;
        private final Path path;
        public float radius;
        private final Rect rect;
        private final Rect sliderBackgroundRect;
        public float weight;

        public OutlineShadowConfig(Path path, OplusPath oplusPath, Rect rect, Rect rect2, float f, float f2) {
            this.path = path;
            this.oplusPath = oplusPath;
            this.rect = rect;
            this.sliderBackgroundRect = rect2;
            this.radius = f;
            this.weight = f2;
        }

        public final Path component1() {
            return this.path;
        }

        public final OplusPath component2() {
            return this.oplusPath;
        }

        public final Rect component3() {
            return this.rect;
        }

        public final Rect component4() {
            return this.sliderBackgroundRect;
        }

        public final OutlineShadowConfig copy(Path path, OplusPath oplusPath, Rect rect, Rect rect2, float f, float f2) {
            return new OutlineShadowConfig(path, oplusPath, rect, rect2, f, f2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OutlineShadowConfig)) {
                return false;
            }
            OutlineShadowConfig outlineShadowConfig = (OutlineShadowConfig) obj;
            return Intrinsics.areEqual(this.path, outlineShadowConfig.path) && Intrinsics.areEqual(this.oplusPath, outlineShadowConfig.oplusPath) && Intrinsics.areEqual(this.rect, outlineShadowConfig.rect) && Intrinsics.areEqual(this.sliderBackgroundRect, outlineShadowConfig.sliderBackgroundRect) && Float.compare(this.radius, outlineShadowConfig.radius) == 0 && Float.compare(this.weight, outlineShadowConfig.weight) == 0;
        }

        public final OplusPath getOplusPath() {
            return this.oplusPath;
        }

        public final Path getPath() {
            return this.path;
        }

        public final float getRadius() {
            return this.radius;
        }

        public final Rect getRect() {
            return this.rect;
        }

        public final Rect getSliderBackgroundRect() {
            return this.sliderBackgroundRect;
        }

        public final float getWeight() {
            return this.weight;
        }

        public final int hashCode() {
            return Float.hashCode(this.weight) + ChangeSize$$ExternalSyntheticOutline0.m(this.radius, EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0.m(this.sliderBackgroundRect, EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0.m(this.rect, (this.oplusPath.hashCode() + (this.path.hashCode() * 31)) * 31, 31), 31), 31);
        }

        public final void setRadius(float f) {
            this.radius = f;
        }

        public final void setWeight(float f) {
            this.weight = f;
        }

        public String toString() {
            Path path = this.path;
            OplusPath oplusPath = this.oplusPath;
            Rect rect = this.rect;
            Rect rect2 = this.sliderBackgroundRect;
            float f = this.radius;
            float f2 = this.weight;
            StringBuilder sb = new StringBuilder("OutlineShadowConfig(path=");
            sb.append(path);
            sb.append(", oplusPath=");
            sb.append(oplusPath);
            sb.append(", rect=");
            sb.append(rect);
            sb.append(", sliderBackgroundRect=");
            sb.append(rect2);
            sb.append(", radius=");
            return SegmentHaptics$SpringTension$$ExternalSyntheticOutline0.m(sb, f, ", weight=", f2, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.policy.OplusQsBrightnessSliderMirrorController$reinflate$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements View.OnLayoutChangeListener {
        public /* synthetic */ OplusQsBrightnessSliderMirrorController this$0;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            LogUtil.i$default(LogUtil.TAG_QS, OplusQsBrightnessSliderMirrorController.TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i2, "onLayoutChange left:", " top:"), null, 8);
            View originView = this.this$0.getOriginView();
            if (originView != null) {
                this.this$0.updateOriginCacheAndMirror(originView);
            }
            this.this$0.mBrightnessMirror.removeOnLayoutChangeListener(this);
        }
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [com.oplus.systemui.statusbar.policy.OplusQsBrightnessSliderMirrorController$viewOutlineProvider$1] */
    public OplusQsBrightnessSliderMirrorController(NotificationShadeWindowView notificationShadeWindowView, ShadeViewController shadeViewController, NotificationShadeDepthController notificationShadeDepthController, BrightnessSliderController.Factory factory, Consumer<Boolean> consumer) {
        super(notificationShadeWindowView, shadeViewController, notificationShadeDepthController, factory, consumer);
        this.tilePressFeedback = new PressFeedbackHelper.QsTilePressFeedback(this.mBrightnessMirror);
        this.originalWidth = -1;
        this.originalHeight = -1;
        final int i = 0;
        this.shadowConfig$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.statusbar.policy.OplusQsBrightnessSliderMirrorController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        Path path = new Path();
                        return new OplusQsBrightnessSliderMirrorController.OutlineShadowConfig(path, new OplusPath(path), new Rect(), new Rect(), 0.0f, 0.0f);
                    default:
                        return (OplusSeparateNotificationAndQSEx) DependencyEx.sDependency.getDependency(OplusSeparateNotificationAndQSEx.class);
                }
            }
        });
        this.originInt2Cache = new int[2];
        final int i2 = 1;
        this.separateNotificationAndQSEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.statusbar.policy.OplusQsBrightnessSliderMirrorController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        Path path = new Path();
                        return new OplusQsBrightnessSliderMirrorController.OutlineShadowConfig(path, new OplusPath(path), new Rect(), new Rect(), 0.0f, 0.0f);
                    default:
                        return (OplusSeparateNotificationAndQSEx) DependencyEx.sDependency.getDependency(OplusSeparateNotificationAndQSEx.class);
                }
            }
        });
        this.viewOutlineProvider = new ViewOutlineProvider() { // from class: com.oplus.systemui.statusbar.policy.OplusQsBrightnessSliderMirrorController$viewOutlineProvider$1
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                LogUtil.i$default(LogUtil.TAG_QS, "OplusQsBrightnessSliderMirrorController", "getOutline: outlineRect = " + this.this$0.getShadowConfig().getRect() + ", outlineRadius = " + this.this$0.getShadowConfig().getRadius() + ", outlineWeight = " + this.this$0.getShadowConfig().getWeight(), null, 8);
                float weight = this.this$0.getShadowConfig().getWeight();
                OplusQsBrightnessSliderMirrorController oplusQsBrightnessSliderMirrorController = this.this$0;
                if (weight == 0.0f) {
                    outline.setRoundRect(oplusQsBrightnessSliderMirrorController.getShadowConfig().getRect(), this.this$0.getShadowConfig().getRadius());
                } else {
                    Rect rect = oplusQsBrightnessSliderMirrorController.getShadowConfig().getRect();
                    this.this$0.getShadowConfig().getPath().rewind();
                    this.this$0.getShadowConfig().getOplusPath().addSmoothRoundRect(rect.left, rect.top, rect.right, rect.bottom, this.this$0.getShadowConfig().getRadius(), this.this$0.getShadowConfig().getRadius(), this.this$0.getShadowConfig().getWeight(), Path.Direction.CCW);
                    outline.setPath(this.this$0.getShadowConfig().getPath());
                }
                outline.setAlpha(0.9f);
            }
        };
        OplusQsBrightnessSliderMirrorController$preDrawListener$1 oplusQsBrightnessSliderMirrorController$preDrawListener$1 = new OplusQsBrightnessSliderMirrorController$preDrawListener$1();
        oplusQsBrightnessSliderMirrorController$preDrawListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.preDrawListener = oplusQsBrightnessSliderMirrorController$preDrawListener$1;
        OplusQsBrightnessSliderMirrorController$originPreDrawListener$1 oplusQsBrightnessSliderMirrorController$originPreDrawListener$1 = new OplusQsBrightnessSliderMirrorController$originPreDrawListener$1();
        oplusQsBrightnessSliderMirrorController$originPreDrawListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.originPreDrawListener = oplusQsBrightnessSliderMirrorController$originPreDrawListener$1;
    }

    public static final boolean access$isQSPanelHiddenByAlpha(OplusQsBrightnessSliderMirrorController oplusQsBrightnessSliderMirrorController) {
        View view;
        if (SeparateModeHelper.INSTANCE.getSeparateMode()) {
            view = oplusQsBrightnessSliderMirrorController.getSeparateNotificationAndQSEx().getQSPanelView();
        } else {
            ShadeViewController shadeViewController = oplusQsBrightnessSliderMirrorController.mNotificationPanel;
            NotificationPanelViewController notificationPanelViewController = shadeViewController instanceof NotificationPanelViewController ? (NotificationPanelViewController) shadeViewController : null;
            view = notificationPanelViewController != null ? notificationPanelViewController.getView() : null;
        }
        if (view == null) {
            return false;
        }
        return view.getAlpha() == 0.0f || view.getTransitionAlpha() == 0.0f;
    }

    private final OplusSeparateNotificationAndQSEx getSeparateNotificationAndQSEx() {
        return (OplusSeparateNotificationAndQSEx) this.separateNotificationAndQSEx$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OutlineShadowConfig getShadowConfig() {
        return (OutlineShadowConfig) this.shadowConfig$delegate.getValue();
    }

    public static void setSize(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams;
        boolean z;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        boolean z2 = true;
        if (i != layoutParams.width) {
            layoutParams.width = i;
            z = true;
        } else {
            z = false;
        }
        if (i2 != layoutParams.height) {
            layoutParams.height = i2;
        } else {
            z2 = z;
        }
        if (z2) {
            view.setLayoutParams(layoutParams);
        }
    }

    @Override // com.oplus.systemui.statusbar.policy.OplusBrightnessMirrorController, com.android.systemui.qs.brightness.BrightnessMirrorController
    public final void handleMirrorInvisible() {
        View originView = getOriginView();
        if (originView != null) {
            ViewTreeObserver viewTreeObserver = originView.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.originPreDrawListener);
            }
        }
        super.handleMirrorInvisible();
    }

    @Override // com.oplus.systemui.statusbar.policy.OplusBrightnessMirrorController
    public final void onMirrorHide() {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "onMirrorHide: ", null, 8);
        this.mBrightnessMirror.setOutlineProvider(null);
        this.mBrightnessMirror.setClipToOutline(false);
        this.mBrightnessMirror.getViewTreeObserver().removeOnPreDrawListener(this.preDrawListener);
        IBrightnessSliderController iBrightnessSliderController = this.mToggleSliderController;
        KeyEvent.Callback view = iBrightnessSliderController != null ? iBrightnessSliderController.getView() : null;
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = view instanceof OplusQsBaseToggleSliderLayout ? (OplusQsBaseToggleSliderLayout) view : null;
        if (oplusQsBaseToggleSliderLayout != null) {
            oplusQsBaseToggleSliderLayout.showSeekBarBackgroundStroke(false);
        }
    }

    @Override // com.oplus.systemui.statusbar.policy.OplusBrightnessMirrorController
    public final void onMirrorShow() {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "onMirrorShow", null, 8);
        this.mBrightnessMirror.setClipToOutline(false);
        this.mBrightnessMirror.setOutlineProvider(this.viewOutlineProvider);
        getShadowConfig().getRect().setEmpty();
        getShadowConfig().getSliderBackgroundRect().setEmpty();
        this.mBrightnessMirror.getViewTreeObserver().removeOnPreDrawListener(this.preDrawListener);
        this.mBrightnessMirror.getViewTreeObserver().addOnPreDrawListener(this.preDrawListener);
        IBrightnessSliderController iBrightnessSliderController = this.mToggleSliderController;
        KeyEvent.Callback view = iBrightnessSliderController != null ? iBrightnessSliderController.getView() : null;
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = view instanceof OplusQsBaseToggleSliderLayout ? (OplusQsBaseToggleSliderLayout) view : null;
        if (oplusQsBaseToggleSliderLayout != null) {
            oplusQsBaseToggleSliderLayout.showSeekBarBackgroundStroke(true);
        }
    }

    public final void onSliderTouchEvent(MotionEvent motionEvent) {
        OplusQsVerticalSeekBar slider;
        IBrightnessSliderController iBrightnessSliderController = this.mToggleSliderController;
        View view = iBrightnessSliderController != null ? iBrightnessSliderController.getView() : null;
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = view instanceof OplusQsBaseToggleSliderLayout ? (OplusQsBaseToggleSliderLayout) view : null;
        if (oplusQsBaseToggleSliderLayout == null || (slider = oplusQsBaseToggleSliderLayout.getSlider()) == null) {
            return;
        }
        SharedSpotLightEffect.onTouchEvent(slider, motionEvent);
    }

    @Override // com.android.systemui.qs.brightness.BrightnessMirrorController
    public final void reinflate() throws Resources.NotFoundException {
        super.reinflate();
        FrameLayout frameLayout = this.mBrightnessMirror;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        frameLayout.addOnLayoutChangeListener(anonymousClass1);
        this.tilePressFeedback = new PressFeedbackHelper.QsTilePressFeedback(this.mBrightnessMirror);
    }

    @Override // com.oplus.systemui.statusbar.policy.OplusBrightnessMirrorController, com.android.systemui.qs.brightness.BrightnessMirrorController, com.android.systemui.qs.brightness.MirrorController
    public void setLocationAndSize(View view) {
        View originView = getOriginView();
        if (originView != null) {
            ViewTreeObserver viewTreeObserver = originView.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.originPreDrawListener);
            }
        }
        setOriginView(view);
        ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
        if (viewTreeObserver2.isAlive()) {
            viewTreeObserver2.addOnPreDrawListener(this.originPreDrawListener);
        }
        view.getLocationInWindow(this.originInt2Cache);
        setMirrorTranslationAndSize();
    }

    @Override // com.oplus.systemui.statusbar.policy.OplusBrightnessMirrorController, com.android.systemui.qs.brightness.BrightnessMirrorController
    public IBrightnessSliderController setMirrorLayout() throws Resources.NotFoundException {
        IBrightnessSliderController iBrightnessSliderControllerCreate = this.mToggleSliderFactory.create(this.mBrightnessMirror.getContext(), this.mBrightnessMirror);
        iBrightnessSliderControllerCreate.setIsMirror(true);
        iBrightnessSliderControllerCreate.doInit();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        int dimension = (int) this.mBrightnessMirror.getContext().getResources().getDimension(R.dimen.qs_brightness_slider_bar_mirror_margin);
        new FrameLayout.LayoutParams(this.mBrightnessMirror.getLayoutParams()).setMargins(dimension, dimension, dimension, dimension);
        Context context = this.mBrightnessMirror.getContext();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.qs_brightness_slider_bar_mirror_elevation);
        FrameLayout frameLayout = this.mBrightnessMirror;
        int color = context.getResources().getColor(R.color.coui_popup_outline_spot_shadow_color);
        frameLayout.getResources().getDimensionPixelOffset(R.dimen.support_shadow_size_level_for_lowerP);
        frameLayout.setOutlineSpotShadowColor(color);
        frameLayout.setElevation(dimensionPixelSize);
        View view = iBrightnessSliderControllerCreate.getView();
        if (view != null) {
            this.mBrightnessMirror.removeAllViews();
            this.mBrightnessMirror.addView(view, layoutParams);
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "setMirrorLayout mBrightnessMirror= " + this.mBrightnessMirror + " shadowSize: " + dimensionPixelSize, null, 8);
        return iBrightnessSliderControllerCreate;
    }

    public final void setMirrorTranslationAndSize() {
        View originView = getOriginView();
        if (originView == null) {
            return;
        }
        int scaleX = this.originInt2Cache[0] + ((int) ((originView.getScaleX() - 1.0f) * originView.getPivotX()));
        int scaleY = this.originInt2Cache[1] + ((int) (((originView.getScaleY() - 1.0f) * originView.getPivotY()) - originView.getTranslationY()));
        this.mBrightnessMirror.setTranslationX(0.0f);
        this.mBrightnessMirror.setTranslationY(0.0f);
        FrameLayout frameLayout = this.mBrightnessMirror;
        int[] iArr = this.mInt2Cache;
        frameLayout.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        int dimension = (int) this.mBrightnessMirror.getContext().getResources().getDimension(R.dimen.brightness_mirror_container_padding_top);
        this.mBrightnessMirror.setTranslationX(scaleX - i);
        this.mBrightnessMirror.setTranslationY((scaleY - i2) - dimension);
        this.mBrightnessMirror.setPadding(0, dimension, 0, dimension);
        int i3 = this.originalWidth;
        ViewGroup.LayoutParams layoutParams = this.mBrightnessMirror.getLayoutParams();
        if (i3 != layoutParams.width) {
            layoutParams.width = i3;
            this.mBrightnessMirror.setLayoutParams(layoutParams);
        }
    }

    public final void updateOriginCacheAndMirror(View view) {
        view.getLocationInWindow(this.originInt2Cache);
        setMirrorTranslationAndSize();
    }

    @Override // com.oplus.systemui.statusbar.policy.OplusBrightnessMirrorController, com.android.systemui.qs.brightness.BrightnessMirrorController
    public final void updateResources() {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "updateResources", null, 8);
        View view = this.mToggleSliderController.getView();
        if (view == null) {
            return;
        }
        setSize(view, this.originalWidth, this.originalHeight);
        setSize(this.mBrightnessMirror, this.originalWidth, (((int) this.mBrightnessMirror.getContext().getResources().getDimension(R.dimen.brightness_mirror_container_padding_top)) * 2) + this.originalHeight);
    }
}
