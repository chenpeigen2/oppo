package com.android.systemui.scene.shared.logger;

import com.android.compose.gesture.NestedDraggableNode$detectDrags$2$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SceneLogger$$ExternalSyntheticLambda18 implements Function1 {
    public /* synthetic */ boolean f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        LogMessage logMessage = (LogMessage) obj;
        StringBuilder sb = new StringBuilder();
        sb.append("Scene changed: " + logMessage.getStr1());
        String str3 = logMessage.getStr3();
        if (str3 != null) {
            NestedDraggableNode$detectDrags$2$$ExternalSyntheticOutline0.m(" (keyguardState=", str3, ")", sb);
        }
        if (z) {
            sb.append(" (instant)");
        }
        sb.append(", reason: " + logMessage.getStr2());
        return sb.toString();
    }
}
