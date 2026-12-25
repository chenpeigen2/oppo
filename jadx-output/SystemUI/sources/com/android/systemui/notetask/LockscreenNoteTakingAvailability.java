package com.android.systemui.notetask;

import android.content.Context;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LockscreenNoteTakingAvailability {
    private final CoroutineDispatcher bgDispatcher;
    private final Context context;
    private final Lazy isLegacyUnconsentedLockScreenNoteTakingSupported$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notetask.LockscreenNoteTakingAvailability$isLockscreenNoteTakingEnabled$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return LockscreenNoteTakingAvailability.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(LockscreenNoteTakingAvailability.access$isLegacyUnconsentedLockScreenNoteTakingSupported(LockscreenNoteTakingAvailability.this));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notetask.LockscreenNoteTakingAvailability$shouldShowNotesInLockscreenShortcutPicker$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14722 extends SuspendLambda implements Function2 {
        int label;

        public C14722(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return LockscreenNoteTakingAvailability.this.new C14722(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14722) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(LockscreenNoteTakingAvailability.access$isLegacyUnconsentedLockScreenNoteTakingSupported(LockscreenNoteTakingAvailability.this));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public LockscreenNoteTakingAvailability(Context context, CoroutineDispatcher coroutineDispatcher) {
        this.context = context;
        this.bgDispatcher = coroutineDispatcher;
        LockscreenNoteTakingAvailability$$ExternalSyntheticLambda0 lockscreenNoteTakingAvailability$$ExternalSyntheticLambda0 = new LockscreenNoteTakingAvailability$$ExternalSyntheticLambda0();
        lockscreenNoteTakingAvailability$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.isLegacyUnconsentedLockScreenNoteTakingSupported$delegate = LazyKt__LazyJVMKt.lazy(lockscreenNoteTakingAvailability$$ExternalSyntheticLambda0);
    }

    public static final boolean access$isLegacyUnconsentedLockScreenNoteTakingSupported(LockscreenNoteTakingAvailability lockscreenNoteTakingAvailability) {
        return ((Boolean) lockscreenNoteTakingAvailability.isLegacyUnconsentedLockScreenNoteTakingSupported$delegate.getValue()).booleanValue();
    }

    public final Object isLockscreenNoteTakingEnabled(Continuation continuation) {
        return BuildersKt.withContext(this.bgDispatcher, new AnonymousClass2(null), continuation);
    }

    public final Object shouldShowNotesInLockscreenShortcutPicker(Continuation continuation) {
        return BuildersKt.withContext(this.bgDispatcher, new C14722(null), continuation);
    }
}
