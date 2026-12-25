package com.android.systemui.topui;

import android.app.IActivityManager;
import android.os.RemoteException;
import android.util.Log;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.systemui.dump.DumpManager;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class TopUiControllerImpl implements TopUiController, Dumpable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "TopUiControllerImpl";
    private final IActivityManager activityManager;
    private Job applyJob;
    private final CoroutineContext bgContext;
    public final Set componentsRequestingTopUi = Collections.synchronizedSet(new LinkedHashSet());
    public boolean isTopUiCurrentlyRequested;
    private final CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.topui.TopUiControllerImpl$setRequestTopUi$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $shouldRequestTopUi;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$shouldRequestTopUi = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TopUiControllerImpl.this.new AnonymousClass2(this.$shouldRequestTopUi, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            try {
                TopUiControllerImpl.this.activityManager.setHasTopUi(this.$shouldRequestTopUi);
            } catch (RemoteException e) {
                Log.e(TopUiControllerImpl.TAG, "Failed to call setHasTopUi(" + this.$shouldRequestTopUi + ")", e);
                TopUiControllerImpl.this.isTopUiCurrentlyRequested = this.$shouldRequestTopUi ^ true;
            }
            return Unit.INSTANCE;
        }
    }

    public TopUiControllerImpl(IActivityManager iActivityManager, CoroutineContext coroutineContext, DumpManager dumpManager) {
        this.activityManager = iActivityManager;
        this.bgContext = coroutineContext;
        this.scope = CoroutineScopeKt.CoroutineScope(coroutineContext);
        dumpManager.registerDumpable(this);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("TopUiControllerImpl state:");
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  isTopUiCurrentlyRequested=", this.isTopUiCurrentlyRequested);
        List list = CollectionsKt___CollectionsKt.toList(this.componentsRequestingTopUi);
        printWriter.println("  componentsRequestingTopUi (" + list.size() + "):");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ActionReceiver$$ExternalSyntheticOutline1.m("    - ", (String) it.next(), printWriter);
        }
    }

    @Override // com.android.systemui.topui.TopUiController
    public synchronized void setRequestTopUi(boolean z, String str) {
        boolean z2;
        Set set = this.componentsRequestingTopUi;
        try {
            if ((z ? set.add(str) : set.remove(str)) && this.isTopUiCurrentlyRequested != (z2 = !this.componentsRequestingTopUi.isEmpty())) {
                this.isTopUiCurrentlyRequested = z2;
                Job job = this.applyJob;
                if (job != null) {
                    Job.Key key = Job.Key;
                    job.cancel(null);
                }
                this.applyJob = null;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    Log.d("SystemUi--Common", "TopUiControllerImpl-->".concat("setRequestTopUi tag=" + str + " request=" + z + " aggregate=" + z2));
                }
                OplusSysUiSchedMgr.Companion.getInstance().schedForSystemUiSwitched(z2 ? 1 : 0);
                this.applyJob = BuildersKt.launch$default(this.scope, null, null, new AnonymousClass2(z2, null), 3);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
