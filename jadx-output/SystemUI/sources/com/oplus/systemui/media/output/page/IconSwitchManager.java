package com.oplus.systemui.media.output.page;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IconSwitchManager {
    private static final String TAG = "IconSwitchManager";
    private static Function0 animationEnd;
    private static AnimatorSet currentAnimatorSet;
    private static AnimatorSet nextAnimatorSet;
    private static Runnable switchRunnable;
    public static final IconSwitchManager INSTANCE = new IconSwitchManager();
    public static final Handler mainHandler = SystemUIThreadUtil.getMainHandler();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.output.page.IconSwitchManager$setAnimation$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ View $current;

        @Override // java.lang.Runnable
        public final void run() {
            View view = this.$current;
            if (Intrinsics.areEqual(view != null ? Float.valueOf(view.getAlpha()) : null, 0.0f)) {
                AnimatorSet animatorSet = IconSwitchManager.nextAnimatorSet;
                if (animatorSet != null) {
                    animatorSet.start();
                }
            } else {
                AnimatorSet animatorSet2 = IconSwitchManager.currentAnimatorSet;
                if (animatorSet2 != null) {
                    animatorSet2.start();
                }
            }
            IconSwitchManager.INSTANCE.getClass();
            IconSwitchManager.start();
        }
    }

    public static AnimatorSet getAnimatorSet(View view, View view2) {
        AnimatorSet animatorSet = new AnimatorSet();
        INSTANCE.getClass();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setStartDelay(0L);
        objectAnimatorOfFloat.setInterpolator(new COUIEaseInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(350L);
        objectAnimatorOfFloat2.setStartDelay(150L);
        objectAnimatorOfFloat2.setInterpolator(new COUIEaseInterpolator());
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.addListener(new IconSwitchManager$getAnimatorSet$1$1());
        return animatorSet;
    }

    public static void release() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "IconSwitchManager-->mainHandler removeCallbacks");
        }
        Runnable runnable = switchRunnable;
        if (runnable != null) {
            mainHandler.removeCallbacks(runnable);
        }
        AnimatorSet animatorSet = currentAnimatorSet;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = nextAnimatorSet;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        currentAnimatorSet = null;
        nextAnimatorSet = null;
        animationEnd = null;
        switchRunnable = null;
    }

    public static void start() {
        Runnable runnable = switchRunnable;
        if (runnable != null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "IconSwitchManager-->mainHandler postDelayed ANIMATOR_DURATION");
            }
            mainHandler.postDelayed(runnable, 5000L);
        }
    }

    public final void setAnimation(View view, View view2, Function0 function0) {
        release();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$current = view;
        VarHandle.storeStoreFence();
        switchRunnable = anonymousClass1;
        animationEnd = function0;
        currentAnimatorSet = getAnimatorSet(view, view2);
        nextAnimatorSet = getAnimatorSet(view2, view);
        start();
    }
}
