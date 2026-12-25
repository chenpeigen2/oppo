package com.oplus.systemui.notification.interruption.fullscreenbanner;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerHelper;
import com.oplus.systemui.notification.interruption.fullscreenbanner.view.FullScreenBanner;
import com.oplus.systemui.notification.interruption.fullscreenbanner.view.FullScreenBannerContainer;
import com.oplus.systemui.notification.material.HeadsUpShadowEdgeController;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.notification.row.material.NotificationColorPalette;
import com.oplus.systemui.notification.row.material.NotificationColorTransitionPalette;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorEx;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorExImpl;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FullScreenBannerColorController {
    private static final Companion Companion = new Companion();
    private static final String TAG = "FullScreenBannerColorController";
    private final CoroutineScope applicationScope;
    private WeakReference<FullScreenBanner> boundBanner;
    public float currentProgress;
    private final BannerTransitionColors frameColors = new BannerTransitionColors();
    private final Lazy materialColorModeController;
    private final Lazy notificationMaterialColor;
    private final kotlin.Lazy springAnimation$delegate;
    private Job statusBarDarkJob;
    public float targetProgress;
    private final Lazy viewBlurManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BannerTransitionColors {
        public int bodyTextColor;
        public int buttonBgColor;
        public int hintColor;
        public int labelColor;

        public final int getBodyTextColor() {
            return this.bodyTextColor;
        }

        public final int getButtonBgColor() {
            return this.buttonBgColor;
        }

        public final int getHintColor() {
            return this.hintColor;
        }

        public final int getLabelColor() {
            return this.labelColor;
        }

        public final void setBodyTextColor(int i) {
            this.bodyTextColor = i;
        }

        public final void setButtonBgColor(int i) {
            this.buttonBgColor = i;
        }

        public final void setHintColor(int i) {
            this.hintColor = i;
        }

        public final void setLabelColor(int i) {
            this.labelColor = i;
        }

        public final void update(MaterialColorMode materialColorMode, MaterialColorMode materialColorMode2, float f) {
            NotificationColorPalette.Companion companion = NotificationColorPalette.Companion;
            NotificationColorPalette notificationColorPaletteFrom = companion.from(materialColorMode);
            NotificationColorPalette notificationColorPaletteFrom2 = companion.from(materialColorMode2);
            NotificationColorTransitionPalette.Companion companion2 = NotificationColorTransitionPalette.Companion;
            int primaryLabelColor = notificationColorPaletteFrom.getPrimaryLabelColor();
            int primaryLabelColor2 = notificationColorPaletteFrom2.getPrimaryLabelColor();
            companion2.getClass();
            this.labelColor = NotificationColorTransitionPalette.Companion.blendArgb(f, primaryLabelColor, primaryLabelColor2);
            this.buttonBgColor = NotificationColorTransitionPalette.Companion.blendArgb(f, notificationColorPaletteFrom.getButtonBackgroundColor(), notificationColorPaletteFrom2.getButtonBackgroundColor());
            this.hintColor = NotificationColorTransitionPalette.Companion.blendArgb(f, notificationColorPaletteFrom.getSecondaryColor(), notificationColorPaletteFrom2.getSecondaryColor());
            MaterialColorMode materialColorMode3 = MaterialColorMode.MATERIAL;
            this.bodyTextColor = NotificationColorTransitionPalette.Companion.blendArgb(f, materialColorMode == materialColorMode3 ? notificationColorPaletteFrom.getPrimaryLabelColor() : notificationColorPaletteFrom.getSecondaryColorLabel(), materialColorMode2 == materialColorMode3 ? notificationColorPaletteFrom2.getPrimaryLabelColor() : notificationColorPaletteFrom2.getSecondaryColorLabel());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerColorController$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerColorController$bind$1$1, reason: invalid class name and collision with other inner class name */
        public final class C07621 implements FlowCollector {
            public /* synthetic */ FullScreenBannerColorController this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                FullScreenBannerColorController fullScreenBannerColorController = this.this$0;
                fullScreenBannerColorController.getClass();
                FullScreenBannerColorController.access$animateTo(fullScreenBannerColorController, zBooleanValue ? 1.0f : 0.0f);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "FullScreenBannerColorController-->".concat("statusBarDark=" + zBooleanValue + ", progress=" + fullScreenBannerColorController.currentProgress));
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FullScreenBannerColorController.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow statusBarDark = ((NotificationMaterialColorModeController) FullScreenBannerColorController.this.materialColorModeController.get()).getStatusBarDark();
                FullScreenBannerColorController fullScreenBannerColorController = FullScreenBannerColorController.this;
                C07621 c07621 = new C07621();
                c07621.this$0 = fullScreenBannerColorController;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (statusBarDark.collect(c07621, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    public static Unit $r8$lambda$OXS0DE1lRcFKE0SnjtUIicpmVe0(FullScreenBannerColorController fullScreenBannerColorController, View view) {
        if (view instanceof Button) {
            Button button = (Button) view;
            BannerTransitionColors bannerTransitionColors = fullScreenBannerColorController.frameColors;
            button.setTextColor(bannerTransitionColors.getLabelColor());
            Drawable background = button.getBackground();
            Drawable drawableMutate = background != null ? background.mutate() : null;
            GradientDrawable gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
            if (gradientDrawable != null) {
                gradientDrawable.setColor(bannerTransitionColors.getButtonBgColor());
            }
        } else if (view instanceof EditText) {
            EditText editText = (EditText) view;
            BannerTransitionColors bannerTransitionColors2 = fullScreenBannerColorController.frameColors;
            editText.setTextColor(bannerTransitionColors2.getLabelColor());
            editText.setHintTextColor(bannerTransitionColors2.getHintColor());
            editText.setBackgroundTintMode(PorterDuff.Mode.SRC);
            editText.setBackgroundTintList(ColorStateList.valueOf(bannerTransitionColors2.getButtonBgColor()));
        } else if (view instanceof ImageButton) {
            ImageButton imageButton = (ImageButton) view;
            BannerTransitionColors bannerTransitionColors3 = fullScreenBannerColorController.frameColors;
            if (imageButton.getId() != R.id.send_button) {
                imageButton.setImageTintList(ColorStateList.valueOf(bannerTransitionColors3.getLabelColor()));
            }
        } else if (view instanceof TextView) {
            TextView textView = (TextView) view;
            BannerTransitionColors bannerTransitionColors4 = fullScreenBannerColorController.frameColors;
            textView.setTextColor(textView.getId() == R.id.app_name ? bannerTransitionColors4.getLabelColor() : bannerTransitionColors4.getBodyTextColor());
        }
        return Unit.INSTANCE;
    }

    public FullScreenBannerColorController(Lazy lazy, Lazy lazy2, Lazy lazy3, CoroutineScope coroutineScope) {
        this.notificationMaterialColor = lazy;
        this.materialColorModeController = lazy2;
        this.viewBlurManager = lazy3;
        this.applicationScope = coroutineScope;
        FullScreenBannerColorController$$ExternalSyntheticLambda0 fullScreenBannerColorController$$ExternalSyntheticLambda0 = new FullScreenBannerColorController$$ExternalSyntheticLambda0();
        fullScreenBannerColorController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.springAnimation$delegate = LazyKt__LazyJVMKt.lazy(fullScreenBannerColorController$$ExternalSyntheticLambda0);
    }

    public static final void access$animateTo(FullScreenBannerColorController fullScreenBannerColorController, float f) {
        if (fullScreenBannerColorController.targetProgress != f || (!fullScreenBannerColorController.getSpringAnimation().mRunning && Math.abs(fullScreenBannerColorController.currentProgress - f) >= 0.001f)) {
            fullScreenBannerColorController.targetProgress = f;
            if (!fullScreenBannerColorController.getSpringAnimation().mRunning) {
                fullScreenBannerColorController.getSpringAnimation().setStartValue(fullScreenBannerColorController.currentProgress);
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("animateTo target=", f, ", from=", fullScreenBannerColorController.currentProgress, "FullScreenBannerColorController-->"));
            }
            fullScreenBannerColorController.getSpringAnimation().animateToFinalPosition(f);
        }
    }

    private final COUISpringAnimation getSpringAnimation() {
        return (COUISpringAnimation) this.springAnimation$delegate.getValue();
    }

    public static void traverse(View view, Function1 function1) {
        function1.invoke(view);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                traverse(viewGroup.getChildAt(i), function1);
            }
        }
    }

    public final void applyColorMode(FullScreenBanner fullScreenBanner, MaterialColorMode materialColorMode) {
        NotificationColorPalette notificationColorPaletteFrom = NotificationColorPalette.Companion.from(materialColorMode);
        FullScreenBannerColorController$$ExternalSyntheticLambda1 fullScreenBannerColorController$$ExternalSyntheticLambda1 = new FullScreenBannerColorController$$ExternalSyntheticLambda1();
        fullScreenBannerColorController$$ExternalSyntheticLambda1.f$0 = this;
        fullScreenBannerColorController$$ExternalSyntheticLambda1.f$1 = notificationColorPaletteFrom;
        fullScreenBannerColorController$$ExternalSyntheticLambda1.f$2 = materialColorMode;
        VarHandle.storeStoreFence();
        traverse(fullScreenBanner, fullScreenBannerColorController$$ExternalSyntheticLambda1);
    }

    public final void bind(FullScreenBanner fullScreenBanner) {
        if (fullScreenBanner == null) {
            return;
        }
        unbind();
        this.boundBanner = new WeakReference<>(fullScreenBanner);
        boolean zBooleanValue = ((Boolean) ((NotificationMaterialColorModeController) this.materialColorModeController.get()).getStatusBarDark().getValue()).booleanValue();
        MaterialColorMode materialColorMode = (MaterialColorMode) ((NotificationMaterialColorEx) this.notificationMaterialColor.get()).getCurrentMaterialColor().getValue();
        if (zBooleanValue && materialColorMode == MaterialColorMode.MATERIAL) {
            materialColorMode = MaterialColorMode.NORMAL_LIGHT;
        }
        applyColorMode(fullScreenBanner, materialColorMode);
        if (NotificationMaterialColorExImpl.Companion.isSupported(fullScreenBanner.getContext())) {
            float f = zBooleanValue ? 1.0f : 0.0f;
            if (getSpringAnimation().mRunning) {
                getSpringAnimation().cancel();
            }
            this.targetProgress = f;
            dispatchProgress(f);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("snapTo target=", f, "FullScreenBannerColorController-->", "SystemUi--Notification");
            }
            this.statusBarDarkJob = BuildersKt.launch$default(this.applicationScope, null, null, new AnonymousClass1(null), 3);
        }
    }

    public final void dispatchProgress(float f) {
        FullScreenBanner fullScreenBanner;
        FullScreenBannerContainer fullScreenBannerContainer;
        HeadsUpShadowEdgeController headsUpShadowEdgeController;
        ViewBlurProxy viewBlurProxy;
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        float f2 = this.currentProgress;
        this.currentProgress = fCoerceIn;
        Boolean boolIsStatusBarDarkChanged = NotificationMaterialColorModeController.Companion.isStatusBarDarkChanged(f2, fCoerceIn);
        WeakReference<FullScreenBanner> weakReference = this.boundBanner;
        if (weakReference == null || (fullScreenBanner = weakReference.get()) == null || !fullScreenBanner.isAttachedToWindow()) {
            return;
        }
        MaterialColorMode materialColorMode = (MaterialColorMode) ((NotificationMaterialColorEx) this.notificationMaterialColor.get()).getCurrentMaterialColor().getValue();
        MaterialColorMode materialColorMode2 = MaterialColorMode.NORMAL_LIGHT;
        float fCoerceIn2 = RangesKt___RangesKt.coerceIn(fCoerceIn, 0.0f, 1.0f);
        MaterialColorMode materialColorMode3 = (materialColorMode == materialColorMode2 || fCoerceIn2 <= 0.001f) ? materialColorMode : fCoerceIn2 >= 0.999f ? materialColorMode2 : null;
        if (materialColorMode3 != null) {
            applyColorMode(fullScreenBanner, materialColorMode3);
        } else {
            this.frameColors.update(materialColorMode, materialColorMode2, fCoerceIn2);
            FullScreenBannerColorController$$ExternalSyntheticLambda2 fullScreenBannerColorController$$ExternalSyntheticLambda2 = new FullScreenBannerColorController$$ExternalSyntheticLambda2();
            fullScreenBannerColorController$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            traverse(fullScreenBanner, fullScreenBannerColorController$$ExternalSyntheticLambda2);
        }
        boolean zAreEqual = Intrinsics.areEqual(boolIsStatusBarDarkChanged, Boolean.TRUE);
        boolean z = boolIsStatusBarDarkChanged != null;
        FullScreenBanner.Callback callback = fullScreenBanner.mCallback;
        if (callback == null || (fullScreenBannerContainer = ((FullScreenBannerHelper.AnonymousClass8) callback).this$0.mRootView) == null) {
            return;
        }
        ViewBlurManager viewBlurManager = fullScreenBannerContainer.mViewBlurManager;
        if (viewBlurManager != null && (viewBlurProxy = fullScreenBannerContainer.mViewBlurProxy) != null && fullScreenBannerContainer.mUseBlurBannerBg && fullScreenBannerContainer.mFullScreenBannerBg != null) {
            viewBlurManager.refreshHeadsUpMotionMixByProgress(viewBlurProxy, fCoerceIn);
        }
        if (!z || (headsUpShadowEdgeController = fullScreenBannerContainer.mShadowEdgeController) == null) {
            return;
        }
        headsUpShadowEdgeController.refreshUiStyle(zAreEqual);
    }

    public final void unbind() {
        boolean z = this.boundBanner != null;
        this.boundBanner = null;
        Job job = this.statusBarDarkJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.statusBarDarkJob = null;
        if (z) {
            if (getSpringAnimation().mRunning) {
                getSpringAnimation().cancel();
            }
            ViewBlurManager viewBlurManager = (ViewBlurManager) this.viewBlurManager.get();
            if (viewBlurManager != null) {
                viewBlurManager.clearHeadsUpMixProgress();
            }
        }
    }

    public final void updateColor(FullScreenBanner fullScreenBanner) {
        if (fullScreenBanner == null) {
            return;
        }
        boolean zBooleanValue = ((Boolean) ((NotificationMaterialColorModeController) this.materialColorModeController.get()).getStatusBarDark().getValue()).booleanValue();
        MaterialColorMode materialColorMode = (MaterialColorMode) ((NotificationMaterialColorEx) this.notificationMaterialColor.get()).getCurrentMaterialColor().getValue();
        if (zBooleanValue && materialColorMode == MaterialColorMode.MATERIAL) {
            materialColorMode = MaterialColorMode.NORMAL_LIGHT;
        }
        applyColorMode(fullScreenBanner, materialColorMode);
    }
}
