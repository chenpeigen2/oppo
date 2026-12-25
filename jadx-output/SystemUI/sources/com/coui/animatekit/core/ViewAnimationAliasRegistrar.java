package com.coui.animatekit.core;

import com.coui.animatekit.core.manager.AnimationRegistry;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ViewAnimationAliasRegistrar {
    public static final ViewAnimationAliasRegistrar INSTANCE = new ViewAnimationAliasRegistrar();
    public static final Set registeredRegistries = Collections.newSetFromMap(new WeakHashMap());

    public final void ensureRegistered(AnimationRegistry animationRegistry) {
        Set set = registeredRegistries;
        synchronized (set) {
            if (set.add(animationRegistry)) {
                animationRegistry.addAliasResolver(new ViewAnimationAliasRegistrar$$ExternalSyntheticLambda0());
            }
        }
    }
}
