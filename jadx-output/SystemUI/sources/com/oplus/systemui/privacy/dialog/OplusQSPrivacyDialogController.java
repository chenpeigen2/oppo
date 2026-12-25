package com.oplus.systemui.privacy.dialog;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.plugins.qs.DetailAdapter;
import com.android.systemui.plugins.qs.QSPrivary;
import com.android.systemui.privacy.OngoingPrivacyChip;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.NotificationsQuickSettingsContainer;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.media.output.page.OplusPageManager;
import com.oplus.systemui.qs.detail.interactor.OplusQSDetailInteractor;
import com.oplus.systemui.separate.OplusSeparateQSManager;
import com.oplus.systemui.separate.OplusSeparateQSPrivacyManager;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.CharsKt__CharJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusQSPrivacyDialogController implements DetailAdapter, ConfigurationController.ConfigurationListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "QSPrivacyDialogController";
    private final Callback callBack;
    public final ConfigurationController configurationController = (ConfigurationController) Dependency.sDependency.getDependencyInner(ConfigurationController.class);
    private final Context context;
    private Function<Boolean, Boolean> dismissAction;
    private final KeyguardRepository keyguardRepository;
    private OngoingPrivacyChip landscapeView;
    private final NotificationPanelViewController notificationPanelController;
    private final OplusSeparateQSManager oplusSeparateQSManager;
    private final OplusSeparateQSPrivacyManager oplusSeparateQSPrivacyManager;
    private OplusPageManager pagesManager;
    private OngoingPrivacyChip portraitView;
    public List privacyElementList;
    private final OplusQSDetailInteractor.Factory qsDetailInteractorFactory;
    private final QSPrivary qsPrivary;
    private final Lazy quickSettingsContainer;
    private final CoroutineScope scope;
    private final Lazy separateNotificationAndQSEx;
    private Function<View, Unit> updateViewAction;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public interface Callback {
        void closeApp(String str, int i, CharSequence charSequence);

        void showSubDialog(QSPrivacyDialogElement qSPrivacyDialogElement);

        void startActivity(String str, int i, Intent intent, View view);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.privacy.dialog.OplusQSPrivacyDialogController$showDialog$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ View $view;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.privacy.dialog.OplusQSPrivacyDialogController$showDialog$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ View $view;
            int label;
            final /* synthetic */ OplusQSPrivacyDialogController this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.privacy.dialog.OplusQSPrivacyDialogController$showDialog$2$1$1, reason: invalid class name and collision with other inner class name */
            public final class C08241 implements Function {
                public /* synthetic */ OplusQSDetailInteractor $qsDetailInteractor;
                public final /* synthetic */ int $r8$classId;

                public /* synthetic */ C08241(int i) {
                    this.$r8$classId = i;
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    switch (this.$r8$classId) {
                        case 0:
                            return Boolean.valueOf(this.$qsDetailInteractor.dismiss(((Boolean) obj).booleanValue()));
                        default:
                            this.$qsDetailInteractor.setExpandableView((View) obj);
                            return Unit.INSTANCE;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(OplusQSPrivacyDialogController oplusQSPrivacyDialogController, View view, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusQSPrivacyDialogController;
                this.$view = view;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$view, continuation);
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
                OplusQSDetailInteractor oplusQSDetailInteractorCreate = this.this$0.qsDetailInteractorFactory.create(this.this$0);
                oplusQSDetailInteractorCreate.show(this.$view);
                OplusQSPrivacyDialogController oplusQSPrivacyDialogController = this.this$0;
                C08241 c08241 = new C08241(0);
                c08241.$qsDetailInteractor = oplusQSDetailInteractorCreate;
                VarHandle.storeStoreFence();
                oplusQSPrivacyDialogController.dismissAction = c08241;
                OplusQSPrivacyDialogController oplusQSPrivacyDialogController2 = this.this$0;
                C08241 c082412 = new C08241(1);
                c082412.$qsDetailInteractor = oplusQSDetailInteractorCreate;
                VarHandle.storeStoreFence();
                oplusQSPrivacyDialogController2.updateViewAction = c082412;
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
            return OplusQSPrivacyDialogController.this.new AnonymousClass2(this.$view, continuation);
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
                OplusQSPrivacyDialogController oplusQSPrivacyDialogController = OplusQSPrivacyDialogController.this;
                oplusQSPrivacyDialogController.privacyElementList = oplusQSPrivacyDialogController.getPrivacyDialogElementList();
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(OplusQSPrivacyDialogController.this, this.$view, null);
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

    public OplusQSPrivacyDialogController(Context context, OplusSeparateQSPrivacyManager oplusSeparateQSPrivacyManager, OplusSeparateQSManager oplusSeparateQSManager, NotificationPanelViewController notificationPanelViewController, Lazy lazy, KeyguardRepository keyguardRepository, OplusQSDetailInteractor.Factory factory, Lazy lazy2, CoroutineScope coroutineScope) {
        this.context = context;
        this.oplusSeparateQSPrivacyManager = oplusSeparateQSPrivacyManager;
        this.oplusSeparateQSManager = oplusSeparateQSManager;
        this.notificationPanelController = notificationPanelViewController;
        this.separateNotificationAndQSEx = lazy;
        this.keyguardRepository = keyguardRepository;
        this.qsDetailInteractorFactory = factory;
        this.quickSettingsContainer = lazy2;
        this.scope = coroutineScope;
        this.qsPrivary = oplusSeparateQSPrivacyManager.bindQSPrivary();
        OplusQSPrivacyDialogController$callBack$1 oplusQSPrivacyDialogController$callBack$1 = new OplusQSPrivacyDialogController$callBack$1();
        oplusQSPrivacyDialogController$callBack$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.callBack = oplusQSPrivacyDialogController$callBack$1;
    }

    public static final void access$collapseQs(OplusQSPrivacyDialogController oplusQSPrivacyDialogController) {
        boolean zEnableSeparateNotificationAndQS = ((OplusSeparateNotificationAndQSEx) oplusQSPrivacyDialogController.separateNotificationAndQSEx.get()).enableSeparateNotificationAndQS();
        boolean z = ((KeyguardRepositoryImpl) oplusQSPrivacyDialogController.keyguardRepository).m5959isKeyguardShowing() && !((Boolean) oplusQSPrivacyDialogController.keyguardRepository.isKeyguardOccluded().getValue()).booleanValue();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("collapseQs: isSeparate:", ", isOnlyKeyguardShowing", "QSPrivacyDialogController-->", zEnableSeparateNotificationAndQS, z));
        }
        if (zEnableSeparateNotificationAndQS) {
            OplusSeparateQSManager.collapseQSPanel$default(oplusQSPrivacyDialogController.oplusSeparateQSManager, false, true, false, null, 12);
            return;
        }
        NotificationPanelViewController notificationPanelViewController = oplusQSPrivacyDialogController.notificationPanelController;
        if (z) {
            notificationPanelViewController.hideQsWithoutAnimateInKeyguard();
        } else {
            notificationPanelViewController.collapseNotifPanelWithoutAnimate();
        }
    }

    public static final void access$showSubDialogInner(OplusQSPrivacyDialogController oplusQSPrivacyDialogController, QSPrivacyDialogElement qSPrivacyDialogElement) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "QSPrivacyDialogController-->showSubDialogInner");
        }
        OplusQsPrivacyDialogSubPage oplusQsPrivacyDialogSubPage = new OplusQsPrivacyDialogSubPage(oplusQSPrivacyDialogController.context, oplusQSPrivacyDialogController, qSPrivacyDialogElement);
        OplusPageManager oplusPageManager = oplusQSPrivacyDialogController.pagesManager;
        if (oplusPageManager != null) {
            oplusPageManager.addPage(oplusQsPrivacyDialogSubPage);
        }
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public View createDetailView(Context context, View view, ViewGroup viewGroup, boolean z) {
        if (this.pagesManager == null && viewGroup != null) {
            OplusPageManager oplusPageManager = new OplusPageManager(viewGroup, ((ViewGroup) view).getChildAt(0));
            OplusQSPrivacyDialogController$callBack$1 oplusQSPrivacyDialogController$callBack$1 = new OplusQSPrivacyDialogController$callBack$1();
            oplusQSPrivacyDialogController$callBack$1.this$0 = this;
            VarHandle.storeStoreFence();
            oplusPageManager.setPageChangedListener(oplusQSPrivacyDialogController$callBack$1);
            this.pagesManager = oplusPageManager;
        }
        List list = this.privacyElementList;
        if (list == null) {
            list = null;
        }
        OplusQsPrivacyDialogMainPage oplusQsPrivacyDialogMainPage = new OplusQsPrivacyDialogMainPage(context, this, list);
        OplusPageManager oplusPageManager2 = this.pagesManager;
        if (oplusPageManager2 != null) {
            oplusPageManager2.addPage(oplusQsPrivacyDialogMainPage);
        }
        return createDetailView(context, viewGroup, z);
    }

    public final Callback getCallBack() {
        return this.callBack;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public int getMetricsCategory() {
        return 81;
    }

    public final List<QSPrivacyDialogElement> getPrivacyDialogElementList() {
        String string;
        ArrayList arrayList = new ArrayList();
        List<QSPrivary.QSPrivacyElement> privacyElementList = this.qsPrivary.getPrivacyElementList();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            KeyguardService$$ExternalSyntheticOutline0.m(privacyElementList.size(), "getPrivacyDialogElementList size ", "QSPrivacyDialogController-->", "SystemUi--QuickSettings");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : privacyElementList) {
            String packageName = ((QSPrivary.QSPrivacyElement) obj).getPackageName();
            Object arrayList2 = linkedHashMap.get(packageName);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(packageName, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!((List) entry.getValue()).isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (QSPrivary.QSPrivacyElement qSPrivacyElement : (Iterable) entry.getValue()) {
                    CharSequence finalText = this.qsPrivary.getFinalText(qSPrivacyElement.getApplicationName(), qSPrivacyElement.getAttributionLabel(), qSPrivacyElement.getProxyLabel());
                    String manageBtnText = this.qsPrivary.getManageBtnText();
                    String usageText = this.qsPrivary.getUsageText(qSPrivacyElement);
                    String strPermGroupToPrivacyType = this.qsPrivary.permGroupToPrivacyType(qSPrivacyElement.getPermGroupName().toString());
                    if (strPermGroupToPrivacyType.length() > 0) {
                        StringBuilder sb = new StringBuilder();
                        char cCharAt = strPermGroupToPrivacyType.charAt(0);
                        sb.append((Object) (Character.isLowerCase(cCharAt) ? CharsKt__CharJVMKt.titlecase(cCharAt, Locale.ROOT) : String.valueOf(cCharAt)));
                        sb.append(strPermGroupToPrivacyType.substring(1));
                        string = sb.toString();
                    } else {
                        string = strPermGroupToPrivacyType;
                    }
                    arrayList3.add(new PrivacyGroupElement(strPermGroupToPrivacyType, qSPrivacyElement.getPermGroupName().toString(), finalText.toString(), manageBtnText, usageText, string, qSPrivacyElement.getAttributionLabel(), qSPrivacyElement.getNavigationIntent(), qSPrivacyElement.getPackageName(), qSPrivacyElement.getUserId()));
                }
                QSPrivary.QSPrivacyElement qSPrivacyElement2 = (QSPrivary.QSPrivacyElement) CollectionsKt___CollectionsKt.first((List) entry.getValue());
                if (qSPrivacyElement2 != null) {
                    arrayList.add(new QSPrivacyDialogElement(arrayList3, OplusQSPrivacyData.getApplicationIcon(this.context, qSPrivacyElement2.getPackageName(), qSPrivacyElement2.getUserId()), qSPrivacyElement2.getPackageName(), qSPrivacyElement2.getUserId(), qSPrivacyElement2.getApplicationName(), qSPrivacyElement2.getNavigationIntent()));
                }
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            KeyguardService$$ExternalSyntheticOutline0.m(arrayList.size(), "getPrivacyDialogElementList size: ", "QSPrivacyDialogController-->", "SystemUi--QuickSettings");
        }
        return CollectionsKt___CollectionsKt.sortedWith(arrayList, new OplusQSPrivacyDialogController$getPrivacyDialogElementList$$inlined$sortedBy$1());
    }

    public final QSPrivary getQsPrivary() {
        return this.qsPrivary;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public String getTag() {
        return TAG;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public final boolean hasFooter() {
        return false;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public final boolean hasHeader() {
        return false;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public final boolean onBackAction() {
        OplusPageManager oplusPageManager;
        OplusPageManager oplusPageManager2 = this.pagesManager;
        boolean z = (oplusPageManager2 != null ? oplusPageManager2.pageSize() : 0) > 1;
        if (z && (oplusPageManager = this.pagesManager) != null) {
            oplusPageManager.back();
        }
        return z;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public void onConfigChanged(Configuration configuration) {
        Function<View, Unit> function;
        Function<View, Unit> function2;
        OplusQSPrivacyDialogPage oplusQSPrivacyDialogPage;
        OngoingPrivacyChip ongoingPrivacyChip = null;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "QSPrivacyDialogController-->".concat("onConfigChanged new orientation = " + (configuration != null ? Integer.valueOf(configuration.orientation) : null)));
        }
        OplusPageManager oplusPageManager = this.pagesManager;
        if (oplusPageManager != null && (oplusQSPrivacyDialogPage = (OplusQSPrivacyDialogPage) oplusPageManager.curPage()) != null) {
            oplusQSPrivacyDialogPage.onConfigChanged(configuration);
        }
        if (((OplusSeparateNotificationAndQSEx) this.separateNotificationAndQSEx.get()).enableSeparateNotificationAndQS()) {
            return;
        }
        if (configuration != null && configuration.orientation == 1) {
            OngoingPrivacyChip ongoingPrivacyChip2 = this.portraitView;
            if (ongoingPrivacyChip2 == null) {
                FrameLayout frameLayout = (FrameLayout) ((NotificationsQuickSettingsContainer) this.quickSettingsContainer.get()).findViewById(R.id.qs_frame);
                if (frameLayout != null) {
                    ongoingPrivacyChip = (OngoingPrivacyChip) frameLayout.findViewById(R.id.privacy_chip);
                }
            } else {
                ongoingPrivacyChip = ongoingPrivacyChip2;
            }
            this.portraitView = ongoingPrivacyChip;
            if (ongoingPrivacyChip == null || (function2 = this.updateViewAction) == null) {
                return;
            }
            function2.apply(ongoingPrivacyChip.getLaunchableContentView());
            return;
        }
        if (configuration == null || configuration.orientation != 2) {
            return;
        }
        OngoingPrivacyChip ongoingPrivacyChip3 = this.landscapeView;
        if (ongoingPrivacyChip3 == null) {
            LinearLayout linearLayout = (LinearLayout) ((NotificationsQuickSettingsContainer) this.quickSettingsContainer.get()).findViewById(R.id.split_shade_status_bar);
            if (linearLayout != null) {
                ongoingPrivacyChip = (OngoingPrivacyChip) linearLayout.findViewById(R.id.privacy_chip);
            }
        } else {
            ongoingPrivacyChip = ongoingPrivacyChip3;
        }
        this.landscapeView = ongoingPrivacyChip;
        if (ongoingPrivacyChip == null || (function = this.updateViewAction) == null) {
            return;
        }
        function.apply(ongoingPrivacyChip.getLaunchableContentView());
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public final void onDismiss() {
        super.onDismiss();
        OplusPageManager oplusPageManager = this.pagesManager;
        if (oplusPageManager != null) {
            oplusPageManager.dismiss();
        }
        this.pagesManager = null;
        this.portraitView = null;
        this.landscapeView = null;
        this.configurationController.removeCallback(this);
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public Integer paddingBottom() {
        return 0;
    }

    public final void showDialog(View view) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "QSPrivacyDialogController-->showDialog");
        }
        Function<Boolean, Boolean> function = this.dismissAction;
        if (function != null) {
            function.apply(Boolean.FALSE);
        }
        BuildersKt.launch$default(this.scope, null, null, new AnonymousClass2(view, null), 3);
        this.configurationController.addCallback(this);
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public View createDetailView(Context context, ViewGroup viewGroup, boolean z) {
        return null;
    }
}
