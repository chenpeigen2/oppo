package com.oplus.systemui.keyguard.dagger;

import com.oplus.keyguard.plugin.KeyguardPlugin;
import com.oplus.systemui.keyguard.view.CustomOplusKeyguardStyleClock;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class KeyguardModuleExImpl_Companion_ProvideKeyguardStylePluginFactory implements Factory {
    public static KeyguardPlugin provideKeyguardStylePlugin(CustomOplusKeyguardStyleClock customOplusKeyguardStyleClock) {
        KeyguardPlugin keyguardPluginProvideKeyguardStylePlugin = KeyguardModuleExImpl.Companion.provideKeyguardStylePlugin(customOplusKeyguardStyleClock);
        keyguardPluginProvideKeyguardStylePlugin.getClass();
        return keyguardPluginProvideKeyguardStylePlugin;
    }
}
