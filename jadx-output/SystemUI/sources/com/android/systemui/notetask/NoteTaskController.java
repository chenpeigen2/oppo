package com.android.systemui.notetask;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.admin.DevicePolicyManager;
import android.app.role.RoleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutManager;
import android.content.pm.UserInfo;
import android.os.Build;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import android.widget.Toast;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import com.android.systemui.notetask.NoteTaskLaunchMode;
import com.android.systemui.notetask.shortcut.CreateNoteTaskShortcutActivity;
import com.android.systemui.settings.UserTracker;
import com.android.wm.shell.bubbles.Bubble;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NoteTaskController {
    public static final Companion Companion = new Companion();
    public static final String EXTRA_SHORTCUT_BADGE_OVERRIDE_PACKAGE = "extra_shortcut_badge_override_package";
    public static final String SHORTCUT_ID = "note_task_shortcut_id";
    private static final String TAG;
    private final ActivityManager activityManager;
    private final CoroutineScope applicationScope;
    private final CoroutineContext bgCoroutineContext;
    private final Context context;
    private final DevicePolicyManager devicePolicyManager;
    private final NoteTaskEventLogger eventLogger;
    private final AtomicReference<NoteTaskInfo> infoReference = new AtomicReference<>();
    public final boolean isEnabled;
    private final KeyguardManager keyguardManager;
    private final LockscreenNoteTakingAvailability lockscreenNoteTakingAvailability;
    private final NoteTaskBubblesController noteTaskBubblesController;
    private final NoteTaskInfoResolver noteTaskInfoResolver;
    private final RoleManager roleManager;
    private final ShortcutManager shortcutManager;
    private final UserManager userManager;
    private final NoteTaskUserResolver userResolver;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Intent createNotesRoleHolderSettingsIntent() {
            return new Intent("android.intent.action.MANAGE_DEFAULT_APP").putExtra("android.intent.extra.ROLE_NAME", "android.app.role.NOTES");
        }

        public final String getTAG() {
            return NoteTaskController.TAG;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notetask.NoteTaskController$launchUpdateNoteTaskAsUser$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserHandle $user;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UserHandle userHandle, Continuation continuation) {
            super(2, continuation);
            this.$user = userHandle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = NoteTaskController.this.new AnonymousClass1(this.$user, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (!NoteTaskController.this.userManager.isUserUnlocked(this.$user)) {
                boolean z = Build.IS_DEBUGGABLE;
                Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName();
                return Unit.INSTANCE;
            }
            NoteTaskRoleManagerExt noteTaskRoleManagerExt = NoteTaskRoleManagerExt.INSTANCE;
            String defaultRoleHolderAsUser = noteTaskRoleManagerExt.getDefaultRoleHolderAsUser(NoteTaskController.this.roleManager, "android.app.role.NOTES", this.$user);
            boolean z2 = (!NoteTaskController.this.isEnabled || defaultRoleHolderAsUser == null || defaultRoleHolderAsUser.length() == 0) ? false : true;
            NoteTaskController.this.setNoteTaskShortcutEnabled(z2, this.$user);
            NoteTaskController noteTaskController = NoteTaskController.this;
            if (z2) {
                noteTaskController.shortcutManager.enableShortcuts(CollectionsKt__CollectionsJVMKt.listOf(NoteTaskController.SHORTCUT_ID));
                Boxing.boxBoolean(NoteTaskController.this.shortcutManager.updateShortcuts(CollectionsKt__CollectionsJVMKt.listOf(noteTaskRoleManagerExt.createNoteShortcutInfoAsUser(NoteTaskController.this.roleManager, NoteTaskController.this.context, this.$user))));
            } else {
                noteTaskController.shortcutManager.disableShortcuts(CollectionsKt__CollectionsJVMKt.listOf(NoteTaskController.SHORTCUT_ID));
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notetask.NoteTaskController$showNoteTask$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14741 extends SuspendLambda implements Function2 {
        final /* synthetic */ NoteTaskEntryPoint $entryPoint;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14741(NoteTaskEntryPoint noteTaskEntryPoint, Continuation continuation) {
            super(2, continuation);
            this.$entryPoint = noteTaskEntryPoint;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NoteTaskController.this.new C14741(this.$entryPoint, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14741) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
        
            if (com.android.systemui.notetask.NoteTaskController.access$awaitShowNoteTaskAsUser(r1, r3, r6, r5) == r0) goto L15;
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
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L21
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L16
                java.lang.Object r5 = r5.L$0
                android.os.UserHandle r5 = (android.os.UserHandle) r5
                kotlin.ResultKt.throwOnFailure(r6)
                goto L4a
            L16:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L1d:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L35
            L21:
                kotlin.ResultKt.throwOnFailure(r6)
                com.android.systemui.notetask.NoteTaskController r6 = com.android.systemui.notetask.NoteTaskController.this
                com.android.systemui.notetask.NoteTaskUserResolver r6 = com.android.systemui.notetask.NoteTaskController.access$getUserResolver$p(r6)
                com.android.systemui.notetask.NoteTaskEntryPoint r1 = r5.$entryPoint
                r5.label = r3
                java.lang.Object r6 = r6.getUserForHandlingNoteTaking(r1, r5)
                if (r6 != r0) goto L35
                goto L49
            L35:
                android.os.UserHandle r6 = (android.os.UserHandle) r6
                com.android.systemui.notetask.NoteTaskController r1 = com.android.systemui.notetask.NoteTaskController.this
                com.android.systemui.notetask.NoteTaskEntryPoint r3 = r5.$entryPoint
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r5.L$0 = r4
                r5.label = r2
                java.lang.Object r5 = com.android.systemui.notetask.NoteTaskController.access$awaitShowNoteTaskAsUser(r1, r3, r6, r5)
                if (r5 != r0) goto L4a
            L49:
                return r0
            L4a:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notetask.NoteTaskController.C14741.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notetask.NoteTaskController$showNoteTaskAsUser$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14751 extends SuspendLambda implements Function2 {
        final /* synthetic */ NoteTaskEntryPoint $entryPoint;
        final /* synthetic */ UserHandle $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14751(NoteTaskEntryPoint noteTaskEntryPoint, UserHandle userHandle, Continuation continuation) {
            super(2, continuation);
            this.$entryPoint = noteTaskEntryPoint;
            this.$user = userHandle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NoteTaskController.this.new C14751(this.$entryPoint, this.$user, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14751) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NoteTaskController noteTaskController = NoteTaskController.this;
                NoteTaskEntryPoint noteTaskEntryPoint = this.$entryPoint;
                UserHandle userHandle = this.$user;
                this.label = 1;
                if (NoteTaskController.access$awaitShowNoteTaskAsUser(noteTaskController, noteTaskEntryPoint, userHandle, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notetask.NoteTaskController$startNotesRoleSetting$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14761 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $activityContext;
        final /* synthetic */ NoteTaskEntryPoint $entryPoint;
        int label;
        final /* synthetic */ NoteTaskController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14761(NoteTaskEntryPoint noteTaskEntryPoint, NoteTaskController noteTaskController, Context context, Continuation continuation) {
            super(2, continuation);
            this.$entryPoint = noteTaskEntryPoint;
            this.this$0 = noteTaskController;
            this.$activityContext = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C14761(this.$entryPoint, this.this$0, this.$activityContext, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14761) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            UserHandle userHandle;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NoteTaskEntryPoint noteTaskEntryPoint = this.$entryPoint;
                NoteTaskController noteTaskController = this.this$0;
                if (noteTaskEntryPoint == null) {
                    userHandle = noteTaskController.userTracker.getUserHandle();
                    this.$activityContext.startActivityAsUser(NoteTaskController.Companion.createNotesRoleHolderSettingsIntent(), userHandle);
                    return Unit.INSTANCE;
                }
                NoteTaskUserResolver noteTaskUserResolver = noteTaskController.userResolver;
                NoteTaskEntryPoint noteTaskEntryPoint2 = this.$entryPoint;
                this.label = 1;
                obj = noteTaskUserResolver.getUserForHandlingNoteTaking(noteTaskEntryPoint2, this);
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
            userHandle = (UserHandle) obj;
            this.$activityContext.startActivityAsUser(NoteTaskController.Companion.createNotesRoleHolderSettingsIntent(), userHandle);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notetask.NoteTaskController$updateNoteTaskAsUser$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserHandle $user;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(UserHandle userHandle, Continuation continuation) {
            super(2, continuation);
            this.$user = userHandle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = NoteTaskController.this.new AnonymousClass2(this.$user, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            try {
                NoteTaskController.this.context.startServiceAsUser(NoteTaskControllerUpdateService.Companion.createIntent(NoteTaskController.this.context), this.$user);
            } catch (SecurityException unused) {
                boolean z = Build.IS_DEBUGGABLE;
                Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName();
            }
            return Unit.INSTANCE;
        }
    }

    static {
        String simpleName = Reflection.getOrCreateKotlinClass(NoteTaskController.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        TAG = simpleName;
    }

    public NoteTaskController(Context context, RoleManager roleManager, ShortcutManager shortcutManager, NoteTaskInfoResolver noteTaskInfoResolver, NoteTaskEventLogger noteTaskEventLogger, NoteTaskBubblesController noteTaskBubblesController, UserManager userManager, KeyguardManager keyguardManager, ActivityManager activityManager, boolean z, DevicePolicyManager devicePolicyManager, UserTracker userTracker, LockscreenNoteTakingAvailability lockscreenNoteTakingAvailability, NoteTaskUserResolver noteTaskUserResolver, CoroutineScope coroutineScope, CoroutineContext coroutineContext) {
        this.context = context;
        this.roleManager = roleManager;
        this.shortcutManager = shortcutManager;
        this.noteTaskInfoResolver = noteTaskInfoResolver;
        this.eventLogger = noteTaskEventLogger;
        this.noteTaskBubblesController = noteTaskBubblesController;
        this.userManager = userManager;
        this.keyguardManager = keyguardManager;
        this.activityManager = activityManager;
        this.isEnabled = z;
        this.devicePolicyManager = devicePolicyManager;
        this.userTracker = userTracker;
        this.lockscreenNoteTakingAvailability = lockscreenNoteTakingAvailability;
        this.userResolver = noteTaskUserResolver;
        this.applicationScope = coroutineScope;
        this.bgCoroutineContext = coroutineContext;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x017c, code lost:
    
        if (r1.showOrHideNoteBubble(r2, r12, r4, r10, r6) == r0) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$awaitShowNoteTaskAsUser(com.android.systemui.notetask.NoteTaskController r10, com.android.systemui.notetask.NoteTaskEntryPoint r11, android.os.UserHandle r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notetask.NoteTaskController.access$awaitShowNoteTaskAsUser(com.android.systemui.notetask.NoteTaskController, com.android.systemui.notetask.NoteTaskEntryPoint, android.os.UserHandle, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static /* synthetic */ void getInfoReference$annotations() {
    }

    public final UserHandle getCurrentRunningUser$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return Process.myUserHandle();
    }

    public final AtomicReference<NoteTaskInfo> getInfoReference() {
        return this.infoReference;
    }

    @InternalNoteTaskApi
    public final void launchUpdateNoteTaskAsUser(UserHandle userHandle) {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, Bundler$$ExternalSyntheticOutline0.m(TAG, "#launchUpdateNoteTaskAsUser"), this.bgCoroutineContext, null, new AnonymousClass1(userHandle, null), 4);
    }

    public final void onBubbleExpandChanged(boolean z, String str) {
        NoteTaskInfo andSet;
        if (this.isEnabled && (andSet = this.infoReference.getAndSet(null)) != null && Intrinsics.areEqual(str, Bubble.getNoteBubbleKeyForApp(andSet.getPackageName(), andSet.getUser())) && (andSet.getLaunchMode() instanceof NoteTaskLaunchMode.AppBubble)) {
            if (z) {
                boolean z2 = Build.IS_DEBUGGABLE;
                Reflection.getOrCreateKotlinClass(NoteTaskController.class).getSimpleName();
                this.eventLogger.logNoteTaskOpened(andSet);
            } else {
                boolean z3 = Build.IS_DEBUGGABLE;
                Reflection.getOrCreateKotlinClass(NoteTaskController.class).getSimpleName();
                this.eventLogger.logNoteTaskClosed(andSet);
            }
        }
    }

    public final void onRoleHoldersChanged(String str, UserHandle userHandle) {
        if (Intrinsics.areEqual(str, "android.app.role.NOTES")) {
            updateNoteTaskAsUser(userHandle);
        }
    }

    public final void setNoteTaskShortcutEnabled(boolean z, UserHandle userHandle) {
        if (!this.userManager.isUserUnlocked(userHandle)) {
            boolean z2 = Build.IS_DEBUGGABLE;
            Reflection.getOrCreateKotlinClass(NoteTaskController.class).getSimpleName();
        } else {
            this.context.createContextAsUser(userHandle, 0).getPackageManager().setComponentEnabledSetting(new ComponentName(this.context, (Class<?>) CreateNoteTaskShortcutActivity.class), z ? 1 : 2, 1);
            boolean z3 = Build.IS_DEBUGGABLE;
            Reflection.getOrCreateKotlinClass(NoteTaskController.class).getSimpleName();
        }
    }

    public final void showNoDefaultNotesAppToast() {
        Toast.makeText(this.context, R.string.set_default_notes_app_toast_content, 0).show();
    }

    public final void showNoteTask(NoteTaskEntryPoint noteTaskEntryPoint) {
        if (this.isEnabled) {
            CoroutineTracingKt.launchTraced$default(this.applicationScope, Bundler$$ExternalSyntheticOutline0.m(TAG, "#showNoteTask"), null, null, new C14741(noteTaskEntryPoint, null), 6);
        }
    }

    public final void showNoteTaskAsUser(NoteTaskEntryPoint noteTaskEntryPoint, UserHandle userHandle) {
        if (this.isEnabled) {
            CoroutineTracingKt.launchTraced$default(this.applicationScope, Bundler$$ExternalSyntheticOutline0.m(TAG, "#showNoteTaskAsUser"), null, null, new C14751(noteTaskEntryPoint, userHandle, null), 6);
        }
    }

    public final void startNotesRoleSetting(Context context, NoteTaskEntryPoint noteTaskEntryPoint) {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, Bundler$$ExternalSyntheticOutline0.m(TAG, "#startNotesRoleSetting"), null, null, new C14761(noteTaskEntryPoint, this, context, null), 6);
    }

    public final void updateNoteTaskAsUser(UserHandle userHandle) {
        if (!this.userManager.isUserUnlocked(userHandle)) {
            boolean z = Build.IS_DEBUGGABLE;
            Reflection.getOrCreateKotlinClass(NoteTaskController.class).getSimpleName();
        } else if (Intrinsics.areEqual(userHandle, getCurrentRunningUser$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core())) {
            launchUpdateNoteTaskAsUser(userHandle);
        } else {
            CoroutineTracingKt.launchTraced$default(this.applicationScope, Bundler$$ExternalSyntheticOutline0.m(TAG, "#updateNoteTaskAsUser"), this.bgCoroutineContext, null, new AnonymousClass2(userHandle, null), 4);
        }
    }

    public final void updateNoteTaskForCurrentUserAndManagedProfiles() {
        updateNoteTaskAsUser(this.userTracker.getUserHandle());
        for (UserInfo userInfo : this.userTracker.getUserProfiles()) {
            if (this.userManager.isManagedProfile(userInfo.id)) {
                updateNoteTaskAsUser(userInfo.getUserHandle());
            }
        }
    }
}
