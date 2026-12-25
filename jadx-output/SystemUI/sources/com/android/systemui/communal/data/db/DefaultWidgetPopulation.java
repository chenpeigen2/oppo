package com.android.systemui.communal.data.db;

import android.content.ComponentName;
import android.os.UserHandle;
import android.os.UserManager;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.communal.data.model.CommunalWidgetId;
import com.android.systemui.communal.shared.model.SpanValue;
import com.android.systemui.communal.widgets.CommunalWidgetHost;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.user.domain.interactor.UserLockedInteractor;
import java.lang.invoke.VarHandle;
import java.util.Map;
import javax.inject.Provider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DefaultWidgetPopulation extends RoomDatabase.Callback {
    public static final Companion Companion = new Companion();
    private static final String TAG = "DefaultWidgetPopulation";
    private final CoroutineScope bgScope;
    private final Provider communalWidgetDaoProvider;
    private final CommunalWidgetHost communalWidgetHost;
    private final String[] defaultWidgets;
    private final Logger logger;
    private SkipReason skipReason = SkipReason.NONE;
    private final UserLockedInteractor userLockedInteractor;
    private final UserManager userManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SkipReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SkipReason[] $VALUES;
        public static final SkipReason NONE;
        public static final SkipReason RESTORED_FROM_BACKUP;

        static {
            SkipReason skipReason = new SkipReason("NONE", 0);
            NONE = skipReason;
            SkipReason skipReason2 = new SkipReason("RESTORED_FROM_BACKUP", 1);
            RESTORED_FROM_BACKUP = skipReason2;
            SkipReason[] skipReasonArr = {skipReason, skipReason2};
            $VALUES = skipReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(skipReasonArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static SkipReason valueOf(String str) {
            return (SkipReason) Enum.valueOf(SkipReason.class, str);
        }

        public static SkipReason[] values() {
            return (SkipReason[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.data.db.DefaultWidgetPopulation$onCreate$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.communal.data.db.DefaultWidgetPopulation$onCreate$1$1, reason: invalid class name and collision with other inner class name */
        final class C01581 extends SuspendLambda implements Function2 {
            /* synthetic */ boolean Z$0;
            int label;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C01581 c01581 = new C01581(2, continuation);
                c01581.Z$0 = ((Boolean) obj).booleanValue();
                return c01581;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((C01581) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z = this.Z$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(z);
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DefaultWidgetPopulation.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
        
            if (com.android.systemui.communal.data.db.DefaultWidgetPopulation.access$populateDefaultWidgets(r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L1d
                if (r1 == r2) goto L19
                if (r1 != r3) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L4e
            L12:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L19:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L43
            L1d:
                kotlin.ResultKt.throwOnFailure(r6)
                com.android.systemui.communal.data.db.DefaultWidgetPopulation r6 = com.android.systemui.communal.data.db.DefaultWidgetPopulation.this
                com.android.systemui.user.domain.interactor.UserLockedInteractor r6 = com.android.systemui.communal.data.db.DefaultWidgetPopulation.access$getUserLockedInteractor$p(r6)
                com.android.systemui.communal.data.db.DefaultWidgetPopulation r1 = com.android.systemui.communal.data.db.DefaultWidgetPopulation.this
                android.os.UserManager r1 = com.android.systemui.communal.data.db.DefaultWidgetPopulation.access$getUserManager$p(r1)
                android.os.UserHandle r1 = r1.getMainUser()
                kotlinx.coroutines.flow.Flow r6 = r6.isUserUnlocked(r1)
                com.android.systemui.communal.data.db.DefaultWidgetPopulation$onCreate$1$1 r1 = new com.android.systemui.communal.data.db.DefaultWidgetPopulation$onCreate$1$1
                r4 = 0
                r1.<init>(r3, r4)
                r5.label = r2
                java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.first(r6, r1, r5)
                if (r6 != r0) goto L43
                goto L4d
            L43:
                com.android.systemui.communal.data.db.DefaultWidgetPopulation r6 = com.android.systemui.communal.data.db.DefaultWidgetPopulation.this
                r5.label = r3
                kotlin.Unit r5 = com.android.systemui.communal.data.db.DefaultWidgetPopulation.access$populateDefaultWidgets(r6)
                if (r5 != r0) goto L4e
            L4d:
                return r0
            L4e:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.data.db.DefaultWidgetPopulation.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public DefaultWidgetPopulation(CoroutineScope coroutineScope, CommunalWidgetHost communalWidgetHost, Provider provider, String[] strArr, LogBuffer logBuffer, UserManager userManager, UserLockedInteractor userLockedInteractor) {
        this.bgScope = coroutineScope;
        this.communalWidgetHost = communalWidgetHost;
        this.communalWidgetDaoProvider = provider;
        this.defaultWidgets = strArr;
        this.userManager = userManager;
        this.userLockedInteractor = userLockedInteractor;
        this.logger = new Logger(logBuffer, TAG);
    }

    public static final Unit access$populateDefaultWidgets(DefaultWidgetPopulation defaultWidgetPopulation) {
        Integer numAllocateIdAndBindWidget;
        UserHandle mainUser = defaultWidgetPopulation.userManager.getMainUser();
        if (mainUser == null) {
            return Unit.INSTANCE;
        }
        int userSerialNumber = defaultWidgetPopulation.userManager.getUserSerialNumber(mainUser.getIdentifier());
        String[] strArr = defaultWidgetPopulation.defaultWidgets;
        int length = strArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            CommunalWidgetId communalWidgetId = null;
            if (i2 >= length) {
                Logger.i$default(defaultWidgetPopulation.logger, "Populated default widgets in the database.", null, 2, null);
                return Unit.INSTANCE;
            }
            String str = strArr[i2];
            int i3 = i + 1;
            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
            if (componentNameUnflattenFromString != null && (numAllocateIdAndBindWidget = defaultWidgetPopulation.communalWidgetHost.allocateIdAndBindWidget(componentNameUnflattenFromString, mainUser)) != null) {
                Integer numBoxInt = Boxing.boxInt(numAllocateIdAndBindWidget.intValue());
                CommunalWidgetDao communalWidgetDao = (CommunalWidgetDao) defaultWidgetPopulation.communalWidgetDaoProvider.get();
                if (numBoxInt != null) {
                    int iIntValue = numBoxInt.intValue();
                    CommunalWidgetId communalWidgetId2 = new CommunalWidgetId();
                    communalWidgetId2.value = iIntValue;
                    VarHandle.storeStoreFence();
                    communalWidgetId = communalWidgetId2;
                }
                Integer numBoxInt2 = Boxing.boxInt(i);
                SpanValue.Responsive responsive = new SpanValue.Responsive();
                responsive.value = 1;
                VarHandle.storeStoreFence();
                communalWidgetDao.mo5571addWidgetwc2mQCs(communalWidgetId, str, numBoxInt2, userSerialNumber, responsive);
            }
            i2++;
            i = i3;
        }
    }

    public final Object allocateWidgets(Continuation continuation) {
        ComponentName componentNameUnflattenFromString;
        Integer numAllocateIdAndBindWidget;
        UserHandle mainUser = this.userManager.getMainUser();
        if (mainUser == null) {
            return Unit.INSTANCE;
        }
        CommunalWidgetDao communalWidgetDao = (CommunalWidgetDao) this.communalWidgetDaoProvider.get();
        for (Map.Entry<CommunalItemRank, CommunalWidgetItem> entry : communalWidgetDao.getWidgetsNow().entrySet()) {
            CommunalItemRank key = entry.getKey();
            CommunalWidgetItem value = entry.getValue();
            if (value.m5579getWidgetIdtEVnVg() <= 0 && ArraysKt___ArraysKt.contains(this.defaultWidgets, value.getComponentName()) && (componentNameUnflattenFromString = ComponentName.unflattenFromString(value.getComponentName())) != null && (numAllocateIdAndBindWidget = this.communalWidgetHost.allocateIdAndBindWidget(componentNameUnflattenFromString, mainUser)) != null) {
                int iIntValue = numAllocateIdAndBindWidget.intValue();
                ((CommunalWidgetDao_Impl) communalWidgetDao).m5575deleteWidgetByIdqNBbaOQ(value.m5579getWidgetIdtEVnVg());
                CommunalWidgetId communalWidgetId = new CommunalWidgetId();
                communalWidgetId.value = iIntValue;
                VarHandle.storeStoreFence();
                String componentName = value.getComponentName();
                Integer numBoxInt = Boxing.boxInt(key.getRank());
                int userSerialNumber = value.getUserSerialNumber();
                int spanYNew = value.getSpanYNew();
                SpanValue.Responsive responsive = new SpanValue.Responsive();
                responsive.value = spanYNew;
                VarHandle.storeStoreFence();
                communalWidgetDao.mo5571addWidgetwc2mQCs(communalWidgetId, componentName, numBoxInt, userSerialNumber, responsive);
            }
        }
        Logger.i$default(this.logger, "Allocated default widgets.", null, 2, null);
        return Unit.INSTANCE;
    }

    @Override // androidx.room.RoomDatabase.Callback
    public void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
        super.onCreate(supportSQLiteDatabase);
        SkipReason skipReason = this.skipReason;
        if (skipReason == SkipReason.NONE) {
            CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new AnonymousClass1(null), 7);
            return;
        }
        Logger.i$default(this.logger, "Skipped populating default widgets. Reason: " + skipReason, null, 2, null);
    }

    public final void skipDefaultWidgetsPopulation(SkipReason skipReason) {
        this.skipReason = skipReason;
    }
}
