package com.oplus.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.row.ExpandableView;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusExpandableViewStateExImpl$Companion$ANIMATION_COLOR_TRANSITION_PROPERTY$2 implements Function {
    public static final OplusExpandableViewStateExImpl$Companion$ANIMATION_COLOR_TRANSITION_PROPERTY$2 INSTANCE = new OplusExpandableViewStateExImpl$Companion$ANIMATION_COLOR_TRANSITION_PROPERTY$2();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Float.valueOf(((ExpandableView) obj).mExpandableViewEx.getColorTransitionProgress());
    }
}
