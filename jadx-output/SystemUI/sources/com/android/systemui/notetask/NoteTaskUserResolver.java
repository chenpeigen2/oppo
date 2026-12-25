package com.android.systemui.notetask;

import android.app.admin.DevicePolicyManager;
import android.content.pm.UserInfo;
import android.os.UserHandle;
import android.os.UserManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.settings.SecureSettings;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NoteTaskUserResolver {
    private final CoroutineDispatcher bgDispatcher;
    private final DevicePolicyManager devicePolicyManager;
    private final SecureSettings secureSettings;
    private final UserManager userManager;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notetask.NoteTaskUserResolver$getUserForHandlingNoteTaking$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ NoteTaskEntryPoint $entryPoint;
        int label;
        final /* synthetic */ NoteTaskUserResolver this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(NoteTaskEntryPoint noteTaskEntryPoint, NoteTaskUserResolver noteTaskUserResolver, Continuation continuation) {
            super(2, continuation);
            this.$entryPoint = noteTaskEntryPoint;
            this.this$0 = noteTaskUserResolver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$entryPoint, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            UserHandle userHandle;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            Object obj2 = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NoteTaskEntryPoint noteTaskEntryPoint = this.$entryPoint;
                NoteTaskEntryPoint noteTaskEntryPoint2 = NoteTaskEntryPoint.TAIL_BUTTON;
                NoteTaskUserResolver noteTaskUserResolver = this.this$0;
                if (noteTaskEntryPoint != noteTaskEntryPoint2) {
                    if (!noteTaskUserResolver.devicePolicyManager.isOrganizationOwnedDeviceWithManagedProfile() || this.$entryPoint != NoteTaskEntryPoint.QUICK_AFFORDANCE) {
                        return this.this$0.userTracker.getUserHandle();
                    }
                    List<UserInfo> userProfiles = this.this$0.userTracker.getUserProfiles();
                    NoteTaskUserResolver noteTaskUserResolver2 = this.this$0;
                    Iterator<T> it = userProfiles.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (noteTaskUserResolver2.userManager.isManagedProfile(((UserInfo) next).id)) {
                            obj2 = next;
                            break;
                        }
                    }
                    UserInfo userInfo = (UserInfo) obj2;
                    return (userInfo == null || (userHandle = userInfo.getUserHandle()) == null) ? this.this$0.userTracker.getUserHandle() : userHandle;
                }
                this.label = 1;
                obj = NoteTaskUserResolver.access$preferredUserForTailButton(noteTaskUserResolver);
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
            return (UserHandle) obj;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notetask.NoteTaskUserResolver$resolveParentUserIfManaged$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14772 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserHandle $userHandle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14772(UserHandle userHandle, Continuation continuation) {
            super(2, continuation);
            this.$userHandle = userHandle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NoteTaskUserResolver.this.new C14772(this.$userHandle, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14772) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return NoteTaskUserResolver.this.userManager.isManagedProfile(this.$userHandle.getIdentifier()) ? NoteTaskUserResolver.this.userManager.getProfileParent(this.$userHandle) : this.$userHandle;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public NoteTaskUserResolver(UserManager userManager, DevicePolicyManager devicePolicyManager, UserTracker userTracker, SecureSettings secureSettings, CoroutineDispatcher coroutineDispatcher) {
        this.userManager = userManager;
        this.devicePolicyManager = devicePolicyManager;
        this.userTracker = userTracker;
        this.secureSettings = secureSettings;
        this.bgDispatcher = coroutineDispatcher;
    }

    public static final Object access$preferredUserForTailButton(NoteTaskUserResolver noteTaskUserResolver) {
        int identifier = noteTaskUserResolver.userTracker.getUserHandle().getIdentifier();
        return UserHandle.of(noteTaskUserResolver.secureSettings.getIntForUser("default_note_task_profile", identifier, identifier));
    }

    public final Object getUserForHandlingNoteTaking(NoteTaskEntryPoint noteTaskEntryPoint, Continuation continuation) {
        return BuildersKt.withContext(this.bgDispatcher, new AnonymousClass2(noteTaskEntryPoint, this, null), continuation);
    }

    public final Object resolveParentUserIfManaged(UserHandle userHandle, Continuation continuation) {
        return BuildersKt.withContext(this.bgDispatcher, new C14772(userHandle, null), continuation);
    }
}
