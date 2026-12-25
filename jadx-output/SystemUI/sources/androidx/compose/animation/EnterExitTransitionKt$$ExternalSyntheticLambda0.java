package androidx.compose.animation;

import androidx.compose.animation.core.Transition;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class EnterExitTransitionKt$$ExternalSyntheticLambda0 implements GraphicsLayerBlockForEnterExit {
    public /* synthetic */ Transition.DeferredAnimation f$0;
    public /* synthetic */ Transition.DeferredAnimation f$1;
    public /* synthetic */ Transition f$2;
    public /* synthetic */ EnterTransition f$3;
    public /* synthetic */ ExitTransition f$4;
    public /* synthetic */ Transition.DeferredAnimation f$5;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
    @Override // androidx.compose.animation.GraphicsLayerBlockForEnterExit
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.jvm.functions.Function1 init() {
        /*
            r8 = this;
            androidx.compose.animation.core.Transition$DeferredAnimation r0 = r8.f$0
            androidx.compose.animation.core.Transition$DeferredAnimation r1 = r8.f$1
            androidx.compose.animation.core.Transition r2 = r8.f$2
            androidx.compose.animation.EnterTransition r3 = r8.f$3
            androidx.compose.animation.ExitTransition r4 = r8.f$4
            androidx.compose.animation.core.Transition$DeferredAnimation r8 = r8.f$5
            r5 = 0
            if (r0 == 0) goto L1e
            androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$alpha$1 r6 = new androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$alpha$1
            r6.<init>()
            androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$alpha$2 r7 = new androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$alpha$2
            r7.<init>()
            androidx.compose.runtime.State r0 = r0.animate(r6, r7)
            goto L1f
        L1e:
            r0 = r5
        L1f:
            if (r1 == 0) goto L30
            androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$scale$1 r6 = new androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$scale$1
            r6.<init>()
            androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$scale$2 r7 = new androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$scale$2
            r7.<init>()
            androidx.compose.runtime.State r1 = r1.animate(r6, r7)
            goto L31
        L30:
            r1 = r5
        L31:
            java.lang.Object r2 = r2.getCurrentState()
            androidx.compose.animation.EnterExitState r6 = androidx.compose.animation.EnterExitState.PreEnter
            if (r2 != r6) goto L59
            androidx.compose.animation.TransitionData r2 = r3.getData$animation()
            androidx.compose.animation.Scale r2 = r2.getScale()
            if (r2 == 0) goto L4c
        L43:
            long r6 = r2.m66getTransformOriginSzJe1aQ()
            androidx.compose.ui.graphics.TransformOrigin r2 = androidx.compose.ui.graphics.TransformOrigin.m3179boximpl(r6)
            goto L77
        L4c:
            androidx.compose.animation.TransitionData r2 = r4.getData$animation()
            androidx.compose.animation.Scale r2 = r2.getScale()
            if (r2 == 0) goto L57
            goto L43
        L57:
            r2 = r5
            goto L77
        L59:
            androidx.compose.animation.TransitionData r2 = r4.getData$animation()
            androidx.compose.animation.Scale r2 = r2.getScale()
            if (r2 == 0) goto L6c
        L63:
            long r6 = r2.m66getTransformOriginSzJe1aQ()
            androidx.compose.ui.graphics.TransformOrigin r2 = androidx.compose.ui.graphics.TransformOrigin.m3179boximpl(r6)
            goto L77
        L6c:
            androidx.compose.animation.TransitionData r2 = r3.getData$animation()
            androidx.compose.animation.Scale r2 = r2.getScale()
            if (r2 == 0) goto L57
            goto L63
        L77:
            if (r8 == 0) goto L84
            androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$1 r5 = new kotlin.jvm.functions.Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$1
                static {
                    /*
                        androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$1 r0 = new androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$1) androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$1.INSTANCE androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$1.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 1
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$1.<init>():void");
                }

                @Override // kotlin.jvm.functions.Function1
                public final java.lang.Object invoke(java.lang.Object r2) {
                    /*
                        r1 = this;
                        androidx.compose.animation.core.Transition$Segment r2 = (androidx.compose.animation.core.Transition.Segment) r2
                        r1 = 0
                        r2 = 7
                        r0 = 0
                        androidx.compose.animation.core.SpringSpec r1 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r0, r0, r1, r2)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$1.invoke(java.lang.Object):java.lang.Object");
                }
            }
            androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$2 r6 = new androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$2
            r6.<init>()
            androidx.compose.runtime.State r5 = r8.animate(r5, r6)
        L84:
            androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$block$1 r8 = new androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$block$1
            r8.<init>()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.EnterExitTransitionKt$$ExternalSyntheticLambda0.init():kotlin.jvm.functions.Function1");
    }
}
