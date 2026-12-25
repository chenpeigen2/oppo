package com.android.compose.animation.scene.reveal;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.transformation.PropertyTransformationScope;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ContainerRevealKt$$ExternalSyntheticLambda0 implements Function4 {
    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        float fFloatValue = ((Float) obj2).floatValue();
        if (((PropertyTransformationScope) obj).mo4862targetSizeMVAzaBE((ElementKey) obj4, (ContentKey) obj3) != null) {
            return Float.valueOf(((int) (r1.packedValue & 4294967295L)) * fFloatValue);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
        return null;
    }
}
