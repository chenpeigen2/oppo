package com.oplus.systemui.notification.row.menupanel.session;

import android.content.Context;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.phone.KeyguardDismissUtil;
import com.coui.appcompat.poplist.PopupListItem;
import com.oplus.systemui.notification.row.menupanel.snoozepanel.SettingsPanelHelper;
import com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenu;
import com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuItemCreator;
import com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuItemCreatorImpl;
import com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuOperation;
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
public final class OverlayMenuNotificationActions {
    private final Context context;
    private final NotificationPopupMenuItemCreator itemCreator = NotificationPopupMenuItemCreator.Companion.newInstance();
    private final KeyguardDismissUtil keyguardDismissUtil;
    private final KeyguardViewMediator keyguardViewMediator;
    private final NotificationPopupMenuOperation operation;
    private final NotificationPopupMenu popupMenu;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.menupanel.session.OverlayMenuNotificationActions$createItemsPrepare$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function1 {
        final /* synthetic */ ExpandableNotificationRow $row;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ExpandableNotificationRow expandableNotificationRow, Continuation continuation) {
            super(1, continuation);
            this.$row = expandableNotificationRow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return OverlayMenuNotificationActions.this.new AnonymousClass1(this.$row, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            NotificationPopupMenuItemCreator notificationPopupMenuItemCreator = OverlayMenuNotificationActions.this.itemCreator;
            Context context = OverlayMenuNotificationActions.this.context;
            ExpandableNotificationRow expandableNotificationRow = this.$row;
            this.label = 1;
            Object objCreateMenuList = ((NotificationPopupMenuItemCreatorImpl) notificationPopupMenuItemCreator).createMenuList(context, expandableNotificationRow, this);
            return objCreateMenuList == coroutine_suspended ? coroutine_suspended : objCreateMenuList;
        }
    }

    public static Unit $r8$lambda$IgwyhhJueAAb19MtW8WlmM2mdLw(OverlayMenuNotificationActions overlayMenuNotificationActions, ExpandableNotificationRow expandableNotificationRow, NotificationPopupMenu.MenuItem menuItem) {
        overlayMenuNotificationActions.popupMenu.performItemAction(expandableNotificationRow, menuItem);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$L2sqlzhYnxfXmc1cZv4UC3t5FkQ(NotificationPopupMenu.MenuItem menuItem, OverlayMenuNotificationActions$$ExternalSyntheticLambda0 overlayMenuNotificationActions$$ExternalSyntheticLambda0, OverlayMenuNotificationActions overlayMenuNotificationActions) {
        if (menuItem.getMenuOperation() == NotificationPopupMenuOperation.Operation.NOTIFICATION_SETTING) {
            overlayMenuNotificationActions$$ExternalSyntheticLambda0.invoke();
        } else {
            KeyguardDismissUtil keyguardDismissUtil = overlayMenuNotificationActions.keyguardDismissUtil;
            OverlayMenuNotificationActions$handleItemClick$1$1 overlayMenuNotificationActions$handleItemClick$1$1 = new OverlayMenuNotificationActions$handleItemClick$1$1();
            overlayMenuNotificationActions$handleItemClick$1$1.$action = overlayMenuNotificationActions$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            keyguardDismissUtil.dismissKeyguardThenExecute(overlayMenuNotificationActions$handleItemClick$1$1, !overlayMenuNotificationActions.operation.isJumpActivity(menuItem.getMenuOperation()), false);
        }
        return Unit.INSTANCE;
    }

    public OverlayMenuNotificationActions(Context context, NotificationPopupMenuOperation notificationPopupMenuOperation, KeyguardViewMediator keyguardViewMediator, KeyguardDismissUtil keyguardDismissUtil, SettingsPanelHelper settingsPanelHelper) {
        this.context = context;
        this.operation = notificationPopupMenuOperation;
        this.keyguardViewMediator = keyguardViewMediator;
        this.keyguardDismissUtil = keyguardDismissUtil;
        this.popupMenu = NotificationPopupMenu.Companion.newInstance(context, notificationPopupMenuOperation, settingsPanelHelper);
    }

    public final OverlayMenuPrepare createItemsPrepare(ExpandableNotificationRow expandableNotificationRow, Function1 function1) {
        return new CreateMenuItemsPrepare(new AnonymousClass1(expandableNotificationRow, null), function1);
    }

    public final void dismissDialog(String str) {
        this.popupMenu.dismissDialog(str);
    }

    public final boolean handleItemClick(ExpandableNotificationRow expandableNotificationRow, List<? extends PopupListItem> list, int i, Function1 function1) {
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, i);
        NotificationPopupMenu.MenuItem menuItem = orNull instanceof NotificationPopupMenu.MenuItem ? (NotificationPopupMenu.MenuItem) orNull : null;
        int i2 = 0;
        if (menuItem == null) {
            return false;
        }
        OverlayMenuNotificationActions$$ExternalSyntheticLambda0 overlayMenuNotificationActions$$ExternalSyntheticLambda0 = new OverlayMenuNotificationActions$$ExternalSyntheticLambda0(i2);
        overlayMenuNotificationActions$$ExternalSyntheticLambda0.f$0 = this;
        overlayMenuNotificationActions$$ExternalSyntheticLambda0.f$1 = expandableNotificationRow;
        overlayMenuNotificationActions$$ExternalSyntheticLambda0.f$2 = menuItem;
        VarHandle.storeStoreFence();
        if (!this.keyguardViewMediator.mShowing) {
            function1.invoke(overlayMenuNotificationActions$$ExternalSyntheticLambda0);
            return menuItem.getClickAfterDismissEnd();
        }
        OverlayMenuNotificationActions$$ExternalSyntheticLambda0 overlayMenuNotificationActions$$ExternalSyntheticLambda02 = new OverlayMenuNotificationActions$$ExternalSyntheticLambda0(1);
        overlayMenuNotificationActions$$ExternalSyntheticLambda02.f$2 = menuItem;
        overlayMenuNotificationActions$$ExternalSyntheticLambda02.f$1 = overlayMenuNotificationActions$$ExternalSyntheticLambda0;
        overlayMenuNotificationActions$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        function1.invoke(overlayMenuNotificationActions$$ExternalSyntheticLambda02);
        return true;
    }
}
