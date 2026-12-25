package com.oplus.posteffect.util;

import com.oplus.posteffect.manager.BlurDrawableManager;
import com.oplus.uifirst.OplusUIFirstManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UIFirstUtil {
    public static final UIFirstUtil INSTANCE = new UIFirstUtil();
    private static final Lazy uiFirstManager$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.posteffect.util.UIFirstUtil$uiFirstManager$2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return OplusUIFirstManager.getInstance();
        }
    });

    private final OplusUIFirstManager getUiFirstManager() {
        return (OplusUIFirstManager) uiFirstManager$delegate.getValue();
    }

    public static final void setAsyncBinderUx(boolean z) {
        if (BlurDrawableManager.Companion.getSEnableAsyncBinderUx()) {
            INSTANCE.getUiFirstManager().setBinderThreadUxFlag(-1, z ? 1 : 0);
        }
    }
}
