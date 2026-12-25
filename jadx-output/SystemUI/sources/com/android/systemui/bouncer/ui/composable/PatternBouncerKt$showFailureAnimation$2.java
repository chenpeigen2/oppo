package com.android.systemui.bouncer.ui.composable;

import androidx.compose.animation.core.Animatable;
import com.android.systemui.bouncer.ui.viewmodel.PatternDotViewModel;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PatternBouncerKt$showFailureAnimation$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<List<PatternDotViewModel>> $dotsByRow;
    final /* synthetic */ Map<PatternDotViewModel, Animatable> $scalingAnimatables;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PatternBouncerKt$showFailureAnimation$2(List list, Map map, Continuation continuation) {
        super(2, continuation);
        this.$dotsByRow = list;
        this.$scalingAnimatables = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PatternBouncerKt$showFailureAnimation$2 patternBouncerKt$showFailureAnimation$2 = new PatternBouncerKt$showFailureAnimation$2(this.$dotsByRow, this.$scalingAnimatables, continuation);
        patternBouncerKt$showFailureAnimation$2.L$0 = obj;
        return patternBouncerKt$showFailureAnimation$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PatternBouncerKt$showFailureAnimation$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        List<List<PatternDotViewModel>> list = this.$dotsByRow;
        Map<PatternDotViewModel, Animatable> map = this.$scalingAnimatables;
        int i = 0;
        for (Object obj2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            Iterator it = ((List) obj2).iterator();
            while (it.hasNext()) {
                Animatable animatable = map.get((PatternDotViewModel) it.next());
                if (animatable != null) {
                    BuildersKt.launch$default(coroutineScope, null, null, new PatternBouncerKt$showFailureAnimation$2$1$1$1$1(animatable, i, null), 3);
                }
            }
            i = i2;
        }
        return Unit.INSTANCE;
    }
}
