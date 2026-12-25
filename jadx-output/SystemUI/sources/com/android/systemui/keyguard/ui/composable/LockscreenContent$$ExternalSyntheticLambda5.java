package com.android.systemui.keyguard.ui.composable;

import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.keyguard.ui.composable.LockscreenContent;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import platform.test.motion.compose.values.MotionTestValueScope;
import platform.test.motion.compose.values.MotionTestValuesProviderNode;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenContent$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ ContentScope f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MotionTestValueScope motionTestValueScope = (MotionTestValueScope) obj;
        Float fCurrentAlpha = this.f$0.currentAlpha(LockscreenElementKeys.INSTANCE.getRoot());
        if (fCurrentAlpha != null) {
            ((MotionTestValuesProviderNode.AnonymousClass1) motionTestValueScope).exportAs(Float.valueOf(fCurrentAlpha.floatValue()), LockscreenContent.LockscreenContentMotionTestKeys.INSTANCE.getAlpha());
        }
        return Unit.INSTANCE;
    }
}
