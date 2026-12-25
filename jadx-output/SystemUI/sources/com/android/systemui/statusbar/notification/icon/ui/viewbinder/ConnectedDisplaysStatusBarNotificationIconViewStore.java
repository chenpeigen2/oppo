package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.systemui.display.domain.interactor.DisplayWindowPropertiesInteractor;
import com.android.systemui.display.shared.model.DisplayWindowProperties;
import com.android.systemui.lifecycle.Activatable;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.icon.IconManager;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ConnectedDisplaysStatusBarNotificationIconViewStore implements NotificationIconContainerViewBinder.IconViewStore, Activatable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ConnectedDisplaysNotifIconViewStore";
    private final ConcurrentHashMap<String, StatusBarIconView> cachedIcons = new ConcurrentHashMap<>();
    public final int displayId;
    private final DisplayWindowPropertiesInteractor displayWindowPropertiesInteractor;
    private final IconManager iconManager;
    private final ConnectedDisplaysStatusBarNotificationIconViewStore$iconUpdateRequiredListener$1 iconUpdateRequiredListener;
    private final NotifCollection notifCollection;
    private final ConnectedDisplaysStatusBarNotificationIconViewStore$notifCollectionListener$1 notifCollectionListener;
    private final NotifPipeline notifPipeline;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        ConnectedDisplaysStatusBarNotificationIconViewStore create(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore$activate$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConnectedDisplaysStatusBarNotificationIconViewStore.this.activate(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore$activate$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ConnectedDisplaysStatusBarNotificationIconViewStore.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ConnectedDisplaysStatusBarNotificationIconViewStore.access$start(ConnectedDisplaysStatusBarNotificationIconViewStore.this);
                    this.label = 1;
                    if (DelayKt.awaitCancellation(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            } catch (Throwable th) {
                ConnectedDisplaysStatusBarNotificationIconViewStore.access$stop(ConnectedDisplaysStatusBarNotificationIconViewStore.this);
                throw th;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore$iconView$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    public final class C16421 implements Function {
        public /* synthetic */ DisplayWindowProperties $displayWindowProperties;
        public /* synthetic */ NotificationEntry $entry;
        public /* synthetic */ ConnectedDisplaysStatusBarNotificationIconViewStore this$0;

        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return this.this$0.iconManager.createSbIconView(this.$displayWindowProperties.getContext(), this.$entry);
        }
    }

    public ConnectedDisplaysStatusBarNotificationIconViewStore(int i, NotifCollection notifCollection, IconManager iconManager, DisplayWindowPropertiesInteractor displayWindowPropertiesInteractor, NotifPipeline notifPipeline) {
        this.displayId = i;
        this.notifCollection = notifCollection;
        this.iconManager = iconManager;
        this.displayWindowPropertiesInteractor = displayWindowPropertiesInteractor;
        this.notifPipeline = notifPipeline;
        ConnectedDisplaysStatusBarNotificationIconViewStore$iconUpdateRequiredListener$1 connectedDisplaysStatusBarNotificationIconViewStore$iconUpdateRequiredListener$1 = new ConnectedDisplaysStatusBarNotificationIconViewStore$iconUpdateRequiredListener$1();
        connectedDisplaysStatusBarNotificationIconViewStore$iconUpdateRequiredListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.iconUpdateRequiredListener = connectedDisplaysStatusBarNotificationIconViewStore$iconUpdateRequiredListener$1;
        ConnectedDisplaysStatusBarNotificationIconViewStore$notifCollectionListener$1 connectedDisplaysStatusBarNotificationIconViewStore$notifCollectionListener$1 = new ConnectedDisplaysStatusBarNotificationIconViewStore$notifCollectionListener$1();
        connectedDisplaysStatusBarNotificationIconViewStore$notifCollectionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.notifCollectionListener = connectedDisplaysStatusBarNotificationIconViewStore$notifCollectionListener$1;
    }

    public static final void access$start(ConnectedDisplaysStatusBarNotificationIconViewStore connectedDisplaysStatusBarNotificationIconViewStore) {
        connectedDisplaysStatusBarNotificationIconViewStore.notifPipeline.addCollectionListener(connectedDisplaysStatusBarNotificationIconViewStore.notifCollectionListener);
        connectedDisplaysStatusBarNotificationIconViewStore.iconManager.addIconsUpdateListener(connectedDisplaysStatusBarNotificationIconViewStore.iconUpdateRequiredListener);
    }

    public static final void access$stop(ConnectedDisplaysStatusBarNotificationIconViewStore connectedDisplaysStatusBarNotificationIconViewStore) {
        connectedDisplaysStatusBarNotificationIconViewStore.notifPipeline.removeCollectionListener(connectedDisplaysStatusBarNotificationIconViewStore.notifCollectionListener);
        connectedDisplaysStatusBarNotificationIconViewStore.iconManager.removeIconsUpdateListener(connectedDisplaysStatusBarNotificationIconViewStore.iconUpdateRequiredListener);
    }

    public static final void access$updateIconView(ConnectedDisplaysStatusBarNotificationIconViewStore connectedDisplaysStatusBarNotificationIconViewStore, String str) {
        int i = connectedDisplaysStatusBarNotificationIconViewStore.displayId;
        NotificationEntry entry = connectedDisplaysStatusBarNotificationIconViewStore.notifCollection.getEntry(str);
        if (entry == null) {
            MotionLayout$$ExternalSyntheticOutline0.m("No notification entry found for key: ", str, TAG);
            return;
        }
        if (connectedDisplaysStatusBarNotificationIconViewStore.displayWindowPropertiesInteractor.getForStatusBar(i) == null) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "No display properties found for display id: ", TAG);
            return;
        }
        ConcurrentHashMap<String, StatusBarIconView> concurrentHashMap = connectedDisplaysStatusBarNotificationIconViewStore.cachedIcons;
        ConnectedDisplaysStatusBarNotificationIconViewStore$updateIconView$1 connectedDisplaysStatusBarNotificationIconViewStore$updateIconView$1 = new ConnectedDisplaysStatusBarNotificationIconViewStore$updateIconView$1();
        connectedDisplaysStatusBarNotificationIconViewStore$updateIconView$1.this$0 = connectedDisplaysStatusBarNotificationIconViewStore;
        connectedDisplaysStatusBarNotificationIconViewStore$updateIconView$1.$entry = entry;
        VarHandle.storeStoreFence();
        concurrentHashMap.computeIfPresent(str, connectedDisplaysStatusBarNotificationIconViewStore$updateIconView$1);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.Activatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object activate(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore$activate$1 r0 = (com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore$activate$1 r0 = new com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore$activate$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 == r4) goto L2c
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2c:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L41
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore$activate$2 r6 = new com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore$activate$2
            r6.<init>(r3)
            r0.label = r4
            java.lang.Object r5 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r6, r0)
            if (r5 != r1) goto L41
            return r1
        L41:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore.activate(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder.IconViewStore
    public StatusBarIconView iconView(String str) {
        NotificationEntry entry = this.notifCollection.getEntry(str);
        if (entry == null) {
            MotionLayout$$ExternalSyntheticOutline0.m("No notification entry found for key: ", str, TAG);
            return null;
        }
        DisplayWindowPropertiesInteractor displayWindowPropertiesInteractor = this.displayWindowPropertiesInteractor;
        int i = this.displayId;
        DisplayWindowProperties forStatusBar = displayWindowPropertiesInteractor.getForStatusBar(i);
        if (forStatusBar == null) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "No display properties found for display id: ", TAG);
            return null;
        }
        ConcurrentHashMap<String, StatusBarIconView> concurrentHashMap = this.cachedIcons;
        C16421 c16421 = new C16421();
        c16421.$displayWindowProperties = forStatusBar;
        c16421.this$0 = this;
        c16421.$entry = entry;
        VarHandle.storeStoreFence();
        return concurrentHashMap.computeIfAbsent(str, c16421);
    }
}
