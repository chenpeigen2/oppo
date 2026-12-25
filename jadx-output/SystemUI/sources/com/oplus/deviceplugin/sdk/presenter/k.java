package com.oplus.deviceplugin.sdk.presenter;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class k extends SuspendLambda implements Function2 {
    public int a;
    public final /* synthetic */ l b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, int i, boolean z, Continuation continuation) {
        super(2, continuation);
        this.b = lVar;
        this.c = i;
        this.d = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.b, this.c, this.d, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((k) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x019e, code lost:
    
        if (com.oplus.deviceplugin.sdk.presenter.l.a(r0) == r6) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00fd A[Catch: all -> 0x0027, TryCatch #2 {all -> 0x0027, blocks: (B:6:0x0022, B:12:0x0030, B:22:0x00a1, B:24:0x00ab, B:27:0x00b2, B:37:0x00f9, B:39:0x00fd, B:41:0x0105, B:44:0x0111, B:47:0x0119, B:49:0x0123, B:54:0x014f, B:56:0x015d, B:58:0x0167, B:60:0x0192, B:61:0x0195, B:33:0x00d3, B:35:0x00f5, B:34:0x00e2, B:15:0x0039, B:18:0x0052, B:19:0x0057), top: B:73:0x001c, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0111 A[Catch: all -> 0x0027, TryCatch #2 {all -> 0x0027, blocks: (B:6:0x0022, B:12:0x0030, B:22:0x00a1, B:24:0x00ab, B:27:0x00b2, B:37:0x00f9, B:39:0x00fd, B:41:0x0105, B:44:0x0111, B:47:0x0119, B:49:0x0123, B:54:0x014f, B:56:0x015d, B:58:0x0167, B:60:0x0192, B:61:0x0195, B:33:0x00d3, B:35:0x00f5, B:34:0x00e2, B:15:0x0039, B:18:0x0052, B:19:0x0057), top: B:73:0x001c, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0123 A[Catch: all -> 0x0027, TRY_LEAVE, TryCatch #2 {all -> 0x0027, blocks: (B:6:0x0022, B:12:0x0030, B:22:0x00a1, B:24:0x00ab, B:27:0x00b2, B:37:0x00f9, B:39:0x00fd, B:41:0x0105, B:44:0x0111, B:47:0x0119, B:49:0x0123, B:54:0x014f, B:56:0x015d, B:58:0x0167, B:60:0x0192, B:61:0x0195, B:33:0x00d3, B:35:0x00f5, B:34:0x00e2, B:15:0x0039, B:18:0x0052, B:19:0x0057), top: B:73:0x001c, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015d A[Catch: all -> 0x0027, TryCatch #2 {all -> 0x0027, blocks: (B:6:0x0022, B:12:0x0030, B:22:0x00a1, B:24:0x00ab, B:27:0x00b2, B:37:0x00f9, B:39:0x00fd, B:41:0x0105, B:44:0x0111, B:47:0x0119, B:49:0x0123, B:54:0x014f, B:56:0x015d, B:58:0x0167, B:60:0x0192, B:61:0x0195, B:33:0x00d3, B:35:0x00f5, B:34:0x00e2, B:15:0x0039, B:18:0x0052, B:19:0x0057), top: B:73:0x001c, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0192 A[Catch: all -> 0x0027, TryCatch #2 {all -> 0x0027, blocks: (B:6:0x0022, B:12:0x0030, B:22:0x00a1, B:24:0x00ab, B:27:0x00b2, B:37:0x00f9, B:39:0x00fd, B:41:0x0105, B:44:0x0111, B:47:0x0119, B:49:0x0123, B:54:0x014f, B:56:0x015d, B:58:0x0167, B:60:0x0192, B:61:0x0195, B:33:0x00d3, B:35:0x00f5, B:34:0x00e2, B:15:0x0039, B:18:0x0052, B:19:0x0057), top: B:73:0x001c, inners: #3 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.deviceplugin.sdk.presenter.k.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
