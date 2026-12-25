package com.oplus.posteffect.config;

import android.content.res.Configuration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ConfigurationObserver {
    boolean getEnable();

    void onChanged(Configuration configuration);

    void setEnable(boolean z);
}
