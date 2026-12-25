package com.oplus.systemui.keyguard.data.quickaffordance;

import com.android.systemui.Dependency;
import com.android.systemui.assist.AssistManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusAssistantQuickAffordanceConfig$launchVoiceAssist$runnable$1 implements Runnable {
    public static final OplusAssistantQuickAffordanceConfig$launchVoiceAssist$runnable$1 INSTANCE = new OplusAssistantQuickAffordanceConfig$launchVoiceAssist$runnable$1();

    @Override // java.lang.Runnable
    public final void run() {
        ((AssistManager) Dependency.sDependency.getDependencyInner(AssistManager.class)).mAssistUtils.launchVoiceAssistFromKeyguard();
    }
}
