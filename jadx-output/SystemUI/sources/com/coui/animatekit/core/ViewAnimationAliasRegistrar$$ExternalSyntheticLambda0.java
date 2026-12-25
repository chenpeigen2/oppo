package com.coui.animatekit.core;

import android.view.View;
import com.coui.animatekit.core.manager.AnimationAliasResolver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ViewAnimationAliasRegistrar$$ExternalSyntheticLambda0 implements AnimationAliasResolver {
    @Override // com.coui.animatekit.core.manager.AnimationAliasResolver
    public final String resolveAlias(Object obj) {
        View view = obj instanceof View ? (View) obj : null;
        if (view != null) {
            return ViewKeyTagKt.getAnimationKeyTag(view);
        }
        return null;
    }
}
