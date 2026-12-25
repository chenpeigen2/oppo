package com.oplus.systemui.notification.row.menupanel.session;

import android.content.res.Resources;
import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CreateMenuItemsPrepare implements OverlayMenuPrepare {
    public static final String CAUSE_CREATE_ITEMS = "create_items";
    public static final Companion Companion = new Companion();
    private static final String TAG = "CreateMenuItemsPrepare";
    private final Function1 bindItems;
    public boolean cancelled;
    private Job job;
    private final Function1 loadItems;
    private CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.menupanel.session.CreateMenuItemsPrepare$start$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ OverlayMenuPrepareCallback $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OverlayMenuPrepareCallback overlayMenuPrepareCallback, Continuation continuation) {
            super(2, continuation);
            this.$callback = overlayMenuPrepareCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CreateMenuItemsPrepare.this.new AnonymousClass1(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List list;
            CreateMenuItemsPrepare createMenuItemsPrepare;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                    CreateMenuItemsPrepare$start$1$items$1 createMenuItemsPrepare$start$1$items$1 = new CreateMenuItemsPrepare$start$1$items$1(CreateMenuItemsPrepare.this, null);
                    this.label = 1;
                    obj = BuildersKt.withContext(coroutineDispatcher, createMenuItemsPrepare$start$1$items$1, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                list = (List) obj;
                createMenuItemsPrepare = CreateMenuItemsPrepare.this;
            } catch (Resources.NotFoundException e) {
                CreateMenuItemsPrepare.access$failCreateItems(CreateMenuItemsPrepare.this, this.$callback, e);
            } catch (IllegalArgumentException e2) {
                CreateMenuItemsPrepare.access$failCreateItems(CreateMenuItemsPrepare.this, this.$callback, e2);
            } catch (SecurityException e3) {
                CreateMenuItemsPrepare.access$failCreateItems(CreateMenuItemsPrepare.this, this.$callback, e3);
            } catch (CancellationException e4) {
                throw e4;
            } catch (IllegalStateException e5) {
                CreateMenuItemsPrepare.access$failCreateItems(CreateMenuItemsPrepare.this, this.$callback, e5);
            }
            if (createMenuItemsPrepare.cancelled) {
                return Unit.INSTANCE;
            }
            createMenuItemsPrepare.bindItems.invoke(list);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "CreateMenuItemsPrepare-->".concat("create menu items ready size=" + list.size()));
            }
            this.$callback.onReady();
            return Unit.INSTANCE;
        }
    }

    public CreateMenuItemsPrepare(Function1 function1, Function1 function12) {
        this.loadItems = function1;
        this.bindItems = function12;
    }

    public static final void access$failCreateItems(CreateMenuItemsPrepare createMenuItemsPrepare, OverlayMenuPrepareCallback overlayMenuPrepareCallback, Exception exc) {
        createMenuItemsPrepare.getClass();
        LogUtil.e$default(LogUtil.TAG_NOTIFICATION, TAG, "create menu items failed " + exc, null, 8);
        if (createMenuItemsPrepare.cancelled) {
            return;
        }
        overlayMenuPrepareCallback.onFailed(CAUSE_CREATE_ITEMS);
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepare
    public final void cancel() {
        this.cancelled = true;
        Job job = this.job;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        CoroutineScope coroutineScope = this.scope;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel(coroutineScope, null);
        }
        this.scope = null;
        this.job = null;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepare
    public void start(OverlayMenuPrepareCallback overlayMenuPrepareCallback) {
        this.cancelled = false;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob(null).plus(Dispatchers.getMain().getImmediate()));
        this.scope = CoroutineScope;
        this.job = BuildersKt.launch$default(CoroutineScope, null, null, new AnonymousClass1(overlayMenuPrepareCallback, null), 3);
    }
}
