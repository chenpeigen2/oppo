package com.android.systemui.util.animation;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemProperties;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieDrawable;
import com.android.systemui.R;
import com.android.systemui.util.ReferenceExtKt;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ScreenOffAnimationGuardKt {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    private static final String LOG_TAG = "AnimationGuard";
    public static final boolean MONITOR_ANIMATION;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl("<v#0>");
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference0Impl, new PropertyReference0Impl("<v#1>")};
        MONITOR_ANIMATION = SystemProperties.getBoolean("persist.sys.assert.panic", false) || SystemProperties.getBoolean("persist.sys.agingtest", false) || StringsKt__StringsKt.contains((CharSequence) SystemProperties.get("ro.build.version.ota", ""), (CharSequence) "PRE", false);
    }

    public static final void enableScreenOffAnimationGuard(LottieAnimationView lottieAnimationView) {
        if (shouldAttachScreenOffAnimationGuard()) {
            Drawable drawable = lottieAnimationView.getDrawable();
            LottieDrawable lottieDrawable = drawable instanceof LottieDrawable ? (LottieDrawable) drawable : null;
            if (lottieDrawable == null || Intrinsics.areEqual(lottieAnimationView.getTag(R.id.screen_off_animation_guard_set), Integer.valueOf(System.identityHashCode(lottieDrawable)))) {
                return;
            }
            WeakReference weakReference = new WeakReference(lottieAnimationView);
            ScreenOffAnimationGuardKt$enableScreenOffAnimationGuard$screenOffListenerGuard$1 screenOffAnimationGuardKt$enableScreenOffAnimationGuard$screenOffListenerGuard$1 = new ScreenOffAnimationGuardKt$enableScreenOffAnimationGuard$screenOffListenerGuard$1();
            screenOffAnimationGuardKt$enableScreenOffAnimationGuard$screenOffListenerGuard$1.$animationView = weakReference;
            screenOffAnimationGuardKt$enableScreenOffAnimationGuard$screenOffListenerGuard$1.$this_enableScreenOffAnimationGuard = lottieAnimationView;
            VarHandle.storeStoreFence();
            lottieAnimationView.setTag(R.id.screen_off_animation_guard_reported_wtf, Boolean.FALSE);
            lottieAnimationView.setTag(R.id.screen_off_animation_guard_screen_off_updates, 0);
            lottieDrawable.animator.addUpdateListener(screenOffAnimationGuardKt$enableScreenOffAnimationGuard$screenOffListenerGuard$1);
            lottieAnimationView.setTag(R.id.screen_off_animation_guard_set, Integer.valueOf(System.identityHashCode(lottieDrawable)));
        }
    }

    public static final boolean shouldAttachScreenOffAnimationGuard() {
        if (MONITOR_ANIMATION) {
            return true;
        }
        return (Build.IS_USER && SystemProperties.getBoolean("ro.debuggable", false)) || Build.IS_ENG || Build.IS_USERDEBUG;
    }

    public static final void enableScreenOffAnimationGuard(ValueAnimator valueAnimator, Context context) {
        if (shouldAttachScreenOffAnimationGuard()) {
            ReadWriteProperty readWritePropertyWeakReference = ReferenceExtKt.weakReference(context);
            ScreenOffAnimationGuardKt$$ExternalSyntheticLambda0 screenOffAnimationGuardKt$$ExternalSyntheticLambda0 = new ScreenOffAnimationGuardKt$$ExternalSyntheticLambda0(0);
            screenOffAnimationGuardKt$$ExternalSyntheticLambda0.f$0 = readWritePropertyWeakReference;
            VarHandle.storeStoreFence();
            enableScreenOffAnimationGuard(valueAnimator, screenOffAnimationGuardKt$$ExternalSyntheticLambda0);
        }
    }

    public static final void enableScreenOffAnimationGuard(ValueAnimator valueAnimator, Function0 function0) {
        if (shouldAttachScreenOffAnimationGuard()) {
            ScreenOffAnimationGuardListener screenOffAnimationGuardListener = new ScreenOffAnimationGuardListener(function0);
            valueAnimator.addListener(screenOffAnimationGuardListener);
            valueAnimator.addUpdateListener(screenOffAnimationGuardListener);
        }
    }

    public static final void enableScreenOffAnimationGuard(androidx.core.animation.ValueAnimator valueAnimator, Context context) {
        if (shouldAttachScreenOffAnimationGuard()) {
            ReadWriteProperty readWritePropertyWeakReference = ReferenceExtKt.weakReference(context);
            ScreenOffAnimationGuardKt$$ExternalSyntheticLambda0 screenOffAnimationGuardKt$$ExternalSyntheticLambda0 = new ScreenOffAnimationGuardKt$$ExternalSyntheticLambda0(1);
            screenOffAnimationGuardKt$$ExternalSyntheticLambda0.f$0 = readWritePropertyWeakReference;
            VarHandle.storeStoreFence();
            enableScreenOffAnimationGuard(valueAnimator, screenOffAnimationGuardKt$$ExternalSyntheticLambda0);
        }
    }

    public static final void enableScreenOffAnimationGuard(androidx.core.animation.ValueAnimator valueAnimator, Function0 function0) {
        if (shouldAttachScreenOffAnimationGuard()) {
            ScreenOffAnimationGuardListener screenOffAnimationGuardListener = new ScreenOffAnimationGuardListener(function0);
            valueAnimator.addListener(screenOffAnimationGuardListener);
            valueAnimator.addUpdateListener(screenOffAnimationGuardListener);
        }
    }
}
