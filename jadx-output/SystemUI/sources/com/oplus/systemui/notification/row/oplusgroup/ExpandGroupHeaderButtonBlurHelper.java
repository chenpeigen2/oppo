package com.oplus.systemui.notification.row.oplusgroup;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import com.android.systemui.R;
import com.android.systemui.statusbar.phone.ScrimControllerEx;
import com.oplus.posteffect.params.CornerParams;
import com.oplus.posteffect.params.CornerType;
import com.oplus.systemui.blur.GaussBlurUtils;
import com.oplus.systemui.notification.base.radius.SmoothRoundEx;
import com.oplus.systemui.notification.blur.NotificationGradientStrokeLineAdapter;
import com.oplus.systemui.notification.blur.NotificationInnerShadowAdapter;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplus.systemui.notification.lockscreen.effect.NotificationEffectRepository;
import com.oplus.systemui.notification.utlils.NotificationColorUtil;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplusos.systemui.common.blurability.BlurConfig;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.drawable.MaskBlurDrawable;
import com.oplusos.systemui.common.util.GradientStrokeLineAdapter;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ExpandGroupHeaderButtonBlurHelper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ExpandGroupHeaderBlur";
    private final CoroutineScope applicationScope;
    public final Set appliedButtons = Collections.newSetFromMap(new WeakHashMap());
    private final NotificationEffectRepository notificationEffectRepository;
    private final Lazy viewBlurManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.oplusgroup.ExpandGroupHeaderButtonBlurHelper$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.notification.row.oplusgroup.ExpandGroupHeaderButtonBlurHelper$1$1, reason: invalid class name and collision with other inner class name */
        public final class C07831 implements FlowCollector {
            public /* synthetic */ ExpandGroupHeaderButtonBlurHelper this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                ((Boolean) obj).booleanValue();
                ExpandGroupHeaderButtonBlurHelper expandGroupHeaderButtonBlurHelper = this.this$0;
                for (ImageView imageView : CollectionsKt___CollectionsKt.toList(expandGroupHeaderButtonBlurHelper.appliedButtons)) {
                    if (imageView.isAttachedToWindow()) {
                        expandGroupHeaderButtonBlurHelper.apply(imageView.getContext(), imageView);
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ExpandGroupHeaderButtonBlurHelper.this.new AnonymousClass1(continuation);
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
                StateFlow stateFlowIsStrokeLineEnable = ExpandGroupHeaderButtonBlurHelper.this.notificationEffectRepository.isStrokeLineEnable();
                ExpandGroupHeaderButtonBlurHelper expandGroupHeaderButtonBlurHelper = ExpandGroupHeaderButtonBlurHelper.this;
                C07831 c07831 = new C07831();
                c07831.this$0 = expandGroupHeaderButtonBlurHelper;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsStrokeLineEnable.collect(c07831, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public ExpandGroupHeaderButtonBlurHelper(Lazy lazy, NotificationEffectRepository notificationEffectRepository, CoroutineScope coroutineScope) {
        this.viewBlurManager = lazy;
        this.notificationEffectRepository = notificationEffectRepository;
        this.applicationScope = coroutineScope;
        BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass1(null), 2);
    }

    public final void apply(Context context, ImageView imageView) {
        if (imageView.isAttachedToWindow()) {
            this.appliedButtons.add(imageView);
            if (!NotificationColorUtil.isGlobalThemeApplied(context)) {
                ScrimControllerEx.Companion.getClass();
                if (!ScrimControllerEx.isThirdTheme) {
                    if (SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState || ScrimUtil.isLowGaussianLevel(context, false)) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                            Log.d("SystemUi--Notification", "ExpandGroupHeaderBlur-->applyNormalColorBackground nonPlatform");
                        }
                        Drawable drawable = AppCompatResources.getDrawable(context, R.drawable.notification_expand_button_rounded_bg);
                        ((ViewBlurManager) this.viewBlurManager.get()).releaseBlurProxyForView(imageView, true, "expandGroupHeader nonPlatform");
                        imageView.setBackground(drawable);
                        return;
                    }
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                        Log.d("SystemUi--Notification", "ExpandGroupHeaderBlur-->applyMixColorBackground");
                    }
                    Drawable drawable2 = AppCompatResources.getDrawable(context, R.drawable.notification_expand_button_rounded_bg);
                    ViewBlurProxy viewBlurProxyRequireBlurProxyForView = ((ViewBlurManager) this.viewBlurManager.get()).requireBlurProxyForView(imageView, ViewBlurManager.CardType.EXPAND_GROUP_BUTTON);
                    viewBlurProxyRequireBlurProxyForView.setBlurType(ScrimUtil.isBPAnimLevel(false) ? ViewBlurProxy.BlurType.BlurTypeBlendWallpaper.INSTANCE : GaussBlurUtils.isGaussBlurDisabled() ? ViewBlurProxy.BlurType.BlurTypeNon.INSTANCE : ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE);
                    int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.notification_expand_button_width);
                    BlurConfig blurConfig = viewBlurProxyRequireBlurProxyForView.getBlurConfig();
                    blurConfig.setCornerRadius(dimensionPixelSize >> 1);
                    blurConfig.setRadiusWeight(null);
                    NotificationEffectRepository.Companion.getClass();
                    if ((NotificationEffectRepository.isSupportBlurStroke && !GaussBlurUtils.isGaussBlurDisabled()) ? ScrimUtil.isMiddleOrHighAnimLevel(context, false) : false) {
                        CornerParams gradientStrokeCornerParam = blurConfig.getGradientStrokeCornerParam();
                        gradientStrokeCornerParam.setType(CornerType.FULL);
                        gradientStrokeCornerParam.setRadius(blurConfig.getCornerRadius());
                        gradientStrokeCornerParam.setWeight(1.0f);
                        blurConfig.setGradientStrokeLineParam(NotificationGradientStrokeLineAdapter.NotifGroupHeaderBtnStrokeLineGroup.INSTANCE.createStrokeLineParams());
                        blurConfig.setInnerShadowParams(NotificationInnerShadowAdapter.NotifGroupHeaderBtnInnerShadowGroup.INSTANCE.createInnerShadowParams());
                    } else {
                        GradientStrokeLineAdapter.clearGradientStrokeParams(blurConfig);
                        blurConfig.setGradientStrokeCornerParam(SmoothRoundEx.INSTANCE.createCornerParams(blurConfig.getCornerRadius(), false));
                    }
                    viewBlurProxyRequireBlurProxyForView.applyBlurConfig();
                    Drawable background = imageView.getBackground();
                    MaskBlurDrawable maskBlurDrawable = background instanceof MaskBlurDrawable ? (MaskBlurDrawable) background : null;
                    if (maskBlurDrawable == null) {
                        imageView.setBackground(new MaskBlurDrawable(viewBlurProxyRequireBlurProxyForView, drawable2, 0));
                        return;
                    }
                    maskBlurDrawable.setDefaultDrawable(drawable2);
                    maskBlurDrawable.setViewBlurProxy(viewBlurProxyRequireBlurProxyForView);
                    maskBlurDrawable.setMaskColor(0);
                    return;
                }
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "ExpandGroupHeaderBlur-->applyNormalColorBackground global/third theme");
            }
            Drawable drawable3 = AppCompatResources.getDrawable(context, R.drawable.notification_expand_button_rounded_bg);
            ((ViewBlurManager) this.viewBlurManager.get()).releaseBlurProxyForView(imageView, true, "expandGroupHeader nonPlatform");
            imageView.setBackground(drawable3);
        }
    }

    public final void release(ImageView imageView, String str) {
        this.appliedButtons.remove(imageView);
        ((ViewBlurManager) this.viewBlurManager.get()).releaseBlurProxyForView(imageView, true, str);
    }
}
