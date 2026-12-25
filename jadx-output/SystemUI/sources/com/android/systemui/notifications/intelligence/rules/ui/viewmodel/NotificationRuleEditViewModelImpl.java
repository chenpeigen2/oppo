package com.android.systemui.notifications.intelligence.rules.ui.viewmodel;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.notifications.intelligence.rules.domain.interactor.ContactsInteractor;
import com.android.systemui.notifications.intelligence.rules.domain.interactor.ConversationPartnersInteractor;
import com.android.systemui.notifications.intelligence.rules.domain.interactor.InstalledAppsInteractor;
import com.android.systemui.notifications.intelligence.rules.domain.interactor.NotificationRulesInteractor;
import com.android.systemui.notifications.intelligence.rules.shared.model.AppModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.DraftFilterModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.IncludedAppsModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.KeywordsModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.PeopleModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.PersonModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.RuleValue;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationRuleEditViewModelImpl implements NotificationRuleEditViewModel {
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final ContactsInteractor contactsInteractor;
    private final ConversationPartnersInteractor conversationPartnersInteractor;
    private final InstalledAppsInteractor installedAppsInteractor;
    private final MutableState isErrorVisible$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
    private final Logger logger;
    private final Function0 onNavigateToCurrentRulesScreen;
    private final MutableState rule$delegate;
    private final NotificationRulesInteractor rulesInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory extends NotificationRuleEditViewModel.Factory {
        @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel.Factory
        /* synthetic */ NotificationRuleEditViewModel create(DraftRuleModel draftRuleModel, Function0 function0);

        @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel.Factory
        NotificationRuleEditViewModelImpl create(DraftRuleModel draftRuleModel, Function0 function0);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModelImpl$fetchPeople$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationRuleEditViewModelImpl.this.fetchPeople(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModelImpl$saveRule$1, reason: invalid class name and case insensitive filesystem */
    final class C14851 extends SuspendLambda implements Function2 {
        int label;

        public C14851(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NotificationRuleEditViewModelImpl.this.new C14851(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14851) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NotificationRulesInteractor notificationRulesInteractor = NotificationRuleEditViewModelImpl.this.rulesInteractor;
                DraftRuleModel rule = NotificationRuleEditViewModelImpl.this.getRule();
                this.label = 1;
                obj = notificationRulesInteractor.saveRule(rule, this);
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
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (zBooleanValue) {
                NotificationRuleEditViewModelImpl.this.onNavigateToCurrentRulesScreen.invoke();
            }
            NotificationRuleEditViewModelImpl.this.setErrorVisible(!zBooleanValue);
            return Unit.INSTANCE;
        }
    }

    public NotificationRuleEditViewModelImpl(DraftRuleModel draftRuleModel, Function0 function0, NotificationRulesInteractor notificationRulesInteractor, ContactsInteractor contactsInteractor, ConversationPartnersInteractor conversationPartnersInteractor, InstalledAppsInteractor installedAppsInteractor, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, LogBuffer logBuffer) {
        this.onNavigateToCurrentRulesScreen = function0;
        this.rulesInteractor = notificationRulesInteractor;
        this.contactsInteractor = contactsInteractor;
        this.conversationPartnersInteractor = conversationPartnersInteractor;
        this.installedAppsInteractor = installedAppsInteractor;
        this.backgroundDispatcher = coroutineDispatcher;
        this.applicationScope = coroutineScope;
        this.logger = new Logger(logBuffer, "EditViewModel");
        this.rule$delegate = SnapshotStateKt.mutableStateOf(draftRuleModel, SnapshotStateKt.structuralEqualityPolicy());
    }

    private static /* synthetic */ void getApplicationScope$annotations() {
    }

    private static /* synthetic */ void getBackgroundDispatcher$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setErrorVisible(boolean z) {
        this.isErrorVisible$delegate.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel
    public RuleDisplayModel buildRuleText(Function1 function1, Function0 function0, Resources resources) {
        NotificationRuleEditViewModelImpl$$ExternalSyntheticLambda0 notificationRuleEditViewModelImpl$$ExternalSyntheticLambda0 = new NotificationRuleEditViewModelImpl$$ExternalSyntheticLambda0(0);
        notificationRuleEditViewModelImpl$$ExternalSyntheticLambda0.f$0 = this;
        notificationRuleEditViewModelImpl$$ExternalSyntheticLambda0.f$1 = function0;
        VarHandle.storeStoreFence();
        NotificationRuleEditViewModelImpl$$ExternalSyntheticLambda0 notificationRuleEditViewModelImpl$$ExternalSyntheticLambda02 = new NotificationRuleEditViewModelImpl$$ExternalSyntheticLambda0(1);
        notificationRuleEditViewModelImpl$$ExternalSyntheticLambda02.f$0 = this;
        notificationRuleEditViewModelImpl$$ExternalSyntheticLambda02.f$1 = function0;
        VarHandle.storeStoreFence();
        NotificationRuleEditViewModelImpl$$ExternalSyntheticLambda0 notificationRuleEditViewModelImpl$$ExternalSyntheticLambda03 = new NotificationRuleEditViewModelImpl$$ExternalSyntheticLambda0(2);
        notificationRuleEditViewModelImpl$$ExternalSyntheticLambda03.f$0 = this;
        notificationRuleEditViewModelImpl$$ExternalSyntheticLambda03.f$1 = function0;
        VarHandle.storeStoreFence();
        return RuleEditableTextHelperKt.buildEditableRuleText(this, function1, notificationRuleEditViewModelImpl$$ExternalSyntheticLambda0, notificationRuleEditViewModelImpl$$ExternalSyntheticLambda02, notificationRuleEditViewModelImpl$$ExternalSyntheticLambda03, resources, this.logger);
    }

    public final void cleanUp() {
        setErrorVisible(false);
    }

    @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel
    public Object fetchInstalledApps(Context context, Continuation continuation) {
        return this.installedAppsInteractor.fetchInstalledApps(context, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object fetchPeople(java.lang.String r10, android.content.ContentResolver r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModelImpl.fetchPeople(java.lang.String, android.content.ContentResolver, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel
    public DraftRuleModel getRule() {
        return (DraftRuleModel) this.rule$delegate.getValue();
    }

    public final boolean isErrorVisible() {
        return ((Boolean) this.isErrorVisible$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel
    public Object loadContactBitmapFromUri(Uri uri, Context context, int i, Continuation continuation) {
        return this.contactsInteractor.loadBitmapFromUri(uri, context, i, continuation);
    }

    @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel
    public void onAppsSaved(List<AppModel> list, Function0 function0) {
        setRule(DraftRuleModel.copyDraft$default(getRule(), null, DraftFilterModel.copy$default(getRule().getFilter(), null, !list.isEmpty() ? new RuleValue.Specified(new IncludedAppsModel(list)) : null, null, 5), 1));
        function0.invoke();
    }

    @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel
    public void onKeywordsSaved(List<String> list, Function0 function0) {
        setRule(DraftRuleModel.copyDraft$default(getRule(), null, DraftFilterModel.copy$default(getRule().getFilter(), null, null, !list.isEmpty() ? new KeywordsModel(list) : null, 3), 1));
        function0.invoke();
    }

    @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel
    public void onPeopleSaved(List<? extends PersonModel> list, Function0 function0) {
        setRule(DraftRuleModel.copyDraft$default(getRule(), null, DraftFilterModel.copy$default(getRule().getFilter(), !list.isEmpty() ? new RuleValue.Specified(new PeopleModel(list)) : null, null, null, 6), 1));
        function0.invoke();
    }

    public final void saveRule() {
        BuildersKt.launch$default(this.applicationScope, null, null, new C14851(null), 3);
    }

    @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel
    public void setRule(DraftRuleModel draftRuleModel) {
        this.rule$delegate.setValue(draftRuleModel);
    }
}
