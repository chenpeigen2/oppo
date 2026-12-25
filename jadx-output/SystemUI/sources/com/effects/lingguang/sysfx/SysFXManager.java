package com.effects.lingguang.sysfx;

import android.animation.AnimatorListenerAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface SysFXManager {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Configuration {
        String jsonCfg;
    }

    void addListener(AnimatorListenerAdapter animatorListenerAdapter);

    void clearListeners();

    void configure(Configuration configuration);

    Configuration getConfig();

    void setCurrentFraction(int i, float f);

    void startEffect(int i);
}
