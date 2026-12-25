package com.android.systemui.statusbar.notification.icon;

import android.content.pm.ShortcutInfo;
import android.graphics.drawable.Icon;
import android.util.Log;
import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class IconManager$getLauncherShortcutIconForPeopleAvatar$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ NotificationEntry $entry;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ IconManager this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.icon.IconManager$getLauncherShortcutIconForPeopleAvatar$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ NotificationEntry $entry;
        final /* synthetic */ Ref$ObjectRef<Icon> $icon;
        int label;
        final /* synthetic */ IconManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(IconManager iconManager, Ref$ObjectRef ref$ObjectRef, NotificationEntry notificationEntry, Continuation continuation) {
            super(2, continuation);
            this.this$0 = iconManager;
            this.$icon = ref$ObjectRef;
            this.$entry = notificationEntry;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$icon, this.$entry, continuation);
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
            this.$entry.getIcons().setPeopleAvatarDescriptor(this.this$0.toStatusBarIcon(this.$icon.element, this.$entry, StatusBarIcon.Type.PeopleAvatar));
            return this.this$0.updateIcons(this.$entry, true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconManager$getLauncherShortcutIconForPeopleAvatar$2(NotificationEntry notificationEntry, IconManager iconManager, Continuation continuation) {
        super(2, continuation);
        this.$entry = notificationEntry;
        this.this$0 = iconManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new IconManager$getLauncherShortcutIconForPeopleAvatar$2(this.$entry, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IconManager$getLauncherShortcutIconForPeopleAvatar$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [T, android.graphics.drawable.Icon] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            Ref$ObjectRef ref$ObjectRefM = DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(obj);
            ShortcutInfo conversationShortcutInfo = this.$entry.getRanking().getConversationShortcutInfo();
            if (conversationShortcutInfo != null) {
                try {
                    ref$ObjectRefM.element = this.this$0.launcherApps.getShortcutIcon(conversationShortcutInfo);
                } catch (Exception e) {
                    Boxing.boxInt(Log.e("IconManager", "Error calling LauncherApps#getShortcutIcon for notification " + this.$entry + IssueRecordingState.TAG_TITLE_DELIMITER + e));
                }
            }
            if (ref$ObjectRefM.element != 0) {
                CoroutineContext coroutineContext = this.this$0.mainCoroutineContext;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, ref$ObjectRefM, this.$entry, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(ref$ObjectRefM);
                this.L$1 = SpillingKt.nullOutSpilledVariable(conversationShortcutInfo);
                this.label = 1;
                if (BuildersKt.withContext(coroutineContext, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
