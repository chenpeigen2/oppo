package com.oplus.systemui.notification.row.menupanel.session;

import android.content.Context;
import android.service.notification.StatusBarNotification;
import android.view.View;
import android.view.ViewGroup;
import com.android.internal.statusbar.NotificationVisibility;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.plugins.custom.CustomRowEntry;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.DismissedByUserStats;
import com.android.systemui.statusbar.phone.KeyguardDismissUtil;
import com.coui.appcompat.poplist.PopupListItem;
import com.oplus.systemui.statusbar.notification.customcard.popupmenu.OplusCustomPopupMenu;
import com.oplus.systemui.statusbar.notification.customcard.popupmenu.OplusCustomPopupMenuItemCreator;
import com.oplus.systemui.statusbar.notification.customcard.popupmenu.OplusCustomPopupMenuItemCreatorImpl;
import com.oplus.systemui.statusbar.notification.livealert.data.interactor.OplusLiveAlertNotificationsInteractor;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OverlayMenuCustomActions {
    private final Context context;
    private final KeyguardDismissUtil keyguardDismissUtil;
    private final KeyguardViewMediator keyguardViewMediator;
    private final OplusLiveAlertNotificationsInteractor liveAlertInteractor;
    private final NotifCollection notifCollection;
    private final OplusCustomPopupMenu popupMenu;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.menupanel.session.OverlayMenuCustomActions$createItemsPrepare$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function1 {
        final /* synthetic */ CustomRowEntry $entry;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CustomRowEntry customRowEntry, Continuation continuation) {
            super(1, continuation);
            this.$entry = customRowEntry;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return OverlayMenuCustomActions.this.new AnonymousClass1(this.$entry, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return OverlayMenuCustomActions.access$createItems(OverlayMenuCustomActions.this, this.$entry);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* renamed from: $r8$lambda$Kabayj-WtW3efuoTJ-JKgwnqg7I, reason: not valid java name */
    public static Unit m10338$r8$lambda$KabayjWtW3efuoTJJKgwnqg7I(OverlayMenuCustomActions overlayMenuCustomActions, ViewGroup viewGroup, CustomRowEntry customRowEntry, OplusCustomPopupMenu.MenuItem menuItem, StatusBarNotification statusBarNotification, OverlayMenuCustomActions$$ExternalSyntheticLambda0 overlayMenuCustomActions$$ExternalSyntheticLambda0, int i, String str) {
        overlayMenuCustomActions.popupMenu.performItemAction(viewGroup, customRowEntry, menuItem, statusBarNotification, overlayMenuCustomActions$$ExternalSyntheticLambda0, i, str);
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$OWeRt0O5Dwz1UCrie4-0axFFlYw, reason: not valid java name */
    public static Unit m10339$r8$lambda$OWeRt0O5Dwz1UCrie40axFFlYw(OverlayMenuCustomActions overlayMenuCustomActions, StatusBarNotification statusBarNotification) {
        NotificationEntry entry = overlayMenuCustomActions.notifCollection.getEntry(statusBarNotification.getKey());
        if (entry != null) {
            overlayMenuCustomActions.notifCollection.dismissNotification(entry, new DismissedByUserStats(3, NotificationVisibility.obtain(entry.getKey(), 0, 0, true)));
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$mePlfR2wt9887OhTON1Cm3f8fnA(OverlayMenuCustomActions overlayMenuCustomActions, OplusCustomPopupMenu.MenuItem menuItem, OverlayMenuCustomActions$$ExternalSyntheticLambda1 overlayMenuCustomActions$$ExternalSyntheticLambda1) {
        KeyguardDismissUtil keyguardDismissUtil = overlayMenuCustomActions.keyguardDismissUtil;
        OverlayMenuCustomActions$handleItemClick$1$1 overlayMenuCustomActions$handleItemClick$1$1 = new OverlayMenuCustomActions$handleItemClick$1$1();
        overlayMenuCustomActions$handleItemClick$1$1.$action = overlayMenuCustomActions$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        boolean z = menuItem.isJumpActivity;
        keyguardDismissUtil.dismissKeyguardThenExecute(overlayMenuCustomActions$handleItemClick$1$1, !z, z);
        return Unit.INSTANCE;
    }

    public OverlayMenuCustomActions(Context context, KeyguardViewMediator keyguardViewMediator, KeyguardDismissUtil keyguardDismissUtil, OplusLiveAlertNotificationsInteractor oplusLiveAlertNotificationsInteractor, NotifCollection notifCollection) {
        this.context = context;
        this.keyguardViewMediator = keyguardViewMediator;
        this.keyguardDismissUtil = keyguardDismissUtil;
        this.liveAlertInteractor = oplusLiveAlertNotificationsInteractor;
        this.notifCollection = notifCollection;
        this.popupMenu = OplusCustomPopupMenu.Companion.newInstance(context);
    }

    public static final List access$createItems(OverlayMenuCustomActions overlayMenuCustomActions, CustomRowEntry customRowEntry) {
        overlayMenuCustomActions.getClass();
        return ((OplusCustomPopupMenuItemCreatorImpl) OplusCustomPopupMenuItemCreator.Companion.getInstance()).createMenuList(overlayMenuCustomActions.context, customRowEntry);
    }

    public final OverlayMenuPrepare createItemsPrepare(CustomRowEntry customRowEntry, Function1 function1) {
        return new CreateMenuItemsPrepare(new AnonymousClass1(customRowEntry, null), function1);
    }

    public final boolean handleItemClick(View view, CustomRowEntry customRowEntry, List<? extends PopupListItem> list, int i, String str, Function1 function1) {
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, i);
        OverlayMenuCustomActions$$ExternalSyntheticLambda0 overlayMenuCustomActions$$ExternalSyntheticLambda0 = null;
        OplusCustomPopupMenu.MenuItem menuItem = orNull instanceof OplusCustomPopupMenu.MenuItem ? (OplusCustomPopupMenu.MenuItem) orNull : null;
        if (menuItem == null) {
            return false;
        }
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup == null) {
            return false;
        }
        StatusBarNotification liveAlertNotification = this.liveAlertInteractor.getLiveAlertNotification(customRowEntry.getKey());
        if (liveAlertNotification != null) {
            overlayMenuCustomActions$$ExternalSyntheticLambda0 = new OverlayMenuCustomActions$$ExternalSyntheticLambda0();
            overlayMenuCustomActions$$ExternalSyntheticLambda0.f$0 = this;
            overlayMenuCustomActions$$ExternalSyntheticLambda0.f$1 = liveAlertNotification;
            VarHandle.storeStoreFence();
        }
        OverlayMenuCustomActions$$ExternalSyntheticLambda1 overlayMenuCustomActions$$ExternalSyntheticLambda1 = new OverlayMenuCustomActions$$ExternalSyntheticLambda1();
        overlayMenuCustomActions$$ExternalSyntheticLambda1.f$0 = this;
        overlayMenuCustomActions$$ExternalSyntheticLambda1.f$1 = viewGroup;
        overlayMenuCustomActions$$ExternalSyntheticLambda1.f$2 = customRowEntry;
        overlayMenuCustomActions$$ExternalSyntheticLambda1.f$3 = menuItem;
        overlayMenuCustomActions$$ExternalSyntheticLambda1.f$4 = liveAlertNotification;
        overlayMenuCustomActions$$ExternalSyntheticLambda1.f$5 = overlayMenuCustomActions$$ExternalSyntheticLambda0;
        overlayMenuCustomActions$$ExternalSyntheticLambda1.f$6 = i;
        overlayMenuCustomActions$$ExternalSyntheticLambda1.f$7 = str;
        VarHandle.storeStoreFence();
        if (!this.keyguardViewMediator.mShowing) {
            function1.invoke(overlayMenuCustomActions$$ExternalSyntheticLambda1);
            return true;
        }
        OverlayMenuCustomActions$$ExternalSyntheticLambda2 overlayMenuCustomActions$$ExternalSyntheticLambda2 = new OverlayMenuCustomActions$$ExternalSyntheticLambda2();
        overlayMenuCustomActions$$ExternalSyntheticLambda2.f$0 = this;
        overlayMenuCustomActions$$ExternalSyntheticLambda2.f$1 = menuItem;
        overlayMenuCustomActions$$ExternalSyntheticLambda2.f$2 = overlayMenuCustomActions$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        function1.invoke(overlayMenuCustomActions$$ExternalSyntheticLambda2);
        return true;
    }
}
