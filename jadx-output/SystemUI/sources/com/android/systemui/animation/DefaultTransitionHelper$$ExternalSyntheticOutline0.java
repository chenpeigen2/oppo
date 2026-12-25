package com.android.systemui.animation;

import android.window.TransitionInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class DefaultTransitionHelper$$ExternalSyntheticOutline0 {
    public static int m(TransitionInfo transitionInfo, int i) {
        return transitionInfo.getChanges().size() - i;
    }

    public static void m(StringBuilder sb, String str, long j, String str2) {
        sb.append(str);
        sb.append(j);
        sb.append(str2);
    }
}
