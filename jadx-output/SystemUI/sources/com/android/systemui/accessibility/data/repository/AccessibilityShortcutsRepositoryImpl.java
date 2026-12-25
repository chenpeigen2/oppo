package com.android.systemui.accessibility.data.repository;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.os.Handler;
import android.text.BidiFormatter;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import com.android.internal.accessibility.dialog.AccessibilityServiceTarget;
import com.android.internal.accessibility.dialog.AccessibilityTarget;
import com.android.internal.accessibility.dialog.AccessibilityTargetHelper;
import com.android.internal.accessibility.util.FrameworkObjectProvider;
import com.android.internal.accessibility.util.ShortcutUtils;
import com.android.internal.accessibility.util.TtsPrompt;
import com.android.systemui.R;
import com.android.systemui.accessibility.shortcutchooser.shared.model.AccessibilityTargetModel;
import com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shared.settings.data.repository.SecureSettingsRepository;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__MergeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AccessibilityShortcutsRepositoryImpl implements AccessibilityShortcutsRepository {
    private final Flow accessibilityButtonTargetComponent;
    private final AccessibilityManager accessibilityManager;
    private final CoroutineDispatcher backgroundDispatcher;
    private final Context context;
    private final Handler handler;
    private final Lazy hsuExcludedTargets$delegate;
    private final Lazy keyguardExcludedTargets$delegate;
    private final PackageManager packageManager;
    private final Resources resources;
    private final SecureSettingsRepository secureSettingsRepository;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$getAllAccessibilityTargets$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AccessibilityShortcutsRepositoryImpl) this.receiver).getAllAccessibilityTargetsInfo(((Number) obj).intValue());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$getFeatureName$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ComponentName $componentName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ComponentName componentName, Continuation continuation) {
            super(2, continuation);
            this.$componentName = componentName;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AccessibilityShortcutsRepositoryImpl.this.new AnonymousClass2(this.$componentName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ResolveInfo resolveInfo;
            CharSequence charSequenceLoadLabel;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            AccessibilityServiceInfo installedServiceInfoWithComponentName = AccessibilityShortcutsRepositoryImpl.this.accessibilityManager.getInstalledServiceInfoWithComponentName(this.$componentName);
            if (installedServiceInfoWithComponentName == null || (resolveInfo = installedServiceInfoWithComponentName.getResolveInfo()) == null || (charSequenceLoadLabel = resolveInfo.loadLabel(AccessibilityShortcutsRepositoryImpl.this.packageManager)) == null) {
                return null;
            }
            return AccessibilityShortcutsRepositoryImpl.this.formatFeatureName(charSequenceLoadLabel);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$getFeatureNameToIntro$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C11811 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C11811(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AccessibilityShortcutsRepositoryImpl.this.getFeatureNameToIntro(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$getKeyGestureConfirmInfo$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C11821 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C11821(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AccessibilityShortcutsRepositoryImpl.this.getKeyGestureConfirmInfo(0, 0, 0, null, 0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$getSelectedAccessibilityTargets$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final /* synthetic */ class C11831 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AccessibilityShortcutsRepositoryImpl) this.receiver).getSelectedAccessibilityTargetsInfo(((Number) obj).intValue());
        }
    }

    public AccessibilityShortcutsRepositoryImpl(Context context, AccessibilityManager accessibilityManager, PackageManager packageManager, UserTracker userTracker, SecureSettingsRepository secureSettingsRepository, Resources resources, CoroutineDispatcher coroutineDispatcher, Handler handler) {
        this.context = context;
        this.accessibilityManager = accessibilityManager;
        this.packageManager = packageManager;
        this.userTracker = userTracker;
        this.secureSettingsRepository = secureSettingsRepository;
        this.resources = resources;
        this.backgroundDispatcher = coroutineDispatcher;
        this.handler = handler;
        AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticLambda0 accessibilityShortcutsRepositoryImpl$$ExternalSyntheticLambda0 = new AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticLambda0(0);
        accessibilityShortcutsRepositoryImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.hsuExcludedTargets$delegate = LazyKt__LazyJVMKt.lazy(accessibilityShortcutsRepositoryImpl$$ExternalSyntheticLambda0);
        AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticLambda0 accessibilityShortcutsRepositoryImpl$$ExternalSyntheticLambda02 = new AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticLambda0(1);
        accessibilityShortcutsRepositoryImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardExcludedTargets$delegate = LazyKt__LazyJVMKt.lazy(accessibilityShortcutsRepositoryImpl$$ExternalSyntheticLambda02);
        this.accessibilityButtonTargetComponent = secureSettingsRepository.stringSetting("accessibility_button_target_component", null);
    }

    private final int getActionKeyIconResId() {
        return ShortcutHelperKeys.INSTANCE.getMetaModifierIconResId();
    }

    public static AccessibilityTargetModel toAccessibilityTargetModel(AccessibilityTarget accessibilityTarget) {
        return new AccessibilityTargetModel(accessibilityTarget.getShortcutType(), accessibilityTarget.getId(), accessibilityTarget.getLabel().toString(), accessibilityTarget.getIcon(), accessibilityTarget.isShortcutEnabled(), accessibilityTarget.isToggleable(), accessibilityTarget.getIsStateOn());
    }

    @Override // com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepository
    public TtsPrompt createTtsPromptForText(CharSequence charSequence) {
        return new TtsPrompt(this.context, this.handler, new FrameworkObjectProvider(), charSequence);
    }

    public final void enableMagnificationAndZoomIn(int i) {
        this.accessibilityManager.enableMagnificationAndZoomIn(i);
    }

    @Override // com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepository
    @SuppressLint({"MissingPermission"})
    public void enableShortcutsForTargets(boolean z, int i, Set<String> set) {
        this.accessibilityManager.enableShortcutsForTargets(z, i, set, this.userTracker.getUserId());
    }

    public final CharSequence formatFeatureName(CharSequence charSequence) {
        return BidiFormatter.getInstance(this.context.getResources().getConfiguration().getLocales().get(0)).unicodeWrap(charSequence);
    }

    @Override // com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepository
    public Flow getAccessibilityButtonTargetComponent() {
        return this.accessibilityButtonTargetComponent;
    }

    @Override // com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepository
    public AccessibilityServiceInfo getAccessibilityServiceInfo(AccessibilityTargetModel accessibilityTargetModel) {
        Object next;
        Iterator it = AccessibilityTargetHelper.getInstalledTargets(this.context, accessibilityTargetModel.getShortcutType()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((AccessibilityTarget) next).getId(), accessibilityTargetModel.getTargetName())) {
                break;
            }
        }
        AccessibilityServiceTarget accessibilityServiceTarget = (AccessibilityTarget) next;
        if (accessibilityServiceTarget != null) {
            AccessibilityServiceTarget accessibilityServiceTarget2 = accessibilityServiceTarget instanceof AccessibilityServiceTarget ? accessibilityServiceTarget : null;
            if (accessibilityServiceTarget2 != null) {
                return accessibilityServiceTarget2.getAccessibilityServiceInfo();
            }
        }
        return null;
    }

    @Override // com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepository
    public Flow getAllAccessibilityTargets(int i) {
        return getTargetsAsFlow(i, new AnonymousClass1(1, this, AccessibilityShortcutsRepositoryImpl.class, "getAllAccessibilityTargetsInfo", "getAllAccessibilityTargetsInfo(I)Ljava/util/List;", 0));
    }

    @Override // com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepository
    public List<AccessibilityTargetModel> getAllAccessibilityTargetsInfo(int i) {
        List<AccessibilityTarget> installedTargets = AccessibilityTargetHelper.getInstalledTargets(this.context, i);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(installedTargets, 10));
        for (AccessibilityTarget accessibilityTarget : installedTargets) {
            accessibilityTarget.getClass();
            arrayList.add(toAccessibilityTargetModel(accessibilityTarget));
        }
        return arrayList;
    }

    public final CharSequence getDialogContent(int i, CharSequence charSequence, String str, String str2, CharSequence charSequence2) {
        Integer numValueOf = i != 63 ? i != 76 ? i != 87 ? i != 72 ? i != 73 ? null : Integer.valueOf(R.string.accessibility_key_gesture_select_to_speak_dialog_content) : Integer.valueOf(R.string.accessibility_key_gesture_magnification_dialog_content) : Integer.valueOf(R.string.accessibility_key_gesture_color_inversion_dialog_content) : Integer.valueOf(R.string.accessibility_key_gesture_voice_access_dialog_content) : Integer.valueOf(R.string.accessibility_key_gesture_screen_reader_dialog_content);
        if (numValueOf != null) {
            return TextUtils.expandTemplate(this.resources.getText(numValueOf.intValue()), charSequence, str, str2, charSequence2);
        }
        return null;
    }

    public final Object getDialogTitle(int i, CharSequence charSequence) {
        if (i != 63 && i != 76 && i != 87) {
            if (i == 72) {
                return this.resources.getString(R.string.accessibility_key_gesture_magnification_dialog_title, charSequence);
            }
            if (i != 73) {
                return null;
            }
        }
        return this.resources.getString(R.string.accessibility_key_gesture_shortcut_not_yet_enabled_dialog_title, charSequence);
    }

    public final Object getFeatureName(int i, String str, Continuation continuation) {
        if (i != 63 && i != 76) {
            if (i == 87) {
                return this.resources.getString(R.string.quick_settings_inversion_label);
            }
            if (i == 72) {
                return this.resources.getString(R.string.accessibility_screen_magnification_title);
            }
            if (i != 73) {
                return null;
            }
        }
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(ComponentName.unflattenFromString(str), null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getFeatureNameToIntro(java.lang.String r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl.C11811
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$getFeatureNameToIntro$1 r0 = (com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl.C11811) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$getFeatureNameToIntro$1 r0 = new com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$getFeatureNameToIntro$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2e
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4d
        L2e:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.CoroutineDispatcher r7 = r5.backgroundDispatcher
            com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$getFeatureNameToIntro$accessibilityServiceInfo$1 r2 = new com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$getFeatureNameToIntro$accessibilityServiceInfo$1
            r2.<init>(r5, r6, r3)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L4d
            return r1
        L4d:
            android.accessibilityservice.AccessibilityServiceInfo r7 = (android.accessibilityservice.AccessibilityServiceInfo) r7
            if (r7 != 0) goto L52
            return r3
        L52:
            android.content.pm.ResolveInfo r6 = r7.getResolveInfo()
            android.content.pm.PackageManager r0 = r5.packageManager
            java.lang.CharSequence r6 = r6.loadLabel(r0)
            java.lang.CharSequence r6 = r5.formatFeatureName(r6)
            android.content.pm.PackageManager r5 = r5.packageManager
            java.lang.CharSequence r5 = r7.loadIntro(r5)
            if (r5 != 0) goto L6a
            java.lang.String r5 = ""
        L6a:
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r6, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl.getFeatureNameToIntro(java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepository
    public List<String> getHsuExcludedTargets() {
        return (List) this.hsuExcludedTargets$delegate.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0295  */
    @Override // com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getKeyGestureConfirmInfo(int r27, int r28, int r29, java.lang.String r30, int r31, kotlin.coroutines.Continuation r32) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 867
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl.getKeyGestureConfirmInfo(int, int, int, java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepository
    public List<String> getKeyguardExcludedTargets() {
        return (List) this.keyguardExcludedTargets$delegate.getValue();
    }

    @Override // com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepository
    public Flow getSelectedAccessibilityTargets(int i) {
        return getTargetsAsFlow(i, new C11831(1, this, AccessibilityShortcutsRepositoryImpl.class, "getSelectedAccessibilityTargetsInfo", "getSelectedAccessibilityTargetsInfo(I)Ljava/util/List;", 0));
    }

    @Override // com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepository
    public List<AccessibilityTargetModel> getSelectedAccessibilityTargetsInfo(int i) {
        List<AccessibilityTarget> targets = AccessibilityTargetHelper.getTargets(this.context, i);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(targets, 10));
        for (AccessibilityTarget accessibilityTarget : targets) {
            accessibilityTarget.getClass();
            arrayList.add(toAccessibilityTargetModel(accessibilityTarget));
        }
        return arrayList;
    }

    public final Flow getTargetsAsFlow(int i, Function1 function1) {
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new AccessibilityShortcutsRepositoryImpl$getTargetsAsFlow$servicesStateChanged$1(this, null));
        List installedTargets = AccessibilityTargetHelper.getInstalledTargets(this.context, i);
        ArrayList arrayList = new ArrayList();
        for (Object obj : installedTargets) {
            AccessibilityTarget accessibilityTarget = (AccessibilityTarget) obj;
            if (accessibilityTarget.isToggleable() && accessibilityTarget.getKey() != null) {
                arrayList.add(obj);
            }
        }
        return FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.flow(new AccessibilityShortcutsRepositoryImpl$getTargetsAsFlow$$inlined$combineTransform$1(new Flow[]{flowConflatedCallbackFlow, FlowKt.conflate(FlowKt.flatMapMerge(FlowKt.asFlow(arrayList), FlowKt__MergeKt.DEFAULT_CONCURRENCY, new AccessibilityShortcutsRepositoryImpl$getTargetsAsFlow$secureSettingsChanged$2(this, null))), FlowKt.conflate(this.secureSettingsRepository.stringSetting(ShortcutUtils.convertToKey(i), null))}, null, function1, i))), this.backgroundDispatcher);
    }

    @Override // com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepository
    public boolean isServiceWarningRequired(AccessibilityTargetModel accessibilityTargetModel) {
        AccessibilityServiceInfo accessibilityServiceInfo = getAccessibilityServiceInfo(accessibilityTargetModel);
        if (accessibilityServiceInfo != null) {
            return this.accessibilityManager.isAccessibilityServiceWarningRequired(accessibilityServiceInfo);
        }
        return false;
    }

    @Override // com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepository
    @SuppressLint({"MissingPermission"})
    public void performAccessibilityShortcut(int i, int i2, String str) {
        this.accessibilityManager.performAccessibilityShortcut(i, i2, str);
    }

    @Override // com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepository
    public Object setAccessibilityButtonTargetComponent(String str, Continuation continuation) {
        Object string = this.secureSettingsRepository.setString("accessibility_button_target_component", str, continuation);
        return string == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? string : Unit.INSTANCE;
    }
}
