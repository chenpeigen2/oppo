package com.oplusos.systemui.common.observer;

import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AbstractObserver$Companion$toSystemUri$1 implements Function {
    public static final AbstractObserver$Companion$toSystemUri$1 INSTANCE = new AbstractObserver$Companion$toSystemUri$1();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return MultiUserContentHelper.Companion.getSystemUri((String) obj);
    }
}
