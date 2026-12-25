package com.android.systemui.notetask.quickaffordance;

import android.app.role.RoleManager;
import android.content.Context;
import android.os.UserManager;
import android.view.View;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository;
import com.android.systemui.notetask.LockscreenNoteTakingAvailability;
import com.android.systemui.notetask.NoteTaskController;
import com.android.systemui.notetask.NoteTaskEntryPoint;
import com.android.systemui.notetask.NoteTaskInfoResolver;
import com.android.systemui.notetask.NoteTaskUserResolver;
import com.android.systemui.stylus.StylusManager;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NoteTaskQuickAffordanceConfig implements KeyguardQuickAffordanceConfig {
    private final Executor backgroundExecutor;
    private final Context context;
    private final NoteTaskController controller;
    public final boolean isEnabled;
    private final String key = "create_note";
    private final KeyguardUpdateMonitor keyguardMonitor;
    private final Lazy lazyRepository;
    private final kotlin.Lazy lockScreenState$delegate;
    private final LockscreenNoteTakingAvailability lockscreenNoteTakingAvailability;
    private final NoteTaskInfoResolver noteTaskInfoResolver;
    private final RoleManager roleManager;
    private final Lazy stylusManager;
    private final UserManager userManager;
    private final NoteTaskUserResolver userResolver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notetask.quickaffordance.NoteTaskQuickAffordanceConfig$getPickerScreenState$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NoteTaskQuickAffordanceConfig.this.getPickerScreenState(this);
        }
    }

    /* renamed from: $r8$lambda$dI9EtdIRWsua2KXgRF85-OtocGs, reason: not valid java name */
    public static Flow m6136$r8$lambda$dI9EtdIRWsua2KXgRF85OtocGs(NoteTaskQuickAffordanceConfig noteTaskQuickAffordanceConfig) {
        KeyguardQuickAffordanceRepository keyguardQuickAffordanceRepository = (KeyguardQuickAffordanceRepository) noteTaskQuickAffordanceConfig.lazyRepository.get();
        String key = noteTaskQuickAffordanceConfig.getKey();
        StateFlow selections = keyguardQuickAffordanceRepository.getSelections();
        NoteTaskQuickAffordanceConfigKt$createConfigSelectedFlow$$inlined$map$1 noteTaskQuickAffordanceConfigKt$createConfigSelectedFlow$$inlined$map$1 = new NoteTaskQuickAffordanceConfigKt$createConfigSelectedFlow$$inlined$map$1();
        noteTaskQuickAffordanceConfigKt$createConfigSelectedFlow$$inlined$map$1.$this_unsafeTransform$inlined = selections;
        noteTaskQuickAffordanceConfigKt$createConfigSelectedFlow$$inlined$map$1.$key$inlined = key;
        VarHandle.storeStoreFence();
        Flow flowCallbackFlow = FlowKt.callbackFlow(new NoteTaskQuickAffordanceConfigKt$createStylusEverUsedFlow$1(noteTaskQuickAffordanceConfig.context, (StylusManager) noteTaskQuickAffordanceConfig.stylusManager.get(), null));
        Flow flowCallbackFlow2 = FlowKt.callbackFlow(new NoteTaskQuickAffordanceConfigKt$createUserUnlockedFlow$1(noteTaskQuickAffordanceConfig.userManager, noteTaskQuickAffordanceConfig.keyguardMonitor, null));
        RoleManager roleManager = noteTaskQuickAffordanceConfig.roleManager;
        Executor executor = noteTaskQuickAffordanceConfig.backgroundExecutor;
        NoteTaskUserResolver noteTaskUserResolver = noteTaskQuickAffordanceConfig.userResolver;
        return FlowKt.onEach(FlowKt.combine(flowCallbackFlow2, flowCallbackFlow, noteTaskQuickAffordanceConfigKt$createConfigSelectedFlow$$inlined$map$1, FlowKt.mapLatest(FlowKt.callbackFlow(new NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1(roleManager, executor, null)), new NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$2(noteTaskQuickAffordanceConfig.noteTaskInfoResolver, noteTaskUserResolver, null)), new NoteTaskQuickAffordanceConfig$lockScreenState$2$1(noteTaskQuickAffordanceConfig, null)), new NoteTaskQuickAffordanceConfig$lockScreenState$2$2(noteTaskQuickAffordanceConfig, null));
    }

    public NoteTaskQuickAffordanceConfig(Context context, NoteTaskController noteTaskController, NoteTaskInfoResolver noteTaskInfoResolver, Lazy lazy, RoleManager roleManager, KeyguardUpdateMonitor keyguardUpdateMonitor, UserManager userManager, Lazy lazy2, LockscreenNoteTakingAvailability lockscreenNoteTakingAvailability, NoteTaskUserResolver noteTaskUserResolver, boolean z, Executor executor) {
        this.context = context;
        this.controller = noteTaskController;
        this.noteTaskInfoResolver = noteTaskInfoResolver;
        this.stylusManager = lazy;
        this.roleManager = roleManager;
        this.keyguardMonitor = keyguardUpdateMonitor;
        this.userManager = userManager;
        this.lazyRepository = lazy2;
        this.lockscreenNoteTakingAvailability = lockscreenNoteTakingAvailability;
        this.userResolver = noteTaskUserResolver;
        this.isEnabled = z;
        this.backgroundExecutor = executor;
        NoteTaskQuickAffordanceConfig$$ExternalSyntheticLambda0 noteTaskQuickAffordanceConfig$$ExternalSyntheticLambda0 = new NoteTaskQuickAffordanceConfig$$ExternalSyntheticLambda0();
        noteTaskQuickAffordanceConfig$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.lockScreenState$delegate = LazyKt__LazyJVMKt.lazy(noteTaskQuickAffordanceConfig$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String getKey() {
        return this.key;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Flow getLockScreenState() {
        return (Flow) this.lockScreenState$delegate.getValue();
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ boolean getOnTriggeredWithKeyguardExit() {
        return super.getOnTriggeredWithKeyguardExit();
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public int getPickerIconResourceId() {
        return R.drawable.ic_note_task_shortcut_keyguard;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getPickerScreenState(kotlin.coroutines.Continuation r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.android.systemui.notetask.quickaffordance.NoteTaskQuickAffordanceConfig.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.notetask.quickaffordance.NoteTaskQuickAffordanceConfig$getPickerScreenState$1 r0 = (com.android.systemui.notetask.quickaffordance.NoteTaskQuickAffordanceConfig.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.notetask.quickaffordance.NoteTaskQuickAffordanceConfig$getPickerScreenState$1 r0 = new com.android.systemui.notetask.quickaffordance.NoteTaskQuickAffordanceConfig$getPickerScreenState$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L40
            if (r2 == r6) goto L3c
            if (r2 != r4) goto L36
            java.lang.Object r1 = r0.L$1
            com.android.systemui.notetask.NoteTaskEntryPoint r1 = (com.android.systemui.notetask.NoteTaskEntryPoint) r1
            java.lang.Object r0 = r0.L$0
            com.android.systemui.notetask.NoteTaskInfoResolver r0 = (com.android.systemui.notetask.NoteTaskInfoResolver) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L72
        L36:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r3
        L3c:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4e
        L40:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.notetask.LockscreenNoteTakingAvailability r9 = r8.lockscreenNoteTakingAvailability
            r0.label = r6
            java.lang.Object r9 = r9.shouldShowNotesInLockscreenShortcutPicker(r0)
            if (r9 != r1) goto L4e
            goto L6d
        L4e:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L59
            com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig$PickerScreenState$UnavailableOnDevice r8 = com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig.PickerScreenState.UnavailableOnDevice.INSTANCE
            return r8
        L59:
            com.android.systemui.notetask.NoteTaskInfoResolver r9 = r8.noteTaskInfoResolver
            com.android.systemui.notetask.NoteTaskEntryPoint r2 = com.android.systemui.notetask.NoteTaskEntryPoint.QUICK_AFFORDANCE
            com.android.systemui.notetask.NoteTaskUserResolver r7 = r8.userResolver
            r0.L$0 = r9
            r0.L$1 = r2
            r0.I$0 = r5
            r0.label = r4
            java.lang.Object r0 = r7.getUserForHandlingNoteTaking(r2, r0)
            if (r0 != r1) goto L6e
        L6d:
            return r1
        L6e:
            r1 = r0
            r0 = r9
            r9 = r1
            r1 = r2
        L72:
            android.os.UserHandle r9 = (android.os.UserHandle) r9
            com.android.systemui.notetask.NoteTaskInfoResolver$Companion r2 = com.android.systemui.notetask.NoteTaskInfoResolver.Companion
            com.android.systemui.notetask.NoteTaskInfo r9 = r0.resolveInfo(r1, r5, r9)
            if (r9 == 0) goto L7d
            r5 = r6
        L7d:
            boolean r9 = r8.isEnabled
            if (r9 == 0) goto L89
            if (r5 == 0) goto L89
            com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig$PickerScreenState$Default r8 = new com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig$PickerScreenState$Default
            r8.<init>(r3)
            return r8
        L89:
            if (r9 == 0) goto Lb3
            android.content.Context r9 = r8.context
            r0 = 2131954828(0x7f130c8c, float:1.9546166E38)
            java.lang.String r9 = r9.getString(r0)
            android.content.Context r0 = r8.context
            r1 = 2131953778(0x7f130872, float:1.9544037E38)
            java.lang.String r0 = r0.getString(r1)
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r2 = "com.android.systemui.action.MANAGE_NOTES_ROLE_FROM_QUICK_AFFORDANCE"
            r1.<init>(r2)
            android.content.Context r8 = r8.context
            java.lang.String r8 = r8.getPackageName()
            r1.setPackage(r8)
            com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig$PickerScreenState$Disabled r8 = new com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig$PickerScreenState$Disabled
            r8.<init>(r9, r0, r1)
            return r8
        Lb3:
            com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig$PickerScreenState$UnavailableOnDevice r8 = com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig.PickerScreenState.UnavailableOnDevice.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notetask.quickaffordance.NoteTaskQuickAffordanceConfig.getPickerScreenState(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ View getPreview(Context context) {
        return super.getPreview(context);
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggered(Expandable expandable) {
        this.controller.showNoteTask(NoteTaskEntryPoint.QUICK_AFFORDANCE);
        return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(true);
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String pickerName() {
        return this.context.getString(R.string.note_task_button_label);
    }
}
