package com.android.systemui.volume.dialog.ui.utils;

import android.view.View;
import androidx.dynamicanimation.animation.DynamicAnimation;
import com.android.internal.jank.InteractionJankMonitor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class JankListenerFactory {
    private final InteractionJankMonitor interactionJankMonitor;

    public JankListenerFactory(InteractionJankMonitor interactionJankMonitor) {
        this.interactionJankMonitor = interactionJankMonitor;
    }

    public final DynamicAnimation.OnAnimationUpdateListener dismiss(View view) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        JankListenerFactory$createJunkListener$1 jankListenerFactory$createJunkListener$1 = new JankListenerFactory$createJunkListener$1();
        jankListenerFactory$createJunkListener$1.$trackedStart = ref$BooleanRef;
        jankListenerFactory$createJunkListener$1.this$0 = this;
        jankListenerFactory$createJunkListener$1.$view = view;
        jankListenerFactory$createJunkListener$1.$type = "dismiss";
        VarHandle.storeStoreFence();
        return jankListenerFactory$createJunkListener$1;
    }

    public final DynamicAnimation.OnAnimationUpdateListener show(View view) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        JankListenerFactory$createJunkListener$1 jankListenerFactory$createJunkListener$1 = new JankListenerFactory$createJunkListener$1();
        jankListenerFactory$createJunkListener$1.$trackedStart = ref$BooleanRef;
        jankListenerFactory$createJunkListener$1.this$0 = this;
        jankListenerFactory$createJunkListener$1.$view = view;
        jankListenerFactory$createJunkListener$1.$type = "show";
        VarHandle.storeStoreFence();
        return jankListenerFactory$createJunkListener$1;
    }
}
