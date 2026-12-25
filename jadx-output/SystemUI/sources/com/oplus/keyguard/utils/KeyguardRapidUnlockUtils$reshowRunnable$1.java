package com.oplus.keyguard.utils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardRapidUnlockUtils$reshowRunnable$1 implements Runnable {
    public static final KeyguardRapidUnlockUtils$reshowRunnable$1 INSTANCE = new KeyguardRapidUnlockUtils$reshowRunnable$1();

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardRapidUnlockUtils.Companion.talkToSurfaceFlingerForLayer(KeyguardRapidUnlockUtils.KEYGUARD_LAYER_NAME, true, "reshow");
    }
}
