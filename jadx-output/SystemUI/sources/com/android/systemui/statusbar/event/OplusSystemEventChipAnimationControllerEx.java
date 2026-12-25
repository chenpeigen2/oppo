package com.android.systemui.statusbar.event;

import android.content.Context;
import androidx.core.animation.Animator;
import androidx.core.animation.ValueAnimator;
import com.android.systemui.statusbar.events.SystemEventChipAnimationController;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusSystemEventChipAnimationControllerEx implements SystemEventChipAnimationController {
    public OplusSystemEventChipAnimationControllerEx(Context context, StatusBarWindowController statusBarWindowController) {
    }

    @Override // com.android.systemui.statusbar.events.SystemEventChipAnimationController
    public void announceForAccessibility(String str) {
    }

    public void init() {
    }

    @Override // com.android.systemui.statusbar.events.SystemEventChipAnimationController, com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public /* bridge */ /* synthetic */ Animator onHidePersistentDot() {
        return super.onHidePersistentDot();
    }

    @Override // com.android.systemui.statusbar.events.SystemEventChipAnimationController, com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public Animator onSystemEventAnimationBegin() {
        return ValueAnimator.ofFloat(0.0f, 1.0f);
    }

    @Override // com.android.systemui.statusbar.events.SystemEventChipAnimationController, com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public Animator onSystemEventAnimationFinish(boolean z) {
        return ValueAnimator.ofFloat(0.0f, 1.0f);
    }

    @Override // com.android.systemui.statusbar.events.SystemEventChipAnimationController, com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public /* bridge */ /* synthetic */ Animator onSystemStatusAnimationTransitionToPersistentDot(String str, List list) {
        return super.onSystemStatusAnimationTransitionToPersistentDot(str, list);
    }

    @Override // com.android.systemui.statusbar.events.SystemEventChipAnimationController
    public void prepareChipAnimation(Function1 function1) {
    }

    @Override // com.android.systemui.statusbar.events.SystemEventChipAnimationController
    public final void stop() {
    }
}
