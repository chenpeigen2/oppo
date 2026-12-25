package com.oplus.systemui.keyguard.dagger;

import com.android.systemui.keyguard.IKeyguardTipsViewController;
import com.oplus.keyguard.plugin.BaseUIPlugin;
import com.oplus.keyguard.plugin.ClockPlugin;
import com.oplus.keyguard.plugin.KeyguardPlugin;
import com.oplus.keyguard.plugin.WidgetPlugin;
import com.oplus.systemui.keyguard.view.CustomOplusKeyguardStyleClock;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface KeyguardModuleExImpl {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final BaseUIPlugin provideKeyguardStyleBaseUIPlugin(KeyguardPlugin keyguardPlugin) {
            return keyguardPlugin.getBaseUIPlugin();
        }

        public final ClockPlugin provideKeyguardStyleClockPlugin(KeyguardPlugin keyguardPlugin) {
            return keyguardPlugin.getClockPlugin();
        }

        public final KeyguardPlugin provideKeyguardStylePlugin(CustomOplusKeyguardStyleClock customOplusKeyguardStyleClock) {
            return customOplusKeyguardStyleClock.getKeyguardPlugin();
        }

        public final WidgetPlugin provideKeyguardStyleWidgetPlugin(KeyguardPlugin keyguardPlugin) {
            return keyguardPlugin.getWidgetPlugin();
        }

        public final IKeyguardTipsViewController provideKeyguardTipsViewController(Provider provider, Provider provider2) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isSupportOplusGLPictorial) {
                Object obj = provider2.get();
                obj.getClass();
                return (IKeyguardTipsViewController) obj;
            }
            Object obj2 = provider.get();
            obj2.getClass();
            return (IKeyguardTipsViewController) obj2;
        }
    }
}
