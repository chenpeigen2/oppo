package com.oplus.pantaconnect.sdk.ext;

import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CompletableFutureExt {
    public static final /* synthetic */ <T> Object asResult(CompletableFuture<T> completableFuture) {
        try {
            return Result.m10817constructorimpl(completableFuture.get());
        } catch (Exception e) {
            return Result.m10817constructorimpl(ResultKt.createFailure(e));
        }
    }

    public static final <T, W> CompletableFuture<W> map(CompletableFuture<T> completableFuture, Function1 function1) {
        new CompletableFuture();
        Intrinsics.throwUndefinedForReified();
        throw null;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.pantaconnect.sdk.ext.CompletableFutureExt$map$2, reason: invalid class name */
    public final class AnonymousClass2<T, R> implements Function {
        public final /* synthetic */ CompletableFuture<Object> $completableFuture;

        public AnonymousClass2(CompletableFuture<Object> completableFuture) {
            this.$completableFuture = completableFuture;
        }

        @Override // java.util.function.Function
        public final Void apply(Throwable th) {
            this.$completableFuture.completeExceptionally(th);
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.pantaconnect.sdk.ext.CompletableFutureExt$map$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function1 {
        public final /* synthetic */ CompletableFuture<Object> $completableFuture;
        public final /* synthetic */ Function1 $mapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CompletableFuture<Object> completableFuture, Function1 function1) {
            super(1);
            this.$completableFuture = completableFuture;
            this.$mapper = function1;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m10079invoke(Object obj) {
            this.$completableFuture.complete(this.$mapper.invoke(obj));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m10079invoke(obj);
            return Unit.INSTANCE;
        }
    }
}
