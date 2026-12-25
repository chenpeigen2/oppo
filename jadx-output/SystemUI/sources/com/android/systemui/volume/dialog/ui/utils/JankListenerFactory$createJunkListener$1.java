package com.android.systemui.volume.dialog.ui.utils;

import android.view.View;
import androidx.dynamicanimation.animation.DynamicAnimation;
import com.android.internal.jank.InteractionJankMonitor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class JankListenerFactory$createJunkListener$1 implements DynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ Ref$BooleanRef $trackedStart;
    public /* synthetic */ String $type;
    public /* synthetic */ View $view;
    public /* synthetic */ JankListenerFactory this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.ui.utils.JankListenerFactory$createJunkListener$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements DynamicAnimation.OnAnimationEndListener {
        public /* synthetic */ JankListenerFactory this$0;

        @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
        public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
            JankListenerFactory jankListenerFactory = this.this$0;
            if (z) {
                jankListenerFactory.interactionJankMonitor.cancel(55);
            } else {
                jankListenerFactory.interactionJankMonitor.end(55);
            }
        }
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
        JankListenerFactory jankListenerFactory = this.this$0;
        Ref$BooleanRef ref$BooleanRef = this.$trackedStart;
        if (ref$BooleanRef.element) {
            return;
        }
        ref$BooleanRef.element = true;
        jankListenerFactory.interactionJankMonitor.begin(InteractionJankMonitor.Configuration.Builder.withView(55, this.$view).setTag(this.$type));
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = jankListenerFactory;
        VarHandle.storeStoreFence();
        dynamicAnimation.addEndListener(anonymousClass1);
    }
}
