package com.android.systemui.util.animation;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.util.Log;
import android.view.Display;
import com.airbnb.lottie.LottieAnimationView;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ScreenOffAnimationGuardKt$enableScreenOffAnimationGuard$screenOffListenerGuard$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ WeakReference $animationView;
    public /* synthetic */ LottieAnimationView $this_enableScreenOffAnimationGuard;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        String strValueOf;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.$animationView.get();
        if (lottieAnimationView != null) {
            LottieAnimationView lottieAnimationView2 = this.$this_enableScreenOffAnimationGuard;
            if (Intrinsics.areEqual(lottieAnimationView.getTag(R.id.screen_off_animation_guard_reported_wtf), Boolean.TRUE)) {
                return;
            }
            try {
                strValueOf = lottieAnimationView.getId() != -1 ? lottieAnimationView.getResources().getResourceEntryName(lottieAnimationView.getId()) : "no-id";
            } catch (Resources.NotFoundException unused) {
                strValueOf = String.valueOf(lottieAnimationView.getId());
            }
            Display display = lottieAnimationView.getDisplay();
            if (display == null || display.getCommittedState() != 1) {
                if (Log.isLoggable("AnimationGuard", 3)) {
                    BluetoothUtils$$ExternalSyntheticOutline0.m("Lottie view ", strValueOf, " is running while screen is on", "AnimationGuard");
                    return;
                }
                return;
            }
            if (((Integer) lottieAnimationView2.getTag(R.id.screen_off_animation_guard_screen_off_updates)).intValue() >= 2) {
                Log.wtf("AnimationGuard", "Lottie view " + strValueOf + " is running while screen is off; more than 2 updates");
                lottieAnimationView.setTag(R.id.screen_off_animation_guard_reported_wtf, Boolean.TRUE);
                return;
            }
            int iIntValue = ((Integer) lottieAnimationView2.getTag(R.id.screen_off_animation_guard_screen_off_updates)).intValue() + 1;
            if (Log.isLoggable("AnimationGuard", 3)) {
                Log.d("AnimationGuard", "Lottie view " + strValueOf + " is running while screen is off # updates=" + iIntValue);
            }
            lottieAnimationView2.setTag(R.id.screen_off_animation_guard_screen_off_updates, Integer.valueOf(iIntValue));
        }
    }
}
