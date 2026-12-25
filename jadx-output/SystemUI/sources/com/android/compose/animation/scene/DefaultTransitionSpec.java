package com.android.compose.animation.scene;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DefaultTransitionSpec {
    private final Function1 previewTransformationSpec;
    private final Function1 transformationSpec;

    public DefaultTransitionSpec(Function1 function1, Function1 function12) {
        this.previewTransformationSpec = function1;
        this.transformationSpec = function12;
    }

    public final Function1 getPreviewTransformationSpec() {
        return this.previewTransformationSpec;
    }

    public final Function1 getTransformationSpec() {
        return this.transformationSpec;
    }
}
