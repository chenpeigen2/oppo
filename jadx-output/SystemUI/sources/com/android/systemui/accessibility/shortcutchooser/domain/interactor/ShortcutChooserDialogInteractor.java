package com.android.systemui.accessibility.shortcutchooser.domain.interactor;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.IntentFilter;
import android.os.UserHandle;
import android.util.Log;
import android.view.Display;
import com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepository;
import com.android.systemui.accessibility.shortcutchooser.shared.model.AccessibilityTargetModel;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.display.data.repository.DisplayRepository;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.user.domain.interactor.HeadlessSystemUserMode;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShortcutChooserDialogInteractor {
    private static final String SHORTCUT_CHOOSER_PERMISSION = "com.android.systemui.permission.LAUNCH_ACCESSIBILITY_SHORTCUT_CHOOSER_DIALOG";
    private final Flow accessibilityButtonTargetComponent;
    private final Context applicationContext;
    private final BroadcastDispatcher broadcastDispatcher;
    private final Flow dialogRequest;
    private final DisplayRepository displayRepository;
    private final HeadlessSystemUserMode hsum;
    private final KeyguardInteractor keyguardInteractor;
    private final AccessibilityShortcutsRepository repository;
    private final UserRepository userRepository;
    public static final Companion Companion = new Companion();
    private static final String TAG = Reflection.getOrCreateKotlinClass(ShortcutChooserDialogInteractor.class).getSimpleName();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor$enableShortcutForAllAllowedTargets$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShortcutChooserDialogInteractor.this.enableShortcutForAllAllowedTargets(0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor$filterExcludedTargets$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C11851 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C11851(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            ShortcutChooserDialogInteractor shortcutChooserDialogInteractor = ShortcutChooserDialogInteractor.this;
            Companion companion = ShortcutChooserDialogInteractor.Companion;
            return shortcutChooserDialogInteractor.filterExcludedTargets(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor$getAssignedAccessibilityTargetsCount$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C11861 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C11861(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShortcutChooserDialogInteractor.this.getAssignedAccessibilityTargetsCount(0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor$isCompletedFullUser$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C11871 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C11871(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShortcutChooserDialogInteractor.this.isCompletedFullUser(this);
        }
    }

    public ShortcutChooserDialogInteractor(Context context, AccessibilityShortcutsRepository accessibilityShortcutsRepository, DisplayRepository displayRepository, UserRepository userRepository, HeadlessSystemUserMode headlessSystemUserMode, KeyguardInteractor keyguardInteractor, BroadcastDispatcher broadcastDispatcher) {
        this.applicationContext = context;
        this.repository = accessibilityShortcutsRepository;
        this.displayRepository = displayRepository;
        this.userRepository = userRepository;
        this.hsum = headlessSystemUserMode;
        this.keyguardInteractor = keyguardInteractor;
        this.broadcastDispatcher = broadcastDispatcher;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.android.systemui.action.LAUNCH_ACCESSIBILITY_SHORTCUT_CHOOSER_DIALOG");
        Flow flowBroadcastFlow = broadcastDispatcher.broadcastFlow(intentFilter, UserHandle.ALL, 2, SHORTCUT_CHOOSER_PERMISSION, new ShortcutChooserDialogInteractor$$ExternalSyntheticLambda0());
        ShortcutChooserDialogInteractor$special$$inlined$map$1 shortcutChooserDialogInteractor$special$$inlined$map$1 = new ShortcutChooserDialogInteractor$special$$inlined$map$1(0);
        shortcutChooserDialogInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowBroadcastFlow;
        shortcutChooserDialogInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowFilterNotNull = FlowKt.filterNotNull(shortcutChooserDialogInteractor$special$$inlined$map$1);
        ShortcutChooserDialogInteractor$special$$inlined$map$1 shortcutChooserDialogInteractor$special$$inlined$map$12 = new ShortcutChooserDialogInteractor$special$$inlined$map$1(3);
        shortcutChooserDialogInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = flowFilterNotNull;
        shortcutChooserDialogInteractor$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.dialogRequest = shortcutChooserDialogInteractor$special$$inlined$map$12;
        this.accessibilityButtonTargetComponent = accessibilityShortcutsRepository.getAccessibilityButtonTargetComponent();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$processShortcutChooserIntent(com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor r8, android.content.Intent r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r8.getClass()
            boolean r0 = r10 instanceof com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor$processShortcutChooserIntent$1
            if (r0 == 0) goto L16
            r0 = r10
            com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor$processShortcutChooserIntent$1 r0 = (com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor$processShortcutChooserIntent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor$processShortcutChooserIntent$1 r0 = new com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor$processShortcutChooserIntent$1
            r0.<init>(r8, r10)
        L1b:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L34
            java.lang.Object r8 = r0.L$1
            com.android.systemui.accessibility.shortcutchooser.shared.model.DialogRequestModel r8 = (com.android.systemui.accessibility.shortcutchooser.shared.model.DialogRequestModel) r8
            java.lang.Object r9 = r0.L$0
            android.content.Intent r9 = (android.content.Intent) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L6f
        L34:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            r8 = 0
            return r8
        L3b:
            kotlin.ResultKt.throwOnFailure(r10)
            com.android.systemui.accessibility.shortcutchooser.shared.model.DialogRequestModel r10 = new com.android.systemui.accessibility.shortcutchooser.shared.model.DialogRequestModel
            java.lang.String r2 = "SHORTCUT_TYPE"
            r4 = 0
            int r2 = r9.getIntExtra(r2, r4)
            java.lang.String r5 = "DISPLAY_ID"
            r6 = -1
            int r5 = r9.getIntExtra(r5, r6)
            r10.<init>(r2, r5)
            int r2 = r10.getShortcutType()
            r5 = 128(0x80, float:1.8E-43)
            if (r2 != r5) goto L81
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$0 = r9
            r0.L$1 = r10
            r0.I$0 = r4
            r0.label = r3
            java.lang.Object r8 = r8.isCompletedFullUser(r0)
            if (r8 != r1) goto L6c
            return r1
        L6c:
            r7 = r10
            r10 = r8
            r8 = r7
        L6f:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r9 = r10.booleanValue()
            if (r9 != 0) goto L80
            r9 = 256(0x100, float:3.59E-43)
            int r10 = r8.displayId
            com.android.systemui.accessibility.shortcutchooser.shared.model.DialogRequestModel r8 = r8.copy(r9, r10)
            goto L82
        L80:
            r10 = r8
        L81:
            r8 = r10
        L82:
            r8.getShortcutType()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor.access$processShortcutChooserIntent(com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor, android.content.Intent, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object enableShortcutForAllAllowedTargets(int r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor$enableShortcutForAllAllowedTargets$1 r0 = (com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor$enableShortcutForAllAllowedTargets$1 r0 = new com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor$enableShortcutForAllAllowedTargets$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2c
            int r7 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L46
        L2c:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L32:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepository r8 = r6.repository
            java.util.List r8 = r8.getAllAccessibilityTargetsInfo(r7)
            r0.I$0 = r7
            r0.label = r4
            java.lang.Object r8 = r6.filterExcludedTargets(r8, r0)
            if (r8 != r1) goto L46
            return r1
        L46:
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r8 = r8.iterator()
        L51:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L6c
            java.lang.Object r1 = r8.next()
            r2 = r1
            com.android.systemui.accessibility.shortcutchooser.shared.model.AccessibilityTargetModel r2 = (com.android.systemui.accessibility.shortcutchooser.shared.model.AccessibilityTargetModel) r2
            boolean r5 = r2.isAssigned
            if (r5 != 0) goto L51
            boolean r2 = r6.isServiceWarningRequired(r2)
            if (r2 != 0) goto L51
            r0.add(r1)
            goto L51
        L6c:
            boolean r8 = r0.isEmpty()
            if (r8 != 0) goto L73
            goto L74
        L73:
            r0 = r3
        L74:
            if (r0 == 0) goto La6
            java.util.ArrayList r8 = new java.util.ArrayList
            r1 = 10
            int r1 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r0, r1)
            r8.<init>(r1)
            int r1 = r0.size()
            r2 = 0
        L86:
            if (r2 >= r1) goto L98
            java.lang.Object r5 = r0.get(r2)
            int r2 = r2 + 1
            com.android.systemui.accessibility.shortcutchooser.shared.model.AccessibilityTargetModel r5 = (com.android.systemui.accessibility.shortcutchooser.shared.model.AccessibilityTargetModel) r5
            java.lang.String r5 = r5.getTargetName()
            r8.add(r5)
            goto L86
        L98:
            java.util.Set r8 = kotlin.collections.CollectionsKt___CollectionsKt.toSet(r8)
            if (r8 == 0) goto La6
            com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepository r6 = r6.repository
            r6.enableShortcutsForTargets(r4, r7, r8)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        La6:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor.enableShortcutForAllAllowedTargets(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void enableShortcutForTarget(boolean z, int i, String str) {
        this.repository.enableShortcutsForTargets(z, i, SetsKt__SetsJVMKt.setOf(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object filterExcludedTargets(java.util.List r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor.C11851
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor$filterExcludedTargets$1 r0 = (com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor.C11851) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor$filterExcludedTargets$1 r0 = new com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor$filterExcludedTargets$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            java.util.List r5 = (java.util.List) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L42
        L2d:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.isCompletedFullUser(r0)
            if (r6 != r1) goto L42
            return r1
        L42:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L77
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r5 = r5.iterator()
        L55:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L76
            java.lang.Object r0 = r5.next()
            r1 = r0
            com.android.systemui.accessibility.shortcutchooser.shared.model.AccessibilityTargetModel r1 = (com.android.systemui.accessibility.shortcutchooser.shared.model.AccessibilityTargetModel) r1
            com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepository r2 = r4.repository
            java.util.List r2 = r2.getHsuExcludedTargets()
            java.lang.String r1 = r1.getTargetName()
            boolean r1 = r2.contains(r1)
            if (r1 != 0) goto L55
            r6.add(r0)
            goto L55
        L76:
            return r6
        L77:
            com.android.systemui.keyguard.domain.interactor.KeyguardInteractor r6 = r4.keyguardInteractor
            boolean r6 = r6.isKeyguardCurrentlyShowing()
            if (r6 == 0) goto Lac
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r5 = r5.iterator()
        L8a:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lab
            java.lang.Object r0 = r5.next()
            r1 = r0
            com.android.systemui.accessibility.shortcutchooser.shared.model.AccessibilityTargetModel r1 = (com.android.systemui.accessibility.shortcutchooser.shared.model.AccessibilityTargetModel) r1
            com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepository r2 = r4.repository
            java.util.List r2 = r2.getKeyguardExcludedTargets()
            java.lang.String r1 = r1.getTargetName()
            boolean r1 = r2.contains(r1)
            if (r1 != 0) goto L8a
            r6.add(r0)
            goto L8a
        Lab:
            return r6
        Lac:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor.filterExcludedTargets(java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Flow getAccessibilityButtonTargetComponent() {
        return this.accessibilityButtonTargetComponent;
    }

    public final AccessibilityServiceInfo getAccessibilityServiceInfo(AccessibilityTargetModel accessibilityTargetModel) {
        return this.repository.getAccessibilityServiceInfo(accessibilityTargetModel);
    }

    public final Flow getAllAccessibilityTargets(int i) {
        Flow allAccessibilityTargets = this.repository.getAllAccessibilityTargets(i);
        ShortcutChooserDialogInteractor$special$$inlined$map$1 shortcutChooserDialogInteractor$special$$inlined$map$1 = new ShortcutChooserDialogInteractor$special$$inlined$map$1(1);
        shortcutChooserDialogInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = allAccessibilityTargets;
        shortcutChooserDialogInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return shortcutChooserDialogInteractor$special$$inlined$map$1;
    }

    public final Flow getAssignedAccessibilityTargets(int i) {
        Flow selectedAccessibilityTargets = this.repository.getSelectedAccessibilityTargets(i);
        ShortcutChooserDialogInteractor$special$$inlined$map$1 shortcutChooserDialogInteractor$special$$inlined$map$1 = new ShortcutChooserDialogInteractor$special$$inlined$map$1(2);
        shortcutChooserDialogInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = selectedAccessibilityTargets;
        shortcutChooserDialogInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return shortcutChooserDialogInteractor$special$$inlined$map$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getAssignedAccessibilityTargetsCount(int r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor.C11861
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor$getAssignedAccessibilityTargetsCount$1 r0 = (com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor.C11861) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor$getAssignedAccessibilityTargetsCount$1 r0 = new com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor$getAssignedAccessibilityTargetsCount$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L44
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepository r6 = r4.repository
            java.util.List r6 = r6.getSelectedAccessibilityTargetsInfo(r5)
            r0.I$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.filterExcludedTargets(r6, r0)
            if (r6 != r1) goto L44
            return r1
        L44:
            java.util.List r6 = (java.util.List) r6
            int r4 = r6.size()
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor.getAssignedAccessibilityTargetsCount(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Context getDialogContextByDisplayId(int i, Context context) {
        Context contextCreateDisplayContext;
        if (context.getDisplayId() == i) {
            return context;
        }
        Display display = this.displayRepository.getDisplay(i);
        if (display != null && (contextCreateDisplayContext = context.createDisplayContext(display)) != null) {
            return contextCreateDisplayContext;
        }
        Log.d(TAG, "Display " + i + " not found when creating display context.Falling back to existing context.");
        return context;
    }

    public final Flow getDialogRequest() {
        return this.dialogRequest;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isCompletedFullUser(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor.C11871
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor$isCompletedFullUser$1 r0 = (com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor.C11871) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor$isCompletedFullUser$1 r0 = new com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor$isCompletedFullUser$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L46
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L30:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.label = r3
            com.android.systemui.user.domain.interactor.HeadlessSystemUserMode r5 = r4.hsum
            com.android.systemui.user.data.repository.UserRepository r2 = r4.userRepository
            android.content.pm.UserInfo r2 = r2.getSelectedUserInfo()
            int r2 = r2.id
            java.lang.Object r5 = r5.isHeadlessSystemUser(r2, r0)
            if (r5 != r1) goto L46
            return r1
        L46:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L57
            android.content.Context r4 = r4.applicationContext
            boolean r4 = com.android.internal.accessibility.util.AccessibilityUtils.isUserSetupCompleted(r4)
            if (r4 == 0) goto L57
            goto L58
        L57:
            r3 = 0
        L58:
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.shortcutchooser.domain.interactor.ShortcutChooserDialogInteractor.isCompletedFullUser(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean isServiceWarningRequired(AccessibilityTargetModel accessibilityTargetModel) {
        return this.repository.isServiceWarningRequired(accessibilityTargetModel);
    }

    public final void performAccessibilityShortcut(int i, int i2, String str) {
        if (i != -1) {
            this.repository.performAccessibilityShortcut(i, i2, str);
        }
    }

    public final Object setAccessibilityButtonTargetComponent(String str, Continuation continuation) {
        Object accessibilityButtonTargetComponent = this.repository.setAccessibilityButtonTargetComponent(str, continuation);
        return accessibilityButtonTargetComponent == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? accessibilityButtonTargetComponent : Unit.INSTANCE;
    }
}
