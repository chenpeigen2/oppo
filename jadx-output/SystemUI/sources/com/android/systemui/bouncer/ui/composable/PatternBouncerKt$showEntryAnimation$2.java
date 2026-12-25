package com.android.systemui.bouncer.ui.composable;

import androidx.compose.animation.core.Animatable;
import com.android.systemui.bouncer.ui.viewmodel.PatternDotViewModel;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PatternBouncerKt$showEntryAnimation$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Map<PatternDotViewModel, Animatable> $dotAppearFadeInAnimatables;
    final /* synthetic */ Map<PatternDotViewModel, Animatable> $dotAppearMoveUpAnimatables;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PatternBouncerKt$showEntryAnimation$2(Map map, Map map2, Continuation continuation) {
        super(2, continuation);
        this.$dotAppearFadeInAnimatables = map;
        this.$dotAppearMoveUpAnimatables = map2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PatternBouncerKt$showEntryAnimation$2 patternBouncerKt$showEntryAnimation$2 = new PatternBouncerKt$showEntryAnimation$2(this.$dotAppearFadeInAnimatables, this.$dotAppearMoveUpAnimatables, continuation);
        patternBouncerKt$showEntryAnimation$2.L$0 = obj;
        return patternBouncerKt$showEntryAnimation$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PatternBouncerKt$showEntryAnimation$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        for (Map.Entry<PatternDotViewModel, Animatable> entry : this.$dotAppearFadeInAnimatables.entrySet()) {
            BuildersKt.launch$default(coroutineScope, null, null, new PatternBouncerKt$showEntryAnimation$2$1$1(entry.getValue(), entry.getKey(), null), 3);
        }
        for (Map.Entry<PatternDotViewModel, Animatable> entry2 : this.$dotAppearMoveUpAnimatables.entrySet()) {
            BuildersKt.launch$default(coroutineScope, null, null, new PatternBouncerKt$showEntryAnimation$2$2$1(entry2.getValue(), entry2.getKey(), null), 3);
        }
        return Unit.INSTANCE;
    }
}
