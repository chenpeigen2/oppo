package com.android.systemui.notifications.intelligence.rules.data.repository;

import android.app.NotificationManager;
import android.content.ContentResolver;
import android.content.Context;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.android.systemui.CoreStartable;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.notifications.intelligence.rules.shared.model.ActionModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel;
import java.io.PrintWriter;
import java.util.Iterator;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationRulesRepositoryImpl implements NotificationRulesRepository, CoreStartable {
    public static final Companion Companion = new Companion();
    private static final IntRange RULE_ID_RANGE = new IntRange(100, 125, 1);
    private final Context applicationContext;
    private final CoroutineScope applicationScope;
    private final SnapshotStateList availableRuleIds;
    private final CoroutineDispatcher backgroundDispatcher;
    private final ContactsRepository contactsRepository;
    private final ContentResolver contentResolver;
    private final ConversationPartnersRepository conversationPartnersRepository;
    private final FreeformRuleRepository freeformRuleRepository;
    private final InstalledAppsRepository installedAppsRepository;
    private final Logger logger;
    private final CoroutineDispatcher mainDispatcher;
    private final NotificationManager notificationManager;
    private SnapshotStateList rules = SnapshotStateKt.mutableStateListOf();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$createNewRule$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            NotificationRulesRepositoryImpl notificationRulesRepositoryImpl = NotificationRulesRepositoryImpl.this;
            Companion companion = NotificationRulesRepositoryImpl.Companion;
            return notificationRulesRepositoryImpl.createNewRule(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$createNewRule$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $position;
        final /* synthetic */ RuleModel $savedRule;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, RuleModel ruleModel, Continuation continuation) {
            super(2, continuation);
            this.$position = i;
            this.$savedRule = ruleModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NotificationRulesRepositoryImpl.this.new AnonymousClass2(this.$position, this.$savedRule, continuation);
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
            NotificationRulesRepositoryImpl.this.getRules().add(this.$position, this.$savedRule);
            return Boxing.boxBoolean(NotificationRulesRepositoryImpl.this.availableRuleIds.remove(Boxing.boxInt(this.$savedRule.getId())));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$createPeopleModel$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14791 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public C14791(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            NotificationRulesRepositoryImpl notificationRulesRepositoryImpl = NotificationRulesRepositoryImpl.this;
            Companion companion = NotificationRulesRepositoryImpl.Companion;
            return notificationRulesRepositoryImpl.createPeopleModel(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$toIncludedAppsModel$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14801 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public C14801(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            NotificationRulesRepositoryImpl notificationRulesRepositoryImpl = NotificationRulesRepositoryImpl.this;
            Companion companion = NotificationRulesRepositoryImpl.Companion;
            return notificationRulesRepositoryImpl.toIncludedAppsModel(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$toInternalModel$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14811 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C14811(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationRulesRepositoryImpl.access$toInternalModel(NotificationRulesRepositoryImpl.this, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$toInternalModel$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14822 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C14822(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            NotificationRulesRepositoryImpl notificationRulesRepositoryImpl = NotificationRulesRepositoryImpl.this;
            Companion companion = NotificationRulesRepositoryImpl.Companion;
            return notificationRulesRepositoryImpl.toInternalModel(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$updateExistingRule$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14831 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C14831(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            NotificationRulesRepositoryImpl notificationRulesRepositoryImpl = NotificationRulesRepositoryImpl.this;
            Companion companion = NotificationRulesRepositoryImpl.Companion;
            return notificationRulesRepositoryImpl.updateExistingRule(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$updateExistingRule$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14842 extends SuspendLambda implements Function2 {
        final /* synthetic */ RuleModel $savedRule;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14842(RuleModel ruleModel, Continuation continuation) {
            super(2, continuation);
            this.$savedRule = ruleModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NotificationRulesRepositoryImpl.this.new C14842(this.$savedRule, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14842) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            SnapshotStateList rules = NotificationRulesRepositoryImpl.this.getRules();
            RuleModel ruleModel = this.$savedRule;
            Iterator it = rules.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (((RuleModel) it.next()).getId() == ruleModel.getId()) {
                    break;
                }
                i++;
            }
            NotificationRulesRepositoryImpl.this.getRules().set(i, this.$savedRule);
            return Unit.INSTANCE;
        }
    }

    public NotificationRulesRepositoryImpl(NotificationManager notificationManager, FreeformRuleRepository freeformRuleRepository, InstalledAppsRepository installedAppsRepository, ContactsRepository contactsRepository, ConversationPartnersRepository conversationPartnersRepository, ContentResolver contentResolver, Context context, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, LogBuffer logBuffer) {
        this.notificationManager = notificationManager;
        this.freeformRuleRepository = freeformRuleRepository;
        this.installedAppsRepository = installedAppsRepository;
        this.contactsRepository = contactsRepository;
        this.conversationPartnersRepository = conversationPartnersRepository;
        this.contentResolver = contentResolver;
        this.applicationContext = context;
        this.applicationScope = coroutineScope;
        this.mainDispatcher = coroutineDispatcher;
        this.backgroundDispatcher = coroutineDispatcher2;
        this.logger = new Logger(logBuffer, "RulesRepository");
        SnapshotStateList snapshotStateListMutableStateListOf = SnapshotStateKt.mutableStateListOf();
        CollectionsKt__MutableCollectionsKt.addAll(snapshotStateListMutableStateListOf, RULE_ID_RANGE);
        this.availableRuleIds = snapshotStateListMutableStateListOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$toInternalModel(com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl r6, android.app.NotificationRule r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r6.getClass()
            boolean r0 = r8 instanceof com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl.C14811
            if (r0 == 0) goto L16
            r0 = r8
            com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$toInternalModel$1 r0 = (com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl.C14811) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$toInternalModel$1 r0 = new com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$toInternalModel$1
            r0.<init>(r8)
        L1b:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 != r4) goto L37
            int r6 = r0.I$0
            java.lang.Object r7 = r0.L$1
            com.android.systemui.notifications.intelligence.rules.shared.model.ActionModel r7 = (com.android.systemui.notifications.intelligence.rules.shared.model.ActionModel) r7
            java.lang.Object r0 = r0.L$0
            android.app.NotificationRule r0 = (android.app.NotificationRule) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7c
        L37:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L3d:
            kotlin.ResultKt.throwOnFailure(r8)
            int r8 = r7.getId()
            com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRuleConversionHelper r2 = com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRuleConversionHelper.INSTANCE
            android.app.NotificationRule$Action r5 = r7.getAction()
            com.android.systemui.notifications.intelligence.rules.shared.model.ActionModel r2 = r2.toInternalModel(r5)
            java.util.List r5 = r7.getFilters()
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L81
            java.util.List r3 = r7.getFilters()
            r5 = 0
            java.lang.Object r3 = r3.get(r5)
            android.app.NotificationRule$Filter r3 = (android.app.NotificationRule.Filter) r3
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            r0.L$1 = r2
            r0.I$0 = r8
            r0.label = r4
            java.lang.Object r6 = r6.toInternalModel(r3, r0)
            if (r6 != r1) goto L78
            return r1
        L78:
            r7 = r8
            r8 = r6
            r6 = r7
            r7 = r2
        L7c:
            r3 = r8
            com.android.systemui.notifications.intelligence.rules.shared.model.FilterModel r3 = (com.android.systemui.notifications.intelligence.rules.shared.model.FilterModel) r3
            r8 = r6
            r2 = r7
        L81:
            com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel r6 = new com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel
            r6.<init>(r8, r2, r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl.access$toInternalModel(com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl, android.app.NotificationRule, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    private static /* synthetic */ void getApplicationContext$annotations() {
    }

    private static /* synthetic */ void getApplicationScope$annotations() {
    }

    private static /* synthetic */ void getBackgroundDispatcher$annotations() {
    }

    private static /* synthetic */ void getMainDispatcher$annotations() {
    }

    @Override // com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepository
    public Object createDraftRuleFromFreeformText(ActionModel actionModel, String str, Continuation continuation) {
        return this.freeformRuleRepository.createDraftRuleFromFreeformText(actionModel, str, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createNewRule(com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel.New r12, kotlin.coroutines.Continuation r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r13
            com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$createNewRule$1 r0 = (com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$createNewRule$1 r0 = new com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$createNewRule$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L57
            if (r2 == r6) goto L45
            if (r2 != r4) goto L3f
            java.lang.Object r11 = r0.L$3
            com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel r11 = (com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel) r11
            java.lang.Object r12 = r0.L$2
            android.app.NotificationRule r12 = (android.app.NotificationRule) r12
            java.lang.Object r12 = r0.L$1
            com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel r12 = (com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel) r12
            java.lang.Object r12 = r0.L$0
            com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel$New r12 = (com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel.New) r12
            kotlin.ResultKt.throwOnFailure(r13)
            goto Lcb
        L3f:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            return r3
        L45:
            int r12 = r0.I$0
            java.lang.Object r2 = r0.L$2
            android.app.NotificationRule r2 = (android.app.NotificationRule) r2
            java.lang.Object r7 = r0.L$1
            com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel r7 = (com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel) r7
            java.lang.Object r8 = r0.L$0
            com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel$New r8 = (com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel.New) r8
            kotlin.ResultKt.throwOnFailure(r13)
            goto La0
        L57:
            kotlin.ResultKt.throwOnFailure(r13)
            com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel$Companion r13 = com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel.Companion
            androidx.compose.runtime.snapshots.SnapshotStateList r2 = r11.availableRuleIds
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto Ld4
            androidx.compose.runtime.snapshots.SnapshotStateList r2 = r11.availableRuleIds
            java.lang.Object r2 = r2.get(r5)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel r7 = r13.toFullRule(r12, r2)
            com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRuleToExternalHelpers r13 = com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRuleToExternalHelpers.INSTANCE
            android.app.NotificationRule r2 = r13.toExternalRuleFormat(r7)
            kotlinx.coroutines.CoroutineDispatcher r13 = r11.backgroundDispatcher
            com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$createNewRule$savedRule$1 r8 = new com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$createNewRule$savedRule$1
            r8.<init>(r11, r2, r5, r3)
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r0.L$0 = r9
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$1 = r9
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$2 = r9
            r0.I$0 = r5
            r0.label = r6
            java.lang.Object r13 = kotlinx.coroutines.BuildersKt.withContext(r13, r8, r0)
            if (r13 != r1) goto L9e
            goto Lc9
        L9e:
            r8 = r12
            r12 = r5
        La0:
            com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel r13 = (com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel) r13
            if (r13 == 0) goto Lcc
            kotlinx.coroutines.CoroutineDispatcher r9 = r11.mainDispatcher
            com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$createNewRule$2 r10 = new com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$createNewRule$2
            r10.<init>(r12, r13, r3)
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r11
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$1 = r11
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$2 = r11
            r0.L$3 = r13
            r0.I$0 = r12
            r0.label = r4
            java.lang.Object r11 = kotlinx.coroutines.BuildersKt.withContext(r9, r10, r0)
            if (r11 != r1) goto Lca
        Lc9:
            return r1
        Lca:
            r11 = r13
        Lcb:
            r13 = r11
        Lcc:
            if (r13 == 0) goto Lcf
            r5 = r6
        Lcf:
            java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r11
        Ld4:
            java.lang.String r11 = "All rule slots are already taken"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl.createNewRule(com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel$New, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x01a1, code lost:
    
        if (r1 == r3) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r11v17, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x011b -> B:23:0x011f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x01a1 -> B:33:0x01a4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createPeopleModel(java.util.List r18, java.util.List r19, kotlin.coroutines.jvm.internal.ContinuationImpl r20) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl.createPeopleModel(java.util.List, java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        super.dump(printWriter, strArr);
    }

    @Override // com.android.systemui.CoreStartable
    public final boolean isDumpCritical() {
        return true;
    }

    @Override // com.android.systemui.CoreStartable
    public final void onBootCompleted() {
    }

    @Override // com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepository
    public Object saveRule(DraftRuleModel draftRuleModel, Continuation continuation) {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects android.app.nm_contextual_display_launch to be enabled.");
        if (draftRuleModel instanceof DraftRuleModel.New) {
            return createNewRule((DraftRuleModel.New) draftRuleModel, continuation);
        }
        if (draftRuleModel instanceof DraftRuleModel.PreExisting) {
            return updateExistingRule((DraftRuleModel.PreExisting) draftRuleModel, continuation);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public void setRules(SnapshotStateList snapshotStateList) {
        this.rules = snapshotStateList;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00cb -> B:21:0x00d2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object toIncludedAppsModel(java.util.List r19, kotlin.coroutines.jvm.internal.ContinuationImpl r20) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl.toIncludedAppsModel(java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0090 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0091 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object toInternalModel(android.app.NotificationRule.Filter r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl.C14822
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$toInternalModel$2 r0 = (com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl.C14822) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$toInternalModel$2 r0 = new com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$toInternalModel$2
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L43
            if (r2 == r5) goto L3b
            if (r2 != r4) goto L35
            java.lang.Object r7 = r0.L$1
            com.android.systemui.notifications.intelligence.rules.shared.model.PeopleModel r7 = (com.android.systemui.notifications.intelligence.rules.shared.model.PeopleModel) r7
            java.lang.Object r8 = r0.L$0
            android.app.NotificationRule$Filter r8 = (android.app.NotificationRule.Filter) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L6f
        L35:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L3b:
            java.lang.Object r8 = r0.L$0
            android.app.NotificationRule$Filter r8 = (android.app.NotificationRule.Filter) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L59
        L43:
            kotlin.ResultKt.throwOnFailure(r9)
            java.util.List r9 = r8.getContacts()
            java.util.List r2 = r8.getShortcutIds()
            r0.L$0 = r8
            r0.label = r5
            java.lang.Object r9 = r7.createPeopleModel(r9, r2, r0)
            if (r9 != r1) goto L59
            goto L6b
        L59:
            com.android.systemui.notifications.intelligence.rules.shared.model.PeopleModel r9 = (com.android.systemui.notifications.intelligence.rules.shared.model.PeopleModel) r9
            java.util.List r2 = r8.getIncludedPackageUids()
            r0.L$0 = r8
            r0.L$1 = r9
            r0.label = r4
            java.lang.Object r7 = r7.toIncludedAppsModel(r2, r0)
            if (r7 != r1) goto L6c
        L6b:
            return r1
        L6c:
            r6 = r9
            r9 = r7
            r7 = r6
        L6f:
            com.android.systemui.notifications.intelligence.rules.shared.model.IncludedAppsModel r9 = (com.android.systemui.notifications.intelligence.rules.shared.model.IncludedAppsModel) r9
            java.util.List r8 = r8.getKeywords()
            r0 = r8
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L84
            com.android.systemui.notifications.intelligence.rules.shared.model.KeywordsModel r0 = new com.android.systemui.notifications.intelligence.rules.shared.model.KeywordsModel
            r0.<init>(r8)
            goto L85
        L84:
            r0 = r3
        L85:
            com.android.systemui.notifications.intelligence.rules.shared.model.FilterModel r8 = new com.android.systemui.notifications.intelligence.rules.shared.model.FilterModel
            r8.<init>(r7, r9, r0)
            boolean r7 = r8.getHasContent()
            if (r7 == 0) goto L91
            return r8
        L91:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl.toInternalModel(android.app.NotificationRule$Filter, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateExistingRule(com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel.PreExisting r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl.C14831
            if (r0 == 0) goto L13
            r0 = r12
            com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$updateExistingRule$1 r0 = (com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl.C14831) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$updateExistingRule$1 r0 = new com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$updateExistingRule$1
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L58
            if (r2 == r5) goto L44
            if (r2 != r4) goto L3e
            java.lang.Object r10 = r0.L$3
            com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel r10 = (com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel) r10
            java.lang.Object r11 = r0.L$2
            android.app.NotificationRule r11 = (android.app.NotificationRule) r11
            java.lang.Object r11 = r0.L$1
            com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel r11 = (com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel) r11
            java.lang.Object r11 = r0.L$0
            com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel$PreExisting r11 = (com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel.PreExisting) r11
            kotlin.ResultKt.throwOnFailure(r12)
            goto Lb2
        L3e:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            return r3
        L44:
            java.lang.Object r11 = r0.L$2
            android.app.NotificationRule r11 = (android.app.NotificationRule) r11
            java.lang.Object r2 = r0.L$1
            com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel r2 = (com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel) r2
            java.lang.Object r6 = r0.L$0
            com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel$PreExisting r6 = (com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel.PreExisting) r6
            kotlin.ResultKt.throwOnFailure(r12)
            r9 = r12
            r12 = r11
            r11 = r6
            r6 = r9
            goto L89
        L58:
            kotlin.ResultKt.throwOnFailure(r12)
            com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel$Companion r12 = com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel.Companion
            com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel r2 = r12.toFullRule(r11)
            com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRuleToExternalHelpers r12 = com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRuleToExternalHelpers.INSTANCE
            android.app.NotificationRule r12 = r12.toExternalRuleFormat(r2)
            kotlinx.coroutines.CoroutineDispatcher r6 = r10.backgroundDispatcher
            com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$updateExistingRule$savedRule$1 r7 = new com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$updateExistingRule$savedRule$1
            r7.<init>(r10, r12, r3)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r0.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$1 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r0.L$2 = r8
            r0.label = r5
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r6, r7, r0)
            if (r6 != r1) goto L89
            goto Lb0
        L89:
            com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel r6 = (com.android.systemui.notifications.intelligence.rules.shared.model.RuleModel) r6
            if (r6 == 0) goto Lb3
            kotlinx.coroutines.CoroutineDispatcher r7 = r10.mainDispatcher
            com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$updateExistingRule$2 r8 = new com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl$updateExistingRule$2
            r8.<init>(r6, r3)
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r0.L$0 = r10
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$1 = r10
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r0.L$2 = r10
            r0.L$3 = r6
            r0.label = r4
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r7, r8, r0)
            if (r10 != r1) goto Lb1
        Lb0:
            return r1
        Lb1:
            r10 = r6
        Lb2:
            r6 = r10
        Lb3:
            if (r6 == 0) goto Lb6
            goto Lb7
        Lb6:
            r5 = 0
        Lb7:
            java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepositoryImpl.updateExistingRule(com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel$PreExisting, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.notifications.intelligence.rules.data.repository.NotificationRulesRepository
    public SnapshotStateList getRules() {
        return this.rules;
    }
}
