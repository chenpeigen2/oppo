package com.oplus.systemui.qs.base.springtransition;

import java.util.List;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ITransitionDesc {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String MAIN_TRANSITION = "进入退出编辑态-默认动画";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String MAIN_TRANSITION = "进入退出编辑态-默认动画";
    }

    List<Pair<Object, Class<?>>> collectProperties(String str, List<Pair<Object, Class<?>>> list);
}
