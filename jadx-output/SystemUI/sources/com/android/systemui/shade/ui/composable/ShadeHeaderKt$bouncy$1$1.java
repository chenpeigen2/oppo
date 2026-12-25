package com.android.systemui.shade.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.ui.unit.Density;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ShadeHeaderKt$bouncy$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Animatable $animatable;
    final /* synthetic */ Density $density;
    final /* synthetic */ boolean $isEnabled;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShadeHeaderKt$bouncy$1$1(boolean z, Animatable animatable, Density density, Continuation continuation) {
        super(2, continuation);
        this.$isEnabled = z;
        this.$animatable = animatable;
        this.$density = density;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShadeHeaderKt$bouncy$1$1(this.$isEnabled, this.$animatable, this.$density, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShadeHeaderKt$bouncy$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00f6, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(1000, r11) != r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0115, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r6, r7, r8, null, null, r13, 12) == r0) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0071 A[PHI: r11
  0x0071: PHI (r11v8 com.android.systemui.shade.ui.composable.ShadeHeaderKt$bouncy$1$1) = 
  (r11v1 com.android.systemui.shade.ui.composable.ShadeHeaderKt$bouncy$1$1)
  (r11v9 com.android.systemui.shade.ui.composable.ShadeHeaderKt$bouncy$1$1)
 binds: [B:11:0x0031, B:15:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0096 A[PHI: r11
  0x0096: PHI (r11v7 com.android.systemui.shade.ui.composable.ShadeHeaderKt$bouncy$1$1) = 
  (r11v2 com.android.systemui.shade.ui.composable.ShadeHeaderKt$bouncy$1$1)
  (r11v8 com.android.systemui.shade.ui.composable.ShadeHeaderKt$bouncy$1$1)
 binds: [B:10:0x002c, B:18:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c8 A[PHI: r11
  0x00c8: PHI (r11v6 com.android.systemui.shade.ui.composable.ShadeHeaderKt$bouncy$1$1) = 
  (r11v3 com.android.systemui.shade.ui.composable.ShadeHeaderKt$bouncy$1$1)
  (r11v7 com.android.systemui.shade.ui.composable.ShadeHeaderKt$bouncy$1$1)
 binds: [B:9:0x0026, B:21:0x00c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ed A[PHI: r11
  0x00ed: PHI (r11v5 com.android.systemui.shade.ui.composable.ShadeHeaderKt$bouncy$1$1) = 
  (r11v4 com.android.systemui.shade.ui.composable.ShadeHeaderKt$bouncy$1$1)
  (r11v6 com.android.systemui.shade.ui.composable.ShadeHeaderKt$bouncy$1$1)
 binds: [B:8:0x0020, B:24:0x00ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00f6 -> B:29:0x00f9). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ui.composable.ShadeHeaderKt$bouncy$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
