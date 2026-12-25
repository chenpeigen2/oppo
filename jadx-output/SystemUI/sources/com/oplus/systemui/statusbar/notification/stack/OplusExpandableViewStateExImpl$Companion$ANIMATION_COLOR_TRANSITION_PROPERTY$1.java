package com.oplus.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.row.ExpandableView;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusExpandableViewStateExImpl$Companion$ANIMATION_COLOR_TRANSITION_PROPERTY$1 implements BiConsumer {
    public static final OplusExpandableViewStateExImpl$Companion$ANIMATION_COLOR_TRANSITION_PROPERTY$1 INSTANCE = new OplusExpandableViewStateExImpl$Companion$ANIMATION_COLOR_TRANSITION_PROPERTY$1();

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        ((ExpandableView) obj).mExpandableViewEx.setColorTransitionProgress(((Number) obj2).floatValue());
    }
}
