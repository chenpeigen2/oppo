package com.android.systemui.communal.data.repository;

import android.content.ComponentName;
import android.os.UserHandle;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelper;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelperImpl;
import com.android.systemui.communal.widgets.GlanceableHubWidgetManager;
import com.android.systemui.communal.widgets.GlanceableHubWidgetManager$$ExternalSyntheticLambda5;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalWidgetRepositoryRemoteImpl implements CommunalWidgetRepository {
    private final CoroutineScope bgScope;
    private final Flow communalWidgets;
    private final GlanceableHubWidgetManager glanceableHubWidgetManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryRemoteImpl$addWidget$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ WidgetConfigurator $configurator;
        final /* synthetic */ ComponentName $provider;
        final /* synthetic */ Integer $rank;
        final /* synthetic */ UserHandle $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ComponentName componentName, UserHandle userHandle, Integer num, WidgetConfigurator widgetConfigurator, Continuation continuation) {
            super(2, continuation);
            this.$provider = componentName;
            this.$user = userHandle;
            this.$rank = num;
            this.$configurator = widgetConfigurator;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalWidgetRepositoryRemoteImpl.this.new AnonymousClass1(this.$provider, this.$user, this.$rank, this.$configurator, continuation);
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
            CommunalWidgetRepositoryRemoteImpl.this.glanceableHubWidgetManager.addWidget(this.$provider, this.$user, this.$rank, this.$configurator);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryRemoteImpl$deleteWidget$1, reason: invalid class name and case insensitive filesystem */
    final class C12651 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $widgetId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12651(int i, Continuation continuation) {
            super(2, continuation);
            this.$widgetId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalWidgetRepositoryRemoteImpl.this.new C12651(this.$widgetId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12651) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            GlanceableHubWidgetManager glanceableHubWidgetManager = CommunalWidgetRepositoryRemoteImpl.this.glanceableHubWidgetManager;
            int i = this.$widgetId;
            glanceableHubWidgetManager.getClass();
            GlanceableHubWidgetManager$$ExternalSyntheticLambda5 glanceableHubWidgetManager$$ExternalSyntheticLambda5 = new GlanceableHubWidgetManager$$ExternalSyntheticLambda5(0);
            glanceableHubWidgetManager$$ExternalSyntheticLambda5.f$0 = i;
            VarHandle.storeStoreFence();
            glanceableHubWidgetManager.runOnService(glanceableHubWidgetManager$$ExternalSyntheticLambda5);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryRemoteImpl$resizeWidget$1, reason: invalid class name and case insensitive filesystem */
    final class C12661 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $appWidgetId;
        final /* synthetic */ int $spanY;
        final /* synthetic */ Map<Integer, Integer> $widgetIdToRankMap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12661(int i, int i2, Map map, Continuation continuation) {
            super(2, continuation);
            this.$appWidgetId = i;
            this.$spanY = i2;
            this.$widgetIdToRankMap = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalWidgetRepositoryRemoteImpl.this.new C12661(this.$appWidgetId, this.$spanY, this.$widgetIdToRankMap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12661) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CommunalWidgetRepositoryRemoteImpl.this.glanceableHubWidgetManager.resizeWidget(this.$appWidgetId, this.$spanY, this.$widgetIdToRankMap);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryRemoteImpl$updateWidgetOrder$1, reason: invalid class name and case insensitive filesystem */
    final class C12671 extends SuspendLambda implements Function2 {
        final /* synthetic */ Map<Integer, Integer> $widgetIdToRankMap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12671(Map map, Continuation continuation) {
            super(2, continuation);
            this.$widgetIdToRankMap = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalWidgetRepositoryRemoteImpl.this.new C12671(this.$widgetIdToRankMap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12671) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CommunalWidgetRepositoryRemoteImpl.this.glanceableHubWidgetManager.updateWidgetOrder(this.$widgetIdToRankMap);
            return Unit.INSTANCE;
        }
    }

    public CommunalWidgetRepositoryRemoteImpl(CoroutineScope coroutineScope, GlanceableHubWidgetManager glanceableHubWidgetManager, GlanceableHubMultiUserHelper glanceableHubMultiUserHelper) {
        this.bgScope = coroutineScope;
        this.glanceableHubWidgetManager = glanceableHubWidgetManager;
        GlanceableHubMultiUserHelperImpl glanceableHubMultiUserHelperImpl = (GlanceableHubMultiUserHelperImpl) glanceableHubMultiUserHelper;
        if (!glanceableHubMultiUserHelperImpl.getGlanceableHubHsumFlagEnabled() || glanceableHubMultiUserHelperImpl.isInHeadlessSystemUser()) {
            this.communalWidgets = glanceableHubWidgetManager.getWidgets();
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            throw null;
        }
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public final void abortRestoreWidgets() {
        throw new IllegalStateException("Restore widgets should be performed on a foreground user");
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public void addWidget(ComponentName componentName, UserHandle userHandle, Integer num, WidgetConfigurator widgetConfigurator) {
        BuildersKt.launch$default(this.bgScope, null, null, new AnonymousClass1(componentName, userHandle, num, widgetConfigurator, null), 3);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public final void deleteWidget(int i) {
        BuildersKt.launch$default(this.bgScope, null, null, new C12651(i, null), 3);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public Flow getCommunalWidgets() {
        return this.communalWidgets;
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public void resizeWidget(int i, int i2, Map<Integer, Integer> map) {
        BuildersKt.launch$default(this.bgScope, null, null, new C12661(i, i2, map, null), 3);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public void restoreWidgets(Map<Integer, Integer> map) {
        throw new IllegalStateException("Restore widgets should be performed on a foreground user");
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public void updateWidgetOrder(Map<Integer, Integer> map) {
        BuildersKt.launch$default(this.bgScope, null, null, new C12671(map, null), 3);
    }
}
