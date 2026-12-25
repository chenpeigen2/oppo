package com.android.systemui.communal.ui.viewmodel;

import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetHostView;
import android.util.SizeF;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelper;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelperImpl;
import com.android.systemui.communal.widgets.AppWidgetHostListenerDelegate;
import com.android.systemui.communal.widgets.CommunalAppWidgetHost;
import com.android.systemui.communal.widgets.GlanceableHubWidgetManager;
import com.android.systemui.communal.widgets.GlanceableHubWidgetManager$$ExternalSyntheticLambda5;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalAppWidgetViewModel extends ExclusiveActivatable {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "CommunalAppWidgetViewModel";
    private final Lazy appWidgetHostLazy;
    private final CoroutineContext backgroundContext;
    private final Lazy glanceableHubWidgetManagerLazy;
    private final AppWidgetHostListenerDelegate.Factory listenerDelegateFactory;
    private final GlanceableHubMultiUserHelper multiUserHelper;
    private final Channel requests = ChannelKt.Channel$default(10, 4, BufferOverflow.DROP_OLDEST);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        CommunalAppWidgetViewModel create();
    }

    public CommunalAppWidgetViewModel(CoroutineContext coroutineContext, Lazy lazy, AppWidgetHostListenerDelegate.Factory factory, Lazy lazy2, GlanceableHubMultiUserHelper glanceableHubMultiUserHelper) {
        this.backgroundContext = coroutineContext;
        this.appWidgetHostLazy = lazy;
        this.listenerDelegateFactory = factory;
        this.glanceableHubWidgetManagerLazy = lazy2;
        this.multiUserHelper = glanceableHubMultiUserHelper;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$handleSetListener(com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel r6, int r7, android.appwidget.AppWidgetHost.AppWidgetHostListener r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r6.getClass()
            boolean r0 = r9 instanceof com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleSetListener$1
            if (r0 == 0) goto L16
            r0 = r9
            com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleSetListener$1 r0 = (com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleSetListener$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleSetListener$1 r0 = new com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleSetListener$1
            r0.<init>(r6, r9)
        L1b:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L4b
            if (r2 != r4) goto L45
            java.lang.Object r6 = r0.L$5
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r6 = r0.L$4
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6
            java.lang.Object r6 = r0.L$3
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r6 = r0.L$2
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6
            java.lang.Object r6 = r0.L$1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r6 = r0.L$0
            android.appwidget.AppWidgetHost$AppWidgetHostListener r6 = (android.appwidget.AppWidgetHost.AppWidgetHostListener) r6
            kotlin.ResultKt.throwOnFailure(r9)
            goto La0
        L45:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L4b:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r2 = "CommunalAppWidgetViewModel_"
            r9.<init>(r2)
            r9.append(r7)
            java.lang.String r2 = "#setListenerInner"
            r9.append(r2)
            java.lang.String r9 = r9.toString()
            kotlin.coroutines.CoroutineContext r2 = r6.backgroundContext
            com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleSetListener$2 r5 = new com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleSetListener$2
            r5.<init>(r6, r7, r8, r3)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$1 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$2 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$3 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$4 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$5 = r6
            r0.I$0 = r7
            r6 = 0
            r0.I$1 = r6
            r0.I$2 = r6
            r0.I$3 = r6
            r0.I$4 = r6
            r0.label = r4
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r2, r5, r0)
            if (r6 != r1) goto La0
            return r1
        La0:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel.access$handleSetListener(com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel, int, android.appwidget.AppWidgetHost$AppWidgetHostListener, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$handleUpdateSize(com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel r5, android.util.SizeF r6, android.appwidget.AppWidgetHostView r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r5.getClass()
            boolean r0 = r8 instanceof com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleUpdateSize$1
            if (r0 == 0) goto L16
            r0 = r8
            com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleUpdateSize$1 r0 = (com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleUpdateSize$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleUpdateSize$1 r0 = new com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleUpdateSize$1
            r0.<init>(r5, r8)
        L1b:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L4f
            if (r2 != r4) goto L49
            java.lang.Object r5 = r0.L$6
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            java.lang.Object r5 = r0.L$5
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            java.lang.Object r5 = r0.L$4
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            java.lang.Object r5 = r0.L$3
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            java.lang.Object r5 = r0.L$2
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r0.L$1
            android.appwidget.AppWidgetHostView r5 = (android.appwidget.AppWidgetHostView) r5
            java.lang.Object r5 = r0.L$0
            android.util.SizeF r5 = (android.util.SizeF) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L97
        L49:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L4f:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlin.coroutines.CoroutineContext r5 = r5.backgroundContext
            com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleUpdateSize$2 r8 = new com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$handleUpdateSize$2
            r8.<init>(r7, r6, r3)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$1 = r6
            java.lang.String r6 = "CommunalAppWidgetViewModel#updateSizeInner"
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$2 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$3 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$4 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$5 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$6 = r6
            r6 = 0
            r0.I$0 = r6
            r0.I$1 = r6
            r0.I$2 = r6
            r0.I$3 = r6
            r0.label = r4
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r5, r8, r0)
            if (r5 != r1) goto L97
            return r1
        L97:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel.access$handleUpdateSize(com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel, android.util.SizeF, android.appwidget.AppWidgetHostView, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new CommunalAppWidgetViewModel$onActivated$$inlined$coroutineScopeTraced$1(null, "CommunalAppWidgetViewModel#onActivated", this), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void removeListener(int i) {
        if (!this.multiUserHelper.getGlanceableHubHsumFlagEnabled() || !((GlanceableHubMultiUserHelperImpl) this.multiUserHelper).isInHeadlessSystemUser()) {
            ((CommunalAppWidgetHost) this.appWidgetHostLazy.get()).removeListener(i);
            return;
        }
        GlanceableHubWidgetManager glanceableHubWidgetManager = (GlanceableHubWidgetManager) this.glanceableHubWidgetManagerLazy.get();
        glanceableHubWidgetManager.getClass();
        GlanceableHubWidgetManager$$ExternalSyntheticLambda5 glanceableHubWidgetManager$$ExternalSyntheticLambda5 = new GlanceableHubWidgetManager$$ExternalSyntheticLambda5(1);
        glanceableHubWidgetManager$$ExternalSyntheticLambda5.f$0 = i;
        VarHandle.storeStoreFence();
        glanceableHubWidgetManager.runOnService(glanceableHubWidgetManager$$ExternalSyntheticLambda5);
    }

    public final void setListener(int i, AppWidgetHost.AppWidgetHostListener appWidgetHostListener) {
        this.requests.mo11133trySendJP2dKIU(new SetListener(i, appWidgetHostListener));
    }

    public final void updateSize(SizeF sizeF, AppWidgetHostView appWidgetHostView) {
        this.requests.mo11133trySendJP2dKIU(new UpdateSize(sizeF, appWidgetHostView));
    }
}
