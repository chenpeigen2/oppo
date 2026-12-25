package com.oplus.systemui.plugins.qs.util;

import android.util.Property;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AnimatableProperty$Companion$from$1 extends AnimatableProperty {
    public /* synthetic */ int $animatorTag;
    public /* synthetic */ int $endValueTag;
    public /* synthetic */ AnimatableProperty$Companion$from$property$1 $property;
    public /* synthetic */ int $startValueTag;

    @Override // com.oplus.systemui.plugins.qs.util.AnimatableProperty
    public int getAnimationEndTag() {
        return this.$endValueTag;
    }

    @Override // com.oplus.systemui.plugins.qs.util.AnimatableProperty
    public int getAnimationStartTag() {
        return this.$startValueTag;
    }

    @Override // com.oplus.systemui.plugins.qs.util.AnimatableProperty
    public int getAnimatorTag() {
        return this.$animatorTag;
    }

    @Override // com.oplus.systemui.plugins.qs.util.AnimatableProperty
    public Property<View, Float> getProperty() {
        return this.$property;
    }
}
