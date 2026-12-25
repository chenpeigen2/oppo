package com.facebook.rebound;

import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SpringConfigRegistry {
    public static final SpringConfigRegistry INSTANCE;
    public Map mSpringConfigMap;

    static {
        SpringConfigRegistry springConfigRegistry = new SpringConfigRegistry();
        springConfigRegistry.mSpringConfigMap = new HashMap();
        springConfigRegistry.addSpringConfig(SpringConfig.defaultConfig, "default config");
        VarHandle.storeStoreFence();
        INSTANCE = springConfigRegistry;
    }

    public static SpringConfigRegistry getInstance() {
        return INSTANCE;
    }

    public final void addSpringConfig(SpringConfig springConfig, String str) {
        if (springConfig == null) {
            Path$$ExternalSyntheticBUOutline0.m("springConfig is required");
        } else {
            if (this.mSpringConfigMap.containsKey(springConfig)) {
                return;
            }
            this.mSpringConfigMap.put(springConfig, str);
        }
    }

    public Map<SpringConfig, String> getAllSpringConfig() {
        return Collections.unmodifiableMap(this.mSpringConfigMap);
    }
}
