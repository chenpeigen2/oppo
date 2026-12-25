package com.android.systemui.communal.data.repository;

import android.app.backup.BackupManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.os.UserHandle;
import android.os.UserManager;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.common.data.repository.PackageChangeRepository;
import com.android.systemui.communal.data.backup.CommunalBackupUtils;
import com.android.systemui.communal.data.db.CommunalWidgetDao;
import com.android.systemui.communal.data.db.CommunalWidgetDao_Impl;
import com.android.systemui.communal.data.db.CommunalWidgetItem;
import com.android.systemui.communal.data.db.DefaultWidgetPopulation;
import com.android.systemui.communal.shared.model.SpanValue;
import com.android.systemui.communal.widgets.CommunalAppWidgetHost;
import com.android.systemui.communal.widgets.CommunalWidgetHost;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalWidgetRepositoryLocalImpl implements CommunalWidgetRepository {
    public static final Companion Companion = new Companion();
    public static final String TAG = "CommunalWidgetRepositoryLocalImpl";
    private final CommunalAppWidgetHost appWidgetHost;
    private final BackupManager backupManager;
    private final Mutex backupMutex = MutexKt.Mutex(false);
    private final CommunalBackupUtils backupUtils;
    private final CoroutineDispatcher bgDispatcher;
    private final CoroutineScope bgScope;
    private final CommunalSettingsRepository communalSettingsRepository;
    private final CommunalWidgetDao communalWidgetDao;
    private final CommunalWidgetHost communalWidgetHost;
    private final Flow communalWidgets;
    private final DefaultWidgetPopulation defaultWidgetPopulation;
    private final Logger logger;
    private final UserManager userManager;
    private final Flow widgetEntries;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class CommunalWidgetEntry {
        private final CommunalWidgetItem item;
        private AppWidgetProviderInfo providerInfo;
        public final int rank;
        public final int spanY;

        public CommunalWidgetEntry(CommunalWidgetItem communalWidgetItem, int i, int i2, AppWidgetProviderInfo appWidgetProviderInfo) {
            this.item = communalWidgetItem;
            this.rank = i;
            this.spanY = i2;
            this.providerInfo = appWidgetProviderInfo;
        }

        public final CommunalWidgetItem component1() {
            return this.item;
        }

        public final AppWidgetProviderInfo component4() {
            return this.providerInfo;
        }

        public final CommunalWidgetEntry copy(CommunalWidgetItem communalWidgetItem, int i, int i2, AppWidgetProviderInfo appWidgetProviderInfo) {
            return new CommunalWidgetEntry(communalWidgetItem, i, i2, appWidgetProviderInfo);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CommunalWidgetEntry)) {
                return false;
            }
            CommunalWidgetEntry communalWidgetEntry = (CommunalWidgetEntry) obj;
            return Intrinsics.areEqual(this.item, communalWidgetEntry.item) && this.rank == communalWidgetEntry.rank && this.spanY == communalWidgetEntry.spanY && Intrinsics.areEqual(this.providerInfo, communalWidgetEntry.providerInfo);
        }

        public final CommunalWidgetItem getItem() {
            return this.item;
        }

        public final AppWidgetProviderInfo getProviderInfo() {
            return this.providerInfo;
        }

        public final int getRank() {
            return this.rank;
        }

        public final int getSpanY() {
            return this.spanY;
        }

        public final int hashCode() {
            int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.spanY, MonoSpline$$ExternalSyntheticOutline0.m(this.rank, this.item.hashCode() * 31, 31), 31);
            AppWidgetProviderInfo appWidgetProviderInfo = this.providerInfo;
            return iM + (appWidgetProviderInfo == null ? 0 : appWidgetProviderInfo.hashCode());
        }

        public final void setProviderInfo(AppWidgetProviderInfo appWidgetProviderInfo) {
            this.providerInfo = appWidgetProviderInfo;
        }

        public String toString() {
            return "CommunalWidgetEntry(item=" + this.item + ", rank=" + this.rank + ", spanY=" + this.spanY + ", providerInfo=" + this.providerInfo + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl$abortRestoreWidgets$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalWidgetRepositoryLocalImpl.this.new AnonymousClass1(continuation);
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
            Logger.i$default(CommunalWidgetRepositoryLocalImpl.this.logger, "Restore widgets aborted", null, 2, null);
            CommunalWidgetRepositoryLocalImpl.this.backupUtils.clear();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl$addWidget$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12601 extends SuspendLambda implements Function2 {
        final /* synthetic */ WidgetConfigurator $configurator;
        final /* synthetic */ ComponentName $provider;
        final /* synthetic */ Integer $rank;
        final /* synthetic */ UserHandle $user;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12601(ComponentName componentName, UserHandle userHandle, WidgetConfigurator widgetConfigurator, Integer num, Continuation continuation) {
            super(2, continuation);
            this.$provider = componentName;
            this.$user = userHandle;
            this.$configurator = widgetConfigurator;
            this.$rank = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalWidgetRepositoryLocalImpl.this.new C12601(this.$provider, this.$user, this.$configurator, this.$rank, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12601) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00e4  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0122  */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v7 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Exception {
            /*
                Method dump skipped, instructions count: 348
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl.C12601.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl$deleteWidget$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12611 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $widgetId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12611(int i, Continuation continuation) {
            super(2, continuation);
            this.$widgetId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalWidgetRepositoryLocalImpl.this.new C12611(this.$widgetId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12611) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (((CommunalWidgetDao_Impl) CommunalWidgetRepositoryLocalImpl.this.communalWidgetDao).m5575deleteWidgetByIdqNBbaOQ(this.$widgetId)) {
                CommunalWidgetRepositoryLocalImpl.this.appWidgetHost.deleteAppWidgetId(this.$widgetId);
                Logger.i$default(CommunalWidgetRepositoryLocalImpl.this.logger, ActionsConstraints$$ExternalSyntheticOutline0.m(this.$widgetId, "Deleted widget with id ", "."), null, 2, null);
                CommunalWidgetRepositoryLocalImpl.this.backupManager.dataChanged();
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl$resizeWidget$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12621 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $appWidgetId;
        final /* synthetic */ SpanValue $spanValue;
        final /* synthetic */ int $spanY;
        final /* synthetic */ Map<Integer, Integer> $widgetIdToRankMap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12621(int i, SpanValue spanValue, Map map, int i2, Continuation continuation) {
            super(2, continuation);
            this.$appWidgetId = i;
            this.$spanValue = spanValue;
            this.$widgetIdToRankMap = map;
            this.$spanY = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalWidgetRepositoryLocalImpl.this.new C12621(this.$appWidgetId, this.$spanValue, this.$widgetIdToRankMap, this.$spanY, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12621) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CommunalWidgetRepositoryLocalImpl.this.communalWidgetDao.resizeWidget(this.$appWidgetId, this.$spanValue, this.$widgetIdToRankMap);
            Logger logger = CommunalWidgetRepositoryLocalImpl.this.logger;
            CommunalWidgetRepositoryLocalImpl$resizeWidget$1$$ExternalSyntheticLambda0 communalWidgetRepositoryLocalImpl$resizeWidget$1$$ExternalSyntheticLambda0 = new CommunalWidgetRepositoryLocalImpl$resizeWidget$1$$ExternalSyntheticLambda0(0);
            int i = this.$appWidgetId;
            int i2 = this.$spanY;
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, communalWidgetRepositoryLocalImpl$resizeWidget$1$$ExternalSyntheticLambda0, null);
            logMessageObtain.setInt1(i);
            logMessageObtain.setInt2(i2);
            logger.getBuffer().commit(logMessageObtain);
            CommunalWidgetRepositoryLocalImpl.this.backupManager.dataChanged();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl$restoreWidgets$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12631 extends SuspendLambda implements Function2 {
        final /* synthetic */ Map<Integer, Integer> $oldToNewWidgetIdMap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12631(Map map, Continuation continuation) {
            super(2, continuation);
            this.$oldToNewWidgetIdMap = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalWidgetRepositoryLocalImpl.this.new C12631(this.$oldToNewWidgetIdMap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12631) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:44:0x01dd  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x01e0 A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instructions count: 802
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl.C12631.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl$updateWidgetOrder$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12641 extends SuspendLambda implements Function2 {
        final /* synthetic */ Map<Integer, Integer> $widgetIdToRankMap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12641(Map map, Continuation continuation) {
            super(2, continuation);
            this.$widgetIdToRankMap = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalWidgetRepositoryLocalImpl.this.new C12641(this.$widgetIdToRankMap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12641) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CommunalWidgetRepositoryLocalImpl.this.communalWidgetDao.updateWidgetOrder(this.$widgetIdToRankMap);
            Logger logger = CommunalWidgetRepositoryLocalImpl.this.logger;
            CommunalWidgetRepositoryLocalImpl$resizeWidget$1$$ExternalSyntheticLambda0 communalWidgetRepositoryLocalImpl$resizeWidget$1$$ExternalSyntheticLambda0 = new CommunalWidgetRepositoryLocalImpl$resizeWidget$1$$ExternalSyntheticLambda0(8);
            Map<Integer, Integer> map = this.$widgetIdToRankMap;
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, communalWidgetRepositoryLocalImpl$resizeWidget$1$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(map.toString());
            logger.getBuffer().commit(logMessageObtain);
            CommunalWidgetRepositoryLocalImpl.this.backupManager.dataChanged();
            return Unit.INSTANCE;
        }
    }

    public CommunalWidgetRepositoryLocalImpl(CommunalAppWidgetHost communalAppWidgetHost, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CommunalWidgetHost communalWidgetHost, CommunalWidgetDao communalWidgetDao, LogBuffer logBuffer, BackupManager backupManager, CommunalBackupUtils communalBackupUtils, PackageChangeRepository packageChangeRepository, UserManager userManager, DefaultWidgetPopulation defaultWidgetPopulation, CommunalSettingsRepository communalSettingsRepository) {
        this.appWidgetHost = communalAppWidgetHost;
        this.bgScope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        this.communalWidgetHost = communalWidgetHost;
        this.communalWidgetDao = communalWidgetDao;
        this.backupManager = backupManager;
        this.backupUtils = communalBackupUtils;
        this.userManager = userManager;
        this.defaultWidgetPopulation = defaultWidgetPopulation;
        this.communalSettingsRepository = communalSettingsRepository;
        this.logger = new Logger(logBuffer, TAG);
        Flow flowCombine = FlowKt.combine(communalWidgetDao.getWidgets(), communalWidgetHost.getAppWidgetProviders(), new CommunalWidgetRepositoryLocalImpl$widgetEntries$1(3, null));
        this.widgetEntries = flowCombine;
        this.communalWidgets = FlowKt.flowOn(FlowKt.transformLatest(flowCombine, new CommunalWidgetRepositoryLocalImpl$special$$inlined$flatMapLatest$1(null, packageChangeRepository, this)), coroutineDispatcher);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public final void abortRestoreWidgets() {
        CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new AnonymousClass1(null), 7);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public void addWidget(ComponentName componentName, UserHandle userHandle, Integer num, WidgetConfigurator widgetConfigurator) {
        CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new C12601(componentName, userHandle, widgetConfigurator, num, null), 7);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public final void deleteWidget(int i) {
        CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new C12611(i, null), 7);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public Flow getCommunalWidgets() {
        return this.communalWidgets;
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public void resizeWidget(int i, int i2, Map<Integer, Integer> map) {
        SpanValue.Responsive responsive = new SpanValue.Responsive();
        responsive.value = i2;
        VarHandle.storeStoreFence();
        CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new C12621(i, responsive, map, i2, null), 7);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public void restoreWidgets(Map<Integer, Integer> map) {
        CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new C12631(map, null), 7);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public void updateWidgetOrder(Map<Integer, Integer> map) {
        CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new C12641(map, null), 7);
    }
}
