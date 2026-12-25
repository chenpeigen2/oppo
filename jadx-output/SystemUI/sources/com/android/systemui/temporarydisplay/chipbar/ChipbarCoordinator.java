package com.android.systemui.temporarydisplay.chipbar;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.PowerManager;
import android.os.Process;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.R;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.common.ui.binder.TextViewBinder;
import com.android.systemui.common.ui.binder.TintedIconViewBinder;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.temporarydisplay.TemporaryViewDisplayController;
import com.android.systemui.temporarydisplay.TemporaryViewUiEventLogger;
import com.android.systemui.temporarydisplay.chipbar.ChipbarEndItem;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.view.ViewUtil;
import com.android.systemui.util.wakelock.WakeLock;
import com.oplus.systemui.notification.lockscreen.statistic.LockScreenStatisticUtil;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class ChipbarCoordinator extends TemporaryViewDisplayController {
    public static final Companion Companion = new Companion();
    private static final VibrationAttributes VIBRATION_ATTRIBUTES = VibrationAttributes.createForUsage(50);
    private final ChipbarAnimator chipbarAnimator;
    private final FalsingCollector falsingCollector;
    private final FalsingManager falsingManager;
    private LoadingDetails loadingDetails;
    private final SwipeChipbarAwayGestureHandler swipeChipbarAwayGestureHandler;
    private final VibratorHelper vibratorHelper;
    private final ViewUtil viewUtil;
    private final WindowManager.LayoutParams windowLayoutParams;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final VibrationAttributes getVIBRATION_ATTRIBUTES() {
            return ChipbarCoordinator.VIBRATION_ATTRIBUTES;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class LoadingDetails {
        private final ObjectAnimator animator;
        private final View loadingView;

        public LoadingDetails(View view, ObjectAnimator objectAnimator) {
            this.loadingView = view;
            this.animator = objectAnimator;
        }

        public final View component1() {
            return this.loadingView;
        }

        public final ObjectAnimator component2() {
            return this.animator;
        }

        public final LoadingDetails copy(View view, ObjectAnimator objectAnimator) {
            return new LoadingDetails(view, objectAnimator);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LoadingDetails)) {
                return false;
            }
            LoadingDetails loadingDetails = (LoadingDetails) obj;
            return Intrinsics.areEqual(this.loadingView, loadingDetails.loadingView) && Intrinsics.areEqual(this.animator, loadingDetails.animator);
        }

        public final ObjectAnimator getAnimator() {
            return this.animator;
        }

        public final View getLoadingView() {
            return this.loadingView;
        }

        public final int hashCode() {
            return this.animator.hashCode() + (this.loadingView.hashCode() * 31);
        }

        public String toString() {
            return "LoadingDetails(loadingView=" + this.loadingView + ", animator=" + this.animator + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.temporarydisplay.chipbar.ChipbarCoordinator$updateView$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements Gefingerpoken {
        public /* synthetic */ ChipbarCoordinator this$0;

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            this.this$0.falsingCollector.onTouchEvent(motionEvent);
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.temporarydisplay.chipbar.ChipbarCoordinator$updateView$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass2 extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setMinDurationBetweenContentChanges(Duration.ofMillis(1000L));
        }
    }

    public ChipbarCoordinator(Context context, ChipbarLogger chipbarLogger, WindowManager windowManager, DelayableExecutor delayableExecutor, AccessibilityManager accessibilityManager, ConfigurationController configurationController, DumpManager dumpManager, PowerManager powerManager, ChipbarAnimator chipbarAnimator, FalsingManager falsingManager, FalsingCollector falsingCollector, SwipeChipbarAwayGestureHandler swipeChipbarAwayGestureHandler, ViewUtil viewUtil, VibratorHelper vibratorHelper, WakeLock.Builder builder, SystemClock systemClock, TemporaryViewUiEventLogger temporaryViewUiEventLogger) {
        super(context, chipbarLogger, windowManager, delayableExecutor, accessibilityManager, configurationController, dumpManager, powerManager, R.layout.chipbar, builder, systemClock, temporaryViewUiEventLogger);
        this.chipbarAnimator = chipbarAnimator;
        this.falsingManager = falsingManager;
        this.falsingCollector = falsingCollector;
        this.swipeChipbarAwayGestureHandler = swipeChipbarAwayGestureHandler;
        this.viewUtil = viewUtil;
        this.vibratorHelper = vibratorHelper;
        WindowManager.LayoutParams commonWindowLayoutParams$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = getCommonWindowLayoutParams$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        commonWindowLayoutParams$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.gravity = 49;
        this.windowLayoutParams = commonWindowLayoutParams$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core;
    }

    public static /* synthetic */ void getLoadingDetails$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLoadingDetails(LoadingDetails loadingDetails) {
        ObjectAnimator animator;
        LoadingDetails loadingDetails2 = this.loadingDetails;
        if (loadingDetails2 != null && (animator = loadingDetails2.getAnimator()) != null) {
            animator.cancel();
        }
        this.loadingDetails = loadingDetails;
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewDisplayController
    public void animateViewIn$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(ViewGroup viewGroup) {
        ChipbarCoordinator$animateViewIn$onAnimationEnd$1 chipbarCoordinator$animateViewIn$onAnimationEnd$1 = new ChipbarCoordinator$animateViewIn$onAnimationEnd$1(0);
        chipbarCoordinator$animateViewIn$onAnimationEnd$1.$view = viewGroup;
        chipbarCoordinator$animateViewIn$onAnimationEnd$1.this$0 = this;
        VarHandle.storeStoreFence();
        if (this.chipbarAnimator.animateViewIn((ViewGroup) viewGroup.requireViewById(R.id.chipbar_inner), chipbarCoordinator$animateViewIn$onAnimationEnd$1)) {
            return;
        }
        ((ChipbarLogger) getLogger$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()).logAnimateInFailure();
        this.chipbarAnimator.forceDisplayView((ViewGroup) viewGroup.requireViewById(R.id.chipbar_inner));
        chipbarCoordinator$animateViewIn$onAnimationEnd$1.run();
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewDisplayController
    public void animateViewOut$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(ViewGroup viewGroup, String str, Runnable runnable) {
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.requireViewById(R.id.chipbar_inner);
        viewGroup2.setAccessibilityLiveRegion(0);
        ChipbarCoordinator$animateViewIn$onAnimationEnd$1 chipbarCoordinator$animateViewIn$onAnimationEnd$1 = new ChipbarCoordinator$animateViewIn$onAnimationEnd$1(1);
        chipbarCoordinator$animateViewIn$onAnimationEnd$1.this$0 = this;
        chipbarCoordinator$animateViewIn$onAnimationEnd$1.$view = runnable;
        VarHandle.storeStoreFence();
        if (!this.chipbarAnimator.animateViewOut(viewGroup2, chipbarCoordinator$animateViewIn$onAnimationEnd$1)) {
            ((ChipbarLogger) getLogger$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()).logAnimateOutFailure();
            chipbarCoordinator$animateViewIn$onAnimationEnd$1.run();
        }
        updateGestureListening();
    }

    public final LoadingDetails getLoadingDetails$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.loadingDetails;
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewDisplayController
    public void getTouchableRegion(View view, Rect rect) {
        this.viewUtil.setRectToViewWindowLocation(view, rect);
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewDisplayController
    public WindowManager.LayoutParams getWindowLayoutParams$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.windowLayoutParams;
    }

    public final void updateGestureListening() {
        TemporaryViewDisplayController.DisplayInfo currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = getCurrentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        if (currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core == null || !((ChipbarInfo) currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.getInfo()).getAllowSwipeToDismiss()) {
            this.swipeChipbarAwayGestureHandler.resetViewFetcher();
            this.swipeChipbarAwayGestureHandler.removeOnGestureDetectedCallback("ChipbarCoordinator");
            return;
        }
        SwipeChipbarAwayGestureHandler swipeChipbarAwayGestureHandler = this.swipeChipbarAwayGestureHandler;
        ChipbarCoordinator$$ExternalSyntheticLambda0 chipbarCoordinator$$ExternalSyntheticLambda0 = new ChipbarCoordinator$$ExternalSyntheticLambda0();
        chipbarCoordinator$$ExternalSyntheticLambda0.f$0 = currentDisplayInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core;
        VarHandle.storeStoreFence();
        swipeChipbarAwayGestureHandler.setViewFetcher(chipbarCoordinator$$ExternalSyntheticLambda0);
        SwipeChipbarAwayGestureHandler swipeChipbarAwayGestureHandler2 = this.swipeChipbarAwayGestureHandler;
        ChipbarCoordinator$$ExternalSyntheticLambda1 chipbarCoordinator$$ExternalSyntheticLambda1 = new ChipbarCoordinator$$ExternalSyntheticLambda1();
        chipbarCoordinator$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        swipeChipbarAwayGestureHandler2.addOnGestureDetectedCallback("ChipbarCoordinator", chipbarCoordinator$$ExternalSyntheticLambda1);
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewDisplayController
    public void updateView(ChipbarInfo chipbarInfo, ViewGroup viewGroup) throws Resources.NotFoundException {
        String strM;
        updateGestureListening();
        ChipbarLogger chipbarLogger = (ChipbarLogger) getLogger$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        String windowTitle = chipbarInfo.getWindowTitle();
        Text.Companion companion = Text.Companion;
        String strLoadText = companion.loadText(chipbarInfo.getText(), getContext$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core());
        ChipbarEndItem endItem = chipbarInfo.getEndItem();
        if (endItem == null) {
            strM = "null";
        } else if (endItem instanceof ChipbarEndItem.Loading) {
            strM = "loading";
        } else if (endItem instanceof ChipbarEndItem.Error) {
            strM = LockScreenStatisticUtil.REPORT_ERROR;
        } else {
            if (!(endItem instanceof ChipbarEndItem.Button)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            strM = Bundler$$ExternalSyntheticOutline0.m("button(", companion.loadText(((ChipbarEndItem.Button) chipbarInfo.getEndItem()).getText(), getContext$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()), ")");
        }
        chipbarLogger.logViewUpdate(windowTitle, strLoadText, strM);
        viewGroup.setTag(R.id.tag_chipbar_info, chipbarInfo);
        ChipbarRootView chipbarRootView = (ChipbarRootView) viewGroup.requireViewById(R.id.chipbar_root_view);
        if (chipbarRootView == null) {
            chipbarRootView = null;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        chipbarRootView.setTouchHandler(anonymousClass1);
        TintedIconViewBinder.INSTANCE.bind(chipbarInfo.getStartIcon(), viewGroup.requireViewById(R.id.start_icon));
        TextView textView = (TextView) viewGroup.requireViewById(R.id.text);
        TextViewBinder textViewBinder = TextViewBinder.INSTANCE;
        textViewBinder.bind(textView, chipbarInfo.getText());
        textView.requestLayout();
        boolean zAreEqual = Intrinsics.areEqual(chipbarInfo.getEndItem(), ChipbarEndItem.Loading.INSTANCE);
        ImageView imageView = (ImageView) viewGroup.requireViewById(R.id.loading);
        imageView.setVisibility(zAreEqual ? 0 : 8);
        if (zAreEqual) {
            LoadingDetails loadingDetails = this.loadingDetails;
            if (loadingDetails == null || !Intrinsics.areEqual(loadingDetails.getLoadingView(), imageView)) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ROTATION, 0.0f, 360.0f);
                objectAnimatorOfFloat.setDuration(1000L);
                objectAnimatorOfFloat.setRepeatCount(-1);
                objectAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
                LoadingDetails loadingDetails2 = new LoadingDetails(imageView, objectAnimatorOfFloat);
                loadingDetails2.getAnimator().start();
                setLoadingDetails(loadingDetails2);
            }
        } else {
            setLoadingDetails(null);
        }
        viewGroup.requireViewById(R.id.error).setVisibility(Intrinsics.areEqual(chipbarInfo.getEndItem(), ChipbarEndItem.Error.INSTANCE) ? 0 : 8);
        TextView textView2 = (TextView) viewGroup.requireViewById(R.id.end_button);
        boolean z = chipbarInfo.getEndItem() instanceof ChipbarEndItem.Button;
        if (z) {
            textViewBinder.bind(textView2, ((ChipbarEndItem.Button) chipbarInfo.getEndItem()).getText());
            ChipbarCoordinator$updateView$onClickListener$1 chipbarCoordinator$updateView$onClickListener$1 = new ChipbarCoordinator$updateView$onClickListener$1();
            chipbarCoordinator$updateView$onClickListener$1.this$0 = this;
            chipbarCoordinator$updateView$onClickListener$1.$newInfo = chipbarInfo;
            VarHandle.storeStoreFence();
            textView2.setOnClickListener(chipbarCoordinator$updateView$onClickListener$1);
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.requireViewById(R.id.chipbar_inner);
        viewGroup2.setPaddingRelative(viewGroup2.getPaddingStart(), viewGroup2.getPaddingTop(), viewGroup2.getContext().getResources().getDimensionPixelSize(z ? R.dimen.chipbar_outer_padding_half : R.dimen.chipbar_outer_padding), viewGroup2.getPaddingBottom());
        ContentDescription contentDescription = chipbarInfo.getStartIcon().getIcon().getContentDescription();
        String strM2 = contentDescription != null ? Bundler$$ExternalSyntheticOutline0.m(ContentDescription.Companion.loadContentDescription(contentDescription, getContext$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()), " ") : "";
        String strM3 = chipbarInfo.getEndItem() instanceof ChipbarEndItem.Loading ? Bundler$$ExternalSyntheticOutline0.m(". ", getContext$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().getResources().getString(R.string.media_transfer_loading), ".") : "";
        ViewGroup viewGroup3 = (ViewGroup) viewGroup.requireViewById(R.id.chipbar_inner);
        viewGroup3.setContentDescription(strM2 + companion.loadText(chipbarInfo.getText(), getContext$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()) + strM3);
        viewGroup3.setAccessibilityLiveRegion(2);
        viewGroup3.setAccessibilityDelegate(new AnonymousClass2());
        if (chipbarInfo.getEndItem() instanceof ChipbarEndItem.Button) {
            ((ViewGroup) viewGroup.requireViewById(R.id.chipbar_inner)).requestAccessibilityFocus();
        } else {
            ((ViewGroup) viewGroup.requireViewById(R.id.chipbar_inner)).clearAccessibilityFocus();
        }
        VibrationEffect vibrationEffect = chipbarInfo.getVibrationEffect();
        if (vibrationEffect != null) {
            this.vibratorHelper.vibrate(Process.myUid(), getContext$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().getApplicationContext().getPackageName(), vibrationEffect, chipbarInfo.getWindowTitle(), VIBRATION_ATTRIBUTES);
        }
    }
}
