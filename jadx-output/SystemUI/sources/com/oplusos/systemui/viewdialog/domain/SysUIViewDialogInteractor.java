package com.oplusos.systemui.viewdialog.domain;

import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.notification.helper.OsenseHelper;
import com.oplus.systemui.statusbar.notification.helper.OsenseHelperImpl;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter;
import com.oplusos.systemui.viewdialog.data.repository.ViewDialogDataRepository;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SysUIViewDialogInteractor {
    private final SharedFlow backActionEvent;
    private final SharedFlow cancelAnimationActionEvent;
    private final SharedFlow dismissDialogEvent;
    private final CoroutineScope mainCoroutineScope;
    private final ViewDialogDataRepository repository;
    private final SharedFlow showDialogEvent;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.viewdialog.domain.SysUIViewDialogInteractor$cancelDetailAnimation$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SysUIViewDialogInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ViewDialogDataRepository viewDialogDataRepository = SysUIViewDialogInteractor.this.repository;
                this.label = 1;
                if (viewDialogDataRepository.cancelDetailAnimation(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.viewdialog.domain.SysUIViewDialogInteractor$dismissDialog$1, reason: invalid class name and case insensitive filesystem */
    final class C23341 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $type;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23341(String str, Continuation continuation) {
            super(2, continuation);
            this.$type = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SysUIViewDialogInteractor.this.new C23341(this.$type, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23341) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ViewDialogDataRepository viewDialogDataRepository = SysUIViewDialogInteractor.this.repository;
                String str = this.$type;
                this.label = 1;
                if (viewDialogDataRepository.dismissDialog(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.viewdialog.domain.SysUIViewDialogInteractor$onBackAction$1, reason: invalid class name and case insensitive filesystem */
    final class C23351 extends SuspendLambda implements Function2 {
        int label;

        public C23351(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SysUIViewDialogInteractor.this.new C23351(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23351) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ViewDialogDataRepository viewDialogDataRepository = SysUIViewDialogInteractor.this.repository;
                this.label = 1;
                if (viewDialogDataRepository.onBackAction(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.viewdialog.domain.SysUIViewDialogInteractor$showDialog$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    final class C23361 extends SuspendLambda implements Function2 {
        final /* synthetic */ ViewDialogAdapter $adapter;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23361(ViewDialogAdapter viewDialogAdapter, Continuation continuation) {
            super(2, continuation);
            this.$adapter = viewDialogAdapter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SysUIViewDialogInteractor.this.new C23361(this.$adapter, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23361) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ViewDialogDataRepository viewDialogDataRepository = SysUIViewDialogInteractor.this.repository;
                ViewDialogAdapter viewDialogAdapter = this.$adapter;
                this.label = 1;
                if (viewDialogDataRepository.showDialog(viewDialogAdapter, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public SysUIViewDialogInteractor(CoroutineScope coroutineScope, ViewDialogDataRepository viewDialogDataRepository) {
        this.mainCoroutineScope = coroutineScope;
        this.repository = viewDialogDataRepository;
        this.showDialogEvent = viewDialogDataRepository.getShowDialogEvent();
        this.dismissDialogEvent = viewDialogDataRepository.getDismissDialogEvent();
        this.backActionEvent = viewDialogDataRepository.getBackActionEvent();
        this.cancelAnimationActionEvent = viewDialogDataRepository.getCancelAnimationActionEvent();
    }

    public final void cancelDetailAnimation() {
        BuildersKt.launch$default(this.mainCoroutineScope, null, null, new AnonymousClass1(null), 3);
    }

    public final void dismissDialog(String str) {
        BuildersKt.launch$default(this.mainCoroutineScope, null, null, new C23341(str, null), 3);
    }

    public final SharedFlow getBackActionEvent() {
        return this.backActionEvent;
    }

    public final SharedFlow getCancelAnimationActionEvent() {
        return this.cancelAnimationActionEvent;
    }

    public final SharedFlow getDismissDialogEvent() {
        return this.dismissDialogEvent;
    }

    public final SharedFlow getShowDialogEvent() {
        return this.showDialogEvent;
    }

    public final void onBackAction() {
        BuildersKt.launch$default(this.mainCoroutineScope, null, null, new C23351(null), 3);
    }

    public final void showDialog(ViewDialogAdapter viewDialogAdapter) {
        ((OsenseHelperImpl) ((OsenseHelper) DependencyEx.sDependency.getDependency(OsenseHelper.class))).requestQsDetailDialog();
        BuildersKt.launch$default(this.mainCoroutineScope, null, null, new C23361(viewDialogAdapter, null), 3);
    }
}
