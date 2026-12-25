package com.android.systemui.statusbar.notification.interruption;

import com.android.wm.shell.bubbles.Bubbles;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PeekAlreadyBubbledSuppressor$shouldSuppress$bubblesCanShowNotification$1 implements Function {
    public static final PeekAlreadyBubbledSuppressor$shouldSuppress$bubblesCanShowNotification$1 INSTANCE = new PeekAlreadyBubbledSuppressor$shouldSuppress$bubblesCanShowNotification$1();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Boolean.valueOf(((Bubbles) obj).canShowBubbleNotification());
    }
}
