package com.android.systemui.media.taptotransfer.receiver;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Icon;
import android.media.MediaRoute2Info;
import android.os.Handler;
import android.os.PowerManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import com.android.app.animation.Interpolators;
import com.android.internal.logging.InstanceId;
import com.android.internal.widget.CachingIconView;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.ui.binder.TintedIconViewBinder;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.media.taptotransfer.common.IconInfo;
import com.android.systemui.media.taptotransfer.common.MediaTttIcon;
import com.android.systemui.media.taptotransfer.common.MediaTttLoggerUtils;
import com.android.systemui.media.taptotransfer.common.MediaTttUtils;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.temporarydisplay.TemporaryViewDisplayController;
import com.android.systemui.temporarydisplay.TemporaryViewUiEventLogger;
import com.android.systemui.util.animation.AnimationUtil;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.view.ViewUtil;
import com.android.systemui.util.wakelock.WakeLock;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class MediaTttChipControllerReceiver extends TemporaryViewDisplayController {
    public static final Companion Companion = new Companion();
    public static final long ICON_ALPHA_ANIM_DURATION;
    public final ValueAnimator bounceAnimator;
    private final CommandQueue commandQueue;
    private final MediaTttChipControllerReceiver$commandQueueCallbacks$1 commandQueueCallbacks;
    private final TemporaryViewDisplayController.Listener displayListener;
    private Map<String, InstanceId> instanceMap;
    private final DelayableExecutor mainExecutor;
    private final Handler mainHandler;
    private final MediaTttReceiverRippleController rippleController;
    private final TemporaryViewUiEventLogger temporaryViewUiEventLogger;
    private final MediaTttReceiverUiEventLogger uiEventLogger;
    private final ViewUtil viewUtil;

    @SuppressLint({"WrongConstant"})
    private final WindowManager.LayoutParams windowLayoutParams;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    static {
        AnimationUtil.Companion.getClass();
        ICON_ALPHA_ANIM_DURATION = AnimationUtil.Companion.getFrames(5);
    }

    public MediaTttChipControllerReceiver(CommandQueue commandQueue, Context context, MediaTttReceiverLogger mediaTttReceiverLogger, WindowManager windowManager, DelayableExecutor delayableExecutor, AccessibilityManager accessibilityManager, ConfigurationController configurationController, DumpManager dumpManager, PowerManager powerManager, Handler handler, MediaTttReceiverUiEventLogger mediaTttReceiverUiEventLogger, ViewUtil viewUtil, WakeLock.Builder builder, SystemClock systemClock, MediaTttReceiverRippleController mediaTttReceiverRippleController, TemporaryViewUiEventLogger temporaryViewUiEventLogger) {
        super(context, mediaTttReceiverLogger, windowManager, delayableExecutor, accessibilityManager, configurationController, dumpManager, powerManager, R.layout.media_ttt_chip_receiver, builder, systemClock, temporaryViewUiEventLogger);
        this.commandQueue = commandQueue;
        this.mainExecutor = delayableExecutor;
        this.mainHandler = handler;
        this.uiEventLogger = mediaTttReceiverUiEventLogger;
        this.viewUtil = viewUtil;
        this.rippleController = mediaTttReceiverRippleController;
        this.temporaryViewUiEventLogger = temporaryViewUiEventLogger;
        WindowManager.LayoutParams commonWindowLayoutParams$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = getCommonWindowLayoutParams$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        commonWindowLayoutParams$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.gravity = 81;
        commonWindowLayoutParams$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.width = -1;
        commonWindowLayoutParams$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.height = -1;
        commonWindowLayoutParams$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.layoutInDisplayCutoutMode = 3;
        commonWindowLayoutParams$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.setFitInsetsTypes(0);
        this.windowLayoutParams = commonWindowLayoutParams$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(2);
        valueAnimatorOfFloat.setDuration(750L);
        this.bounceAnimator = valueAnimatorOfFloat;
        MediaTttChipControllerReceiver$commandQueueCallbacks$1 mediaTttChipControllerReceiver$commandQueueCallbacks$1 = new MediaTttChipControllerReceiver$commandQueueCallbacks$1();
        mediaTttChipControllerReceiver$commandQueueCallbacks$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.commandQueueCallbacks = mediaTttChipControllerReceiver$commandQueueCallbacks$1;
        this.instanceMap = new LinkedHashMap();
        MediaTttChipControllerReceiver$displayListener$1 mediaTttChipControllerReceiver$displayListener$1 = new MediaTttChipControllerReceiver$displayListener$1();
        mediaTttChipControllerReceiver$displayListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.displayListener = mediaTttChipControllerReceiver$displayListener$1;
    }

    public static final void access$updateMediaTapToTransferReceiverDisplay(MediaTttChipControllerReceiver mediaTttChipControllerReceiver, int i, MediaRoute2Info mediaRoute2Info, Icon icon, CharSequence charSequence) throws Throwable {
        String strName;
        ChipStateReceiver receiverStateFromId = ChipStateReceiver.Companion.getReceiverStateFromId(i);
        if (receiverStateFromId == null || (strName = receiverStateFromId.name()) == null) {
            strName = "Invalid";
        }
        ((MediaTttReceiverLogger) mediaTttChipControllerReceiver.getLogger$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()).logStateChange(strName, mediaRoute2Info.getId(), mediaRoute2Info.getClientPackageName());
        if (receiverStateFromId == null) {
            MediaTttLoggerUtils.INSTANCE.logStateChangeError(((MediaTttReceiverLogger) mediaTttChipControllerReceiver.getLogger$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()).getBuffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), "MediaTttReceiver", i);
            return;
        }
        InstanceId newInstanceId = mediaTttChipControllerReceiver.instanceMap.get(mediaRoute2Info.getId());
        if (newInstanceId == null) {
            newInstanceId = mediaTttChipControllerReceiver.temporaryViewUiEventLogger.getNewInstanceId();
        }
        InstanceId instanceId = newInstanceId;
        mediaTttChipControllerReceiver.uiEventLogger.logReceiverStateChange(receiverStateFromId, instanceId);
        if (receiverStateFromId != ChipStateReceiver.CLOSE_TO_SENDER) {
            mediaTttChipControllerReceiver.removeView(mediaRoute2Info.getId(), receiverStateFromId.name());
            return;
        }
        mediaTttChipControllerReceiver.instanceMap.put(mediaRoute2Info.getId(), instanceId);
        if (icon == null) {
            mediaTttChipControllerReceiver.displayView(new ChipReceiverInfo(mediaRoute2Info, null, charSequence, mediaRoute2Info.getId(), instanceId));
            return;
        }
        Context context$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = mediaTttChipControllerReceiver.getContext$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        MediaTttChipControllerReceiver$updateMediaTapToTransferReceiverDisplay$1 mediaTttChipControllerReceiver$updateMediaTapToTransferReceiverDisplay$1 = new MediaTttChipControllerReceiver$updateMediaTapToTransferReceiverDisplay$1();
        mediaTttChipControllerReceiver$updateMediaTapToTransferReceiverDisplay$1.this$0 = mediaTttChipControllerReceiver;
        mediaTttChipControllerReceiver$updateMediaTapToTransferReceiverDisplay$1.$routeInfo = mediaRoute2Info;
        mediaTttChipControllerReceiver$updateMediaTapToTransferReceiverDisplay$1.$appName = charSequence;
        mediaTttChipControllerReceiver$updateMediaTapToTransferReceiverDisplay$1.$instanceId = instanceId;
        VarHandle.storeStoreFence();
        icon.loadDrawableAsync(context$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, mediaTttChipControllerReceiver$updateMediaTapToTransferReceiverDisplay$1, mediaTttChipControllerReceiver.mainHandler);
    }

    public static void animateViewTranslationAndFade$default(MediaTttChipControllerReceiver mediaTttChipControllerReceiver, ViewGroup viewGroup, float f, float f2, TimeInterpolator timeInterpolator, MediaTttChipControllerReceiver$animateViewIn$1 mediaTttChipControllerReceiver$animateViewIn$1, int i) {
        if ((i & 8) != 0) {
            timeInterpolator = null;
        }
        long j = (i & 16) != 0 ? 500L : 167L;
        long j2 = (i & 32) != 0 ? ICON_ALPHA_ANIM_DURATION : 167L;
        if ((i & 64) != 0) {
            mediaTttChipControllerReceiver$animateViewIn$1 = null;
        }
        ViewPropertyAnimator duration = viewGroup.animate().translationYBy(f).setInterpolator(timeInterpolator).setDuration(j);
        MediaTttChipControllerReceiver$animateViewTranslationAndFade$1 mediaTttChipControllerReceiver$animateViewTranslationAndFade$1 = new MediaTttChipControllerReceiver$animateViewTranslationAndFade$1();
        mediaTttChipControllerReceiver$animateViewTranslationAndFade$1.$onAnimationEnd = mediaTttChipControllerReceiver$animateViewIn$1;
        VarHandle.storeStoreFence();
        duration.withEndAction(mediaTttChipControllerReceiver$animateViewTranslationAndFade$1).start();
        viewGroup.animate().alpha(f2).setDuration(j2).start();
    }

    private final float getTranslationAmount() {
        return this.rippleController.getReceiverIconSize$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() * 2.0f;
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewDisplayController
    public void animateViewIn$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(ViewGroup viewGroup) {
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.requireViewById(R.id.icon_container_view);
        ReceiverChipRippleView receiverChipRippleView = (ReceiverChipRippleView) viewGroup.requireViewById(R.id.icon_glow_ripple);
        ReceiverChipRippleView receiverChipRippleView2 = (ReceiverChipRippleView) viewGroup.requireViewById(R.id.ripple);
        float translationAmount = getTranslationAmount();
        this.rippleController.expandToInProgressState(receiverChipRippleView2, receiverChipRippleView);
        viewGroup2.setTranslationY(this.rippleController.getReceiverIconSize$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core());
        Interpolator interpolator = Interpolators.EMPHASIZED_DECELERATE;
        MediaTttChipControllerReceiver$animateViewIn$1 mediaTttChipControllerReceiver$animateViewIn$1 = new MediaTttChipControllerReceiver$animateViewIn$1();
        mediaTttChipControllerReceiver$animateViewIn$1.this$0 = this;
        mediaTttChipControllerReceiver$animateViewIn$1.$iconContainerView = viewGroup2;
        mediaTttChipControllerReceiver$animateViewIn$1.$translationYBy = translationAmount;
        VarHandle.storeStoreFence();
        animateViewTranslationAndFade$default(this, viewGroup2, (-1.0f) * translationAmount, 1.0f, interpolator, mediaTttChipControllerReceiver$animateViewIn$1, 48);
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewDisplayController
    public void animateViewOut$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(ViewGroup viewGroup, String str, Runnable runnable) {
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.requireViewById(R.id.icon_container_view);
        ReceiverChipRippleView receiverChipRippleView = (ReceiverChipRippleView) viewGroup.requireViewById(R.id.ripple);
        float translationAmount = getTranslationAmount();
        this.bounceAnimator.removeAllUpdateListeners();
        this.bounceAnimator.cancel();
        boolean zAreEqual = Intrinsics.areEqual(str, "TRANSFER_TO_RECEIVER_SUCCEEDED");
        MediaTttReceiverRippleController mediaTttReceiverRippleController = this.rippleController;
        if (zAreEqual) {
            mediaTttReceiverRippleController.expandToSuccessState(receiverChipRippleView, runnable);
            animateViewTranslationAndFade$default(this, viewGroup2, translationAmount * (-1.0f), 0.0f, null, null, 72);
            return;
        }
        mediaTttReceiverRippleController.collapseRipple(receiverChipRippleView, runnable);
        animateViewTranslationAndFade$default(this, viewGroup2, translationAmount, 0.0f, null, null, 120);
        DelayableExecutor delayableExecutor = this.mainExecutor;
        MediaTttChipControllerReceiver$animateViewOut$1 mediaTttChipControllerReceiver$animateViewOut$1 = new MediaTttChipControllerReceiver$animateViewOut$1();
        mediaTttChipControllerReceiver$animateViewOut$1.$view = viewGroup;
        mediaTttChipControllerReceiver$animateViewOut$1.$onAnimationEnd = runnable;
        VarHandle.storeStoreFence();
        delayableExecutor.executeDelayed(mediaTttChipControllerReceiver$animateViewOut$1, 500L);
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewDisplayController
    public void getTouchableRegion(View view, Rect rect) {
        this.viewUtil.setRectToViewWindowLocation(view.requireViewById(R.id.app_icon), rect);
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewDisplayController
    public WindowManager.LayoutParams getWindowLayoutParams$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.windowLayoutParams;
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewDisplayController, com.android.systemui.CoreStartable
    public final void start() {
        super.start();
        this.commandQueue.addCallback((CommandQueue.Callbacks) this.commandQueueCallbacks);
        registerListener(this.displayListener);
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewDisplayController
    public void updateView(ChipReceiverInfo chipReceiverInfo, ViewGroup viewGroup) throws Resources.NotFoundException {
        String clientPackageName = chipReceiverInfo.getRouteInfo().getClientPackageName();
        MediaTttUtils.Companion companion = MediaTttUtils.Companion;
        Context context$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = getContext$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        MediaTttChipControllerReceiver$$ExternalSyntheticLambda0 mediaTttChipControllerReceiver$$ExternalSyntheticLambda0 = new MediaTttChipControllerReceiver$$ExternalSyntheticLambda0();
        mediaTttChipControllerReceiver$$ExternalSyntheticLambda0.f$0 = clientPackageName;
        mediaTttChipControllerReceiver$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        IconInfo iconInfoFromPackageName = companion.getIconInfoFromPackageName(context$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, clientPackageName, true, mediaTttChipControllerReceiver$$ExternalSyntheticLambda0);
        if (chipReceiverInfo.getAppNameOverride() != null) {
            iconInfoFromPackageName = IconInfo.copy$default(iconInfoFromPackageName, new ContentDescription.Loaded(chipReceiverInfo.getAppNameOverride().toString()), null, 14);
        }
        if (chipReceiverInfo.getAppIconDrawableOverride() != null) {
            iconInfoFromPackageName = IconInfo.copy$default(iconInfoFromPackageName, null, new MediaTttIcon.Loaded(chipReceiverInfo.getAppIconDrawableOverride()), 5);
        }
        int dimensionPixelSize = iconInfoFromPackageName.isAppIcon ? 0 : getContext$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().getResources().getDimensionPixelSize(R.dimen.media_ttt_generic_icon_padding);
        CachingIconView cachingIconViewRequireViewById = viewGroup.requireViewById(R.id.app_icon);
        cachingIconViewRequireViewById.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        TintedIconViewBinder.INSTANCE.bind(iconInfoFromPackageName.toTintedIcon(), cachingIconViewRequireViewById);
        ((ViewGroup) viewGroup.requireViewById(R.id.icon_container_view)).setAccessibilityLiveRegion(2);
    }
}
