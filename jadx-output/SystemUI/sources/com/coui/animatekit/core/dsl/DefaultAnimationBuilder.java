package com.coui.animatekit.core.dsl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DefaultAnimationBuilder extends AnimationBuilder {
    public DefaultAnimationBuilder(Object obj) {
        super(obj);
    }

    @Override // com.coui.animatekit.core.dsl.AnimationBuilder
    public DefaultAnimationBuilder createNew() {
        return new DefaultAnimationBuilder(getTarget());
    }
}
