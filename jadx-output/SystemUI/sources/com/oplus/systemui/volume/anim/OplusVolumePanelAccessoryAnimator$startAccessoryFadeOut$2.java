package com.oplus.systemui.volume.anim;

import android.view.View;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.oplus.systemui.volume.utils.VolumePropertyAnimationUtil;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusVolumePanelAccessoryAnimator$startAccessoryFadeOut$2 implements Runnable {
    public /* synthetic */ long $durationMs;
    public /* synthetic */ int $generation;
    public /* synthetic */ Function0 $onUpdate;
    public /* synthetic */ List $targets;
    public /* synthetic */ OplusVolumePanelAccessoryAnimator this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.$generation != this.this$0.accessoryFadeGeneration) {
            return;
        }
        List<View> list = this.$targets;
        long j = this.$durationMs;
        Function0 function0 = this.$onUpdate;
        for (View view : list) {
            if (view.isAttachedToWindow()) {
                float fCoerceIn = RangesKt___RangesKt.coerceIn(view.getScaleX(), 0.8f, 1.0f);
                COUIInEaseInterpolator cOUIInEaseInterpolator = new COUIInEaseInterpolator();
                VolumePropertyAnimationUtil.PropertyAnimationParams propertyAnimationParams = new VolumePropertyAnimationUtil.PropertyAnimationParams(fCoerceIn, view.getAlpha());
                VolumePropertyAnimationUtil.PropertyAnimationParams propertyAnimationParams2 = new VolumePropertyAnimationUtil.PropertyAnimationParams(0.8f, 0.0f);
                OplusVolumePanelAccessoryAnimator$runFadeOutAnimation$1 oplusVolumePanelAccessoryAnimator$runFadeOutAnimation$1 = new OplusVolumePanelAccessoryAnimator$runFadeOutAnimation$1(0);
                oplusVolumePanelAccessoryAnimator$runFadeOutAnimation$1.$onUpdate = function0;
                VarHandle.storeStoreFence();
                VolumePropertyAnimationUtil.viewPropertyAnimation(view, (320 & 2) != 0 ? 0L : 0L, j, cOUIInEaseInterpolator, propertyAnimationParams, propertyAnimationParams2, null, (320 & 128) != 0 ? null : null, (320 & 256) != 0 ? null : oplusVolumePanelAccessoryAnimator$runFadeOutAnimation$1);
            }
        }
    }
}
