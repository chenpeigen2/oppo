package com.android.systemui.notetask.quickaffordance;

import android.os.UserHandle;
import com.android.systemui.notetask.NoteTaskEntryPoint;
import com.android.systemui.notetask.NoteTaskInfoResolver;
import com.android.systemui.notetask.NoteTaskUserResolver;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ NoteTaskInfoResolver $noteTaskInfoResolver;
    final /* synthetic */ NoteTaskUserResolver $userResolver;
    int I$0;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$2(NoteTaskInfoResolver noteTaskInfoResolver, NoteTaskUserResolver noteTaskUserResolver, Continuation continuation) {
        super(2, continuation);
        this.$noteTaskInfoResolver = noteTaskInfoResolver;
        this.$userResolver = noteTaskUserResolver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$2(this.$noteTaskInfoResolver, this.$userResolver, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$2) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NoteTaskInfoResolver noteTaskInfoResolver;
        NoteTaskEntryPoint noteTaskEntryPoint;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            NoteTaskInfoResolver noteTaskInfoResolver2 = this.$noteTaskInfoResolver;
            NoteTaskEntryPoint noteTaskEntryPoint2 = NoteTaskEntryPoint.QUICK_AFFORDANCE;
            NoteTaskUserResolver noteTaskUserResolver = this.$userResolver;
            this.L$0 = noteTaskInfoResolver2;
            this.L$1 = noteTaskEntryPoint2;
            this.I$0 = 0;
            this.label = 1;
            Object userForHandlingNoteTaking = noteTaskUserResolver.getUserForHandlingNoteTaking(noteTaskEntryPoint2, this);
            if (userForHandlingNoteTaking == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = userForHandlingNoteTaking;
            noteTaskInfoResolver = noteTaskInfoResolver2;
            noteTaskEntryPoint = noteTaskEntryPoint2;
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            noteTaskEntryPoint = (NoteTaskEntryPoint) this.L$1;
            noteTaskInfoResolver = (NoteTaskInfoResolver) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        NoteTaskInfoResolver.Companion companion = NoteTaskInfoResolver.Companion;
        return Boxing.boxBoolean(noteTaskInfoResolver.resolveInfo(noteTaskEntryPoint, false, (UserHandle) obj) != null);
    }
}
