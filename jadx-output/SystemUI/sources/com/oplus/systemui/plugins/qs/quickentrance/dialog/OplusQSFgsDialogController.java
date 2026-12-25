package com.oplus.systemui.plugins.qs.quickentrance.dialog;

import android.app.ActivityManager;
import android.app.IActivityManager;
import android.content.Context;
import android.os.RemoteException;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.DetailAdapter;
import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.android.systemui.plugins.qs.QSFgs;
import com.android.systemui.plugins.qs.QSQuickEntrance;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.function.Function;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSFgsDialogController implements DetailAdapter {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SeparateQSFgsDialogController";
    private final IActivityManager activityManager = ActivityManager.getService();
    private final OplusQSFgsListAdapter appListAdapter;
    private final Context context;
    private Function<Boolean, Boolean> dismissAction;
    private final QSFgs qsFgs;
    private final QSQuickEntrance quickEntrance;
    private final OplusSeparateQSPlugin.IStub stub;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Callback {
        void handleClick(QSFgs.QSRunningApp qSRunningApp);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.quickentrance.dialog.OplusQSFgsDialogController$showDialog$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ View $view;
        Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.plugins.qs.quickentrance.dialog.OplusQSFgsDialogController$showDialog$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ List<QSFgs.QSRunningApp> $data;
            final /* synthetic */ View $view;
            int label;
            final /* synthetic */ OplusQSFgsDialogController this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.plugins.qs.quickentrance.dialog.OplusQSFgsDialogController$showDialog$2$1$2, reason: invalid class name and collision with other inner class name */
            public final class RunnableC08232 implements Runnable {
                public /* synthetic */ View $view;
                public /* synthetic */ OplusQSFgsDialogController this$0;

                @Override // java.lang.Runnable
                public final void run() {
                    OplusQSFgsDialogController oplusQSFgsDialogController = this.this$0;
                    oplusQSFgsDialogController.dismissAction = oplusQSFgsDialogController.stub.showDialog(this.$view.getContext(), null, true, this.this$0, "fgs_manager_click");
                    this.this$0.qsFgs.setShowPoPWindows();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(OplusQSFgsDialogController oplusQSFgsDialogController, List list, View view, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusQSFgsDialogController;
                this.$data = list;
                this.$view = view;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$data, this.$view, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                List<QSFgs.QSRunningApp> list = this.$data;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    KeyguardService$$ExternalSyntheticOutline0.m(list.size(), "size: ", "SeparateQSFgsDialogController-->", "SystemUi--QuickSettings");
                }
                this.this$0.appListAdapter.setData(this.$data);
                OplusSeparateQSPlugin.IStub iStub = this.this$0.stub;
                OplusQSFgsDialogController oplusQSFgsDialogController = this.this$0;
                View view = this.$view;
                RunnableC08232 runnableC08232 = new RunnableC08232();
                runnableC08232.this$0 = oplusQSFgsDialogController;
                runnableC08232.$view = view;
                VarHandle.storeStoreFence();
                iStub.postQSRunnableDismissingKeyguard(runnableC08232);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(View view, Continuation continuation) {
            super(2, continuation);
            this.$view = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusQSFgsDialogController.this.new AnonymousClass2(this.$view, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<QSFgs.QSRunningApp> runningApps = OplusQSFgsDialogController.this.qsFgs.getRunningApps();
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(OplusQSFgsDialogController.this, runningApps, this.$view, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(runningApps);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.plugins.qs.quickentrance.dialog.OplusQSFgsDialogController$updateAppItemsLocked$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21942 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<QSFgs.QSRunningApp> $runningApps;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21942(List list, Continuation continuation) {
            super(2, continuation);
            this.$runningApps = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusQSFgsDialogController.this.new C21942(this.$runningApps, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C21942) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            OplusQSFgsDialogController.this.appListAdapter.setData(this.$runningApps);
            return Unit.INSTANCE;
        }
    }

    public OplusQSFgsDialogController(Context context, QSFgs qSFgs, QSQuickEntrance qSQuickEntrance, OplusSeparateQSPlugin.IStub iStub) {
        this.context = context;
        this.qsFgs = qSFgs;
        this.quickEntrance = qSQuickEntrance;
        this.stub = iStub;
        OplusQSFgsDialogController$appListAdapter$1 oplusQSFgsDialogController$appListAdapter$1 = new OplusQSFgsDialogController$appListAdapter$1();
        oplusQSFgsDialogController$appListAdapter$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.appListAdapter = new OplusQSFgsListAdapter(oplusQSFgsDialogController$appListAdapter$1);
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public View createDetailView(Context context, ViewGroup viewGroup, boolean z) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.oplus_qs_fgs_dialog, viewGroup, z);
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) viewInflate.requireViewById(R.id.fgs_list);
        cOUIRecyclerView.setLayoutManager(new LinearLayoutManager(context));
        cOUIRecyclerView.setAdapter(this.appListAdapter);
        return viewInflate;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public int getMetricsCategory() {
        return 404;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public String getTag() {
        return "fgs_manager";
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public CharSequence getTitle() {
        return this.context.getResources().getString(R.string.qs_title_foreground_service);
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public final void onDismiss() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "SeparateQSFgsDialogController-->OnDismiss");
        }
        this.dismissAction = null;
        this.qsFgs.setHasDialog(false);
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public final void onShow() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "SeparateQSFgsDialogController-->onShow");
        }
        this.qsFgs.setHasDialog(true);
    }

    public final void showDialog(View view) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "SeparateQSFgsDialogController-->showDialog");
        }
        Function<Boolean, Boolean> function = this.dismissAction;
        if (function != null) {
            function.apply(Boolean.FALSE);
        }
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass2(view, null), 3);
    }

    public final void stopPackage(int i, String str) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "SeparateQSFgsDialogController-->".concat("stopPackage: " + i + ", " + str));
        }
        try {
            this.activityManager.stopAppForUser(str, i);
        } catch (RemoteException e) {
            LogUtil.w$default(LogUtil.TAG_QS, TAG, FileProvider$$ExternalSyntheticOutline0.m("stopPackage exception: ", e.getMessage()), null, 8);
        }
    }

    public final void updateAppItemsLocked(List<QSFgs.QSRunningApp> list) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "SeparateQSFgsDialogController-->".concat("updateAppItemsLocked: dialog: " + this.dismissAction + ", size: " + list.size()));
        }
        if (this.dismissAction == null) {
            return;
        }
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate()), null, null, new C21942(list, null), 3);
    }
}
